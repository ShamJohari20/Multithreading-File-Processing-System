package com.jeevlife.MultithreadingFileProcessor.util;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileUtil {

	private FileUtil() {
	}

	public static String readFile(File file) throws IOException {

		StringBuilder content = new StringBuilder();

		try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

			String line;

			while ((line = reader.readLine()) != null) {
				content.append(line).append(System.lineSeparator());
			}
		}

		return content.toString();
	}

	public static void writeFile(String path, String content) throws IOException {

		try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {

			writer.write(content);
		}
	}

	public static int countLines(String content) {

		if (content.isBlank()) {
			return 0;
		}

		return content.split("\\R").length;
	}

	public static int countWords(String content) {

		if (content.isBlank()) {
			return 0;
		}

		return content.trim().split("\\s+").length;
	}

	public static int countCharacters(String content) {

		return content.length();
	}

	public static String cleanContent(String content) {

		String[] lines = content.split("\\R");

		StringBuilder cleaned = new StringBuilder();

		for (String line : lines) {

			cleaned.append(line.trim().replaceAll("\\s+", " ").toUpperCase()).append(System.lineSeparator());
		}

		return cleaned.toString();
	}
}