package travel;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.io.*;
import java.util.ArrayList;

public class Travel extends Application {
    
    // Data storage
    private ArrayList<String> customers = new ArrayList<>();
    private ArrayList<String> flights = new ArrayList<>();
    private ArrayList<String> hotels = new ArrayList<>();
    private ArrayList<String> packages = new ArrayList<>();
    private ArrayList<String> bookings = new ArrayList<>();
    
    // File names
    private static final String CUSTOMERS_FILE = "customers.dat";
    private static final String FLIGHTS_FILE = "flights.dat";
    private static final String HOTELS_FILE = "hotels.dat";
    private static final String PACKAGES_FILE = "packages.dat";
    private static final String BOOKINGS_FILE = "bookings.dat";
    private static final String BACKUP_FILE = "backup_all.dat";
    
    public static void main(String[] args) {
        launch(args);
    }
    
    @Override
    public void start(Stage stage) {
        // Load data from binary files automatically when program starts
        loadAllData();
        
        // Create main layout
        VBox root = new VBox(10);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #e6f2ff;");
        
        // Title
        Label title = new Label("✈️ Travel Agency System");
        title.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #0066cc;");
        
        // Buttons for main functions
        VBox buttonBox = new VBox(10);
        buttonBox.setPadding(new Insets(20));
        
        // Create simple buttons
        Button btnCustomers = createButton("👥 Manage Customers", "#3399ff");
        Button btnFlights = createButton("✈️ Manage Flights", "#33cc33");
        Button btnHotels = createButton("🏨 Manage Hotels", "#ff6666");
        Button btnPackages = createButton("📦 Travel Packages", "#ff33cc");
        Button btnBookings = createButton("📋 Manage Bookings", "#ff9900");
        Button btnReports = createButton("📊 View Reports", "#9966ff");
        Button btnFiles = createButton("💾 File Operations", "#008080");
        Button btnExit = createButton("❌ Exit", "#999999");
        
        // Set button actions
        btnCustomers.setOnAction(e -> showCustomerScreen());
        btnFlights.setOnAction(e -> showFlightScreen());
        btnHotels.setOnAction(e -> showHotelScreen());
        btnPackages.setOnAction(e -> showPackageScreen());
        btnBookings.setOnAction(e -> showBookingScreen());
        btnReports.setOnAction(e -> showReportScreen());
        btnFiles.setOnAction(e -> showFileScreen());
        btnExit.setOnAction(e -> {
            saveAllData(); // Save data automatically when exiting
            stage.close();
        });
        
        // Add buttons to box
        buttonBox.getChildren().addAll(btnCustomers, btnFlights, btnHotels, 
                                      btnPackages, btnBookings, btnReports, btnFiles, btnExit);
        
        // Status label
        Label status = new Label("Ready - Data loaded from binary files");
        status.setStyle("-fx-font-size: 14px; -fx-text-fill: #666666;");
        
        // Add everything to root
        root.getChildren().addAll(title, buttonBox, status);
        
        // Create scene
        Scene scene = new Scene(root, 400, 600);
        stage.setTitle("Travel Agency Management System");
        stage.setScene(scene);
        stage.show();
    }
    
    // ==================== BINARY FILE METHODS ====================
    
    private void saveAllData() {
        saveToBinaryFile(customers, CUSTOMERS_FILE);
        saveToBinaryFile(flights, FLIGHTS_FILE);
        saveToBinaryFile(hotels, HOTELS_FILE);
        saveToBinaryFile(packages, PACKAGES_FILE);
        saveToBinaryFile(bookings, BOOKINGS_FILE);
    }
    
    private void loadAllData() {
        customers = loadFromBinaryFile(CUSTOMERS_FILE);
        flights = loadFromBinaryFile(FLIGHTS_FILE);
        hotels = loadFromBinaryFile(HOTELS_FILE);
        packages = loadFromBinaryFile(PACKAGES_FILE);
        bookings = loadFromBinaryFile(BOOKINGS_FILE);
    }
    
    private void saveToBinaryFile(ArrayList<String> data, String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(data);
            System.out.println("✅ Binary file saved: " + filename + " (" + data.size() + " records)");
        } catch (IOException e) {
            System.err.println("❌ Error saving binary file " + filename + ": " + e.getMessage());
        }
    }
    
    @SuppressWarnings("unchecked")
    private ArrayList<String> loadFromBinaryFile(String filename) {
        File file = new File(filename);
        if (!file.exists()) {
            System.out.println("⚠️ Binary file not found: " + filename + " - Creating new file");
            return new ArrayList<>();
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            ArrayList<String> data = (ArrayList<String>) ois.readObject();
            System.out.println("✅ Binary file loaded: " + filename + " (" + data.size() + " records)");
            return data;
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("❌ Error loading binary file " + filename + ": " + e.getMessage());
            return new ArrayList<>();
        }
    }
    
    private void createBinaryBackup() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(BACKUP_FILE))) {
            // Create a container for all data
            ArrayList<ArrayList<String>> allData = new ArrayList<>();
            allData.add(customers);
            allData.add(flights);
            allData.add(hotels);
            allData.add(packages);
            allData.add(bookings);
            
            oos.writeObject(allData);
            System.out.println("✅ Binary backup created: " + BACKUP_FILE);
        } catch (IOException e) {
            System.err.println("❌ Error creating binary backup: " + e.getMessage());
        }
    }
    
    @SuppressWarnings("unchecked")
    private void restoreBinaryBackup() {
        File file = new File(BACKUP_FILE);
        if (!file.exists()) {
            System.err.println("❌ Backup file not found: " + BACKUP_FILE);
            return;
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(BACKUP_FILE))) {
            ArrayList<ArrayList<String>> allData = (ArrayList<ArrayList<String>>) ois.readObject();
            
            customers = allData.get(0);
            flights = allData.get(1);
            hotels = allData.get(2);
            packages = allData.get(3);
            bookings = allData.get(4);
            
            // Save individual binary files
            saveAllData();
            
            System.out.println("✅ Binary backup restored from: " + BACKUP_FILE);
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("❌ Error restoring binary backup: " + e.getMessage());
        }
    }
    
    private void exportToTextFile() {
        try (PrintWriter writer = new PrintWriter("travel_data.txt")) {
            writer.println("=== TRAVEL AGENCY DATA EXPORT ===");
            writer.println("Generated: " + new java.util.Date());
            writer.println("Data Source: Binary files (.dat)");
            writer.println();
            
            writer.println("=== CUSTOMERS (" + customers.size() + ") ===");
            for (int i = 0; i < customers.size(); i++) {
                writer.println((i + 1) + ". " + customers.get(i));
            }
            
            writer.println("\n=== FLIGHTS (" + flights.size() + ") ===");
            for (int i = 0; i < flights.size(); i++) {
                writer.println((i + 1) + ". " + flights.get(i));
            }
            
            writer.println("\n=== HOTELS (" + hotels.size() + ") ===");
            for (int i = 0; i < hotels.size(); i++) {
                writer.println((i + 1) + ". " + hotels.get(i));
            }
            
            writer.println("\n=== PACKAGES (" + packages.size() + ") ===");
            for (int i = 0; i < packages.size(); i++) {
                writer.println((i + 1) + ". " + packages.get(i));
            }
            
            writer.println("\n=== BOOKINGS (" + bookings.size() + ") ===");
            for (int i = 0; i < bookings.size(); i++) {
                writer.println((i + 1) + ". " + bookings.get(i));
            }
            
            writer.println("\n=== BINARY FILE STATUS ===");
            writer.println("customers.dat: " + (new File(CUSTOMERS_FILE).exists() ? "Exists (" + customers.size() + " records)" : "Missing"));
            writer.println("flights.dat: " + (new File(FLIGHTS_FILE).exists() ? "Exists (" + flights.size() + " records)" : "Missing"));
            writer.println("hotels.dat: " + (new File(HOTELS_FILE).exists() ? "Exists (" + hotels.size() + " records)" : "Missing"));
            writer.println("packages.dat: " + (new File(PACKAGES_FILE).exists() ? "Exists (" + packages.size() + " records)" : "Missing"));
            writer.println("bookings.dat: " + (new File(BOOKINGS_FILE).exists() ? "Exists (" + bookings.size() + " records)" : "Missing"));
            writer.println("backup_all.dat: " + (new File(BACKUP_FILE).exists() ? "Exists" : "Missing"));
            
            System.out.println("✅ Data exported to: travel_data.txt");
        } catch (IOException e) {
            System.err.println("❌ Error exporting data: " + e.getMessage());
        }
    }
    
    // ==================== FILE OPERATIONS SCREEN ====================
    private void showFileScreen() {
        Stage stage = new Stage();
        VBox root = new VBox(10);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #f0f8ff;");
        
        Label title = new Label("💾 Binary File Operations");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #008080;");
        
        // File operation buttons
        Button saveBtn = createFileButton("💾 Save All Data to Binary", "#3399ff");
        Button loadBtn = createFileButton("📂 Load from Binary Files", "#33cc33");
        Button backupBtn = createFileButton("🔒 Create Binary Backup", "#ff6666");
        Button restoreBtn = createFileButton("🔄 Restore from Backup", "#ff9900");
        Button exportBtn = createFileButton("📄 Export to Text File", "#9966ff");
        Button viewBinaryBtn = createFileButton("👁️ View Binary File Info", "#008080");
        
        // Info display
        TextArea infoArea = new TextArea();
        infoArea.setPrefHeight(200);
        infoArea.setEditable(false);
        infoArea.setWrapText(true);
        infoArea.setStyle("-fx-font-family: monospace;");
        
        // Set button actions
        saveBtn.setOnAction(e -> {
            saveAllData();
            infoArea.setText("✅ All data saved to binary files!\n" +
                           "• customers.dat (" + customers.size() + " records)\n" +
                           "• flights.dat (" + flights.size() + " records)\n" +
                           "• hotels.dat (" + hotels.size() + " records)\n" +
                           "• packages.dat (" + packages.size() + " records)\n" +
                           "• bookings.dat (" + bookings.size() + " records)\n\n" +
                           "Total: " + getTotalRecords() + " records saved.");
        });
        
        loadBtn.setOnAction(e -> {
            loadAllData();
            infoArea.setText("✅ Data loaded from binary files!\n\n" +
                           "📊 Current Data in Memory:\n" +
                           "• Customers: " + customers.size() + "\n" +
                           "• Flights: " + flights.size() + "\n" +
                           "• Hotels: " + hotels.size() + "\n" +
                           "• Packages: " + packages.size() + "\n" +
                           "• Bookings: " + bookings.size() + "\n\n" +
                           "Total: " + getTotalRecords() + " records loaded.");
        });
        
        backupBtn.setOnAction(e -> {
            createBinaryBackup();
            long fileSize = new File(BACKUP_FILE).length();
            infoArea.setText("✅ Binary backup created!\n" +
                           "File: " + BACKUP_FILE + "\n" +
                           "Size: " + fileSize + " bytes\n" +
                           "Contains all 5 data collections.");
        });
        
        restoreBtn.setOnAction(e -> {
            restoreBinaryBackup();
            infoArea.setText("✅ Backup restored from binary file!\n" +
                           "File: " + BACKUP_FILE + "\n" +
                           "Data reloaded and saved to individual binary files.\n\n" +
                           "Current records:\n" +
                           "• Customers: " + customers.size() + "\n" +
                           "• Flights: " + flights.size() + "\n" +
                           "• Hotels: " + hotels.size() + "\n" +
                           "• Packages: " + packages.size() + "\n" +
                           "• Bookings: " + bookings.size());
        });
        
        exportBtn.setOnAction(e -> {
            exportToTextFile();
            infoArea.setText("✅ Data exported to text file!\n" +
                           "File: travel_data.txt\n" +
                           "Format: Human-readable text\n" +
                           "You can open this file with any text editor.\n\n" +
                           "Binary files remain unchanged.");
        });
        
        viewBinaryBtn.setOnAction(e -> {
            StringBuilder info = new StringBuilder();
            info.append("📁 Binary File Information:\n\n");
            
            String[] files = {CUSTOMERS_FILE, FLIGHTS_FILE, HOTELS_FILE, 
                             PACKAGES_FILE, BOOKINGS_FILE, BACKUP_FILE};
            String[] names = {"Customers", "Flights", "Hotels", 
                             "Packages", "Bookings", "Backup"};
            
            for (int i = 0; i < files.length; i++) {
                File file = new File(files[i]);
                if (file.exists()) {
                    info.append("✅ ").append(names[i]).append(": ")
                        .append(files[i]).append("\n")
                        .append("   Size: ").append(file.length()).append(" bytes\n")
                        .append("   Last modified: ")
                        .append(new java.util.Date(file.lastModified())).append("\n\n");
                } else {
                    info.append("❌ ").append(names[i]).append(": ")
                        .append(files[i]).append(" (File not found)\n\n");
                }
            }
            infoArea.setText(info.toString());
        });
        
        // Binary file info
        Label infoLabel = new Label("📊 Binary File System:");
        infoLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        
        TextArea fileInfo = new TextArea();
        fileInfo.setPrefHeight(120);
        fileInfo.setEditable(false);
        fileInfo.setWrapText(true);
        fileInfo.setText("This system uses Java Object Serialization for binary files:\n\n" +
                        "• Data is stored in .dat files using binary format\n" +
                        "• Files are not human-readable (use Export for text view)\n" +
                        "• All data is automatically saved/loaded from binary files\n" +
                        "• Backup contains all data in one binary file");
        
        Button backBtn = new Button("← Back to Main");
        backBtn.setStyle("-fx-background-color: #999999; -fx-text-fill: white; -fx-padding: 10;");
        backBtn.setOnAction(e -> stage.close());
        
        root.getChildren().addAll(title, saveBtn, loadBtn, backupBtn, restoreBtn, 
                                exportBtn, viewBinaryBtn, infoArea, infoLabel, fileInfo, backBtn);
        
        Scene scene = new Scene(root, 550, 750);
        stage.setTitle("Binary File Operations");
        stage.setScene(scene);
        stage.show();
    }
    
    // ==================== MODIFIED SCREENS WITH BINARY SAVING ====================
    
    private void showCustomerScreen() {
        Stage stage = new Stage();
        VBox root = new VBox(10);
        root.setPadding(new Insets(20));
        
        Label title = new Label("👥 Customer Management");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #3399ff;");
        
        // Form
        TextField nameField = new TextField();
        nameField.setPromptText("Customer Name");
        
        TextField emailField = new TextField();
        emailField.setPromptText("Email");
        
        TextField phoneField = new TextField();
        phoneField.setPromptText("Phone Number");
        
        // Display area
        TextArea displayArea = new TextArea();
        displayArea.setPrefHeight(150);
        displayArea.setEditable(false);
        
        // Buttons
        HBox buttonBox = new HBox(10);
        
        Button addBtn = new Button("Add Customer");
        addBtn.setStyle("-fx-background-color: #3399ff; -fx-text-fill: white;");
        addBtn.setOnAction(e -> {
            if (!nameField.getText().isEmpty()) {
                String customerInfo = nameField.getText() + " | Email: " + emailField.getText() + 
                                     " | Phone: " + phoneField.getText() + " | ID: CUST" + (customers.size() + 1001);
                customers.add(customerInfo);
                saveToBinaryFile(customers, CUSTOMERS_FILE);
                
                displayArea.setText("✅ Customer added to binary file!\n\n" +
                                  "Name: " + nameField.getText() + "\n" +
                                  "Email: " + emailField.getText() + "\n" +
                                  "Phone: " + phoneField.getText() + "\n" +
                                  "Saved to: customers.binary\n" +
                                  "Total customers: " + customers.size());
                
                nameField.clear();
                emailField.clear();
                phoneField.clear();
            }
        });
        
        Button viewBtn = new Button("View All");
        viewBtn.setOnAction(e -> {
            StringBuilder sb = new StringBuilder();
            sb.append("👥 CUSTOMERS IN BINARY FILE\n");
            sb.append("File: customers.dat\n");
            sb.append("Total: ").append(customers.size()).append(" customers\n\n");
            
            for (int i = 0; i < customers.size(); i++) {
                sb.append(i + 1).append(". ").append(customers.get(i)).append("\n");
            }
            
            if (customers.isEmpty()) {
                sb.append("No customers in binary file yet.");
            }
            
            displayArea.setText(sb.toString());
        });
        
        Button backBtn = new Button("← Back");
        backBtn.setOnAction(e -> stage.close());
        
        buttonBox.getChildren().addAll(addBtn, viewBtn, backBtn);
        
        root.getChildren().addAll(title, 
            new Label("Name:"), nameField,
            new Label("Email:"), emailField,
            new Label("Phone:"), phoneField,
            new Label("Customer Details:"), displayArea, buttonBox);
        
        Scene scene = new Scene(root, 400, 500);
        stage.setTitle("Customer Management");
        stage.setScene(scene);
        stage.show();
    }
    
    private void showFlightScreen() {
        Stage stage = new Stage();
        VBox root = new VBox(10);
        root.setPadding(new Insets(20));
        
        Label title = new Label("✈️ Flight Management");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #33cc33;");
        
        TextField flightNoField = new TextField();
        flightNoField.setPromptText("Flight Number (e.g., BA249)");
        
        TextField destField = new TextField();
        destField.setPromptText("Destination");
        
        TextField departField = new TextField();
        departField.setPromptText("Departure Time");
        
        TextField priceField = new TextField();
        priceField.setPromptText("Price (e.g., 200.00)");
        
        Button addBtn = new Button("Add Flight");
        addBtn.setStyle("-fx-background-color: #33cc33; -fx-text-fill: white;");
        addBtn.setOnAction(e -> {
            if (!flightNoField.getText().isEmpty() && !destField.getText().isEmpty()) {
                String flightInfo = flightNoField.getText() + " to " + destField.getText() + 
                                  " | Depart: " + departField.getText() + 
                                  " | Price: $" + (priceField.getText().isEmpty() ? "0.00" : priceField.getText());
                flights.add(flightInfo);
                saveToBinaryFile(flights, FLIGHTS_FILE);
                showMessage("Flight Saved", flightNoField.getText() + " to " + destField.getText() + 
                          " saved to binary file (flights.dat)");
                flightNoField.clear();
                destField.clear();
                departField.clear();
                priceField.clear();
            }
        });
        
        Button backBtn = new Button("← Back");
        backBtn.setOnAction(e -> stage.close());
        
        root.getChildren().addAll(title, flightNoField, destField, departField, priceField, addBtn, backBtn);
        
        Scene scene = new Scene(root, 350, 350);
        stage.setTitle("Flight Management");
        stage.setScene(scene);
        stage.show();
    }
    
    // Similar modifications for other screens (hotels, packages, bookings)
    // Each screen should call saveToBinaryFile() when adding data
    
    private void showHotelScreen() {
        Stage stage = new Stage();
        VBox root = new VBox(10);
        root.setPadding(new Insets(20));
        
        Label title = new Label("🏨 Hotel Management");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #ff6666;");
        
        TextField nameField = new TextField();
        nameField.setPromptText("Hotel Name");
        
        TextField locationField = new TextField();
        locationField.setPromptText("Location");
        
        TextField roomsField = new TextField();
        roomsField.setPromptText("Number of Rooms");
        
        Button addBtn = new Button("Add Hotel");
        addBtn.setStyle("-fx-background-color: #ff6666; -fx-text-fill: white;");
        addBtn.setOnAction(e -> {
            if (!nameField.getText().isEmpty()) {
                String hotelInfo = nameField.getText() + " | Location: " + locationField.getText() +
                                 " | Rooms: " + roomsField.getText() + " | ID: HOT" + (hotels.size() + 1001);
                hotels.add(hotelInfo);
                saveToBinaryFile(hotels, HOTELS_FILE);
                showMessage("Hotel Saved", nameField.getText() + " saved to binary file (hotels.dat)");
                nameField.clear();
                locationField.clear();
                roomsField.clear();
            }
        });
        
        Button backBtn = new Button("← Back");
        backBtn.setOnAction(e -> stage.close());
        
        root.getChildren().addAll(title, nameField, locationField, roomsField, addBtn, backBtn);
        
        Scene scene = new Scene(root, 350, 300);
        stage.setTitle("Hotel Management");
        stage.setScene(scene);
        stage.show();
    }
    
    private void showPackageScreen() {
        Stage stage = new Stage();
        VBox root = new VBox(10);
        root.setPadding(new Insets(20));
        
        Label title = new Label("📦 Travel Package Management");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #ff33cc;");
        
        TextField nameField = new TextField();
        nameField.setPromptText("Package Name");
        
        TextField flightField = new TextField();
        flightField.setPromptText("Included Flight");
        
        TextField hotelField = new TextField();
        hotelField.setPromptText("Included Hotel");
        
        TextField durationField = new TextField();
        durationField.setPromptText("Duration (days)");
        
        TextField priceField = new TextField();
        priceField.setPromptText("Total Price");
        
        Button addBtn = new Button("Create Package");
        addBtn.setStyle("-fx-background-color: #ff33cc; -fx-text-fill: white;");
        addBtn.setOnAction(e -> {
            if (!nameField.getText().isEmpty()) {
                String packageInfo = nameField.getText() + " | Flight: " + flightField.getText() +
                                   " | Hotel: " + hotelField.getText() + " | Duration: " + durationField.getText() +
                                   " days | Price: $" + priceField.getText();
                packages.add(packageInfo);
                saveToBinaryFile(packages, PACKAGES_FILE);
                showMessage("Package Saved", nameField.getText() + " saved to binary file (packages.dat)");
                nameField.clear();
                flightField.clear();
                hotelField.clear();
                durationField.clear();
                priceField.clear();
            }
        });
        
        Button backBtn = new Button("← Back");
        backBtn.setOnAction(e -> stage.close());
        
        root.getChildren().addAll(title, nameField, flightField, hotelField, 
                                durationField, priceField, addBtn, backBtn);
        
        Scene scene = new Scene(root, 400, 400);
        stage.setTitle("Package Management");
        stage.setScene(scene);
        stage.show();
    }
    
    private void showBookingScreen() {
        Stage stage = new Stage();
        VBox root = new VBox(10);
        root.setPadding(new Insets(20));
        
        Label title = new Label("📋 Booking Management");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #ff9900;");
        
        TextField customerField = new TextField();
        customerField.setPromptText("Customer Name");
        
        ComboBox<String> typeCombo = new ComboBox<>();
        typeCombo.getItems().addAll("Flight", "Hotel", "Package");
        typeCombo.setPromptText("Booking Type");
        
        TextField detailsField = new TextField();
        detailsField.setPromptText("Booking Details");
        
        Button addBtn = new Button("Create Booking");
        addBtn.setStyle("-fx-background-color: #ff9900; -fx-text-fill: white;");
        addBtn.setOnAction(e -> {
            if (!customerField.getText().isEmpty() && typeCombo.getValue() != null) {
                String bookingInfo = customerField.getText() + " | Type: " + typeCombo.getValue() +
                                   " | Details: " + detailsField.getText() + " | Date: " + new java.util.Date();
                bookings.add(bookingInfo);
                saveToBinaryFile(bookings, BOOKINGS_FILE);
                showMessage("Booking Saved", "Booking saved to binary file (bookings.dat)");
                customerField.clear();
                typeCombo.setValue(null);
                detailsField.clear();
            }
        });
        
        Button backBtn = new Button("← Back");
        backBtn.setOnAction(e -> stage.close());
        
        root.getChildren().addAll(title, customerField, typeCombo, detailsField, addBtn, backBtn);
        
        Scene scene = new Scene(root, 350, 300);
        stage.setTitle("Booking Management");
        stage.setScene(scene);
        stage.show();
    }
    
    private void showReportScreen() {
        Stage stage = new Stage();
        VBox root = new VBox(10);
        root.setPadding(new Insets(20));
        
        Label title = new Label("📊 System Reports");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
        
        ComboBox<String> reportCombo = new ComboBox<>();
        reportCombo.getItems().addAll("System Overview", "Binary File Status", "All Data", "Revenue Report");
        reportCombo.setPromptText("Select Report");
        
        TextArea reportArea = new TextArea();
        reportArea.setPrefHeight(300);
        reportArea.setEditable(false);
        reportArea.setStyle("-fx-font-family: monospace;");
        
        Button generateBtn = new Button("Generate Report");
        generateBtn.setStyle("-fx-background-color: #9966ff; -fx-text-fill: white;");
        generateBtn.setOnAction(e -> {
            String report = "";
            String type = reportCombo.getValue();
            
            if (type == null) return;
            
            report += "=== TRAVEL AGENCY REPORT ===\n";
            report += "Type: " + type + "\n";
            report += "Generated: " + new java.util.Date() + "\n";
            report += "Data Source: Binary Files (.dat)\n\n";
            
            switch (type) {
                case "System Overview":
                    report += "📊 SYSTEM OVERVIEW\n";
                    report += "Customers: " + customers.size() + "\n";
                    report += "Flights: " + flights.size() + "\n";
                    report += "Hotels: " + hotels.size() + "\n";
                    report += "Packages: " + packages.size() + "\n";
                    report += "Bookings: " + bookings.size() + "\n";
                    report += "Total Records: " + getTotalRecords() + "\n";
                    break;
                    
                case "Binary File Status":
                    report += "💾 BINARY FILE STATUS\n";
                    String[] files = {CUSTOMERS_FILE, FLIGHTS_FILE, HOTELS_FILE, 
                                     PACKAGES_FILE, BOOKINGS_FILE, BACKUP_FILE};
                    String[] names = {"Customers", "Flights", "Hotels", 
                                     "Packages", "Bookings", "Backup"};
                    
                    for (int i = 0; i < files.length; i++) {
                        File file = new File(files[i]);
                        report += (i + 1) + ". " + names[i] + ": " + files[i] + "\n";
                        if (file.exists()) {
                            report += "   ✅ Exists | Size: " + file.length() + " bytes\n";
                        } else {
                            report += "   ❌ Missing\n";
                        }
                    }
                    break;
                    
                case "All Data":
                    report += getAllDataReport();
                    break;
                    
                case "Revenue Report":
                    report += "💰 REVENUE ESTIMATE\n";
                    double revenue = (packages.size() * 1200) + (bookings.size() * 300);
                    report += "Packages (" + packages.size() + ") × $1200 = $" + (packages.size() * 1200) + "\n";
                    report += "Bookings (" + bookings.size() + ") × $300 = $" + (bookings.size() * 300) + "\n";
                    report += "Total Estimated Revenue: $" + revenue + "\n";
                    break;
            }
            
            reportArea.setText(report);
        });
        
        Button backBtn = new Button("← Back");
        backBtn.setOnAction(e -> stage.close());
        
        root.getChildren().addAll(title, reportCombo, generateBtn, reportArea, backBtn);
        
        Scene scene = new Scene(root, 500, 500);
        stage.setTitle("Reports");
        stage.setScene(scene);
        stage.show();
    }
    
    // ==================== HELPER METHODS ====================
    
    private Button createButton(String text, String color) {
        Button btn = new Button(text);
        btn.setStyle("-fx-background-color: " + color + "; -fx-text-fill: white; " +
                    "-fx-font-size: 16px; -fx-font-weight: bold; -fx-padding: 12;");
        btn.setMaxWidth(Double.MAX_VALUE);
        return btn;
    }
    
    private Button createFileButton(String text, String color) {
        Button btn = new Button(text);
        btn.setStyle("-fx-background-color: " + color + "; -fx-text-fill: white; " +
                    "-fx-font-size: 14px; -fx-font-weight: bold; -fx-padding: 10;");
        btn.setMaxWidth(Double.MAX_VALUE);
        return btn;
    }
    
    private void showMessage(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    private int getTotalRecords() {
        return customers.size() + flights.size() + hotels.size() + packages.size() + bookings.size();
    }
    
    private String getAllDataReport() {
        StringBuilder sb = new StringBuilder();
        
        sb.append("=== ALL DATA FROM BINARY FILES ===\n\n");
        
        sb.append("👥 CUSTOMERS (").append(customers.size()).append(")\n");
        for (int i = 0; i < customers.size(); i++) {
            sb.append(i + 1).append(". ").append(customers.get(i)).append("\n");
        }
        if (customers.isEmpty()) sb.append("No customers\n");
        
        sb.append("\n✈️ FLIGHTS (").append(flights.size()).append(")\n");
        for (int i = 0; i < flights.size(); i++) {
            sb.append(i + 1).append(". ").append(flights.get(i)).append("\n");
        }
        if (flights.isEmpty()) sb.append("No flights\n");
        
        sb.append("\n🏨 HOTELS (").append(hotels.size()).append(")\n");
        for (int i = 0; i < hotels.size(); i++) {
            sb.append(i + 1).append(". ").append(hotels.get(i)).append("\n");
        }
        if (hotels.isEmpty()) sb.append("No hotels\n");
        
        sb.append("\n📦 PACKAGES (").append(packages.size()).append(")\n");
        for (int i = 0; i < packages.size(); i++) {
            sb.append(i + 1).append(". ").append(packages.get(i)).append("\n");
        }
        if (packages.isEmpty()) sb.append("No packages\n");
        
        sb.append("\n📋 BOOKINGS (").append(bookings.size()).append(")\n");
        for (int i = 0; i < bookings.size(); i++) {
            sb.append(i + 1).append(". ").append(bookings.get(i)).append("\n");
        }
        if (bookings.isEmpty()) sb.append("No bookings\n");
        
        return sb.toString();
    }
}