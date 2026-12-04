package utils;

import java.time.LocalDateTime;
import java.util.Map;

import javax.swing.*;

public class Interface extends JFrame {

    JPanel pannel;
    JLabel jLabel1, jLabel2, jLabel3;

    public Interface() {

        // Create the panel
        pannel = new JPanel();

        // Set frame size
        setSize(100, 200);

       

        // Add labels to panel
        pannel.add(jLabel1);
        pannel.add(jLabel2);
        pannel.add(jLabel3);

        // Add panel to frame
        add(pannel);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    public void createLabels(Map<String, LocalDateTime> dosingdayMap) {
        for (String elt : dosingdayMap.keySet()) {
            JLabel label = new JLabel(elt + " : " + dosingdayMap.get(elt));
            pannel.add(label);
        }
        // Refresh the panel to show the new labels
        pannel.revalidate();
        pannel.repaint();
    }

   
}
