
import javax.swing.JOptionPane;


public class GUI_Musical_Lessons_Form extends javax.swing.JFrame {

    String[] levels = { "Beginner", "Intermediate", "Advanced"};
    
    double[][] lessonCosts = {
        {150, 250, 280},
        {215, 232, 280},
        {130, 185, 310}
    };
    
    String[] instruments = { "Guitar", "Piano", "Violin"};
    

    public GUI_Musical_Lessons_Form() {
        initComponents();
        PopulateMusicLevels();
        PopulateInstruments();
        setupButtonListeners();
    }    
        
    /**
     * Populates the levels combo box with available levels
     */
    private void PopulateMusicLevels() {
        for(String level : levels) {
            this.cmb_Levels.addItem(level);
        }    
    }
    
    /**
     * Populates the instruments combo box with available instruments
     */
    private void PopulateInstruments() {
        for(String instrument : instruments) {
            this.cmb_Instruments.addItem(instrument);
        }    
    }
    
    /**
     * Sets up action listeners for the buttons
     */
    private void setupButtonListeners() {
        // Submit button action listener
        jb_Submit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ProcessMusicLessons();
            }
        });
        
        // Report button action listener  
        jb_Report.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DisplayAverageReport();
            }
        });
    }
    
    /**
     * Processes the music lesson selection and displays the price
     */
    private void ProcessMusicLessons() {
        // Get selected instrument and level
        String selectedInstrument = cmb_Instruments.getSelectedItem().toString();
        String selectedLevel = cmb_Levels.getSelectedItem().toString();
        
        // Validate selection
        if (selectedInstrument == null || selectedLevel == null) {
            JOptionPane.showMessageDialog(this, "Please select both instrument and level", 
                                        "Selection Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Calculate and display price
        double price = calculateLessonPrice(selectedInstrument, selectedLevel);
        
        // Display result in message dialog
        String message = String.format("Music Lessons Price\n\nINSTRUMENT: %s\nLEVEL: %s\nLESSON PRICE: R %.0f", 
                                     selectedInstrument, selectedLevel, price);
        JOptionPane.showMessageDialog(this, message, "Lesson Price", JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * Calculates the lesson price based on instrument and level
     * @param instrument The selected instrument
     * @param level The selected level  
     * @return The lesson price
     */
    private double calculateLessonPrice(String instrument, String level) {
        // Find instrument index
        int instrumentIndex = -1;
        for (int i = 0; i < instruments.length; i++) {
            if (instruments[i].equals(instrument)) {
                instrumentIndex = i;
                break;
            }
        }
        
        // Find level index
        int levelIndex = -1;
        for (int i = 0; i < levels.length; i++) {
            if (levels[i].equals(level)) {
                levelIndex = i;
                break;
            }
        }
        
        // Return price from 2D array
        if (instrumentIndex != -1 && levelIndex != -1) {
            return lessonCosts[levelIndex][instrumentIndex];
        }
        
        return 0; // Default if not found
    }
    
    /**
     * Displays the average lesson price report for all levels
     */
    private void DisplayAverageReport() {
        StringBuilder report = new StringBuilder();
        report.append("Average Lesson Price Report\n\n");
        
        // Calculate average for each level
        for (int levelIndex = 0; levelIndex < levels.length; levelIndex++) {
            double sum = 0;
            
            // Sum all instrument prices for this level
            for (int instrumentIndex = 0; instrumentIndex < instruments.length; instrumentIndex++) {
                sum += lessonCosts[levelIndex][instrumentIndex];
            }
            
            // Calculate average
            double average = sum / instruments.length;
            report.append(String.format("Average lesson price for %s: R %.0f\n", 
                                     levels[levelIndex], average));
        }
        
        // Display report
        JOptionPane.showMessageDialog(this, report.toString(), "Average Report", 
                                    JOptionPane.INFORMATION_MESSAGE);
 
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        cmb_Instruments = new javax.swing.JComboBox<>();
        cmb_Levels = new javax.swing.JComboBox<>();
        jb_Submit = new javax.swing.JButton();
        jb_Report = new javax.swing.JButton();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        jm1_Exit = new javax.swing.JMenuItem();
        jMenu2 = new javax.swing.JMenu();
        jm2_Submit = new javax.swing.JMenuItem();
        jm3_Report = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("INSTRUMENT:");

        jLabel2.setText("LEVEL:");

        cmb_Levels.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " " }));

        jb_Submit.setText("SUBMIT");

        jb_Report.setText("REPORT");

        jMenu1.setText("File");

        jm1_Exit.setText("Exit");
        jm1_Exit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jm1_ExitActionPerformed(evt);
            }
        });
        jMenu1.add(jm1_Exit);

        jMenuBar1.add(jMenu1);

        jMenu2.setText("Tools");

        jm2_Submit.setText("Submit");
        jm2_Submit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jm2_SubmitActionPerformed(evt);
            }
        });
        jMenu2.add(jm2_Submit);

        jm3_Report.setText("Report");
        jm3_Report.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jm3_ReportActionPerformed(evt);
            }
        });
        jMenu2.add(jm3_Report);

        jMenuBar1.add(jMenu2);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(73, 73, 73)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 138, Short.MAX_VALUE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(95, 95, 95)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(cmb_Instruments, 0, 190, Short.MAX_VALUE)
                            .addComponent(cmb_Levels, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(121, 121, 121)
                        .addComponent(jb_Submit, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(62, 62, 62)
                        .addComponent(jb_Report, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(43, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(93, 93, 93)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmb_Instruments, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(102, 102, 102)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmb_Levels, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(66, 66, 66)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jb_Submit, javax.swing.GroupLayout.DEFAULT_SIZE, 47, Short.MAX_VALUE)
                    .addComponent(jb_Report, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(54, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jm1_ExitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jm1_ExitActionPerformed
        System.exit(0);
    }//GEN-LAST:event_jm1_ExitActionPerformed

    private void jm2_SubmitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jm2_SubmitActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jm2_SubmitActionPerformed

    private void jm3_ReportActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jm3_ReportActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jm3_ReportActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(GUI_Musical_Lessons_Form.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(GUI_Musical_Lessons_Form.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(GUI_Musical_Lessons_Form.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(GUI_Musical_Lessons_Form.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new GUI_Musical_Lessons_Form().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> cmb_Instruments;
    private javax.swing.JComboBox<String> cmb_Levels;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JButton jb_Report;
    private javax.swing.JButton jb_Submit;
    private javax.swing.JMenuItem jm1_Exit;
    private javax.swing.JMenuItem jm2_Submit;
    private javax.swing.JMenuItem jm3_Report;
    // End of variables declaration//GEN-END:variables
}
