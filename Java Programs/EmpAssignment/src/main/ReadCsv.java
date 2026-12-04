package main;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import demo.Emp;

public class ReadCsv {

	public static void main(String[] args) throws Exception {

		Files.lines(Paths.get("D:\\Know-it\\JAVA\\TextFiles\\empcsvdata.txt")).map(line -> {
			String[] strs = line.split(",");
			return new Emp(Integer.parseInt(strs[0]), strs[1], strs[2], Float.parseFloat(strs[3]), strs[4]);

		}).forEach(System.out::println);

	}

}
