import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class ProductScreen extends JFrame {
    ArrayList<Product> product;
  public ProductScreen(ArrayList<Product> product) {
        this.product = product;

        JFrame frame = new JFrame();
        Container container = frame.getContentPane();
        container.setLayout(new GridBagLayout());

        Double[]total_value = {0.00};

        //labels
        JLabel item_name_label = new JLabel("Item Name: ");
        JLabel price_label = new JLabel("Price: ");
        JLabel quantity_label = new JLabel("Quantity: ");
        JLabel total = new JLabel("Total: ");

        //text fields
        JTextField item_name_field = new JTextField(10);
        JTextField price_field = new JTextField(10);
        JTextField quantity_field = new JTextField(10);
       // JTextField delete_row = new JTextField(10);

        JButton add_item = new JButton("Add Item");
        JButton delete = new JButton("Delete Item");


        //labels
         addComponent(0,0,1,frame,item_name_label);
         addComponent(0,1,1,frame,price_label);
         addComponent(0,2,1,frame,quantity_label);
         addComponent(0,7,1,frame,total);

         //fields
         addComponent(1,0,1,frame,item_name_field);
         addComponent(1,1,1,frame,price_field);
        addComponent(1,2,1,frame,quantity_field);
       // addComponent(2,5,1,frame,delete_row);

        //buttons
        addComponent(1,4,1,frame,add_item);
        addComponent(1,5,1,frame,delete);



        JTable table = new JTable(new AbstractTableModel() {
            @Override
            public String getColumnName(int column){
                String[]columns = {"Product Name", "Unit Price", "Stock Quantity"};
                return columns[column];
            }


            @Override
            public int getRowCount() {
                return product.size();
            }

            @Override
            public int getColumnCount() {
                return 3;
            }

            @Override
            public Object getValueAt(int rowIndex, int columnIndex) {
                if (columnIndex == 0){
                    return product.get(rowIndex).getItem_name();
                } else if (columnIndex == 1) {
                    return product.get(rowIndex).getPrice();
                }else{
                    return product.get(rowIndex).getQuantity();
                }
            }
        });

        addComponent(1,6,3,frame,new JScrollPane(table));

      ((AbstractTableModel)table.getModel()).fireTableDataChanged();

      add_item.addActionListener(new ActionListener() {
          @Override
          public void actionPerformed(ActionEvent e) {

                if(!item_name_field.getText().isEmpty() && !price_field.getText().isEmpty()  && !quantity_field.getText().isEmpty()) {
                    String ProductName = item_name_field.getText();
                    Double price = Double.parseDouble(price_field.getText());
                    int quantity = Integer.parseInt(quantity_field.getText());
                    product.add(new Product(ProductName, price, quantity));
                    ((AbstractTableModel) table.getModel()).fireTableDataChanged();

                    item_name_field.setText("");
                    price_field.setText("");
                    quantity_field.setText("");

                    total_value[0] += price*quantity;
                    total.setText("Total: " + total_value[0]);


                }else if(item_name_field.getText().isEmpty() || price_field.getText().isEmpty() || quantity_field.getText().isEmpty()){
                    JOptionPane.showMessageDialog(null,"Empty Fields");
              }

                }



      });

      delete.addActionListener(new ActionListener() {
          @Override
          public void actionPerformed(ActionEvent e) {

              for (int i = 0; i < product.size(); i++) {
                  if (table.isRowSelected(i)){
                      total_value[0] = total_value[0] - (product.get(i).getPrice()*product.get(i).getQuantity()) ;
                      total.setText("Total: " + total_value[0]);
                      product.remove(i);
                      break;


                  }else{
                      JOptionPane.showMessageDialog(null,"Row Not Selected");
                  }
              }
              ((AbstractTableModel)table.getModel()).fireTableDataChanged();


          }
      });

      frame.pack();
       // frame.setSize(500,1000);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
    }

    public static void addComponent(int gridx, int gridY, int gridwidth, JFrame frame, Component c){
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.gridx = gridx;
        constraints.gridy = gridY;
        constraints.gridwidth = gridwidth;
        constraints.insets = new Insets(2,2,2,2);
        constraints.fill = GridBagConstraints.HORIZONTAL;
        frame.add(c,constraints);


    }

}