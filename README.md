# 🌌 Neon Chaos: Hyper Drift

**Neon Chaos** is a high-speed, reflex-based arcade survival game built entirely in **Java**. It features smooth physics, dynamic difficulty scaling, and psychedelic visual effects—all contained within a single file.

![Game Screenshot](https://via.placeholder.com/800x400?text=Add+Your+Screenshot+Here)
*(Replace the link above with a screenshot or GIF of your gameplay)*

## 🎮 Gameplay Features

* **Hyper-Fast Controls:** The player follows the mouse cursor instantly. No keyboard lag.
* **Dynamic Difficulty:** The game gets harder every 500 points. Enemies multiply and speed up.
* **Psychedelic Visuals:** Enemies change color upon bouncing.
* **Disco Mode:** Reach **2000 points** to trigger the flashing background chaos mode!
* **Pure Java:** Built using `javax.swing` and `java.awt`. No external engines or libraries (like LibGDX or LWJGL) needed.

## 🚀 How to Run

You don't need an IDE to run this game. You can run it directly from your terminal.

### Prerequisites
* Java Development Kit (JDK) installed (Java 8 or higher).

### Steps

1.  **Clone the repository** (or download the `NeonKaos.java` file):
    ```bash
    git clone [https://github.com/YOUR_USERNAME/NeonKaos.git](https://github.com/YOUR_USERNAME/NeonKaos.git)
    cd NeonKaos
    ```

2.  **Compile the game:**
    ```bash
    javac NeonKaos.java
    ```

3.  **Run the game:**
    ```bash
    java NeonKaos
    ```

## 🕹️ Controls

* **Mouse Movement:** Move your glowing orb to dodge enemies.
* **Space Bar:** Restart the game after a Game Over.

## 🛠️ Under the Hood (Technical Details)

This project demonstrates key Java concepts for beginners and intermediates:
* **Game Loop:** Implemented using `javax.swing.Timer` for consistent frame updates (~60 FPS).
* **Graphics2D:** Used for rendering shapes, anti-aliasing, and dynamic colors.
* **Collision Detection:** Rectangle intersection logic (`intersects()`) to handle player-enemy collisions.
* **Object-Oriented Design:** Inner classes used for `Enemy` logic to keep the project single-file and portable.

## 🤝 Contributing

Feel free to fork this project and add your own crazy features! Some ideas:
* [ ] Add a shooting mechanic.
* [ ] Add power-ups (Shield, Slow Motion).
* [ ] Add a high-score save system (File I/O).

## 📄 License

This project is open-source and free to use.

---
*Developed with ❤️ in Java.*
