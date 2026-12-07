Add-Type -AssemblyName System.Windows.Forms
Add-Type -AssemblyName System.Drawing

[System.Windows.Forms.Application]::EnableVisualStyles()

$ProjectDir = [System.IO.Path]::GetFullPath($PSScriptRoot)
$GameDir = Join-Path $ProjectDir 'libs'
$LibrariesDir = Join-Path $GameDir 'libraries'
$ClassesDir = Join-Path $ProjectDir 'out\production\vigoria-client'
$NativeDir = Join-Path $ProjectDir '1.7.10-natives'
$SettingsDir = Join-Path $env:APPDATA 'Vigoria'
$SettingsFile = Join-Path $SettingsDir 'launcher.json'

function Find-Java {
    $candidates = @()
    $managedJdkRoot = Join-Path $env:USERPROFILE '.jdks'
    if (Test-Path -LiteralPath $managedJdkRoot) {
        $java8Homes = Get-ChildItem -LiteralPath $managedJdkRoot -Directory | Where-Object { $_.Name -match '(?i)(1[._-]8|jdk8|java8)' }
        foreach ($java8Home in $java8Homes) {
            $candidates += (Join-Path $java8Home.FullName 'bin\javaw.exe')
            $candidates += (Join-Path $java8Home.FullName 'bin\java.exe')
        }
    }
    if ($env:JAVA_HOME) {
        $candidates += (Join-Path $env:JAVA_HOME 'bin\javaw.exe')
        $candidates += (Join-Path $env:JAVA_HOME 'bin\java.exe')
    }
    $candidates += @(
        "$env:ProgramFiles\Java\jre1.8.0_401\bin\javaw.exe",
        "$env:ProgramFiles\Eclipse Adoptium\jre-8\bin\javaw.exe",
        "$env:ProgramFiles\Java\jdk1.8.0_401\bin\javaw.exe"
    )
    $command = Get-Command javaw.exe -ErrorAction SilentlyContinue
    if ($command) { $candidates += $command.Source }
    $command = Get-Command java.exe -ErrorAction SilentlyContinue
    if ($command) { $candidates += $command.Source }
    foreach ($candidate in $candidates) {
        if ($candidate -and (Test-Path -LiteralPath $candidate)) { return $candidate }
    }
    return $null
}

function Quote-Argument([string]$Value) {
    return '"' + $Value.Replace('\\', '\\\\').Replace('"', '\\"') + '"'
}

function New-LaunchToken([string]$Username) {
    $md5 = [System.Security.Cryptography.MD5]::Create()
    try {
        $nameBytes = [System.Text.Encoding]::Default.GetBytes($Username)
        $nameHash = ([System.BitConverter]::ToString($md5.ComputeHash($nameBytes))).Replace('-', '').ToLowerInvariant()
    } finally { $md5.Dispose() }
    $random = [System.Guid]::NewGuid().ToString('N')
    return 'VIGORI' + $random + $nameHash + 'CLIENT'
}

$form = New-Object System.Windows.Forms.Form
$form.Text = 'Vigoria Launcher'
$form.ClientSize = New-Object System.Drawing.Size(520, 430)
$form.MinimumSize = New-Object System.Drawing.Size(536, 469)
$form.StartPosition = 'CenterScreen'
$form.FormBorderStyle = 'FixedSingle'
$form.MaximizeBox = $false
$form.BackColor = [System.Drawing.Color]::FromArgb(15, 18, 27)
$form.Font = New-Object System.Drawing.Font('Segoe UI', 10)

$header = New-Object System.Windows.Forms.Panel
$header.Location = New-Object System.Drawing.Point(0, 0)
$header.Size = New-Object System.Drawing.Size(520, 145)
$header.BackColor = [System.Drawing.Color]::FromArgb(20, 25, 37)
$form.Controls.Add($header)

$title = New-Object System.Windows.Forms.Label
$title.Text = 'VIGORIA'
$title.Location = New-Object System.Drawing.Point(34, 28)
$title.Size = New-Object System.Drawing.Size(450, 50)
$title.Font = New-Object System.Drawing.Font('Segoe UI Semibold', 30, [System.Drawing.FontStyle]::Bold)
$title.ForeColor = [System.Drawing.Color]::FromArgb(115, 208, 255)
$header.Controls.Add($title)

$subtitle = New-Object System.Windows.Forms.Label
$subtitle.Text = 'CLIENT 1.7.10  ·  PRÊT À JOUER'
$subtitle.Location = New-Object System.Drawing.Point(39, 88)
$subtitle.Size = New-Object System.Drawing.Size(430, 25)
$subtitle.Font = New-Object System.Drawing.Font('Segoe UI', 9)
$subtitle.ForeColor = [System.Drawing.Color]::FromArgb(158, 170, 192)
$header.Controls.Add($subtitle)

function Add-FieldLabel([string]$Text, [int]$Top) {
    $label = New-Object System.Windows.Forms.Label
    $label.Text = $Text
    $label.Location = New-Object System.Drawing.Point(40, $Top)
    $label.Size = New-Object System.Drawing.Size(420, 22)
    $label.ForeColor = [System.Drawing.Color]::FromArgb(218, 225, 239)
    $form.Controls.Add($label)
}

Add-FieldLabel 'PSEUDO' 170
$usernameBox = New-Object System.Windows.Forms.TextBox
$usernameBox.Location = New-Object System.Drawing.Point(40, 196)
$usernameBox.Size = New-Object System.Drawing.Size(440, 32)
$usernameBox.Font = New-Object System.Drawing.Font('Segoe UI', 12)
$usernameBox.BackColor = [System.Drawing.Color]::FromArgb(27, 33, 47)
$usernameBox.ForeColor = [System.Drawing.Color]::White
$usernameBox.BorderStyle = 'FixedSingle'
$form.Controls.Add($usernameBox)

Add-FieldLabel 'MÉMOIRE ALLOUÉE' 246
$ramBox = New-Object System.Windows.Forms.NumericUpDown
$ramBox.Location = New-Object System.Drawing.Point(40, 272)
$ramBox.Size = New-Object System.Drawing.Size(130, 32)
$ramBox.Minimum = 1
$ramBox.Maximum = 16
$ramBox.Value = 2
$ramBox.Increment = 1
$ramBox.Font = New-Object System.Drawing.Font('Segoe UI', 11)
$ramBox.BackColor = [System.Drawing.Color]::FromArgb(27, 33, 47)
$ramBox.ForeColor = [System.Drawing.Color]::White
$form.Controls.Add($ramBox)
$ramUnit = New-Object System.Windows.Forms.Label
$ramUnit.Text = 'Go'
$ramUnit.Location = New-Object System.Drawing.Point(178, 277)
$ramUnit.Size = New-Object System.Drawing.Size(42, 24)
$ramUnit.ForeColor = [System.Drawing.Color]::FromArgb(158, 170, 192)
$form.Controls.Add($ramUnit)

$status = New-Object System.Windows.Forms.Label
$status.Location = New-Object System.Drawing.Point(40, 318)
$status.Size = New-Object System.Drawing.Size(440, 24)
$status.Font = New-Object System.Drawing.Font('Segoe UI', 9)
$status.ForeColor = [System.Drawing.Color]::FromArgb(158, 170, 192)
$form.Controls.Add($status)

$launchButton = New-Object System.Windows.Forms.Button
$launchButton.Text = 'JOUER'
$launchButton.Location = New-Object System.Drawing.Point(40, 353)
$launchButton.Size = New-Object System.Drawing.Size(440, 48)
$launchButton.FlatStyle = 'Flat'
$launchButton.FlatAppearance.BorderSize = 0
$launchButton.BackColor = [System.Drawing.Color]::FromArgb(40, 148, 218)
$launchButton.ForeColor = [System.Drawing.Color]::White
$launchButton.Font = New-Object System.Drawing.Font('Segoe UI Semibold', 12, [System.Drawing.FontStyle]::Bold)
$form.Controls.Add($launchButton)

$saved = $null
if (Test-Path -LiteralPath $SettingsFile) {
    try { $saved = Get-Content -LiteralPath $SettingsFile -Raw | ConvertFrom-Json } catch { $saved = $null }
}
if ($saved -and $saved.username) { $usernameBox.Text = [string]$saved.username } else { $usernameBox.Text = 'Joueur' }
if ($saved -and $saved.ram -ge 1 -and $saved.ram -le 16) { $ramBox.Value = [decimal]$saved.ram }

$javaPath = Find-Java
$missing = @()
if (-not $javaPath) { $missing += 'Java introuvable' }
if (-not (Test-Path -LiteralPath (Join-Path $ClassesDir 'minecraft\Start.class'))) { $missing += 'client compilé absent (out\production\vigoria-client)' }
if (-not (Test-Path -LiteralPath $GameDir)) { $missing += 'dossier libs absent' }
if (-not (Test-Path -LiteralPath $LibrariesDir)) { $missing += 'bibliothèques Minecraft absentes (libs\libraries)' }
if (-not (Test-Path -LiteralPath $NativeDir)) { $missing += 'natives absents' }
if ($missing.Count -gt 0) {
    $status.Text = $missing -join ' · '
    $status.ForeColor = [System.Drawing.Color]::FromArgb(255, 170, 115)
    $launchButton.Enabled = $false
} else {
    $status.Text = 'Java détecté · Les paramètres seront mémorisés'
}

$script:launchProcess = $null
$launchLog = Join-Path $SettingsDir 'launcher.log'
$script:launchTimer = New-Object System.Windows.Forms.Timer
$script:launchTimer.Interval = 1000
$script:launchTimer.Add_Tick({
    if ($script:launchProcess -and $script:launchProcess.HasExited) {
        $script:launchTimer.Stop()
        $launchButton.Enabled = $true
        if ($script:launchProcess.ExitCode -ne 0) {
            $status.Text = 'Le jeu a échoué au démarrage · journal disponible'
            $status.ForeColor = [System.Drawing.Color]::FromArgb(255, 170, 115)
            [System.Windows.Forms.MessageBox]::Show("Le jeu ne démarre pas. Consulte le journal :`r`n$launchLog", 'Erreur de lancement', 'OK', 'Error') | Out-Null
        } else {
            $status.Text = 'Jeu fermé'
            $status.ForeColor = [System.Drawing.Color]::FromArgb(158, 170, 192)
        }
        $script:launchProcess = $null
    }
})

$launchButton.Add_Click({
    $username = $usernameBox.Text.Trim()
    if ($username -notmatch '^[A-Za-z0-9_]{3,16}$') {
        [System.Windows.Forms.MessageBox]::Show('Le pseudo doit contenir 3 à 16 caractères : lettres, chiffres ou _.', 'Pseudo invalide', 'OK', 'Warning') | Out-Null
        return
    }
    $ram = [int]$ramBox.Value
    New-Item -ItemType Directory -Force -Path $SettingsDir | Out-Null
    @{ username = $username; ram = $ram } | ConvertTo-Json | Set-Content -LiteralPath $SettingsFile -Encoding UTF8

    $token = New-LaunchToken $username
    $classpath = $ClassesDir + ';' + (Join-Path $LibrariesDir '*')
    $arguments = @(
        '-Xms512M', "-Xmx${ram}G", "-Djava.library.path=$(Quote-Argument $NativeDir)",
        '-cp', (Quote-Argument $classpath), 'minecraft.Start',
        '--version', 'mcp', '--username', $username, '--uuid', ([guid]::NewGuid().ToString()),
        '--accessToken', '0', '--assetIndex', '1.7.10', '--assetsDir', (Quote-Argument (Join-Path $GameDir 'assets')),
        '--gameDir', (Quote-Argument $GameDir), '--userProperties', (Quote-Argument '{}'), '--launchToken', $token
    )
    $startInfo = New-Object System.Diagnostics.ProcessStartInfo
    $startInfo.FileName = $javaPath
    $startInfo.Arguments = $arguments -join ' '
    $startInfo.WorkingDirectory = $GameDir
    $startInfo.UseShellExecute = $false
    $startInfo.CreateNoWindow = $true
    $startInfo.RedirectStandardOutput = $true
    $startInfo.RedirectStandardError = $true
    try {
        Set-Content -LiteralPath $launchLog -Value "Lancement Vigoria pour $username" -Encoding UTF8
        $script:launchProcess = [System.Diagnostics.Process]::Start($startInfo)
        Register-ObjectEvent -InputObject $script:launchProcess -EventName OutputDataReceived -MessageData $launchLog -Action {
            if ($Event.SourceEventArgs.Data) { Add-Content -LiteralPath $Event.MessageData -Value $Event.SourceEventArgs.Data }
        } | Out-Null
        Register-ObjectEvent -InputObject $script:launchProcess -EventName ErrorDataReceived -MessageData $launchLog -Action {
            if ($Event.SourceEventArgs.Data) { Add-Content -LiteralPath $Event.MessageData -Value $Event.SourceEventArgs.Data }
        } | Out-Null
        $script:launchProcess.BeginOutputReadLine()
        $script:launchProcess.BeginErrorReadLine()
        $status.Text = "Vigoria démarre pour $username…"
        $status.ForeColor = [System.Drawing.Color]::FromArgb(115, 220, 170)
        $launchButton.Enabled = $false
        $script:launchTimer.Start()
    } catch {
        $script:launchProcess = $null
        [System.Windows.Forms.MessageBox]::Show("Impossible de lancer le client :`r`n$($_.Exception.Message)", 'Erreur de lancement', 'OK', 'Error') | Out-Null
    }
})

[void]$form.ShowDialog()
