package fr.vigoria.client.jobs;

import com.google.common.collect.Lists;

import fr.vigoria.client.modules.ModuleManager;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter @Setter
public class JobManager {

	private static @Getter JobManager instance;
	private List<Job> jobs;
	private JobExperience latestExperience;

	public JobManager() {
		instance = this;
		this.jobs = Lists.newArrayList();
	}
}
