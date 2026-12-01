import java.sql.*;

public class DbMethods {
    final static String url = "jdbc:sqlite:C:/sqlite/autodb";


    public static void Register() {
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            System.out.println("valamivalami: " + e.getMessage());
        }
    }


    String sql =
            "CREATE TABLE IF NOT EXIST Auto(" +
                    " Rendszam char PRIMARY KEY," +
                    " Tipus char NOT NULL," +
                    " Szin char NOT NULL," +
                    " Kor INTEGER Not NULL," +
                    " Ar INTEGER NOT NULL," +
                    " Tulaj char NOT NULL," +
                    ");";
    try (Connection conn = Connect();
        Statement st = conn.createStatement()) {

        st.execute(sql);
    } catch (SQLException e) {
        System.out.println("Register hiba: " + e.getMessage());
    }

    public static Connection Connect() throws SQLException {
        return DriverManager.getConnection(url);
        }
    }

    private static void ReadALLData() {
        String rendszam = "";
        String tipus = "";
        String szin = "";
        String tulaj = "";
        int kor = "";
        int ar = "";
        String sqlp = "SELETC Rendszam, Tipus, Szin, Kor, Ar, Tulaj, Tulaj FROm Auto";
        Connection conn = DbMethods.Connect();

        System.out.println("Autó tábla\n");

        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sqlp);

            while(rs.next()) {
                System.out.println(
                    rs.getString( "Rendszam") + "\t" +
                    rs.getString("Tipus") + "\t" +
                    rs.getString("Szin") + "\t" +
                    rs.getInt("Kor") + "\t" +
                    rs.getInt("Ar") + "\t" +
                    rs.getString("Tulaj")
                );



            }

        } catch (SQLException e) {
            System.out.println("RreadALL hiba: " +e.getMessage());
        }

        public static void Insert(String rendszam,String tipus, String szin, int kor, int ar, String tulaj) {
            String sql = "INSERT INTO Auto (Rendszam, Tipus, Szin, Kor, Ar, Tulaj) VALUES ( ?, ?, ?, ?, ?, ?,)";
            try (Connection conn = DbMethods.Connect();
                 PreparedStatement ps = conn.prepareStatement(sql)) {

                 ps.getString(1, rendszam);
                 ps.getString(2, tipus);
                 ps.getString(3, szin);
                 ps.getint(4, kor);
                 ps.getint(5, ar);
                 ps.getString(6, tulaj);
            }
        }

        public static  void DeleteDate(String rendszam){
            String sql = "DELETE FROM Auto WHERE Rendszam = ?";
            try (Connection conn = Connect();
                 PreparedStatement ps = conn.prepareStatement(sql)) ;
            ps.getstring(1, rendszam);
            int db = ps.executeUpdate();
            if (db == 0) System.out.println("A megadott rendszámú kocsi nem létezik");
            else System.out.println("Törölt" + db + " rekord.");
        }catch (SQLException e) {
            System.out.println("Update hiba: " + e.getMessafe());
        }

    }