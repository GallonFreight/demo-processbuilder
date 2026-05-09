package main;

import java.io.*;
import java.util.*;

public class Main {

	public static void main(String[] args) throws IOException {

		List<String> cmdArgs = new ArrayList<>();
		for (String arg : args) {
			cmdArgs.add(arg);
		}

		Process process = new ProcessBuilder(cmdArgs)
			.redirectErrorStream(true)
			.start();

		String output;
		try (
			BufferedReader reader = new BufferedReader(
				new InputStreamReader(process.getInputStream()));
		) {
			output = reader.readLine();
		} catch (Exception e) {
			output = "Command failed: %s".formatted(e.getMessage());
		} finally {
			process.destroy();
		}

		System.out.printf(
			"Command '%s' returned output:\n\t%s\n",
			String.join(" ", cmdArgs),
			output
		);
	}
}
