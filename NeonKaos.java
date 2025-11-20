import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;

public class NeonKaos extends JPanel implements ActionListener, MouseMotionListener, KeyListener {

    // Oyun Ayarları
    private final int WIDTH = 800;
    private final int HEIGHT = 600;
    private final int PLAYER_SIZE = 20;
    private Timer timer;
    private Random random;

    // Oyun Durumu
    private boolean isRunning = false;
    private boolean isGameOver = false;
    private int score = 0;
    private int difficultyLevel = 1;

    // Oyuncu
    private int playerX = WIDTH / 2;
    private int playerY = HEIGHT / 2;

    // Düşmanlar (Kaos Topları)
    private ArrayList<Enemy> enemies;
    
    // Renkler ve Efektler
    private Color backgroundColor = Color.BLACK;
    private int flashCounter = 0;

    public NeonKaos() {
        this.setPreferredSize(new Dimension(WIDTH, HEIGHT));
        this.setBackground(Color.BLACK);
        this.setFocusable(true);
        this.addMouseMotionListener(this);
        this.addKeyListener(this); // Yeniden başlatma için

        random = new Random();
        enemies = new ArrayList<>();
        
        // Oyun döngüsü (60 FPS civarı)
        timer = new Timer(16, this);
        startGame();
    }

    private void startGame() {
        enemies.clear();
        score = 0;
        difficultyLevel = 1;
        isRunning = true;
        isGameOver = false;
        backgroundColor = Color.BLACK;
        
        // İlk düşmanları ekle
        for (int i = 0; i < 5; i++) {
            enemies.add(new Enemy());
        }
        
        timer.start();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        // Görselliği yumuşat (Anti-aliasing)
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Arka planı çiz (Çılgın modda yanıp söner)
        g2d.setColor(backgroundColor);
        g2d.fillRect(0, 0, WIDTH, HEIGHT);

        // Skor Yazısı
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 20));
        g2d.drawString("SKOR: " + score, 20, 30);
        g2d.drawString("SEVİYE: " + difficultyLevel, 20, 55);

        if (isRunning) {
            // Oyuncuyu Çiz (Parlayan Efektli)
            g2d.setColor(new Color(0, 255, 255, 100)); // Dış hale
            g2d.fillOval(playerX - PLAYER_SIZE/2 - 5, playerY - PLAYER_SIZE/2 - 5, PLAYER_SIZE + 10, PLAYER_SIZE + 10);
            g2d.setColor(Color.CYAN); // İç çekirdek
            g2d.fillOval(playerX - PLAYER_SIZE/2, playerY - PLAYER_SIZE/2, PLAYER_SIZE, PLAYER_SIZE);

            // Düşmanları Çiz
            for (Enemy e : enemies) {
                e.draw(g2d);
            }
        } else if (isGameOver) {
            // GAME OVER Ekranı
            String msg = "OYUN BİTTİ!";
            String subMsg = "Skorun: " + score;
            String restartMsg = "Yeniden oynamak için [SPACE] tuşuna bas";

            g2d.setColor(Color.RED);
            g2d.setFont(new Font("Verdana", Font.BOLD, 50));
            FontMetrics fm = getFontMetrics(g2d.getFont());
            g2d.drawString(msg, (WIDTH - fm.stringWidth(msg)) / 2, HEIGHT / 2 - 50);

            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font("Verdana", Font.BOLD, 30));
            fm = getFontMetrics(g2d.getFont());
            g2d.drawString(subMsg, (WIDTH - fm.stringWidth(subMsg)) / 2, HEIGHT / 2 + 10);
            
            g2d.setFont(new Font("Verdana", Font.PLAIN, 20));
            fm = getFontMetrics(g2d.getFont());
            g2d.drawString(restartMsg, (WIDTH - fm.stringWidth(restartMsg)) / 2, HEIGHT / 2 + 60);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (isRunning) {
            score++;
            
            // Zorluk Artışı ve Çılgınlık Kontrolü
            if (score % 500 == 0) {
                difficultyLevel++;
                enemies.add(new Enemy()); // Yeni düşman ekle
                enemies.add(new Enemy()); // Hatta iki tane ekle!
            }

            // ÇILGIN MOD: Skor 2000'i geçerse ekran yanıp sönmeye başlar
            if (score > 2000) {
                flashCounter++;
                if (flashCounter % 5 == 0) { // Çok hızlı yanıp sönme
                     backgroundColor = new Color(random.nextInt(50), random.nextInt(50), random.nextInt(50));
                }
            } else {
                backgroundColor = Color.BLACK;
            }

            // Düşman Hareketleri ve Çarpışma
            Rectangle playerRect = new Rectangle(playerX - PLAYER_SIZE/2, playerY - PLAYER_SIZE/2, PLAYER_SIZE, PLAYER_SIZE);

            for (Enemy enemy : enemies) {
                enemy.move();
                
                // Yüksek seviyelerde düşmanlar da hızlanır
                if (difficultyLevel > 5 && random.nextInt(100) < 2) {
                    enemy.boostSpeed();
                }

                Rectangle enemyRect = enemy.getBounds();
                if (playerRect.intersects(enemyRect)) {
                    isRunning = false;
                    isGameOver = true;
                    timer.stop();
                    repaint();
                }
            }
            repaint();
        }
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        if (isRunning) {
            playerX = e.getX();
            playerY = e.getY();
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (isGameOver && e.getKeyCode() == KeyEvent.VK_SPACE) {
            startGame();
            repaint();
        }
    }

    // Kullanılmayan event metodları
    public void mouseDragged(MouseEvent e) {}
    public void keyTyped(KeyEvent e) {}
    public void keyReleased(KeyEvent e) {}

    // Main Metodu
    public static void main(String[] args) {
        JFrame frame = new JFrame("Neon Kaos: Hiper Sürüklenme");
        NeonKaos game = new NeonKaos();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        
        // Fare imlecini gizle (Daha iyi deneyim için)
        // frame.setCursor(frame.getToolkit().createCustomCursor(
        //    new BufferedImage(3, 3, BufferedImage.TYPE_INT_ARGB), new Point(0, 0), "null"));
    }

    // --- Düşman Sınıfı (Inner Class) ---
    class Enemy {
        private int x, y;
        private int size;
        private int xSpeed, ySpeed;
        private Color color;

        public Enemy() {
            size = random.nextInt(30) + 10; // Rastgele boyut (10-40 arası)
            x = random.nextInt(WIDTH - size);
            y = random.nextInt(HEIGHT - size);
            
            // Oyuncunun üzerine doğmasın
            while(Math.abs(x - playerX) < 100 && Math.abs(y - playerY) < 100) {
                x = random.nextInt(WIDTH - size);
                y = random.nextInt(HEIGHT - size);
            }

            // Rastgele hız (Negatif veya pozitif)
            xSpeed = (random.nextBoolean() ? 1 : -1) * (random.nextInt(4) + 2 + difficultyLevel); 
            ySpeed = (random.nextBoolean() ? 1 : -1) * (random.nextInt(4) + 2 + difficultyLevel);
            
            // Rastgele parlak renkler
            color = Color.getHSBColor(random.nextFloat(), 0.9f, 1.0f);
        }

        public void move() {
            x += xSpeed;
            y += ySpeed;

            // Duvarlardan sekme
            if (x <= 0 || x >= WIDTH - size) {
                xSpeed = -xSpeed;
                color = Color.getHSBColor(random.nextFloat(), 0.9f, 1.0f); // Sekince renk değiştir
            }
            if (y <= 0 || y >= HEIGHT - size) {
                ySpeed = -ySpeed;
                color = Color.getHSBColor(random.nextFloat(), 0.9f, 1.0f);
            }
        }
        
        public void boostSpeed() {
            xSpeed += (xSpeed > 0) ? 1 : -1;
            ySpeed += (ySpeed > 0) ? 1 : -1;
        }

        public void draw(Graphics2D g2d) {
            g2d.setColor(color);
            g2d.fillOval(x, y, size, size);
            // Parlama efekti için
            g2d.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), 100));
            g2d.drawOval(x-2, y-2, size+4, size+4);
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, size, size);
        }
    }
}