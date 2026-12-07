using System.Diagnostics;
using System.Drawing.Drawing2D;
using System.IO.Compression;
using System.Net;
using System.Net.Http.Headers;
using System.Security.Cryptography;
using System.Text;
using System.Text.Json;

namespace VigoriaLauncher;

internal sealed class LauncherForm : Form
{
    private const string ReleaseApi = "https://api.github.com/repos/EternyxDEV/Vigo-Client/releases/latest";
    private const string PackageName = "vigoria-client-win.zip";
    private static readonly Color Ink = Color.FromArgb(48, 34, 24);
    private static readonly Color Brown = Color.FromArgb(116, 50, 20);
    private static readonly string RootPath = Path.Combine(Environment.GetFolderPath(Environment.SpecialFolder.LocalApplicationData), "Vigoria");
    private static readonly string RuntimePath = Path.Combine(RootPath, "runtime");
    private static readonly string GamePath = Path.Combine(Environment.GetFolderPath(Environment.SpecialFolder.ApplicationData), ".vigoria");
    private static readonly HttpClient Http = CreateHttpClient();

    private readonly TextBox _username = new();
    private readonly Label _status = new();
    private readonly LauncherProgressBar _progress = new();
    private readonly ComboBox _memory = new();
    private readonly LauncherButton _play = new();
    private bool _busy;

    public LauncherForm()
    {
        Text = "Vigoria Launcher";
        ClientSize = new Size(1000, 610);
        MinimumSize = MaximumSize = Size;
        FormBorderStyle = FormBorderStyle.None;
        StartPosition = FormStartPosition.CenterScreen;
        BackColor = Color.White;
        DoubleBuffered = true;
        _memory.Items.AddRange(Enumerable.Range(2, 15).Select(n => $"{n} Go").ToArray());
        _memory.SelectedItem = "4 Go";

        BuildLeftPanel();
        BuildHeroPanel();
        LoadSavedSettings();
    }

    private void BuildLeftPanel()
    {
        var left = new Panel { Dock = DockStyle.Left, Width = 310, BackColor = Color.FromArgb(250, 249, 246) };
        Controls.Add(left);

        var logo = new PictureBox
        {
            Image = LoadAsset("vigoria-logo.png"), SizeMode = PictureBoxSizeMode.Zoom,
            Location = new Point(32, 25), Size = new Size(246, 222), BackColor = Color.Transparent
        };
        left.Controls.Add(logo);

        var subtitle = MakeLabel("VIGORIA CLIENT", new Point(34, 233), new Size(242, 22), 9, Brown, true);
        subtitle.TextAlign = ContentAlignment.MiddleCenter;
        subtitle.ForeColor = Color.FromArgb(155, 112, 78);
        left.Controls.Add(subtitle);

        left.Controls.Add(MakeLabel("PSEUDONYME", new Point(34, 278), new Size(242, 20), 9,
            Color.FromArgb(140, 132, 125), true));

        _username.Location = new Point(31, 301);
        _username.Size = new Size(248, 48);
        _username.Font = new Font("Segoe UI", 14, FontStyle.Bold);
        _username.ForeColor = Ink;
        _username.BackColor = Color.FromArgb(237, 234, 229);
        _username.BorderStyle = BorderStyle.FixedSingle;
        _username.Padding = new Padding(12, 9, 12, 9);
        left.Controls.Add(_username);

        _play.Text = "JOUER";
        _play.Location = new Point(31, 370);
        _play.Size = new Size(248, 54);
        _play.Click += async (_, _) => await PlayAsync();
        left.Controls.Add(_play);

        var settings = new LauncherButton
        {
            Text = "⚙", Location = new Point(31, 439), Size = new Size(42, 42),
            FillTop = Color.FromArgb(205, 107, 39), FillBottom = Brown, Font = new Font("Segoe UI Symbol", 17)
        };
        settings.Click += (_, _) => ShowSettings();
        left.Controls.Add(settings);

        var online = MakeLabel("CLIENT 1.7.10  ·  FACTION", new Point(82, 447), new Size(197, 28), 9,
            Color.FromArgb(127, 91, 64), true);
        online.TextAlign = ContentAlignment.MiddleLeft;
        left.Controls.Add(online);

        _status.Text = "En attente de connexion…";
        _status.Location = new Point(32, 499);
        _status.Size = new Size(246, 22);
        _status.Font = new Font("Segoe UI", 9, FontStyle.Bold);
        _status.ForeColor = Color.FromArgb(96, 87, 79);
        left.Controls.Add(_status);

        _progress.Location = new Point(32, 527);
        _progress.Size = new Size(246, 9);
        _progress.Visible = false;
        left.Controls.Add(_progress);

        left.Controls.Add(MakeLabel("© VIGORIA", new Point(33, 572), new Size(140, 18), 8,
            Color.FromArgb(173, 165, 157), true));
        var version = MakeLabel("CLIENT 1.7.10", new Point(180, 572), new Size(99, 18), 8,
            Color.FromArgb(122, 91, 65), true);
        version.TextAlign = ContentAlignment.TopRight;
        left.Controls.Add(version);
    }

    private void BuildHeroPanel()
    {
        var hero = new HeroPanel
        {
            Location = new Point(310, 0), Size = new Size(690, 610),
            Anchor = AnchorStyles.Top | AnchorStyles.Bottom | AnchorStyles.Left | AnchorStyles.Right
        };
        hero.CloseClicked += (_, _) => Close();
        Controls.Add(hero);
    }

    private void LoadSavedSettings()
    {
        try
        {
            var path = Path.Combine(RootPath, "launcher.json");
            if (File.Exists(path))
            {
                using var json = JsonDocument.Parse(File.ReadAllText(path));
                if (json.RootElement.TryGetProperty("username", out var name)) _username.Text = name.GetString() ?? "";
                if (json.RootElement.TryGetProperty("memoryGb", out var memory) && memory.TryGetInt32(out var gb))
                    _memory.SelectedItem = $"{gb} Go";
            }
        }
        catch { }
        if (string.IsNullOrWhiteSpace(_username.Text)) _username.Text = "Joueur";
        if (_memory.SelectedIndex < 0) _memory.SelectedItem = "4 Go";
    }

    private void ShowSettings()
    {
        using var settings = new Form
        {
            Text = "Paramètres Vigoria", FormBorderStyle = FormBorderStyle.FixedDialog,
            StartPosition = FormStartPosition.CenterParent, ClientSize = new Size(340, 170),
            MaximizeBox = false, MinimizeBox = false, BackColor = Color.FromArgb(250, 249, 246),
            Font = new Font("Segoe UI", 10)
        };
        settings.Controls.Add(MakeLabel("Mémoire du jeu", new Point(22, 24), new Size(280, 24), 10, Ink, true));
        var memory = new ComboBox
        {
            DropDownStyle = ComboBoxStyle.DropDownList, Location = new Point(22, 54), Size = new Size(290, 34),
            Font = new Font("Segoe UI", 11), BackColor = Color.White
        };
        memory.Items.AddRange(_memory.Items.Cast<object>().ToArray());
        memory.SelectedItem = _memory.SelectedItem ?? "4 Go";
        settings.Controls.Add(memory);
        var save = new LauncherButton
        {
            Text = "ENREGISTRER", Location = new Point(22, 105), Size = new Size(290, 42),
            FillTop = Color.FromArgb(205, 107, 39), FillBottom = Brown
        };
        save.Click += (_, _) => { _memory.SelectedItem = memory.SelectedItem; SaveSettings(); settings.Close(); };
        settings.Controls.Add(save);
        settings.ShowDialog(this);
    }

    private async Task PlayAsync()
    {
        if (_busy) return;
        var username = _username.Text.Trim();
        if (!System.Text.RegularExpressions.Regex.IsMatch(username, "^[A-Za-z0-9_]{3,16}$"))
        {
            MessageBox.Show(this, "Le pseudo doit contenir 3 à 16 lettres, chiffres ou caractères _.",
                "Pseudo invalide", MessageBoxButtons.OK, MessageBoxIcon.Warning);
            return;
        }
        SaveSettings();
        try
        {
            SetBusy(true, "Vérification des fichiers…");
            await EnsureInstalledAsync();
            SetStatus("Recherche de Java 8…");
            var java = FindJava8();
            if (java == null)
            {
                MessageBox.Show(this,
                    "Vigoria 1.7.10 a besoin de Java 8 en 64 bits. Java 32 bits ne peut pas réserver la mémoire du jeu. Installe Java 8 x64 puis relance le launcher.\n\nTéléchargement officiel : adoptium.net/temurin/releases/?version=8",
                    "Java 8 requis", MessageBoxButtons.OK, MessageBoxIcon.Information);
                SetStatus("Java 8 en 64 bits est nécessaire pour démarrer.");
                return;
            }
            StartGame(java, username);
            SetStatus($"Vigoria est lancé pour {username}.");
        }
        catch (Exception ex)
        {
            SetStatus("Échec de préparation du jeu.");
            MessageBox.Show(this, "Impossible de préparer Vigoria :\n\n" + ex.Message,
                "Erreur du launcher", MessageBoxButtons.OK, MessageBoxIcon.Error);
        }
        finally { SetBusy(false); }
    }

    private async Task EnsureInstalledAsync()
    {
        using var response = await Http.GetAsync(ReleaseApi, HttpCompletionOption.ResponseHeadersRead);
        if (response.StatusCode == HttpStatusCode.NotFound)
            throw new InvalidOperationException("La release de téléchargement n’existe pas encore ou le dépôt GitHub est privé.");
        response.EnsureSuccessStatusCode();
        using var releaseStream = await response.Content.ReadAsStreamAsync();
        using var release = await JsonDocument.ParseAsync(releaseStream);
        var tag = release.RootElement.GetProperty("tag_name").GetString() ?? "latest";
        var asset = release.RootElement.GetProperty("assets").EnumerateArray()
            .FirstOrDefault(item => string.Equals(item.GetProperty("name").GetString(), PackageName, StringComparison.OrdinalIgnoreCase));
        if (asset.ValueKind == JsonValueKind.Undefined)
            throw new InvalidOperationException($"Le fichier {PackageName} est absent de la dernière release GitHub.");

        var marker = Path.Combine(RuntimePath, "launcher-manifest.txt");
        if (File.Exists(marker) && File.ReadAllText(marker).Trim() == tag) return;

        Directory.CreateDirectory(RootPath);
        var package = Path.Combine(RootPath, "vigoria-client.download");
        var url = asset.GetProperty("browser_download_url").GetString()!;
        SetStatus("Téléchargement des fichiers Vigoria…");
        await DownloadAsync(url, package);

        var stage = Path.Combine(RootPath, "runtime-new");
        var previous = Path.Combine(RootPath, "runtime-old");
        if (Directory.Exists(stage)) Directory.Delete(stage, true);
        Directory.CreateDirectory(stage);
        SetStatus("Installation des fichiers…");
        _progress.Value = 94;
        await Task.Run(() => ExtractSafely(package, stage));
        File.WriteAllText(Path.Combine(stage, "launcher-manifest.txt"), tag, Encoding.UTF8);
        if (Directory.Exists(previous)) Directory.Delete(previous, true);
        if (Directory.Exists(RuntimePath)) Directory.Move(RuntimePath, previous);
        Directory.Move(stage, RuntimePath);
        if (Directory.Exists(previous)) Directory.Delete(previous, true);
        File.Delete(package);
        _progress.Value = 100;
    }

    private async Task DownloadAsync(string url, string destination)
    {
        using var response = await Http.GetAsync(url, HttpCompletionOption.ResponseHeadersRead);
        response.EnsureSuccessStatusCode();
        var total = response.Content.Headers.ContentLength ?? -1;
        await using var input = await response.Content.ReadAsStreamAsync();
        await using var output = new FileStream(destination, FileMode.Create, FileAccess.Write, FileShare.None, 1024 * 128, true);
        var buffer = new byte[1024 * 128];
        long readTotal = 0;
        int read;
        while ((read = await input.ReadAsync(buffer)) > 0)
        {
            await output.WriteAsync(buffer.AsMemory(0, read));
            readTotal += read;
            if (total > 0) _progress.Value = Math.Clamp((int)(readTotal * 90 / total), 0, 90);
        }
    }

    private static void ExtractSafely(string zipPath, string destination)
    {
        var root = Path.GetFullPath(destination) + Path.DirectorySeparatorChar;
        using var archive = ZipFile.OpenRead(zipPath);
        foreach (var entry in archive.Entries)
        {
            var output = Path.GetFullPath(Path.Combine(destination, entry.FullName));
            if (!output.StartsWith(root, StringComparison.OrdinalIgnoreCase))
                throw new InvalidDataException("Le paquet contient un chemin de fichier invalide.");
            if (string.IsNullOrEmpty(entry.Name)) { Directory.CreateDirectory(output); continue; }
            Directory.CreateDirectory(Path.GetDirectoryName(output)!);
            entry.ExtractToFile(output, overwrite: true);
        }
    }

    private void StartGame(string javaPath, string username)
    {
        var classes = Path.Combine(RuntimePath, "client");
        var libs = Path.Combine(RuntimePath, "libraries");
        var natives = Path.Combine(RuntimePath, "natives");
        var assets = Path.Combine(RuntimePath, "assets");
        if (!File.Exists(Path.Combine(classes, "minecraft", "Start.class")))
            throw new FileNotFoundException("Le paquet téléchargé ne contient pas minecraft.Start.");
        Directory.CreateDirectory(GamePath);
        var requestedMemory = int.TryParse((_memory.SelectedItem?.ToString() ?? "4").Split(' ')[0], out var parsed) ? parsed : 4;
        var memory = GetSafeHeapSize(requestedMemory);
        var classpath = classes + ";" + Path.Combine(libs, "*");
        var start = new ProcessStartInfo
        {
            FileName = javaPath, WorkingDirectory = GamePath, UseShellExecute = false, CreateNoWindow = true,
            RedirectStandardOutput = true, RedirectStandardError = true
        };
        foreach (var arg in new[]
        {
            "-Xms512M", $"-Xmx{memory}G", $"-Djava.library.path={natives}", "-cp", classpath,
            "minecraft.Start", "--version", "mcp", "--username", username, "--uuid", OfflineUuid(username),
            "--accessToken", "0", "--assetIndex", "1.7.10", "--assetsDir", assets,
            "--gameDir", GamePath, "--userProperties", "{}", "--launchToken", CreateLaunchToken(username)
        }) start.ArgumentList.Add(arg);
        var process = Process.Start(start) ?? throw new InvalidOperationException("Windows n’a pas pu démarrer Java.");
        _ = MonitorGameStartupAsync(process, username, memory);
    }

    private static int GetSafeHeapSize(int requestedGb)
    {
        var availableBytes = GC.GetGCMemoryInfo().TotalAvailableMemoryBytes;
        var availableGb = availableBytes > 0 ? (int)(availableBytes / (1024L * 1024 * 1024)) : 6;
        var safeMaximum = Math.Clamp(availableGb - 2, 2, 8);
        return Math.Clamp(requestedGb, 2, safeMaximum);
    }

    private async Task MonitorGameStartupAsync(Process process, string username, int memoryGb)
    {
        try
        {
            var stdoutTask = process.StandardOutput.ReadToEndAsync();
            var stderrTask = process.StandardError.ReadToEndAsync();
            var exited = process.WaitForExitAsync();
            if (await Task.WhenAny(exited, Task.Delay(TimeSpan.FromSeconds(15))) != exited)
            {
                _ = DisposeAfterExitAsync(process, stdoutTask, stderrTask, exited);
                return;
            }

            var output = (await stdoutTask) + Environment.NewLine + (await stderrTask);
            if (process.ExitCode == 0) return;
            var details = string.IsNullOrWhiteSpace(output) ? "Java s’est arrêté avant l’ouverture du jeu." : output.Trim();
            if (details.Length > 1800) details = details[^1800..];
            BeginInvoke(new Action(() =>
            {
                SetStatus("Échec du démarrage de Minecraft.");
                MessageBox.Show(this,
                    $"Java s’est fermé pendant le démarrage de Vigoria ({username}, mémoire demandée : {memoryGb} Go).\n\n{details}",
                    "Échec du démarrage Java", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }));
        }
        catch { }
        finally
        {
            if (process.HasExited) process.Dispose();
        }
    }

    private static async Task DisposeAfterExitAsync(Process process, Task<string> stdout, Task<string> stderr, Task exited)
    {
        try { await exited; await Task.WhenAll(stdout, stderr); }
        catch { }
        finally { process.Dispose(); }
    }

    private static string? FindJava8()
    {
        var candidates = new List<string>();
        if (!string.IsNullOrWhiteSpace(Environment.GetEnvironmentVariable("JAVA_HOME")))
        {
            var home = Environment.GetEnvironmentVariable("JAVA_HOME")!;
            candidates.Add(Path.Combine(home, "bin", "java.exe"));
            candidates.Add(Path.Combine(home, "bin", "javaw.exe"));
        }
        var roots = new[]
        {
            Path.Combine(Environment.GetFolderPath(Environment.SpecialFolder.ProgramFiles), "Java"),
            Path.Combine(Environment.GetFolderPath(Environment.SpecialFolder.ProgramFiles), "Eclipse Adoptium"),
            Path.Combine(Environment.GetFolderPath(Environment.SpecialFolder.LocalApplicationData), "Programs", "Eclipse Adoptium")
        };
        foreach (var root in roots)
            if (Directory.Exists(root))
                candidates.AddRange(Directory.GetDirectories(root).SelectMany(home => new[]
                {
                    Path.Combine(home, "bin", "java.exe"), Path.Combine(home, "bin", "javaw.exe")
                }));
        var path = Environment.GetEnvironmentVariable("PATH") ?? "";
        candidates.AddRange(path.Split(Path.PathSeparator).SelectMany(dir => new[] { Path.Combine(dir, "java.exe"), Path.Combine(dir, "javaw.exe") }));

        foreach (var candidate in candidates.Distinct(StringComparer.OrdinalIgnoreCase))
        {
            if (!File.Exists(candidate)) continue;
            try
            {
                var start = new ProcessStartInfo
                { UseShellExecute = false, RedirectStandardError = true, RedirectStandardOutput = true, CreateNoWindow = true };
                start.FileName = candidate;
                start.ArgumentList.Add("-XshowSettings:properties");
                start.ArgumentList.Add("-version");
                using var process = Process.Start(start);
                if (process == null) continue;
                var version = process.StandardError.ReadToEnd() + process.StandardOutput.ReadToEnd();
                process.WaitForExit(3000);
                var isJava8 = version.Contains("1.8.", StringComparison.OrdinalIgnoreCase) || version.Contains("version \"8", StringComparison.OrdinalIgnoreCase);
                var is64Bit = System.Text.RegularExpressions.Regex.IsMatch(version, @"sun\.arch\.data\.model\s*=\s*64", System.Text.RegularExpressions.RegexOptions.IgnoreCase);
                if (process.ExitCode == 0 && isJava8 && is64Bit)
                    return candidate;
            }
            catch { }
        }
        return null;
    }

    private void SaveSettings()
    {
        try
        {
            Directory.CreateDirectory(RootPath);
            var memory = int.TryParse((_memory.SelectedItem?.ToString() ?? "4").Split(' ')[0], out var gb) ? gb : 4;
            File.WriteAllText(Path.Combine(RootPath, "launcher.json"),
                JsonSerializer.Serialize(new { username = _username.Text.Trim(), memoryGb = memory }, new JsonSerializerOptions { WriteIndented = true }));
        }
        catch { }
    }

    private void SetBusy(bool busy, string? message = null)
    {
        _busy = busy;
        _play.Enabled = !busy;
        _username.Enabled = !busy;
        _progress.Visible = busy;
        if (!busy) _progress.Value = 0;
        if (message != null) SetStatus(message);
    }

    private void SetStatus(string text)
    {
        if (_status.InvokeRequired) { _status.BeginInvoke(new Action(() => SetStatus(text))); return; }
        _status.Text = text;
    }

    private static string OfflineUuid(string username)
    {
        var bytes = MD5.HashData(Encoding.UTF8.GetBytes("OfflinePlayer:" + username));
        bytes[6] = (byte)((bytes[6] & 0x0f) | 0x30);
        bytes[8] = (byte)((bytes[8] & 0x3f) | 0x80);
        var hex = Convert.ToHexString(bytes).ToLowerInvariant();
        return $"{hex[..8]}-{hex[8..12]}-{hex[12..16]}-{hex[16..20]}-{hex[20..]}";
    }

    private static string CreateLaunchToken(string username)
    {
        var hash = Convert.ToHexString(MD5.HashData(Encoding.Default.GetBytes(username))).ToLowerInvariant();
        return "VIGORI" + Guid.NewGuid().ToString("N") + hash + "CLIENT";
    }

    private static HttpClient CreateHttpClient()
    {
        var client = new HttpClient { Timeout = TimeSpan.FromMinutes(20) };
        client.DefaultRequestHeaders.UserAgent.Add(new ProductInfoHeaderValue("VigoriaLauncher", "1.0"));
        client.DefaultRequestHeaders.Accept.Add(new MediaTypeWithQualityHeaderValue("application/vnd.github+json"));
        return client;
    }

    private static Image LoadAsset(string name)
    {
        using var stream = typeof(LauncherForm).Assembly.GetManifestResourceStream("VigoriaLauncher.Assets." + name)
            ?? throw new InvalidOperationException("Ressource launcher introuvable : " + name);
        using var image = Image.FromStream(stream);
        return new Bitmap(image);
    }

    private static Label MakeLabel(string text, Point location, Size size, float fontSize, Color color, bool bold) => new()
    {
        Text = text, Location = location, Size = size,
        Font = new Font("Segoe UI", fontSize, bold ? FontStyle.Bold : FontStyle.Regular),
        ForeColor = color, BackColor = Color.Transparent
    };
}

internal sealed class HeroPanel : Panel
{
    private readonly Image _image = Load("vigoria-background.png");
    public event EventHandler? CloseClicked;

    public HeroPanel()
    {
        DoubleBuffered = true;
        var close = new Label
        {
            Text = "×", ForeColor = Color.White, Font = new Font("Segoe UI Light", 25),
            TextAlign = ContentAlignment.MiddleCenter, Size = new Size(52, 48), Anchor = AnchorStyles.Top | AnchorStyles.Right,
            Location = new Point(Width - 60, 6), BackColor = Color.FromArgb(65, 20, 15, 15), Cursor = Cursors.Hand
        };
        close.Click += (_, _) => CloseClicked?.Invoke(this, EventArgs.Empty);
        Controls.Add(close);
        Resize += (_, _) => close.Location = new Point(Width - close.Width - 8, 8);
        MouseDown += DragWindow;
        close.MouseDown += DragWindow;
    }

    protected override void OnPaint(PaintEventArgs e)
    {
        base.OnPaint(e);
        var g = e.Graphics;
        g.SmoothingMode = SmoothingMode.HighQuality;
        g.InterpolationMode = InterpolationMode.NearestNeighbor;
        g.PixelOffsetMode = PixelOffsetMode.Half;
        DrawCover(g, _image, ClientRectangle);
        using (var shade = new SolidBrush(Color.FromArgb(112, 21, 14, 14))) g.FillRectangle(shade, ClientRectangle);
        using (var gradient = new LinearGradientBrush(ClientRectangle, Color.FromArgb(25, 30, 18, 12), Color.FromArgb(126, 16, 15, 14), LinearGradientMode.Horizontal))
            g.FillRectangle(gradient, ClientRectangle);
        using var fontSmall = new Font("Segoe UI", 11, FontStyle.Bold);
        using var fontBig = new Font("Segoe UI", 30, FontStyle.Bold);
        using var fontText = new Font("Segoe UI", 13, FontStyle.Regular);
        using var white = new SolidBrush(Color.FromArgb(250, 245, 231));
        using var gold = new SolidBrush(Color.FromArgb(255, 190, 62));
        using var shadow = new SolidBrush(Color.FromArgb(120, 35, 18, 10));
        var x = 42f;
        var y = Height * .41f;
        g.DrawString("BIENVENUE SUR", fontSmall, shadow, x + 2, y + 3);
        g.DrawString("BIENVENUE SUR", fontSmall, white, x, y);
        g.DrawString("VIGORIA", fontBig, shadow, x + 2, y + 32);
        g.DrawString("VIGORIA", fontBig, gold, x, y + 29);
        g.DrawString("Ton aventure commence ici.", fontText, white, x, y + 88);
        using var line = new Pen(Color.FromArgb(220, 245, 161, 41), 3);
        g.DrawLine(line, x, y + 125, x + 165, y + 125);
        using var footerFont = new Font("Segoe UI", 9, FontStyle.Bold);
        using var footer = new SolidBrush(Color.FromArgb(225, 255, 235, 206));
        g.DrawString("UNIVERS FACTION  ·  CLIENT PERSONNALISÉ", footerFont, footer, x, Height - 38);
    }

    protected override void OnMouseDown(MouseEventArgs e) { base.OnMouseDown(e); DragWindow(this, e); }

    private static void DragWindow(object? sender, MouseEventArgs e)
    {
        if (e.Button != MouseButtons.Left) return;
        var form = (sender as Control)?.FindForm();
        if (form == null) return;
        NativeMethods.ReleaseCapture();
        NativeMethods.SendMessage(form.Handle, 0xA1, (IntPtr)2, IntPtr.Zero);
    }

    private static void DrawCover(Graphics g, Image image, Rectangle bounds)
    {
        var scale = Math.Max((double)bounds.Width / image.Width, (double)bounds.Height / image.Height);
        var width = (int)(image.Width * scale);
        var height = (int)(image.Height * scale);
        var rect = new Rectangle((bounds.Width - width) / 2, (bounds.Height - height) / 2, width, height);
        g.DrawImage(image, rect);
    }

    private static Image Load(string name)
    {
        using var stream = typeof(HeroPanel).Assembly.GetManifestResourceStream("VigoriaLauncher.Assets." + name)!;
        using var image = Image.FromStream(stream);
        return new Bitmap(image);
    }
}

internal sealed class LauncherButton : Control
{
    public Color FillTop { get; set; } = Color.FromArgb(153, 63, 23);
    public Color FillBottom { get; set; } = Color.FromArgb(92, 33, 16);
    public LauncherButton()
    {
        SetStyle(ControlStyles.AllPaintingInWmPaint | ControlStyles.UserPaint | ControlStyles.OptimizedDoubleBuffer, true);
        Font = new Font("Segoe UI", 13, FontStyle.Bold);
        ForeColor = Color.FromArgb(255, 223, 167);
        Cursor = Cursors.Hand;
    }

    protected override void OnPaint(PaintEventArgs e)
    {
        base.OnPaint(e);
        e.Graphics.SmoothingMode = SmoothingMode.AntiAlias;
        var bounds = ClientRectangle;
        bounds.Inflate(-1, -1);
        using var path = Rounded(bounds, 12);
        using var fill = new LinearGradientBrush(bounds, Enabled ? FillTop : Color.Gray, Enabled ? FillBottom : Color.DimGray, LinearGradientMode.Vertical);
        using var edge = new Pen(Color.FromArgb(255, 195, 103), 2);
        e.Graphics.FillPath(fill, path);
        e.Graphics.DrawPath(edge, path);
        TextRenderer.DrawText(e.Graphics, Text, Font, bounds, ForeColor,
            TextFormatFlags.HorizontalCenter | TextFormatFlags.VerticalCenter | TextFormatFlags.SingleLine);
    }

    private static GraphicsPath Rounded(Rectangle bounds, int radius)
    {
        var path = new GraphicsPath();
        var d = radius * 2;
        path.AddArc(bounds.X, bounds.Y, d, d, 180, 90);
        path.AddArc(bounds.Right - d, bounds.Y, d, d, 270, 90);
        path.AddArc(bounds.Right - d, bounds.Bottom - d, d, d, 0, 90);
        path.AddArc(bounds.X, bounds.Bottom - d, d, d, 90, 90);
        path.CloseFigure();
        return path;
    }
}

internal sealed class LauncherProgressBar : Control
{
    private int _value;
    public int Value
    {
        get => _value;
        set { _value = Math.Clamp(value, 0, 100); Invalidate(); }
    }

    public LauncherProgressBar()
    {
        SetStyle(ControlStyles.AllPaintingInWmPaint | ControlStyles.UserPaint | ControlStyles.OptimizedDoubleBuffer, true);
        BackColor = Color.FromArgb(224, 219, 210);
    }

    protected override void OnPaint(PaintEventArgs e)
    {
        base.OnPaint(e);
        e.Graphics.SmoothingMode = SmoothingMode.AntiAlias;
        var bounds = ClientRectangle;
        using var track = new SolidBrush(BackColor);
        e.Graphics.FillRoundedRectangle(track, bounds, 5);
        var width = (int)(bounds.Width * (_value / 100f));
        if (width > 0)
        {
            using var fill = new LinearGradientBrush(new Rectangle(0, 0, width, bounds.Height), Color.FromArgb(255, 201, 60), Color.FromArgb(174, 76, 25), LinearGradientMode.Horizontal);
            e.Graphics.FillRoundedRectangle(fill, new Rectangle(0, 0, width, bounds.Height), 5);
        }
    }
}

internal static class GraphicsExtensions
{
    public static void FillRoundedRectangle(this Graphics graphics, Brush brush, Rectangle bounds, int radius)
    {
        using var path = new GraphicsPath();
        var diameter = radius * 2;
        path.AddArc(bounds.X, bounds.Y, diameter, diameter, 180, 90);
        path.AddArc(bounds.Right - diameter, bounds.Y, diameter, diameter, 270, 90);
        path.AddArc(bounds.Right - diameter, bounds.Bottom - diameter, diameter, diameter, 0, 90);
        path.AddArc(bounds.X, bounds.Bottom - diameter, diameter, diameter, 90, 90);
        path.CloseFigure();
        graphics.FillPath(brush, path);
    }
}

internal static class NativeMethods
{
    [System.Runtime.InteropServices.DllImport("user32.dll")] internal static extern bool ReleaseCapture();
    [System.Runtime.InteropServices.DllImport("user32.dll")] internal static extern IntPtr SendMessage(IntPtr hWnd, int msg, IntPtr wParam, IntPtr lParam);
}
