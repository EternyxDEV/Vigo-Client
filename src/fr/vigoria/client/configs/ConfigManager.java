package fr.vigoria.client.configs;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ListMultimap;
import com.google.common.collect.Multimap;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import fr.vigoria.client.utils.Utils;
import lombok.Getter;
import lombok.Setter;
import net.minecraft.client.Minecraft;
import net.minecraft.potion.PotionEffect;

@Getter
public class ConfigManager {

	private static @Getter ConfigManager instance;
	private Config config;
	
	public ConfigManager() {
		instance = this;
		
		if(!this.getFile().exists()) {
			this.saveOptions();
		}
	}
	
	public Config getConfig() {
		if(this.config == null) {
			this.config = new Config();
			this.loadOptions();
		}
		return this.config;
	}
	
	public File getFile() {
		return new File(Utils.minecraft.mcDataDir, "config.txt");
	}
	
	public void saveOptions() {
		try {
			PrintWriter writer = new PrintWriter(new FileWriter(this.getFile()));
			for(String value : this.config.getValues()) {
				writer.println(value);
			}
			writer.close();
		} catch (Exception exception) {
			exception.printStackTrace();
		}
	}
	
	public void loadOptions() {
		try {
			File exception = this.getFile();
			if (!exception.exists()) {
				return;
			}
			BufferedReader bufferedreader = new BufferedReader(new FileReader(exception));
			String s = "";
			while ((s = bufferedreader.readLine()) != null) {
				try {
					String[] exception1 = s.split(":");
					this.config.updateValues(exception1);
				} catch (Exception var5) {

					var5.printStackTrace();
				}
			}
			bufferedreader.close();
		} catch (Exception var6) {
			var6.printStackTrace();
		}
	}
}