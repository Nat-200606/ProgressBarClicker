import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MyFrame extends JFrame implements ActionListener {
    JLabel label;
    JButton button;
    JProgressBar bar;
    int progress = 0;
    int upgrade = 1;
    MyFrame(){
        ImageIcon unpressed = new  ImageIcon("C:\\Users\\natal\\Downloads\\Projetos\\Java\\ProgressBarClicker\\button.png");
        ImageIcon pressed = new  ImageIcon("C:\\Users\\natal\\Downloads\\Projetos\\Java\\ProgressBarClicker\\button_pressed.png");
        Font fonte = new Font("MV Boli", Font.PLAIN, 30);

        this.setSize(640,440);
        this.setLocation(300,200);
        this.setTitle("Clicker");
        this.setLayout(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.getContentPane().setBackground(Color.DARK_GRAY);
        this.setResizable(false);

        label = new JLabel("Keep going!");
        label.setBounds(210,40,260,50);
        label.setFont(fonte);
        label.setForeground(Color.GREEN);
        label.setVisible(false);

        button = new JButton("Click me!");
        button.setIcon(unpressed);
        button.setPressedIcon(pressed);
        button.setBounds(190,170,260,115);
        button.setBackground(null);
        button.setHorizontalTextPosition(SwingConstants.CENTER);
        button.setFocusable(false);
        button.setBorder(null);
        button.setFont(fonte);
        button.setContentAreaFilled(false);
        button.addActionListener(this);

        bar = new JProgressBar(0,100);
        bar.setValue(0);
        bar.setFont(fonte);
        bar.setBounds(20,100,580,50);
        bar.setStringPainted(true);
        bar.setForeground(Color.GREEN);

        this.add(button);
        this.add(bar);
        this.add(label);
        this.setVisible(true);


    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==button){
            progress = progress + upgrade;
            bar.setValue(progress);
        }
        if (bar.getPercentComplete()==0.1){
            label.setVisible(true);
            upgrade = 5;
        }
        if (bar.getPercentComplete()==1){
            bar.setString("Wow, u really have a loot of free time");
        }
    }
}
