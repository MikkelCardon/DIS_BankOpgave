package service;

import com.sun.tools.jconsole.JConsoleContext;
import models.Konto;

import java.sql.*;
import java.util.List;

public class DB_Service {
    private final Connection connection;

    public DB_Service() {
        this.connection = DB_Connection.getConnection();
    }

    public void overfør(Konto fraKonto, Konto tilKonto, double beløb) {
        if (fraKonto == null || tilKonto == null){
            throw new IllegalArgumentException("konti må ikke være 'null'");
        }
        if (fraKonto.getSaldo() < beløb){
            throw new IllegalArgumentException("Ikke nok penge på konto");
        }

        try {
            for (Konto konto : List.of(tilKonto, fraKonto)) {
                String sql = "UPDATE konto SET saldo = ? WHERE regNr = ? AND ktoNr = ?";

                double nyeSaldo;
                if (konto == tilKonto){
                    nyeSaldo = tilKonto.getSaldo() + beløb;
                    tilKonto.setSaldo(nyeSaldo);
                }else{
                    nyeSaldo = fraKonto.getSaldo() - beløb;
                    fraKonto.setSaldo(nyeSaldo);
                }
                PreparedStatement prestmt = connection.prepareStatement(sql);

                prestmt.clearParameters();

                prestmt.setInt(2, konto.getRegNr());
                prestmt.setInt(3, konto.getKtoNr());
                prestmt.setDouble(1, nyeSaldo);

                prestmt.executeUpdate();
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Konto getDbKonto(Konto konto){
        String sql = "SELECT * FROM konto WHERE regNr = ? AND ktoNr = ?";
        PreparedStatement prestmt = null;
        try {
            prestmt = connection.prepareStatement(sql);

            prestmt.clearParameters();
            prestmt.setInt(1, konto.getRegNr());
            prestmt.setInt(2, konto.getKtoNr());

            ResultSet res = prestmt.executeQuery();
            Konto newKonto = null;

            if (res.next()){
               newKonto = new Konto(
                        res.getInt(1),
                        res.getInt(2),
                        res.getString(3),
                        res.getDouble(4),
                        res.getDouble(5),
                        res.getDouble(6)
                );
                System.out.println(newKonto);
            }
            return newKonto == null ? null : newKonto;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
