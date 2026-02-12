
package com.mycompany.efpacientes.Vista;
import com.mycompany.efpacientes.Pacientes;
import com.mycompany.efpacientes.PacientesJpaController;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;


public class vista_pacientes extends javax.swing.JFrame implements ActionListener{

   
    public vista_pacientes() {
        initComponents();
        btnGuardar.addActionListener(this);
        btnsalir.addActionListener(this);
        jmenuGuardar.addActionListener(this);
        jmenu.addActionListener(this);
        this.Consultar();
        this.llenarCombo();
        
       
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtnombre = new javax.swing.JTextField();
        txtdireccion = new javax.swing.JTextField();
        txttelefono = new javax.swing.JTextField();
        btnsalir = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();
        jcombo = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabla = new javax.swing.JTable();
        jMenuBar1 = new javax.swing.JMenuBar();
        jmenu = new javax.swing.JMenu();
        jmenuGuardar = new javax.swing.JMenuItem();
        jmenuSalir = new javax.swing.JMenu();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("Pacientes"));
        jPanel1.setLayout(null);

        jLabel2.setText("NOMBRE:");
        jPanel1.add(jLabel2);
        jLabel2.setBounds(50, 30, 90, 17);

        jLabel3.setText("DIRECCION:");
        jPanel1.add(jLabel3);
        jLabel3.setBounds(50, 60, 110, 17);

        jLabel4.setText("TELEFONO:");
        jPanel1.add(jLabel4);
        jLabel4.setBounds(50, 90, 110, 17);
        jPanel1.add(txtnombre);
        txtnombre.setBounds(140, 30, 220, 23);
        jPanel1.add(txtdireccion);
        txtdireccion.setBounds(140, 60, 220, 23);
        jPanel1.add(txttelefono);
        txttelefono.setBounds(140, 90, 220, 23);

        btnsalir.setText("Salir");
        jPanel1.add(btnsalir);
        btnsalir.setBounds(380, 60, 78, 23);

        btnGuardar.setText("Guardar");
        jPanel1.add(btnGuardar);
        btnGuardar.setBounds(380, 30, 77, 23);

        jPanel1.add(jcombo);
        jcombo.setBounds(182, 120, 180, 23);

        getContentPane().add(jPanel1);
        jPanel1.setBounds(20, 30, 500, 150);

        jLabel1.setText("HOSPITAL UNIVERSIDAD");
        getContentPane().add(jLabel1);
        jLabel1.setBounds(180, 10, 220, 17);

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder("Vista"));
        jPanel2.setLayout(null);

        tabla.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(tabla);

        jPanel2.add(jScrollPane1);
        jScrollPane1.setBounds(10, 20, 470, 200);

        getContentPane().add(jPanel2);
        jPanel2.setBounds(20, 180, 500, 240);

        jmenu.setText("Menu");
        jmenu.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jmenuMouseClicked(evt);
            }
        });

        jmenuGuardar.setText("Guardar");
        jmenu.add(jmenuGuardar);

        jMenuBar1.add(jmenu);

        jmenuSalir.setText("Salir");
        jMenuBar1.add(jmenuSalir);

        setJMenuBar(jMenuBar1);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jmenuMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jmenuMouseClicked
        // TODO add your handling code here:
        
    }//GEN-LAST:event_jmenuMouseClicked

   
  

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnsalir;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JComboBox<String> jcombo;
    private javax.swing.JMenu jmenu;
    private javax.swing.JMenuItem jmenuGuardar;
    private javax.swing.JMenu jmenuSalir;
    private javax.swing.JTable tabla;
    private javax.swing.JTextField txtdireccion;
    private javax.swing.JTextField txtnombre;
    private javax.swing.JTextField txttelefono;
    // End of variables declaration//GEN-END:variables

    @Override
    public void actionPerformed(ActionEvent e) {
            if(e.getSource()== btnGuardar || e.getSource() == jmenuGuardar)
            {
                
                Pacientes paciente = new Pacientes();
                paciente.setNombre(txtnombre.getText().toString());
                paciente.setDireccion(txtdireccion.getText().toString());
                paciente.setTelefono(txttelefono.getText().toString());
                  
                PacientesJpaController controlador = new PacientesJpaController();
                try
                {
                   controlador.create(paciente);
                   System.out.println("Paciente creado con exito");
                   this.limpiar();
                   JOptionPane.showMessageDialog(null, "Registro guardado exitosamente");
                
                    
                }
                catch(Exception ex)
                {
                    System.out.println("error al registrar el paciente en la base de datos"+ex.getMessage());
                }
                            
                
            }
        
            if(e.getSource()==btnsalir)
            {
               System.exit(0);
            }
        
            
          }
    
    public void limpiar()
    {
        txtnombre.setText("");
        txtdireccion.setText("");
        txttelefono.setText("");
    }
    public void Consultar()
    {
        PacientesJpaController controlador = new PacientesJpaController();
        DefaultTableModel model = new DefaultTableModel();
        model.setRowCount(0);
        String[] columnas = {"ID", "Nombre", "Direccion", "Telefono"};
        model.setColumnIdentifiers(columnas);
        
         try {
             List<Pacientes> lista = controlador.findPacientesEntities();
             
            for (Pacientes paciente : lista) {
                Object[] fila = {
                    paciente.getId(),
                    paciente.getNombre(),
                    paciente.getDireccion(),
                    paciente.getTelefono()
                    
                };
                model.addRow(fila);
            }
            tabla.setModel(model);

//               lista.forEach(paciente->model.addRow(new Object[]{
//                   paciente.getId(),
//                   paciente.getNombre(),
//                   paciente.getDireccion(),
//                   paciente.getTelefono()
//               }));
//               tabla.setModel(model);
               
            
         }catch(Exception ex)
         {
             System.out.println("Error al realizar la consulta"+ex.getMessage());
         }
        
    
    }
    
    public void llenarCombo(){
        PacientesJpaController controlador = new PacientesJpaController();
         List<Pacientes> lista = controlador.findPacientesEntities();
         for(Pacientes paciente : lista){
             jcombo.addItem(paciente.getNombre());
         }
         
    }
}
