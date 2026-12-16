import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;

public class garage2 extends JFrame {
    public static int selectedCar = 1;
    private static int car_price = 1200;

    private BufferedImage firstCar;
    private BufferedImage secondCar;
    private BufferedImage backImage;
    private String message = ""; //текст под карточками

    private Rectangle firstButton = new Rectangle(160, 505, 360, 48);
    private Rectangle secondButton = new Rectangle(760, 505, 360, 48);
    private Rectangle backButton = new Rectangle(65, 625, 384, 50);

    public static int getSelectedCar() {
        return selectedCar;
    }

    public static String carFile(int number) {
        if (number == 2) return "src/car3.png";
        return "src/car.png";
    }

    static boolean chooseCar(int number) {
        if (number == 2 && !progress.secondCarBought) {
            if (!game.pay(car_price)) return false;
            progress.secondCarBought = true;
            progress.save();
        }
        selectedCar = number;
        return true;
    }

    private JPanel pole = new JPanel() {
        @Override
        public void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 42));
            g.drawString("ГАРАЖ", 65, 92);


            g.setFont(new Font("Arial", Font.BOLD, 26));
            String balanceText = "Деньги: " + game.getBalance() + " ед.";
            g.drawString(balanceText, 1215 - g.getFontMetrics().stringWidth(balanceText), 88);

            drawCar(g, 65, 1, firstCar, "Первая машина", "Базовая машина", firstButton);
            String secondInfo = "Цена: " + car_price + " ед.";
            if (progress.secondCarBought) secondInfo = "Куплена";
            drawCar(g, 665, 2, secondCar, "Вторая машина", secondInfo, secondButton);

            g.setColor(Color.WHITE);
            g.drawImage(backImage, backButton.x, backButton.y, this);
            g.setFont(new Font("Arial", Font.PLAIN, 22));
            g.drawString(message, 665, 657);
        }
    };

    private void drawCar(Graphics g, int x, int number, BufferedImage image,
                         String name, String info, Rectangle button) {
        boolean selected = selectedCar == number;

        if (selected) g.setColor(new Color(195, 234, 117));
        else g.setColor(new Color(74, 113, 150));
        g.drawRoundRect(x, 145, 550, 440, 20, 20);

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 28));
        drawCentered(g, name, x + 275, 205);
        g.drawImage(image, x + 207, 235, 135, 190, pole);

        g.setColor(new Color(187, 207, 227));
        g.setFont(new Font("Arial", Font.PLAIN, 22));
        drawCentered(g, info, x + 275, 470);

        String text = "Выбрать";
        if (selected) {
            text = "Выбрана";
            g.setColor(new Color(60, 85, 49));
        }
        else if (number == 2 && !progress.secondCarBought) {
            text = "Купить и выбрать";
            g.setColor(new Color(54, 105, 163));
        }
        else g.setColor(new Color(40, 78, 118));
        g.fillRoundRect(button.x, button.y, button.width, button.height, 12, 12);
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 22));
        drawCentered(g, text, button.x + button.width / 2, button.y + 32);
    }

    private void drawCentered(Graphics g, String text, int centerX, int y) {
        int textWidth = g.getFontMetrics().stringWidth(text);
        g.drawString(text, centerX - textWidth / 2, y);
    }

    garage2() {
        try {
            firstCar = ImageIO.read(new File(carFile(1)));
            secondCar = ImageIO.read(new File(carFile(2)));
            backImage = ImageIO.read(new File("src/mainMenu.png"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        setTitle("На грани сцепления — Гараж");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        pole.setPreferredSize(new Dimension(1280, 720));
        pole.setBackground(new Color(12, 28, 44));
        pole.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (backButton.contains(e.getPoint())) {
                    new menu();
                    dispose();
                    return;
                }
                if (firstButton.contains(e.getPoint())) {
                    chooseCar(1);
                    message = "";
                }
                else if (secondButton.contains(e.getPoint())) {
                    if (chooseCar(2)) message = "";
                    else message = "Не хватает " + (car_price - game.getBalance()) + " ед.";
                }
                pole.repaint();
            }
        });
        setContentPane(pole);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new garage2();
    }
}
