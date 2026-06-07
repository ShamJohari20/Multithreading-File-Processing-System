package com.jeevlife.MultithreadingFileProcessor.model;

public class FileStatistics {

	private String fileName;
	private int lineCount;
	private int wordCount;
	private int characterCount;

	public FileStatistics() {
	}

	public FileStatistics(String fileName, int lineCount, int wordCount, int characterCount) {
		this.fileName = fileName;
		this.lineCount = lineCount;
		this.wordCount = wordCount;
		this.characterCount = characterCount;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public int getLineCount() {
		return lineCount;
	}

	public void setLineCount(int lineCount) {
		this.lineCount = lineCount;
	}

	public int getWordCount() {
		return wordCount;
	}

	public void setWordCount(int wordCount) {
		this.wordCount = wordCount;
	}

	public int getCharacterCount() {
		return characterCount;
	}

	public void setCharacterCount(int characterCount) {
		this.characterCount = characterCount;
	}

	@Override
	public String toString() {
		return "\nFile Name: " + fileName + "\nTotal Lines: " + lineCount + "\nTotal Words: " + wordCount
				+ "\nTotal Characters: " + characterCount;
	}
}