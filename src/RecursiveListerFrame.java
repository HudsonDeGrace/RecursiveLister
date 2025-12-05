import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;

public class RecursiveListerFrame extends JFrame {
    JPanel MainPnl, TitlePnl, DisplayPnl, BtnPnl;
    JTextArea txtArea;
    JScrollPane scroller;
    JLabel TitleLbl;
    JButton StartBtn, QuitBtn;

    JFileChooser chooser = new JFileChooser();

    RecursiveListerFrame() {
        super("Recursive File Lister");

        MainPnl = new JPanel();
        MainPnl.setLayout(new BorderLayout(50,50));
        add(MainPnl);
        createBtnPnl();
        createTitlePnl();
        createDisplayPnl();


        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(750, 600);
        setVisible(true);
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
    }

    public static void main(String[] args) {
        new RecursiveListerFrame();
    }

    private void createBtnPnl() {
        BtnPnl = new JPanel();
        BtnPnl.setLayout(new GridLayout(1, 2));
        StartBtn = new JButton("Start");
        QuitBtn = new JButton("Quit");
        BtnPnl.add(StartBtn);
        BtnPnl.add(QuitBtn);
        QuitBtn.addActionListener(_ -> System.exit(0));
        StartBtn.addActionListener(_ -> start());
        MainPnl.add(BtnPnl, BorderLayout.SOUTH);
    }

    private void start(){
        txtArea.setText("");
        if(chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            listFiles(chooser.getSelectedFile(), 0);
        }
    }

    private void listFiles(File directory, int layers) {
        File[] files = directory.listFiles();
        if (files != null) {
            for (File file : files) {
                String indent = "   ".repeat(Math.max(0, layers));
                String string = file.toString();
                string = indent + string;
                if (file.isDirectory()) {
                    txtArea.append(string + "\n");
                    listFiles(file, layers + 1);
                }else{
                    txtArea.append(string + "\n");
                }
            }
        }else{
            txtArea.append("Directory is empty\n");
        }

    }

    private void createDisplayPnl() {
        DisplayPnl = new JPanel();
        txtArea = new JTextArea(20, 75);
        txtArea.setEditable(false);
        txtArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        scroller = new JScrollPane(txtArea);
        DisplayPnl.add(scroller);
        MainPnl.add(DisplayPnl, BorderLayout.CENTER);
    }

    private void createTitlePnl() {
        TitlePnl = new JPanel();
        TitleLbl = new JLabel("Recursive Lister");
        TitleLbl.setFont(new Font(Font.MONOSPACED, Font.BOLD, 30));
        TitlePnl.add(TitleLbl);
        MainPnl.add(TitlePnl, BorderLayout.NORTH);
    }
}
