import java.sql.*;

public class VehicleDAO {

    String url = "jdbc:mysql://localhost:3306/VehicleRentalDB";
    String username = "root";
    String password = "Admin@123";

    // Database Connection

    public Connection getConnection() throws SQLException {

        return DriverManager.getConnection(
            url, username, password
        );
    }

    // 1. Insert Vehicle

    public void insertVehicle(Vehicle v) {

        String query = "INSERT INTO vehicles " +
            "(vehicleName, vehicleType, rentPerDay, availability) " +
            "VALUES (?, ?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, v.getVehicleName());
            ps.setString(2, v.getVehicleType());
            ps.setDouble(3, v.getRentPerDay());
            ps.setString(4, v.getAvailability());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Vehicle inserted successfully!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 2. Display Available Vehicles

    public void displayAvailableVehicles() {

        String query = "SELECT * FROM vehicles " +
                       "WHERE availability = 'Available'";

        try (Connection con = getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            System.out.println("\nAvailable Vehicles:");

            while (rs.next()) {

                System.out.println(
                    rs.getInt("vehicleId") + " | " +
                    rs.getString("vehicleName") + " | " +
                    rs.getString("vehicleType") + " | " +
                    rs.getDouble("rentPerDay") + " | " +
                    rs.getString("availability")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 3. Search Vehicle By ID

    public Vehicle searchVehicle(int id) {

        String query = "SELECT * FROM vehicles WHERE vehicleId = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String name = rs.getString("vehicleName");
                String type = rs.getString("vehicleType");
                double rent = rs.getDouble("rentPerDay");
                String availability = rs.getString("availability");

                switch (type.toLowerCase()) {

                    case "car":
                        return new Car(id, name, rent, availability);

                    case "bike":
                        return new Bike(id, name, rent, availability);

                    case "truck":
                        return new Truck(id, name, rent, availability);

                    default:
                        System.out.println("Invalid vehicle type!");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // 4. Update Vehicle Availability

    public void updateAvailability(int id, String status) {

        String query = "UPDATE vehicles SET availability = ? " +
                       "WHERE vehicleId = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, status);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Vehicle availability updated!");
            } else {
                System.out.println("Vehicle not found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}