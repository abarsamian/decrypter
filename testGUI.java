package cop2805;

import javax.swing.*;
import java.awt.*;
import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class testGUI extends JFrame {

    public JButton selectFile;
    public JButton decipher;
    public JTextArea firstText;
    public JTextArea secondText;

    public testGUI() {
    	JFrame.setDefaultLookAndFeelDecorated(true);
        setTitle("Secret Agent Messaging Platform");
        setSize(600, 300);
        
        
        selectFile = new JButton("Select File");
        decipher = new JButton("Decipher");
        firstText = new JTextArea();
        secondText = new JTextArea();
        
        
        //left panel
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new GridLayout(2, 1));
        leftPanel.add(selectFile);
        leftPanel.add(decipher);
        leftPanel.setPreferredSize(new Dimension(150, 100));
        
        //right panel
        
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new GridLayout(2, 1));
        rightPanel.add(firstText);
        rightPanel.add(secondText);
        
      



        setLayout(new BorderLayout());
        add(leftPanel, BorderLayout.WEST);
        add(rightPanel, BorderLayout.CENTER); 
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new testGUI().setVisible(true);
        });
    }
}






/*try {
//connection
Socket socket = new Socket("127.0.0.1", 1234);

PrintWriter pr = new PrintWriter(
	new OutputStreamWriter(socket.getOutputStream()));
pr.println("test");
pr.flush();

//input from server
BufferedReader br = new BufferedReader(
	new InputStreamReader(socket.getInputStream()));

String response = br.readLine();
//testing response
System.out.println(response);


socket.close();
pr.close();

} catch (UnknownHostException e) {
e.printStackTrace();

} catch (IOException e) {
e.printStackTrace();
}
}
*/
