import javax.swing.*;
import java.awt.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

 class Tokenizer {


    public static String dosyaOku(String dosyaYolu) {
        StringBuilder icerik = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(dosyaYolu))) {
            int karakter;
            while ((karakter = reader.read()) != -1) {
                icerik.append((char) karakter);
            }
        } catch (IOException e) {
            System.err.println("Dosya okuma hatası: " + e.getMessage());
        }
        return icerik.toString();
    }


    public static List<String> tokenize(String html) {
        List<String> tokenlar = new ArrayList<>();
        StringBuilder token = new StringBuilder();
        boolean etiketModu = false;

        for (int i = 0; i < html.length(); i++) {
            char c = html.charAt(i);

            if (c == '<') {
                String mevcutMetin = token.toString().trim();
                if (mevcutMetin.length() > 0) {
                    tokenlar.add(mevcutMetin);
                }
                token.setLength(0);
                token.append(c);
                etiketModu = true;
            } else if (c == '>') {
                token.append(c);
                tokenlar.add(token.toString().trim());
                token.setLength(0);
                etiketModu = false;
            } else {
                token.append(c);
            }
        }

        if (token.length() > 0) {
            tokenlar.add(token.toString().trim());
        }

        return tokenlar;
    }


    public static void arayuzOlustur(List<String> tokenlar) {
        JFrame frame = new JFrame();
        JPanel panel = new JPanel();


        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));


        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));


        Font h1Font = new Font("Arial", Font.BOLD, 20);
        Font h2Font = new Font("Arial", Font.BOLD, 18);
        Font h3Font = new Font("Arial", Font.BOLD, 16);
        Font h4Font = new Font("Arial", Font.BOLD, 14);
        Font h5Font = new Font("Arial", Font.BOLD, 12);
        Font h6Font = new Font("Arial", Font.BOLD, 10);
        Font pFont = new Font("Arial", Font.PLAIN, 14);
        Font linkFont = new Font("Arial", Font.PLAIN, 14);


        for (int i = 0; i < tokenlar.size(); i++) {
            String token = tokenlar.get(i);


            if (token.equals("<!DOCTYPE html>") ||
                    token.equals("<html>") || token.equals("</html>") ||
                    token.equals("<head>") || token.equals("</head>") ||
                    token.equals("<body>") || token.equals("</body>")) {
                continue;
            }


            else if (token.equals("<title>")) {

                String baslik = tokenlar.get(i + 1);
                frame.setTitle(baslik);
                i += 2;
            }


            else if (token.equals("<h1>")) {
                String yazi = tokenlar.get(i + 1);
                JLabel label = new JLabel(yazi);
                label.setFont(h1Font);
                panel.add(label);
                i += 2;
            } else if (token.equals("<h2>")) {
                String yazi = tokenlar.get(i + 1);
                JLabel label = new JLabel(yazi);
                label.setFont(h2Font);
                panel.add(label);
                i += 2;
            } else if (token.equals("<h3>")) {
                String yazi = tokenlar.get(i + 1);
                JLabel label = new JLabel(yazi);
                label.setFont(h3Font);
                panel.add(label);
                i += 2;
            } else if (token.equals("<h4>")) {
                String yazi = tokenlar.get(i + 1);
                JLabel label = new JLabel(yazi);
                label.setFont(h4Font);
                panel.add(label);
                i += 2;
            } else if (token.equals("<h5>")) {
                String yazi = tokenlar.get(i + 1);
                JLabel label = new JLabel(yazi);
                label.setFont(h5Font);
                panel.add(label);
                i += 2;
            } else if (token.equals("<h6>")) {
                String yazi = tokenlar.get(i + 1);
                JLabel label = new JLabel(yazi);
                label.setFont(h6Font);
                panel.add(label);
                i += 2;
            }


            else if (token.equals("<p>") || token.equals("<label>") || token.equals("<span>")) {
                String yazi = tokenlar.get(i + 1);
                JLabel label = new JLabel(yazi);
                label.setFont(pFont);
                panel.add(label);
                i += 2;
            }


            else if (token.equals("<a>")) {
                String yazi = tokenlar.get(i + 1);
                JLabel linkLabel = new JLabel("<html><u>" + yazi + "</u></html>");
                linkLabel.setFont(linkFont);
                linkLabel.setForeground(Color.BLUE);
                panel.add(linkLabel);
                i += 2;
            }

            else if (token.equals("<input>")) {
                JTextField textField = new JTextField(20);
                panel.add(textField);
            }
            else if (token.equals("<button>")) {
                String yazi = tokenlar.get(i + 1);
                JButton button = new JButton(yazi);
                panel.add(button);
                i += 2;
            }
        }


        frame.add(new JScrollPane(panel));
        frame.setSize(500, 400);
        frame.setTitle(frame.getTitle() != null ? frame.getTitle() : "varsayılan baslık");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }


    public static void main(String[] args) {
        String html = dosyaOku("ornek.html");
        List<String> tokenlar = tokenize(html);
        arayuzOlustur(tokenlar);
    }
}
