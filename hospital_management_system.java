package var;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class HospitalManagementSystem {
    private JFrame frame;
    private ArrayList<Patient> patients; // List to store patient details
    private ArrayList<Doctor> doctors; // List to store doctor details

    public HospitalManagementSystem() {
        patients = new ArrayList<>(); // Initialize the patient list
        doctors = new ArrayList<>(); // Initialize the doctor list
        frame = new JFrame("Hospital Management System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.setLayout(null);

        // Login Panel
        JPanel loginPanel = new JPanel();
        loginPanel.setLayout(null);
        loginPanel.setBounds(100, 150, 600, 200);
        
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(50, 20, 100, 30);
        loginPanel.add(usernameLabel);
        
        JTextField usernameField = new JTextField();
        usernameField.setBounds(150, 20, 200, 30);
        loginPanel.add(usernameField);
        
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(50, 70, 100, 30);
        loginPanel.add(passwordLabel);
        
        JPasswordField passwordField = new JPasswordField();
        passwordField.setBounds(150, 70, 200, 30);
        loginPanel.add(passwordField);
        
        JButton loginButton = new JButton("Login");
        loginButton.setBounds(150, 120, 100, 30);
        loginPanel.add(loginButton);
        
        frame.add(loginPanel);
        frame.setVisible(true);

        // Login Action
        loginButton.addActionListener(e -> {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());
            if (username.equals("admin") && password.equals("admin")) {
                frame.getContentPane().removeAll();
                showMainMenu();
            } else {
                JOptionPane.showMessageDialog(frame, "Invalid credentials");
            }
            frame.revalidate();
            frame.repaint();
        });
    }

    private void showMainMenu() {
        JMenuBar menuBar = new JMenuBar();

        JMenu patientMenu = new JMenu("Patients");
        JMenuItem registerItem = new JMenuItem("Registration");
        JMenuItem detailsItem = new JMenuItem("Patient Details");
        patientMenu.add(registerItem);
        patientMenu.add(detailsItem);

        JMenu doctorMenu = new JMenu("Doctors");
        JMenuItem addDoctorItem = new JMenuItem("Add Doctor");
        JMenuItem viewDoctorItem = new JMenuItem("View Doctor Details");
        JMenuItem appointmentItem = new JMenuItem("Appointment");
        doctorMenu.add(addDoctorItem);
        doctorMenu.add(viewDoctorItem);
        doctorMenu.add(appointmentItem);

        JMenu billMenu = new JMenu("Bill");
        JMenuItem pharmacyItem = new JMenuItem("Pharmacy");
        JMenuItem totalBillItem = new JMenuItem("Total Amount");
        billMenu.add(pharmacyItem);
        billMenu.add(totalBillItem);

        JMenu labMenu = new JMenu("Lab");
        JMenuItem labManagementItem = new JMenuItem("Lab Management");
        labMenu.add(labManagementItem);
        JMenu dischargeMenu = new JMenu("Discharge");
        JMenuItem dischargeItem = new JMenuItem("Discharge Patient");
        dischargeMenu.add(dischargeItem);

        menuBar.add(patientMenu);
        menuBar.add(doctorMenu);
        menuBar.add(billMenu);
        menuBar.add(labMenu);
        menuBar.add(dischargeMenu);

        frame.setJMenuBar(menuBar);
        frame.revalidate();
        frame.repaint();

        // Action Listeners for Menu Items
        registerItem.addActionListener(e -> showRegistrationForm());
        detailsItem.addActionListener(e -> showPatientDetails());
        addDoctorItem.addActionListener(e -> showAddDoctorForm());
        viewDoctorItem.addActionListener(e -> showDoctorDetails());
        appointmentItem.addActionListener(e -> showAppointmentForm());
        pharmacyItem.addActionListener(e -> showPharmacyForm());
        totalBillItem.addActionListener(e -> showTotalBill());
        labManagementItem.addActionListener(e -> showLabManagementForm());
        dischargeItem.addActionListener(e -> showDischargeForm());
    }

    private void showRegistrationForm() {
        JFrame registrationFrame = new JFrame("Patient Registration");
        registrationFrame.setSize(400, 450);
        registrationFrame.setLayout(null);
        registrationFrame.setResizable(false); 

        JLabel idLabel = new JLabel("Patient ID:");
        idLabel.setBounds(30, 20, 100, 30);
        registrationFrame.add(idLabel);
        
        JTextField patientIdField = new JTextField();
        patientIdField.setBounds(150, 20, 200, 30);
        registrationFrame.add(patientIdField);

        JLabel nameLabel = new JLabel("Patient Name:");
        nameLabel.setBounds(30, 60, 100, 30);
        registrationFrame.add(nameLabel);
        
        JTextField patientNameField = new JTextField();
        patientNameField.setBounds(150, 60, 200, 30);
        registrationFrame.add(patientNameField);

        JLabel dobLabel = new JLabel("Date of Birth:");
        dobLabel.setBounds(30, 100, 100, 30);
        registrationFrame.add(dobLabel);
        
        JTextField dobField = new JTextField();
        dobField.setBounds(150, 100, 200, 30);
        registrationFrame.add(dobField);

        JLabel genderLabel = new JLabel("Gender:");
        genderLabel.setBounds(30, 140, 100, 30);
        registrationFrame.add(genderLabel);
        
        String[] genderOptions = {"Male", "Female", "Other"};
        JComboBox<String> genderComboBox = new JComboBox<>(genderOptions);
        genderComboBox.setBounds(150, 140, 200, 30);
        registrationFrame.add(genderComboBox);

        JLabel ageLabel = new JLabel("Age:");
        ageLabel.setBounds(30, 180, 100, 30);
        registrationFrame.add(ageLabel);
        
        JTextField ageField = new JTextField();
        ageField.setBounds(150, 180, 200, 30);
        registrationFrame.add(ageField);

        JLabel problemLabel = new JLabel("Problem:");
        problemLabel.setBounds(30, 220, 100, 30);
        registrationFrame.add(problemLabel);
        
        JTextField problemField = new JTextField();
        problemField.setBounds(150, 220, 200, 30);
        registrationFrame.add(problemField);
        
        JLabel contactLabel = new JLabel("Contact Number:");
        contactLabel.setBounds(30, 260, 100, 30);
        registrationFrame.add(contactLabel);
        
        JTextField contactField = new JTextField();
        contactField.setBounds(150, 260, 200, 30);
        registrationFrame.add(contactField);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(30, 300, 100, 30);
        registrationFrame.add(emailLabel);
        
        JTextField emailField = new JTextField();
        emailField.setBounds(150, 300, 200, 30);
        registrationFrame.add(emailField);

        JButton submitButton = new JButton("Submit");
        submitButton.setBounds(150, 340, 100, 30);
        registrationFrame.add(submitButton);

        registrationFrame.setVisible(true);

        submitButton.addActionListener(e -> {
            // Store patient details
            String id = patientIdField.getText();
            String name = patientNameField.getText();
            String dob = dobField.getText();
            String gender = (String) genderComboBox.getSelectedItem();
            String age = ageField.getText();
            String problem = problemField.getText();
            String contact = contactField.getText();
            String email = emailField.getText();

            Patient newPatient = new Patient(id, name, dob, gender, age, problem, contact, email);
            patients.add(newPatient); // Add patient to the list
            
            JOptionPane.showMessageDialog(registrationFrame, 
                "Patient registration successful.\nID: " + id + 
                "\nName: " + name + 
                "\nContact: " + contact + 
                "\nEmail: " + email);
            registrationFrame.dispose();
        });
    }

    private void showPatientDetails() {
        String[] columnNames = {"Patient ID", "Name", "DOB", "Gender", "Age", "Problem", "Contact", "Email"};
        Object[][] data = new Object[patients.size()][8];

        for (int i = 0; i < patients.size(); i++) {
            Patient patient = patients.get(i);
            data[i] = new Object[]{patient.id, patient.name, patient.dob, patient.gender, patient.age, patient.problem, patient.contact, patient.email};
        }

        JFrame detailsFrame = new JFrame("Patient Details");
        detailsFrame.setSize(800, 400);
        detailsFrame.setLayout(null);
        detailsFrame.setResizable(false); 

        JTable table = new JTable(data, columnNames);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(30, 30, 740, 300);
        detailsFrame.add(scrollPane);

        JButton backButton = new JButton("Back");
        backButton.setBounds(350, 340, 100, 30);
        detailsFrame.add(backButton);

        detailsFrame.setVisible(true);

        backButton.addActionListener(e -> detailsFrame.dispose());
    }

    private void showAddDoctorForm() {
        JFrame doctorFrame = new JFrame("Add Doctor");
        doctorFrame.setSize(400, 300);
        doctorFrame.setLayout(null);
        doctorFrame.setResizable(false); 

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(30, 20, 100, 30);
        doctorFrame.add(nameLabel);
        
        JTextField nameField = new JTextField();
        nameField.setBounds(150, 20, 200, 30);
        doctorFrame.add(nameField);

        JLabel specializationLabel = new JLabel("Specialization:");
        specializationLabel.setBounds(30, 60, 100, 30);
        doctorFrame.add(specializationLabel);
        
        JTextField specializationField = new JTextField();
        specializationField.setBounds(150, 60, 200, 30);
        doctorFrame.add(specializationField);

        JLabel experienceLabel = new JLabel("Experience:");
        experienceLabel.setBounds(30, 100, 100, 30);
        doctorFrame.add(experienceLabel);
        
        JTextField experienceField = new JTextField();
        experienceField.setBounds(150, 100, 200, 30);
        doctorFrame.add(experienceField);

        JLabel availableTimeLabel = new JLabel("Available Time:");
        availableTimeLabel.setBounds(30, 140, 100, 30);
        doctorFrame.add(availableTimeLabel);
        
        JTextField availableTimeField = new JTextField();
        availableTimeField.setBounds(150, 140, 200, 30);
        doctorFrame.add(availableTimeField);

        JLabel feeLabel = new JLabel("Fee:");
        feeLabel.setBounds(30, 180, 100, 30);
        doctorFrame.add(feeLabel);
        
        JTextField feeField = new JTextField();
        feeField.setBounds(150, 180, 200, 30);
        doctorFrame.add(feeField);

        JButton submitButton = new JButton("Submit");
        submitButton.setBounds(150, 220, 100, 30);
        doctorFrame.add(submitButton);

        doctorFrame.setVisible(true);

        submitButton.addActionListener(e -> {
            // Store doctor details
            String name = nameField.getText();
            String specialization = specializationField.getText();
            String experience = experienceField.getText();
            String availableTime = availableTimeField.getText();
            String fee = feeField.getText();

            // Validate input before storing
            if (name.isEmpty() || specialization.isEmpty() || experience.isEmpty() || availableTime.isEmpty() || fee.isEmpty()) {
                JOptionPane.showMessageDialog(doctorFrame, "Please fill all fields.");
            } else {
                Doctor newDoctor = new Doctor(name, specialization, experience, availableTime, fee);
                doctors.add(newDoctor); // Add doctor to the list
                
                JOptionPane.showMessageDialog(doctorFrame, "Doctor details saved successfully!");
                doctorFrame.dispose(); // Close the add doctor frame
            }
        });
    }

    private void showDoctorDetails() {
        String[] columnNames = {"Name", "Specialization", "Experience", "Available Time", "Fee"};
        Object[][] data = new Object[doctors.size()][5];

        for (int i = 0; i < doctors.size(); i++) {
            Doctor doctor = doctors.get(i);
            data[i] = new Object[]{doctor.name, doctor.specialization, doctor.experience, doctor.availableTime, doctor.fee};
        }

        JFrame detailsFrame = new JFrame("Doctor Details");
        detailsFrame.setSize(800, 400);
        detailsFrame.setLayout(null);
        detailsFrame.setResizable(false); 

        JTable table = new JTable(data, columnNames);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(30, 30, 740, 300);
        detailsFrame.add(scrollPane);

        JButton backButton = new JButton("Back");
        backButton.setBounds(350, 340, 100, 30);
        detailsFrame.add(backButton);

        detailsFrame.setVisible(true);

        backButton.addActionListener(e -> detailsFrame.dispose());
    }
    
    private void showAppointmentForm() {
        JFrame appointmentFrame = new JFrame("Appointment");
        appointmentFrame.setSize(400, 250);
        appointmentFrame.setLayout(null);
        appointmentFrame.setResizable(false);

        JLabel nameLabel = new JLabel("Patient Name:");
        nameLabel.setBounds(30, 20, 100, 30);
        appointmentFrame.add(nameLabel);

        JTextField nameField = new JTextField();
        nameField.setBounds(150, 20, 200, 30);
        appointmentFrame.add(nameField);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(30, 60, 100, 30);
        appointmentFrame.add(emailLabel);

        JTextField emailField = new JTextField();
        emailField.setBounds(150, 60, 200, 30);
        appointmentFrame.add(emailField);

        JButton goButton = new JButton("Go");
        goButton.setBounds(150, 100, 100, 30);
        appointmentFrame.add(goButton);

        appointmentFrame.setVisible(true);

        goButton.addActionListener(e -> {
            String patientName = nameField.getText();
            String patientEmail = emailField.getText();

            // Search for the patient
            Patient foundPatient = null;
            for (Patient patient : patients) {
                if (patient.name.equalsIgnoreCase(patientName) && patient.email.equalsIgnoreCase(patientEmail)) {
                    foundPatient = patient;
                    break;
                }
            }

            if (foundPatient != null) {
                StringBuilder details = new StringBuilder("Patient Details:\n");
                details.append("Name: ").append(foundPatient.name).append("\n")
                       .append("Problem: ").append(foundPatient.problem).append("\n")
                       .append("Age: ").append(foundPatient.age).append("\n")
                       .append("Email: ").append(foundPatient.email).append("\n\n")
                       .append("Recommended Doctors:\n");

                boolean foundDoctors = false;
                for (Doctor doctor : doctors) {
                    if (doctor.specialization.toLowerCase().contains(foundPatient.problem.toLowerCase())) {
                        details.append(doctor.name)
                               .append(" - Fee: $")
                               .append(doctor.fee)
                               .append("\n");
                        foundDoctors = true;
                        // Store the doctor's fee in the patient's details
                        foundPatient.appointmentFees += Double.parseDouble(doctor.fee);
                        foundPatient.recommendedDoctor = doctor.name; // Store recommended doctor
                    }
                }

                if (!foundDoctors) {
                    details.append("No doctors found for the specified problem.");
                } else {
                    details.append("\nRecommended Doctor: ").append(foundPatient.recommendedDoctor);
                }

                JOptionPane.showMessageDialog(appointmentFrame, details.toString());
            } else {
                JOptionPane.showMessageDialog(appointmentFrame, "No matching patient found.");
            }
        });
    }

    
    private void showPharmacyForm() {
        JFrame pharmacyFrame = new JFrame("Pharmacy");
        pharmacyFrame.setSize(400, 300);
        pharmacyFrame.setLayout(null);
        pharmacyFrame.setResizable(false);

        JLabel patientIdLabel = new JLabel("Patient ID:");
        patientIdLabel.setBounds(30, 20, 100, 30);
        pharmacyFrame.add(patientIdLabel);

        JTextField patientIdField = new JTextField();
        patientIdField.setBounds(150, 20, 200, 30);
        pharmacyFrame.add(patientIdField);

        JLabel problemLabel = new JLabel("Problem:");
        problemLabel.setBounds(30, 60, 100, 30);
        pharmacyFrame.add(problemLabel);

        JTextField problemField = new JTextField();
        problemField.setBounds(150, 60, 200, 30);
        pharmacyFrame.add(problemField);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(30, 100, 100, 30);
        pharmacyFrame.add(emailLabel);

        JTextField emailField = new JTextField();
        emailField.setBounds(150, 100, 200, 30);
        pharmacyFrame.add(emailField);

        JLabel medicineLabel = new JLabel("Medicine:");
        medicineLabel.setBounds(30, 140, 100, 30);
        pharmacyFrame.add(medicineLabel);

        String[] medicines = {
            "Eye: Artificial Tears",
            "Fever: Paracetamol",
            "Pregnancy: Prenatal Vitamins",
            "Heart: Atenolol",
            "Stomach Pain: Omeprazole"
        };
        JComboBox<String> medicineComboBox = new JComboBox<>(medicines);
        medicineComboBox.setBounds(150, 140, 200, 30);
        pharmacyFrame.add(medicineComboBox);

        JLabel durationLabel = new JLabel("Duration:");
        durationLabel.setBounds(30, 180, 100, 30);
        pharmacyFrame.add(durationLabel);

        String[] durations = {"2 days", "5 days", "10 days", "30 days"};
        JComboBox<String> durationComboBox = new JComboBox<>(durations);
        durationComboBox.setBounds(150, 180, 200, 30);
        pharmacyFrame.add(durationComboBox);

        JButton calculateButton = new JButton("Calculate Bill");
        calculateButton.setBounds(150, 220, 200, 30);
        pharmacyFrame.add(calculateButton);

        pharmacyFrame.setVisible(true);

        calculateButton.addActionListener(e -> {
            String patientId = patientIdField.getText();
            String problem = problemField.getText();
            String email = emailField.getText();
            String medicine = (String) medicineComboBox.getSelectedItem();
            String duration = (String) durationComboBox.getSelectedItem();

            // Calculate medicine cost using if-else
            double medicineCost = 0.0;
            if (medicine.equals("Eye: Artificial Tears")) {
                medicineCost = 10.0;
            } else if (medicine.equals("Fever: Paracetamol")) {
                medicineCost = 5.0;
            } else if (medicine.equals("Pregnancy: Prenatal Vitamins")) {
                medicineCost = 20.0;
            } else if (medicine.equals("Heart: Atenolol")) {
                medicineCost = 15.0;
            } else if (medicine.equals("Stomach Pain: Omeprazole")) {
                medicineCost = 12.0;
            }

            double totalBill = medicineCost * (duration.equals("2 days") ? 1 :
                            duration.equals("5 days") ? 2 :
                            duration.equals("10 days") ? 3 : 4);

            // Store pharmacy bill, medicine, and duration in the patient's details
            Patient foundPatient = findPatientById(patientId);
            if (foundPatient != null) {
                foundPatient.pharmacyBill += totalBill;
                foundPatient.selectedMedicine = medicine; // Store selected medicine
                foundPatient.duration = duration; // Store selected duration
            } else {
                JOptionPane.showMessageDialog(pharmacyFrame, "Patient not found.");
                return;
            }

            JOptionPane.showMessageDialog(pharmacyFrame, 
                "Patient ID: " + patientId + "\n" +
                "Problem: " + problem + "\n" +
                "Email: " + email + "\n" +
                "Selected Medicine: " + medicine + "\n" +
                "Duration: " + duration + "\n" +
                "Total Bill: $" + totalBill);
        });
    }

    private void showLabManagementForm() {
        JFrame labFrame = new JFrame("Lab Management");
        labFrame.setSize(400, 400);
        labFrame.setLayout(null);
        labFrame.setResizable(false);

        JLabel nameLabel = new JLabel("Patient Name:");
        nameLabel.setBounds(30, 20, 100, 30);
        labFrame.add(nameLabel);

        JTextField nameField = new JTextField();
        nameField.setBounds(150, 20, 200, 30);
        labFrame.add(nameField);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(30, 60, 100, 30);
        labFrame.add(emailLabel);

        JTextField emailField = new JTextField();
        emailField.setBounds(150, 60, 200, 30);
        labFrame.add(emailField);

        JLabel doctorLabel = new JLabel("Specialized Doctor:");
        doctorLabel.setBounds(30, 100, 150, 30);
        labFrame.add(doctorLabel);

        String[] doctors = {"Dr. Smith (Eye)", "Dr. Johnson (Cardio)", "Dr. Lee (General)"};
        JComboBox<String> doctorComboBox = new JComboBox<>(doctors);
        doctorComboBox.setBounds(150, 100, 200, 30);
        labFrame.add(doctorComboBox);

        JLabel labTestsLabel = new JLabel("Select Lab Tests:");
        labTestsLabel.setBounds(30, 140, 150, 30);
        labFrame.add(labTestsLabel);

        JCheckBox eyeScreening = new JCheckBox("Eye Screening Test - $50");
        eyeScreening.setBounds(30, 180, 200, 30);
        labFrame.add(eyeScreening);

        JCheckBox ecgTest = new JCheckBox("ECG - $75");
        ecgTest.setBounds(30, 210, 200, 30);
        labFrame.add(ecgTest);

        JCheckBox bloodTest = new JCheckBox("Blood Test - $30");
        bloodTest.setBounds(30, 240, 200, 30);
        labFrame.add(bloodTest);

        JCheckBox bpTest = new JCheckBox("BP Test - $20");
        bpTest.setBounds(30, 270, 200, 30);
        labFrame.add(bpTest);

        JCheckBox scanSystem = new JCheckBox("Scan System - $100");
        scanSystem.setBounds(30, 300, 200, 30);
        labFrame.add(scanSystem);

        JButton calculateButton = new JButton("Calculate Bill");
        calculateButton.setBounds(150, 340, 200, 30);
        labFrame.add(calculateButton);

        labFrame.setVisible(true);

        calculateButton.addActionListener(e -> {
            String patientName = nameField.getText();
            String email = emailField.getText();

            // Input validation
            if (patientName.isEmpty() || email.isEmpty()) {
                JOptionPane.showMessageDialog(labFrame, "Please enter both Patient Name and Email.");
                return;
            }

            String specializedDoctor = (String) doctorComboBox.getSelectedItem();
            double totalBill = 0.0;
            StringBuilder selectedTests = new StringBuilder();

            if (eyeScreening.isSelected()) {
                totalBill += 50;
                selectedTests.append("Eye Screening Test, ");
            }
            if (ecgTest.isSelected()) {
                totalBill += 75;
                selectedTests.append("ECG, ");
            }
            if (bloodTest.isSelected()) {
                totalBill += 30;
                selectedTests.append("Blood Test, ");
            }
            if (bpTest.isSelected()) {
                totalBill += 20;
                selectedTests.append("BP Test, ");
            }
            if (scanSystem.isSelected()) {
                totalBill += 100;
                selectedTests.append("Scan System, ");
            }

            // Remove trailing comma and space
            if (selectedTests.length() > 0) {
                selectedTests.setLength(selectedTests.length() - 2);
            }

            // Find the patient and update the lab fees and details
            boolean patientFound = false;
            for (Patient patient : patients) {
                if (patient.name.equalsIgnoreCase(patientName) && patient.email.equalsIgnoreCase(email)) {
                    patient.labFees += totalBill; // Update lab fees
                    patient.specializedDoctor = specializedDoctor; // Store specialized doctor
                    patient.selectedLabTests = selectedTests.toString(); // Store selected lab tests
                    patientFound = true;
                    break;
                }
            }

            if (!patientFound) {
                JOptionPane.showMessageDialog(labFrame, "No matching patient found.");
                return;
            }

            StringBuilder billDetails = new StringBuilder();
            billDetails.append("Patient Name: ").append(patientName).append("\n")
                       .append("Email: ").append(email).append("\n")
                       .append("Specialized Doctor: ").append(specializedDoctor).append("\n")
                       .append("Selected Lab Tests: ").append(selectedTests).append("\n")
                       .append("Total Lab Fees: $").append(totalBill);

            JOptionPane.showMessageDialog(labFrame, billDetails.toString());
        });
    }


    private void showTotalBill() {
        JFrame billFrame = new JFrame("Total Amount");
        billFrame.setSize(400, 400);
        billFrame.setLayout(null);
        billFrame.setResizable(false);

        JLabel patientIdLabel = new JLabel("Patient ID:");
        patientIdLabel.setBounds(30, 20, 100, 30);
        billFrame.add(patientIdLabel);

        JTextField patientIdField = new JTextField();
        patientIdField.setBounds(150, 20, 200, 30);
        billFrame.add(patientIdField);

        JLabel patientNameLabel = new JLabel("Patient Name:");
        patientNameLabel.setBounds(30, 60, 100, 30);
        billFrame.add(patientNameLabel);

        JTextField patientNameField = new JTextField();
        patientNameField.setBounds(150, 60, 200, 30);
        billFrame.add(patientNameField);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(30, 100, 100, 30);
        billFrame.add(emailLabel);

        JTextField emailField = new JTextField();
        emailField.setBounds(150, 100, 200, 30);
        billFrame.add(emailField);

        JLabel pharmacyBillLabel = new JLabel("Pharmacy Bill:");
        pharmacyBillLabel.setBounds(30, 140, 100, 30);
        billFrame.add(pharmacyBillLabel);

        JTextField pharmacyBillField = new JTextField();
        pharmacyBillField.setBounds(150, 140, 200, 30);
        pharmacyBillField.setEditable(false);
        billFrame.add(pharmacyBillField);

        JLabel doctorFeeLabel = new JLabel("Doctor Fees:");
        doctorFeeLabel.setBounds(30, 180, 100, 30);
        billFrame.add(doctorFeeLabel);

        JTextField doctorFeeField = new JTextField();
        doctorFeeField.setBounds(150, 180, 200, 30);
        doctorFeeField.setEditable(false);
        billFrame.add(doctorFeeField);

        JLabel labFeeLabel = new JLabel("Lab Fees:");
        labFeeLabel.setBounds(30, 220, 100, 30);
        billFrame.add(labFeeLabel);

        JTextField labFeeField = new JTextField();
        labFeeField.setBounds(150, 220, 200, 30);
        labFeeField.setEditable(false);
        billFrame.add(labFeeField);

        JButton calculateButton = new JButton("Calculate Total");
        calculateButton.setBounds(150, 280, 150, 30);
        billFrame.add(calculateButton);

        JButton fetchFeesButton = new JButton("Fetch Fees");
        fetchFeesButton.setBounds(30, 280, 100, 30);
        billFrame.add(fetchFeesButton);

        billFrame.setVisible(true);

        fetchFeesButton.addActionListener(e -> {
            String patientId = patientIdField.getText();
            String patientName = patientNameField.getText();

            // Fetch the patient based on ID and name
            Patient patient = findPatientByIdAndName(patientId, patientName);
            if (patient != null) {
                pharmacyBillField.setText(String.valueOf(patient.pharmacyBill));
                doctorFeeField.setText(String.valueOf(patient.appointmentFees));
                labFeeField.setText(String.valueOf(patient.labFees));
            } else {
                JOptionPane.showMessageDialog(billFrame, "Patient not found.");
            }
        });

        calculateButton.addActionListener(e -> {
            try {
                double pharmacyBill = Double.parseDouble(pharmacyBillField.getText());
                double doctorFees = Double.parseDouble(doctorFeeField.getText());
                double labFees = Double.parseDouble(labFeeField.getText());

                double totalAmount = pharmacyBill + doctorFees + labFees;

                String result = String.format("Total Amount for Patient ID %s (%s): $%.2f",
                                               patientIdField.getText(),
                                               patientNameField.getText(),
                                               totalAmount);
                JOptionPane.showMessageDialog(billFrame, result);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(billFrame, "Please enter valid numeric values for the bills.");
            }
        });
    }

    // Method to find patient by ID and name
    private Patient findPatientByIdAndName(String id, String name) {
        for (Patient patient : patients) {
            if (patient.id.equals(id) && patient.name.equalsIgnoreCase(name)) {
                return patient;
            }
        }
        return null; // Not found
    }

    // Method to find patient by ID
    private Patient findPatientById(String id) {
        for (Patient patient : patients) {
            if (patient.id.equals(id)) {
                return patient;
            }
        }
        return null; // Not found
    }
    
    private void showDischargeForm() {
        JFrame dischargeFrame = new JFrame("Discharge Patient");
        dischargeFrame.setSize(400, 500);
        dischargeFrame.setLayout(null);
        dischargeFrame.setResizable(false);

        JLabel patientIdLabel = new JLabel("Patient ID:");
        patientIdLabel.setBounds(30, 20, 100, 30);
        dischargeFrame.add(patientIdLabel);

        JTextField patientIdField = new JTextField();
        patientIdField.setBounds(150, 20, 200, 30);
        dischargeFrame.add(patientIdField);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(30, 60, 100, 30);
        dischargeFrame.add(emailLabel);

        JTextField emailField = new JTextField();
        emailField.setBounds(150, 60, 200, 30);
        dischargeFrame.add(emailField);

        JButton fetchButton = new JButton("Fetch Details");
        fetchButton.setBounds(30, 100, 150, 30);
        dischargeFrame.add(fetchButton);

        JLabel detailsLabel = new JLabel("Patient Details:");
        detailsLabel.setBounds(30, 140, 150, 30);
        dischargeFrame.add(detailsLabel);

        // Create JTextArea for patient details
        JTextArea detailsArea = new JTextArea();
        detailsArea.setEditable(false);

        // Create JScrollPane and add JTextArea to it
        JScrollPane scrollPane = new JScrollPane(detailsArea);
        scrollPane.setBounds(30, 170, 320, 150);
        dischargeFrame.add(scrollPane);

        JLabel paidLabel = new JLabel("Paid:");
        paidLabel.setBounds(30, 330, 100, 30);
        dischargeFrame.add(paidLabel);

        String[] paymentOptions = {"Yes", "No"};
        JComboBox<String> paidComboBox = new JComboBox<>(paymentOptions);
        paidComboBox.setBounds(150, 330, 200, 30);
        dischargeFrame.add(paidComboBox);

        JButton dischargeButton = new JButton("Discharge");
        dischargeButton.setBounds(30, 370, 150, 30);
        dischargeFrame.add(dischargeButton);

        fetchButton.addActionListener(e -> {
            String patientId = patientIdField.getText();
            String email = emailField.getText();

            Patient foundPatient = findPatientByIdAndEmail(patientId, email);
            if (foundPatient != null) {
                StringBuilder details = new StringBuilder();
                details.append("Name: ").append(foundPatient.name).append("\n")
                       .append("Age: ").append(foundPatient.age).append("\n")
                       .append("Gender: ").append(foundPatient.gender).append("\n")
                       .append("Problem: ").append(foundPatient.problem).append("\n")
                       .append("Recommended Doctor: ").append(foundPatient.recommendedDoctor).append("\n")  // Assuming a fixed doctor for simplicity
                       .append("Doctor Fees: $").append(foundPatient.appointmentFees).append("\n")
                       .append("Medicines: Example Medicine").append(foundPatient.selectedMedicine).append("\n") // Placeholder
                       .append("Duration: Example Duration").append(foundPatient.duration).append("\n")  // Placeholder
                       .append("Pharmacy Bill: $").append(foundPatient.pharmacyBill).append("\n")
                       .append("Lab Management Specialization: ").append(foundPatient.specializedDoctor).append("\n") // Placeholder
                       .append("Lab Tests: Example Test\n").append(foundPatient.selectedLabTests).append("\n")
                       .append("Lab Bill: $").append(foundPatient.labFees).append("\n")
                       .append("Total Amount: $").append(getTotalAmount(foundPatient)).append("\n")
                       .append("Contact No: ").append(foundPatient.contact).append("\n");

                detailsArea.setText(details.toString());
            } else {
                JOptionPane.showMessageDialog(dischargeFrame, "Patient not found.");
            }
        });

        dischargeButton.addActionListener(e -> {
            String paidStatus = (String) paidComboBox.getSelectedItem();
            Patient foundPatient = findPatientByIdAndEmail(patientIdField.getText(), emailField.getText());
            if (foundPatient != null) {
                if ("Yes".equals(paidStatus)) {
                    patients.remove(foundPatient);
                    JOptionPane.showMessageDialog(dischargeFrame, "Patient discharged successfully.");
                    dischargeFrame.dispose();
                } else {
                    JOptionPane.showMessageDialog(dischargeFrame, "Please pay the bill as soon as possible.");
                }
            } else {
                JOptionPane.showMessageDialog(dischargeFrame, "Patient not found.");
            }
        });

        dischargeFrame.setVisible(true);
    }

    private double getTotalAmount(Patient patient) {
        return patient.pharmacyBill + patient.labFees + patient.appointmentFees;
    }

    private Patient findPatientByIdAndEmail(String id, String email) {
        for (Patient patient : patients) {
            if (patient.id.equals(id) && patient.email.equals(email)) {
                return patient;
            }
        }
        return null; // Not found
    }

    
    public static void main(String[] args) {
        new HospitalManagementSystem();
    }

    // Inner classes for Patient and Doctor
    class Patient {
        String id, name, dob, gender, age, problem, contact, email;
        double appointmentFees;
        double labFees, pharmacyBill;
        String recommendedDoctor;
        String selectedMedicine; // New field for the selected medicine
        String duration;
        String specializedDoctor,selectedLabTests; // Field for specialized doctor
       
        Patient(String id, String name, String dob, String gender, String age, String problem, String contact, String email) {
            this.id = id;
            this.name = name;
            this.dob = dob;
            this.gender = gender;
            this.age = age;
            this.problem = problem;
            this.contact = contact;
            this.email = email;
            this.labFees = 0.0;
            this.pharmacyBill = 0.0;
            this.appointmentFees = 0.0;
            this.recommendedDoctor = ""; 
            this.selectedMedicine = ""; // Initialize the selected medicine field
            this.duration = ""; // I
            this.specializedDoctor ="";
            this.selectedLabTests ="";
           
        }
    }

    class Doctor {
        String name, specialization, experience, availableTime, fee;

        Doctor(String name, String specialization, String experience, String availableTime, String fee) {
            this.name = name;
            this.specialization = specialization;
            this.experience = experience;
            this.availableTime = availableTime;
            this.fee = fee;
        }
    }
}