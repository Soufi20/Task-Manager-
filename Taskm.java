import com.toedter.calendar.JDateChooser;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.Color;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.File;
import javax.swing.table.TableColumn;
import javax.swing.JFileChooser;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.text.TableView;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Collections;
import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.util.Properties;
import javax.swing.JOptionPane;


/*
SOUFI Oussama
CHOUGUI Kheir eddine
*/
public class Taskm extends javax.swing.JFrame {
  
    private int statistic=0;//count number of finish task
    private int tas=0;//count number of task in table

    private DefaultTableModel tableModel;
private String use;//contain username
private String passw;//password
 private JDateChooser jDateChoose1; 
    public Taskm(String use,String passw) {
        this.use=use;
                                     //constructor of taskm class
        this.passw=passw;
        initComponents();
        Tableactionevent event = new Tableactionevent() {
            @Override
            //methode manage buuton edit
            public void onEdit(int row) {
    if (table.isEditing()) {
        table.getCellEditor().stopCellEditing();
    }

   JDateChooser jDateChooser = new JDateChooser();
    String newName = JOptionPane.showInputDialog(table, "Enter new Name:");
    JOptionPane.showMessageDialog(table, jDateChooser, "Choose new Date", JOptionPane.PLAIN_MESSAGE);
    String newDate = String.valueOf(((JTextField) jDateChooser.getDateEditor().getUiComponent()).getText());
    String newDescription = JOptionPane.showInputDialog(table, "Enter new Description:");
   
    DefaultTableModel model = (DefaultTableModel) table.getModel();
if(!newName.isEmpty()){
    model.setValueAt(newName, row, 0);
}if(!newDate.isEmpty()){
     model.setValueAt(newDate, row, 1); 
}if(!newDescription.isEmpty()){
     model.setValueAt(newDescription, row, 2);
}
   // save(newName,newDate,newDescription);
}


          @Override
public void onDelete(int row) {
    if (table.isEditing()) {
        table.getCellEditor().stopCellEditing();
    }
    DefaultTableModel model = (DefaultTableModel) table.getModel();
    String name;
    int notFound = 0;

    try {
        Class.forName("com.mysql.cj.jdbc.Driver");

        String url = "jdbc:mysql://localhost:3306/miniprojet";
        String user = "root";
        String pass = "";

        Connection con = DriverManager.getConnection(url, user, pass);
        Statement st = con.createStatement();

        name = model.getValueAt(row, 0).toString();
        System.out.println(name);

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(new JFrame(), "ID is required", "Dialog", JOptionPane.ERROR_MESSAGE);
        } else {
          String sql = "SELECT * FROM " + use + " WHERE name = '" + name + "'";

            ResultSet rs = st.executeQuery(sql);

            if (rs.next()) {
                notFound = 1;
               String sql2 = "DELETE FROM " + use + " WHERE name = '" + name + "'";

                st.executeUpdate(sql2);
            }

            // Close ResultSet, Statement, and Connection in a proper order
            rs.close();
            st.close();
            con.close();

            if (notFound == 0) {
                JOptionPane.showMessageDialog(new JFrame(), "Invalid ID", "Dialog", JOptionPane.ERROR_MESSAGE);
            }
        }
    } catch (Exception e) {
        System.out.println("Error " + e.getMessage());
    }
}


            @Override
           public void terminer(int row) {
    if (table.isEditing()) {
        table.getCellEditor().stopCellEditing();
    }
    statistic++;

    DefaultTableModel model = (DefaultTableModel) table.getModel();
    String name;
    int notFound = 0;

    try {
        Class.forName("com.mysql.cj.jdbc.Driver");

        String url = "jdbc:mysql://localhost:3306/miniprojet";
        String user = "root";
        String pass = "";

        Connection con = DriverManager.getConnection(url, user, pass);
        Statement st = con.createStatement();

        name = model.getValueAt(row, 0).toString();
        System.out.println(name);

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(new JFrame(), "ID is required", "Dialog", JOptionPane.ERROR_MESSAGE);
        } else {
            // Check if the task exists in the user's table
           String checkSql = "SELECT * FROM " + use + " WHERE name = '" + name + "'";

            ResultSet rsCheck = st.executeQuery(checkSql);

            while (rsCheck.next()) {
                notFound = 1;

                // Move the task to the history table
                String insertHistorySql = "INSERT INTO history (name, date, description) "
                        + "SELECT name, date, description FROM " + use + " WHERE name = '" + name + "'";

                st.executeUpdate(insertHistorySql);

                // Delete the task from the user's table
                String deleteSql = "DELETE FROM " + use + " WHERE name = '" + name + "'";
                st.executeUpdate(deleteSql);

                JOptionPane.showMessageDialog(new JFrame(), "Task moved to history", "Dialog", JOptionPane.INFORMATION_MESSAGE);
            }

            // Close ResultSet, Statement, and Connection in a proper order
            rsCheck.close();
            st.close();
            con.close();

            if (notFound == 0) {
                JOptionPane.showMessageDialog(new JFrame(), "Invalid ID", "Dialog", JOptionPane.ERROR_MESSAGE);
            }
        }
    } catch (Exception e) {
        System.out.println("Error " + e.getMessage());
    }
}

        };
        table.getColumnModel().getColumn(3).setCellRenderer(new Tableactionrender());
        table.getColumnModel().getColumn(3).setCellEditor(new Tableeditor(event));
        tableModel = (DefaultTableModel) table.getModel();
       // loadDataToTable();
       

        
    }

    /* private void loadDataToTable() {
        try {
            
            Path filePath = Path.of("tet.txt");
            Files.lines(filePath).forEach(line -> {
                Vector<Object> row = new Vector<>();
                String[] columns = line.split(",");
                for (String column : columns) {
                    row.add(column);
                }
                tableModel.addRow(row);
            });
        } catch (IOException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error loading data from file", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
*/

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton1 = new RoundJButton("Click me");
        jTextField1 = new RoundJTextField(15);
        jScrollPane1 = new javax.swing.JScrollPane();
        table = new javax.swing.JTable();
        jButton3 = new RoundJButton("Click me");
        jimport = new RoundJButton("Click me");
        jexport = new RoundJButton("Click me");
        jsort = new RoundJButton("Click me");
        jshear = new RoundJButton("Click me");
        jnotify = new RoundJButton("Click me");
        jloug = new RoundJButton("Click me");
        HISTORY = new RoundJButton("Click me");
        PERCENTAGE = new RoundJButton("Click me");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jButton1.setBackground(new java.awt.Color(0, 204, 51));
        jButton1.setText("Creat");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jTextField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField1ActionPerformed(evt);
            }
        });

        table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "NAME", "DATE", "DESCRIPTION", "ACTION"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        table.setRowHeight(40);
        table.setSelectionBackground(new java.awt.Color(19, 200, 126));
        jScrollPane1.setViewportView(table);

        jButton3.setBackground(new java.awt.Color(102, 204, 255));
        jButton3.setText("Search");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jimport.setBackground(new java.awt.Color(255, 153, 102));
        jimport.setText("Import");
        jimport.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jimportActionPerformed(evt);
            }
        });

        jexport.setBackground(new java.awt.Color(102, 102, 255));
        jexport.setText("Export");
        jexport.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jexportActionPerformed(evt);
            }
        });

        jsort.setBackground(new java.awt.Color(102, 255, 102));
        jsort.setText("SORT");
        jsort.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jsortActionPerformed(evt);
            }
        });

        jshear.setBackground(new java.awt.Color(255, 102, 102));
        jshear.setText("SHEARE");
        jshear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jshearActionPerformed(evt);
            }
        });

        jnotify.setBackground(new java.awt.Color(102, 153, 255));
        jnotify.setText("NOTIFY");
        jnotify.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jnotifyActionPerformed(evt);
            }
        });

        jloug.setBackground(new java.awt.Color(255, 0, 0));
        jloug.setText("LOG OUT");
        jloug.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jlougActionPerformed(evt);
            }
        });

        HISTORY.setBackground(new java.awt.Color(255, 153, 204));
        HISTORY.setText("HISTORY");
        HISTORY.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                HISTORYActionPerformed(evt);
            }
        });

        PERCENTAGE.setBackground(new java.awt.Color(204, 204, 255));
        PERCENTAGE.setText("PERCENTAGE");
        PERCENTAGE.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PERCENTAGEActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(PERCENTAGE)
                    .addComponent(HISTORY)
                    .addComponent(jnotify)
                    .addComponent(jshear)
                    .addComponent(jimport)
                    .addComponent(jButton1)
                    .addComponent(jexport)
                    .addComponent(jloug)
                    .addComponent(jsort))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton3)
                        .addGap(18, 18, 18)
                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(28, 28, 28))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 737, Short.MAX_VALUE)
                        .addContainerGap())))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton3)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(8, 8, 8)
                        .addComponent(jButton1)
                        .addGap(18, 18, 18)
                        .addComponent(jimport)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jexport)
                        .addGap(12, 12, 12)
                        .addComponent(jshear)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jsort)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jnotify)
                        .addGap(13, 13, 13)
                        .addComponent(HISTORY)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(PERCENTAGE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jloug)
                        .addGap(0, 116, Short.MAX_VALUE))))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        InputFrame inputFrame = new InputFrame();
        inputFrame.setTaskmReference(this);
        inputFrame.setVisible(true);
        
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        String searchText = jTextField1.getText().trim();
        int x=0;
    if (searchText.isEmpty()) {
        return;
    }
    for (int row = 0; row < tableModel.getRowCount(); row++) {
        Object valueAtColumn0 = tableModel.getValueAt(row, 0);
        Object valueAtColumn1 = tableModel.getValueAt(row, 1);
        Object valueAtColumn2 = tableModel.getValueAt(row, 2);
        

        if (valueAtColumn0 != null && valueAtColumn0.toString().equalsIgnoreCase(searchText)) {
            String taskDetails = String.format("Name: %s\nDate: %s\nDescription: %s",
                    tableModel.getValueAt(row, 0),
                    tableModel.getValueAt(row, 1),
                    tableModel.getValueAt(row, 2));

            JOptionPane.showMessageDialog(this, taskDetails, "Task Details", JOptionPane.INFORMATION_MESSAGE);
         x=1;
        }
        else if(valueAtColumn1 != null && valueAtColumn1.toString().equalsIgnoreCase(searchText)){
            String taskDetails = String.format("Name: %s\nDate: %s\nDescription: %s",
                    tableModel.getValueAt(row, 0),
                    tableModel.getValueAt(row, 1),
                    tableModel.getValueAt(row, 2));

            JOptionPane.showMessageDialog(this, taskDetails, "Task Details", JOptionPane.INFORMATION_MESSAGE);
         x=1;
        }
        else if(valueAtColumn2 != null && valueAtColumn2.toString().equalsIgnoreCase(searchText)){
            String taskDetails = String.format("Name: %s\nDate: %s\nDescription: %s",
                    tableModel.getValueAt(row, 0),
                    tableModel.getValueAt(row, 1),
                    tableModel.getValueAt(row, 2));

            JOptionPane.showMessageDialog(this, taskDetails, "Task Details", JOptionPane.INFORMATION_MESSAGE);
         x=1;
        }
    }

    if(x==0){
        JOptionPane.showMessageDialog(this, "Task not found", "Not Found", JOptionPane.WARNING_MESSAGE);
    }else{
        JOptionPane.showMessageDialog(this, "Thats all  ", " Found", JOptionPane.WARNING_MESSAGE);
        
    }
    
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jimportActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jimportActionPerformed
      

    try {
        Class.forName("com.mysql.cj.jdbc.Driver");

        String url = "jdbc:mysql://localhost:3306/miniprojet";
        String user = "root";
        String pass = "";

        Connection con = DriverManager.getConnection(url, user, pass);
        Statement st = con.createStatement();

        String query = "SELECT * FROM " +use ;
        ResultSet resultSet = st.executeQuery(query);

        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);

        while (resultSet.next()) {
            tas++;
            String column1 = resultSet.getString("name");
            String column2 = resultSet.getString("date");
            String column3 = resultSet.getString("description");

            Object[] row = {column1, column2, column3};
            model.addRow(row);
        }

        JOptionPane.showMessageDialog(this, "Data imported from MySQL database (" + use + ")");

       
        st.close();
        con.close();

    } catch (ClassNotFoundException | SQLException ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(null, "Error importing data from database", "Error", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_jimportActionPerformed

    private void jexportActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jexportActionPerformed
      
     String query;
     

    try {
        Class.forName("com.mysql.cj.jdbc.Driver");

        String url = "jdbc:mysql://localhost:3306/miniprojet";
        String user = "root";
        String pass = "";

        Connection con = DriverManager.getConnection(url, user, pass);
        Statement st = con.createStatement();

        for (int row = 0; row < tableModel.getRowCount(); row++) {
            String column1 = tableModel.getValueAt(row, 0).toString();
            String column2 = tableModel.getValueAt(row, 1).toString();
            String column3 = tableModel.getValueAt(row, 2).toString();

           query = "INSERT INTO " + use + " (name, date, description) "
                + "VALUES ('" + column1 + "','" + column2 + "','" + column3 + "')";


            st.executeUpdate(query);
        }

        JOptionPane.showMessageDialog(this, "Data exported to MySQL database (" + use+ ")");

       
        st.close();
        con.close();

    } catch (ClassNotFoundException | SQLException ex) {
        Logger.getLogger(Taskm.class.getName()).log(Level.SEVERE, null, ex);
        JOptionPane.showMessageDialog(null, "Error exporting data to database", "Error", JOptionPane.ERROR_MESSAGE);
    }
        
        // TODO add your handling code here:
    }//GEN-LAST:event_jexportActionPerformed

    private void jsortActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jsortActionPerformed
       
String sortas = JOptionPane.showInputDialog(this, "SORT AS");
if(sortas.equals("name")){
  sortTableModel(0);  
}
else if(sortas.equals("date")){
    sortTableModel(1);
}
else if (sortas.equals("description")){
    sortTableModel(2);
}
   
   
}

private void sortTableModel(int columnIndex) {
    
    Vector<Vector<Object>> data = new Vector<>();
    for (int row = 0; row < tableModel.getRowCount(); row++) {
        Vector<Object> rowData = new Vector<>();
        for (int col = 0; col < tableModel.getColumnCount(); col++) {
            rowData.add(tableModel.getValueAt(row, col));
        }
        data.add(rowData);
    }

    // Sort the data based on the specified column index
    Collections.sort(data, (row1, row2) -> {
        String value1 = row1.get(columnIndex).toString();
        String value2 = row2.get(columnIndex).toString();
        return value1.compareToIgnoreCase(value2);
    });

    
    tableModel.setRowCount(0);

  
    for (Vector<Object> rowData : data) {
        tableModel.addRow(rowData);
    }
    }//GEN-LAST:event_jsortActionPerformed

    private void jshearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jshearActionPerformed
      
    String taskn = JOptionPane.showInputDialog(this, "Enter the name of the task to share:");

    if ( taskn.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Task name cannot be empty", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

   
    int rowIndex = index(taskn);

    if (rowIndex == -1) {
        JOptionPane.showMessageDialog(this, "Task not found", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

   
    String date = tableModel.getValueAt(rowIndex, 1).toString();
    String description = tableModel.getValueAt(rowIndex, 2).toString();

    
    String user = JOptionPane.showInputDialog(this, "Enter the username to share the task with:");

    if (user.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Username cannot be empty", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    
    addtask(taskn, date, description, user);

    

    JOptionPane.showMessageDialog(this, "Task shared successfully with " + user);
}

private void addtask(String taskn, String date, String description, String usere) {
    try {
        Class.forName("com.mysql.cj.jdbc.Driver");

        String url = "jdbc:mysql://localhost:3306/miniprojet";
        String user = "root";
        String pass = "";

        Connection con = DriverManager.getConnection(url, user, pass);

       
        String sql = "INSERT INTO " + usere + " (name, date, description) VALUES (?, ?, ?)";

        try (PreparedStatement preparedStatement = con.prepareStatement(sql)) {
            
            preparedStatement.setString(1, taskn);
            preparedStatement.setString(2, date);
            preparedStatement.setString(3, description);

            
            preparedStatement.executeUpdate();
        }

        
        con.close();
    } catch (ClassNotFoundException | SQLException ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(null, "Error sharing task", "Error", JOptionPane.ERROR_MESSAGE);
    }
}

private int index(String taskName) {
    for (int row = 0; row < tableModel.getRowCount(); row++) {
        String currentTaskName = tableModel.getValueAt(row, 0).toString();
        if (currentTaskName.equals(taskName)) {
            return row;
        }
    }
    return -1; // Task not found

    }//GEN-LAST:event_jshearActionPerformed

    private void jnotifyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jnotifyActionPerformed
         String taskName = JOptionPane.showInputDialog(this, "Enter the name of the task to notify:");

        if (taskName == null || taskName.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Task name cannot be empty", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        
        int rowIndex = index(taskName);

        if (rowIndex == -1) {
            JOptionPane.showMessageDialog(this, "Task not found", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

      
        String taskDate = tableModel.getValueAt(rowIndex, 1).toString();
        String taskDescription = tableModel.getValueAt(rowIndex, 2).toString();

       
        String recipientEmail = JOptionPane.showInputDialog(this, "Enter the recipient's email:");

        if (recipientEmail == null || recipientEmail.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Email cannot be empty", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        
        sendEmailNotification(recipientEmail, taskName, taskDate, taskDescription);

        JOptionPane.showMessageDialog(this, "Notification sent successfully to " + recipientEmail);
    }

    private void sendEmailNotification(String recipientEmail, String taskName, String taskDate, String taskDescription) {
        
        String host = "smtp.gmail.com";
        String port = "587";
        String username = "taskmanager84@gmail.com"; 
        String password = "bjwm jlla zfgg wvqi "; 

        // Sender's email address
        String fromEmail = "taskmanager84@gmail.com";

        
        Properties properties = new Properties();
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.starttls.enable", "true");
        properties.put("mail.smtp.host", host);
        properties.put("mail.smtp.port", port);

       
        Session session = Session.getInstance(properties, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, password);
            }
        });

        try {
            
            MimeMessage message = new MimeMessage(session);

            
            message.setFrom(new InternetAddress(fromEmail));

           
            message.addRecipient(Message.RecipientType.TO, new InternetAddress(recipientEmail));

           
            message.setSubject("Task Notification");

           
            String emailContent = String.format("Task Name: %s\nTask Date: %s\nTask Description: %s",
                    taskName, taskDate, taskDescription);
            message.setText(emailContent);

          
            Transport.send(message);

        } catch (MessagingException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error sending email notification", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_jnotifyActionPerformed

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1ActionPerformed

    private void jlougActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jlougActionPerformed
       dispose();
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Login().setVisible(true);
            }
        });
    }//GEN-LAST:event_jlougActionPerformed

    private void HISTORYActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_HISTORYActionPerformed
          java.awt.EventQueue.invokeLater(new Runnable() {
        public void run() {
            Historique historiqueFrame = new Historique();
            historiqueFrame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
            historiqueFrame.setVisible(true);
        }
    });
    }//GEN-LAST:event_HISTORYActionPerformed

    private void PERCENTAGEActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PERCENTAGEActionPerformed
 
        EventQueue.invokeLater(() -> {
            JFrame f = new JFrame();
            //f.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            System.out.println(statistic);
            System.out.println(tas);
            f.getContentPane().add(new CircularProgressTest(statistic,tas).makeUI());
            f.setSize(400, 200);
            f.setLocationRelativeTo(null);
            f.setVisible(true);
            
        });
            // TODO add your handling code here:
    }//GEN-LAST:event_PERCENTAGEActionPerformed
 private void setupActions() {
        // You can add additional setup actions here
    }

    public void addRowToTable(String column1, String column2, String column3) {
    Vector<Object> row = new Vector<>();
    row.add(column1);
    row.add(column2);
    row.add(column3);
    tableModel.addRow(row);

    // Save the data to the file
   /* try (BufferedWriter writer = new BufferedWriter(new FileWriter("tet.txt", true))) {
        writer.write(column1 + "," + column2 + "," + column3);
        writer.newLine();
    } catch (IOException ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(null, "Error saving data to file", "Error", JOptionPane.ERROR_MESSAGE);
    }
*/

    }
   public void save(String column1, String column2, String column3){
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("tet.txt", true))) {
        writer.write(column1 + "," + column2 + "," + column3);
        writer.newLine();
    } catch (IOException ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(null, "Error saving data to file", "Error", JOptionPane.ERROR_MESSAGE);
    }
    }



   
    /**
     * @param args the command line arguments
     */
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton HISTORY;
    private javax.swing.JButton PERCENTAGE;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JButton jexport;
    private javax.swing.JButton jimport;
    private javax.swing.JButton jloug;
    private javax.swing.JButton jnotify;
    private javax.swing.JButton jshear;
    private javax.swing.JButton jsort;
    private javax.swing.JTable table;
    // End of variables declaration//GEN-END:variables

}