package minecraft;

import java.util.Arrays;

import net.minecraft.client.main.Main;

public class StartDev {
	public static void main(String[] args) {
		Main.main(concat(new String[] { "--version", "mcp", "--accessToken", "0", "--assetIndex", "1.7.10", "--userProperties", "{}", "--launchToken", "qrMavlde58ea9f797539eab21949fe48cbf9abCveOd1tSeI" }, args));
	}

	public static <T> T[] concat(T[] first, T[] second) {
		T[] result = Arrays.copyOf(first, first.length + second.length);
		System.arraycopy(second, 0, result, first.length, second.length);
		return result;
	}
}
