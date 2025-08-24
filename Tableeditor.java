/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.awt.Component;
import javax.swing.DefaultCellEditor;
import javax.swing.JCheckBox;
import javax.swing.JTable;
import javax.swing.JTextField;
/**
 *
 * @author My Pc
 /*
SOUFI Oussama
CHOUGUI Kheir eddine
*/
public class Tableeditor extends DefaultCellEditor {

    private Tableactionevent event;

    public Tableeditor(Tableactionevent event) {
        super(new JCheckBox());
        this.event = event;
    }

     public Component getTableCellEditorComponent(JTable jtable, Object o, boolean bln, int row, int column) {
        Panelaction action = new Panelaction();
        action.initEvent(event, row);
        action.setBackground(jtable.getSelectionBackground());
        return action;
     }
    
}
