import models.Konto;
import service.DB_Connection;
import service.DB_Service;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    private static DB_Service dbService;

    public static void main(String[] args) {
        DB_Connection.establishConnection();
        dbService = new DB_Service();

        TUI();
    }

    private static Konto fraKonto;
    private static Konto tilKonto;
    private static double beløb;

    private static void TUI(){
        String command = "";
        Scanner input = new Scanner(System.in);

        System.out.println("Connection established");
        while(true){
            System.out.println("Write new command: ");
            command = input.nextLine();
            String[] splitted = command.split(" ");
            switch (splitted[0]){
                case "fra" -> {
                    Konto temp = new Konto(splitted[1], splitted[2]);
                    fraKonto = dbService.getDbKonto(temp);
                    if (fraKonto == null) throw new NoSuchElementException();
                }
                case "til" -> {
                    Konto temp = new Konto(splitted[1], splitted[2]);
                    tilKonto = dbService.getDbKonto(temp);
                    if (tilKonto == null) throw new NoSuchElementException();
                }
                case "beløb" -> beløb = Double.parseDouble(splitted[1]);
                case "overfør" -> dbService.overfør(fraKonto, tilKonto, beløb);
            }
        }

    }

}
