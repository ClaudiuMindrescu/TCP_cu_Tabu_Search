package com.usv.TCP_cu_Tabu_Search;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

@SpringBootApplication
public class TcpCuTabuSearchApplication {

	public static void main(String[] args) {
		ArrayList<City> cities = new ArrayList<>();
		try {
			File file = new File("cities.txt");
			Scanner scanner = new Scanner(file);
			while (scanner.hasNextLine()) {
				String line = scanner.nextLine();
				String[] parts = line.split(" ");
				double x = Double.parseDouble(parts[0]);
				double y = Double.parseDouble(parts[1]);
				cities.add(new City(x, y));
			}
			scanner.close();
		} catch (FileNotFoundException e) {
			System.out.println("An error occurred.");
			e.printStackTrace();
			return; // Ieșim din program dacă apare o eroare la citirea fișierului
		}

		// Creăm un nou workbook Excel
		try (Workbook workbook = new XSSFWorkbook()) {
			Sheet sheet = workbook.createSheet("Rezultate");

			// Scriem antetul în prima linie
			Row headerRow = sheet.createRow(0);
			headerRow.createCell(0).setCellValue("Rulare");
			headerRow.createCell(1).setCellValue("Distanță");
			headerRow.createCell(2).setCellValue("Timp (secunde)");

			// Execută algoritmul de 50 de ori și scrie datele în fișierul Excel
			for (int i = 0; i < 50; i++) {
				TabuSearch tabuSearch = new TabuSearch(cities, 1000, 100);

				long startTime = System.currentTimeMillis();
				tabuSearch.search();
				long endTime = System.currentTimeMillis();
				double durationInSeconds = (endTime - startTime) / 1000.0;

				Row row = sheet.createRow(i + 1); // Linia curentă (începând cu 1, deoarece prima linie este antetul)
				row.createCell(0).setCellValue(i + 1); // Numărul rulării
				row.createCell(1).setCellValue(tabuSearch.getBestTour().getDistance()); // Distanța
				row.createCell(2).setCellValue(durationInSeconds); // Timpul de execuție în secunde

				// Afișare în consolă
				System.out.println("Rularea " + (i + 1) + ": Cel mai bun tur găsit are o distanță de: " + tabuSearch.getBestTour().getDistance());
				System.out.println("Rularea " + (i + 1) + ": Căutarea a fost completată în: " + durationInSeconds + " secunde.");
			}

			// Salvăm workbook-ul într-un fișier Excel
			try (FileOutputStream fileOut = new FileOutputStream("rezultate.xlsx")) {
				workbook.write(fileOut);
				System.out.println("Datele au fost scrise în fișierul Excel cu succes.");
			} catch (IOException e) {
				System.out.println("Eroare la salvarea fișierului Excel.");
				e.printStackTrace();
			}

		} catch (IOException e) {
			System.out.println("Eroare la crearea fișierului Excel.");
			e.printStackTrace();
		}
	}

}
