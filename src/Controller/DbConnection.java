package Controller;

import java.sql.*;

public class DbConnection {
    private static final String url = "jdbc:postgresql://localhost:5432/pou";
    private static final String user = "postgres";
    private static final String password = "filip314";

    public void saveStats(int gold, int foodCount, int soapCount, int hungerLevel, int cleanLevel, int happyLevel){
        try(Connection connection = DriverManager.getConnection(url,user,password)) {
            System.out.println("Connected to the database");

            String sql = "INSERT INTO pou_stats (gold, soap_count, food_count, last_updated, hunger, clean, happy) VALUES (?, ?, ?, ?, ?, ?, ?) " +
                    "ON CONFLICT (id) DO UPDATE SET gold = EXCLUDED.gold, soap_count = EXCLUDED.soap_count, " +
                    "food_count = EXCLUDED.food_count, last_updated = EXCLUDED.last_updated, hunger = EXCLUDED.hunger, clean = EXCLUDED.clean, happy = EXCLUDED.happy";
            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setInt(1, gold);
            pstmt.setInt(2, soapCount);
            pstmt.setInt(3, foodCount);
            pstmt.setTimestamp(4, new Timestamp(System.currentTimeMillis()));
            pstmt.setInt(5, hungerLevel);
            pstmt.setInt(6, cleanLevel);
            pstmt.setInt(7, happyLevel);
            pstmt.executeUpdate();
        }catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public int[] loadStats(){
        try(Connection connection = DriverManager.getConnection(url,user,password)) {
            Statement statement = connection.createStatement();
            String querySQL = "SELECT gold, soap_count, food_count, last_updated,  hunger, clean, happy FROM pou_stats ORDER BY id DESC LIMIT 1;";
            ResultSet resultSet = statement.executeQuery(querySQL);
            if(resultSet.next()){
                int hunger = resultSet.getInt("hunger");
                int clean =  resultSet.getInt("clean");
                int happy =  resultSet.getInt("happy");
                Timestamp lastUpdated = resultSet.getTimestamp("last_updated");
                long hoursPast = (System.currentTimeMillis() - lastUpdated.getTime()) / (1000 * 60 * 60);
                hunger = Math.max(0, hunger - (int) (hoursPast * 15));
                clean = Math.max(0, clean - (int) (hoursPast * 30));
                happy = Math.max(0, happy - (int) (hoursPast * 20));
                return new int[]{
                        resultSet.getInt("gold"),
                        resultSet.getInt("soap_count"),
                        resultSet.getInt("food_count"),
                        hunger,
                        clean,
                        happy
                };
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return new int[]{0, 0, 0};
    }

}
