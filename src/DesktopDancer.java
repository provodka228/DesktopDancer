import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;

public class DesktopDancer extends JFrame {
    private JLabel dancerLabel;
    private Point dragOffset;
    private TrayIcon trayIcon;
    private double scale = 1.0;
    private ImageIcon originalIcon;
    private boolean alwaysOnTop = true;

    public DesktopDancer() {
        // Сначала настраиваем окно, но не показываем его
        setupWindow();
        setupDancer();
        setupDragHandling();
        setupTrayIcon();
        setupRightClickMenu();

        // Показываем заставку, а основное окно откроется после нее
        showSplashScreen();
    }

    private void showSplashScreen() {
        // Создаем временное окно для заставки
        JWindow splashScreen = new JWindow();
        splashScreen.setAlwaysOnTop(true);
        splashScreen.setBackground(new Color(0, 0, 0, 0));

        // Пробуем загрузить гифку для заставки
        ImageIcon splashIcon = null;
        try {
            splashIcon = new ImageIcon("images/splash.gif");
        } catch (Exception e) {
            try {
                splashIcon = new ImageIcon("images/dancer.gif");
            } catch (Exception ex) {
                createFallbackSplash(splashScreen);
                return;
            }
        }

        // Создаем метку с гифкой
        JLabel splashLabel = new JLabel(splashIcon);
        splashScreen.getContentPane().add(splashLabel);
        splashScreen.pack();

        // Центрируем на экране
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        splashScreen.setLocation(
                (screenSize.width - splashScreen.getWidth()) / 2,
                (screenSize.height - splashScreen.getHeight()) / 2
        );

        // Плавное появление заставки
        splashScreen.setOpacity(0f);
        splashScreen.setVisible(true);

        // Анимация плавного появления - ФИКСИРОВАННЫЕ ЗНАЧЕНИЯ
        Timer fadeInTimer = new Timer(30, null);
        fadeInTimer.addActionListener(new ActionListener() {
            float opacity = 0f;
            public void actionPerformed(ActionEvent e) {
                opacity += 0.05f; // Меньший шаг для плавности
                if (opacity > 1f) opacity = 1f; // Не превышаем 1.0
                splashScreen.setOpacity(opacity);
                if (opacity >= 1f) {
                    fadeInTimer.stop();
                }
            }
        });
        fadeInTimer.start();

        // Таймер для автоматического закрытия через 3 секунды
        Timer closeTimer = new Timer(3000, e -> {
            // Плавное исчезновение заставки - ФИКСИРОВАННЫЕ ЗНАЧЕНИЯ
            Timer fadeOutTimer = new Timer(30, null);
            fadeOutTimer.addActionListener(new ActionListener() {
                float opacity = 1f;
                public void actionPerformed(ActionEvent e) {
                    opacity -= 0.05f; // Меньший шаг для плавности
                    if (opacity < 0f) opacity = 0f; // Не опускаемся ниже 0
                    splashScreen.setOpacity(opacity);
                    if (opacity <= 0f) {
                        fadeOutTimer.stop();
                        splashScreen.dispose();
                        // ПОСЛЕ заставки показываем основное окно
                        showMainWindow();
                    }
                }
            });
            fadeOutTimer.start();
        });
        closeTimer.setRepeats(false);
        closeTimer.start();
    }

    private void showMainWindow() {
        // Плавное появление основного окна
        setOpacity(0f);
        setVisible(true);

        // Центрируем основное окно
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        setLocation(
                (screenSize.width - getWidth()) / 2,
                (screenSize.height - getHeight()) / 2
        );

        // Анимация плавного появления основного окна - ФИКСИРОВАННЫЕ ЗНАЧЕНИЯ
        Timer fadeInTimer = new Timer(30, null);
        fadeInTimer.addActionListener(new ActionListener() {
            float opacity = 0f;
            public void actionPerformed(ActionEvent e) {
                opacity += 0.05f;
                if (opacity > 1f) opacity = 1f;
                setOpacity(opacity);
                if (opacity >= 1f) {
                    fadeInTimer.stop();
                }
            }
        });
        fadeInTimer.start();

        System.out.println("Desktop Dancer запущен!");
        System.out.println("Один клик по иконке в трее - показать/скрыть");
        System.out.println("Правый клик на танцоре - меню");
    }

    private void createFallbackSplash(JWindow splashScreen) {
        // Создаем простую текстовую заставку если нет гифки
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(30, 30, 40));
        panel.setBorder(BorderFactory.createEmptyBorder(40, 60, 40, 60));

        JLabel textLabel = new JLabel("KONA DANCER", JLabel.CENTER);
        textLabel.setFont(new Font("Arial", Font.BOLD, 24));
        textLabel.setForeground(Color.WHITE);

        JLabel subLabel = new JLabel("Загрузка...", JLabel.CENTER);
        subLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        subLabel.setForeground(Color.LIGHT_GRAY);
        subLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));

        panel.add(textLabel, BorderLayout.CENTER);
        panel.add(subLabel, BorderLayout.SOUTH);

        splashScreen.getContentPane().add(panel);
        splashScreen.setSize(300, 200);

        // Центрируем
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        splashScreen.setLocation(
                (screenSize.width - splashScreen.getWidth()) / 2,
                (screenSize.height - splashScreen.getHeight()) / 2
        );

        // Плавное появление
        splashScreen.setOpacity(0f);
        splashScreen.setVisible(true);

        Timer fadeInTimer = new Timer(30, null);
        fadeInTimer.addActionListener(new ActionListener() {
            float opacity = 0f;
            public void actionPerformed(ActionEvent e) {
                opacity += 0.05f;
                if (opacity > 1f) opacity = 1f;
                splashScreen.setOpacity(opacity);
                if (opacity >= 1f) {
                    fadeInTimer.stop();
                }
            }
        });
        fadeInTimer.start();

        // Закрываем через 3 секунды
        Timer timer = new Timer(3000, e -> {
            Timer fadeOutTimer = new Timer(30, null);
            fadeOutTimer.addActionListener(new ActionListener() {
                float opacity = 1f;
                public void actionPerformed(ActionEvent e) {
                    opacity -= 0.05f;
                    if (opacity < 0f) opacity = 0f;
                    splashScreen.setOpacity(opacity);
                    if (opacity <= 0f) {
                        fadeOutTimer.stop();
                        splashScreen.dispose();
                        showMainWindow();
                    }
                }
            });
            fadeOutTimer.start();
        });
        timer.setRepeats(false);
        timer.start();
    }

    // Остальные методы остаются без изменений...
    private void setupWindow() {
        setTitle("Kona Desktop Dancer");
        setUndecorated(true);
        setBackground(new Color(0, 0, 0, 0));
        setAlwaysOnTop(alwaysOnTop);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setType(Type.UTILITY);
    }

    private void setupDancer() {
        try {
            originalIcon = new ImageIcon("images/dancer.gif");
            updateDancerSize();
        } catch (Exception e) {
            createFallbackDancer();
        }
    }

    private void updateDancerSize() {
        if (originalIcon != null) {
            Image scaledImage = originalIcon.getImage().getScaledInstance(
                    (int)(originalIcon.getIconWidth() * scale),
                    (int)(originalIcon.getIconHeight() * scale),
                    Image.SCALE_DEFAULT
            );

            if (dancerLabel != null) {
                dancerLabel.setIcon(new ImageIcon(scaledImage));
            } else {
                dancerLabel = new JLabel(new ImageIcon(scaledImage));
                add(dancerLabel);
            }
            pack();
        }
    }

    private void createFallbackDancer() {
        dancerLabel = new JLabel("💃 ТАНЦОР 💃", SwingConstants.CENTER);
        dancerLabel.setOpaque(true);
        dancerLabel.setBackground(new Color(255, 100, 200, 200));
        dancerLabel.setForeground(Color.WHITE);
        dancerLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(dancerLabel);
        setSize(150, 200);
    }

    private void setupDragHandling() {
        MouseAdapter dragAdapter = new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                dragOffset = e.getPoint();
                setCursor(Cursor.getPredefinedCursor(Cursor.MOVE_CURSOR));
            }

            public void mouseDragged(MouseEvent e) {
                Point currentLocation = e.getLocationOnScreen();
                setLocation(
                        currentLocation.x - dragOffset.x,
                        currentLocation.y - dragOffset.y
                );
            }

            public void mouseReleased(MouseEvent e) {
                setCursor(Cursor.getDefaultCursor());
            }
        };

        dancerLabel.addMouseListener(dragAdapter);
        dancerLabel.addMouseMotionListener(dragAdapter);
    }

    private void setupTrayIcon() {
        if (!SystemTray.isSupported()) {
            System.out.println("System tray not supported!");
            return;
        }

        try {
            Image trayImage = createTrayImage();
            trayIcon = new TrayIcon(trayImage, "Kona Desktop Dancer");

            trayIcon.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    if (e.getButton() == MouseEvent.BUTTON1) {
                        setVisible(!isVisible());
                    }
                }
            });

            PopupMenu trayMenu = new PopupMenu();

            MenuItem showItem = new MenuItem("Показать/Скрыть");
            showItem.addActionListener(e -> setVisible(!isVisible()));

            MenuItem sizeMenu = new MenuItem("Размер");
            sizeMenu.addActionListener(e -> showSizeMenu());

            MenuItem onTopMenu = new MenuItem("Поверх всех окон: ВКЛ");
            onTopMenu.addActionListener(e -> toggleAlwaysOnTop(onTopMenu));

            MenuItem aboutItem = new MenuItem("О программе");
            aboutItem.addActionListener(e -> showAboutDialog());

            MenuItem exitItem = new MenuItem("Выход");
            exitItem.addActionListener(e -> System.exit(0));

            trayMenu.add(showItem);
            trayMenu.add(sizeMenu);
            trayMenu.add(onTopMenu);
            trayMenu.addSeparator();
            trayMenu.add(aboutItem);
            trayMenu.add(exitItem);

            trayIcon.setPopupMenu(trayMenu);

            SystemTray.getSystemTray().add(trayIcon);

            System.out.println("Иконка добавлена в системный трей");

        } catch (Exception e) {
            System.out.println("Tray icon error: " + e.getMessage());
        }
    }

    private void toggleAlwaysOnTop(MenuItem menuItem) {
        alwaysOnTop = !alwaysOnTop;
        setAlwaysOnTop(alwaysOnTop);

        if (alwaysOnTop) {
            menuItem.setLabel("Поверх всех окон: ВКЛ");
        } else {
            menuItem.setLabel("Поверх всех окон: ВЫКЛ");
        }

        System.out.println("Поверх всех окон: " + (alwaysOnTop ? "ВКЛ" : "ВЫКЛ"));
    }

    private void showSizeMenu() {
        String[] options = {"Минимум (0.5x)", "Нормальный (1.0x)", "Большой (1.5x)", "Свой размер..."};

        int choice = JOptionPane.showOptionDialog(
                this,
                "Выберите размер танцора:",
                "Размер",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[1]
        );

        switch (choice) {
            case 0: setSize(0.5); break;
            case 1: setSize(1.0); break;
            case 2: setSize(1.5); break;
            case 3: showCustomSizeDialog(); break;
        }
    }

    private void setSize(double newScale) {
        if (newScale > 0.1 && newScale <= 5.0) {
            scale = newScale;
            updateDancerSize();
            setupDragHandling();
            System.out.println("Размер установлен: " + newScale + "x");
        }
    }

    private void showCustomSizeDialog() {
        String input = JOptionPane.showInputDialog(
                this,
                "Введите масштаб (0.5 = 50%, 1.0 = 100%, 2.0 = 200%):",
                String.valueOf(scale)
        );

        if (input != null) {
            try {
                double newScale = Double.parseDouble(input);
                setSize(newScale);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Введите корректное число");
            }
        }
    }

    private void showAboutDialog() {
        JDialog aboutDialog = new JDialog(this, "About", true);
        aboutDialog.setSize(400, 500);
        aboutDialog.setLocationRelativeTo(this);
        aboutDialog.setLayout(new BorderLayout());
        aboutDialog.setResizable(false);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(30, 30, 40));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titleLabel = new JLabel("KONA DANCER", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        JTextArea textArea = new JTextArea();
        textArea.setText("Десктопный танцор для вашего рабочего стола!\n\n" +
                "Возможности:\n" +
                "• Перетаскивание мышью\n" +
                "• Настройка размера (0.5x, 1.0x, 1.5x)\n" +
                "• Режим поверх всех окон\n" +
                "• Скрытие в системный трей\n" +
                "• Быстрый доступ одним кликом\n\n" +
                "Управление:\n" +
                "• Левый клик по иконке в трее - показать/скрыть\n" +
                "• Правый клик по иконке - меню настроек\n" +
                "• Правый клик на танцоре - полное меню\n" +
                "• Зажатие ЛКМ - перемещение\n\n" +
                "От Никитки из политеха!)\n" +
                "Владимир, Токарева 8. 24.11.2025. 3:21.\n" +
                "Тимофей сидит играет в баскетбол с Илюхой, жесть.\n" +
                "Андрей Марушкин тешится у себя дома,мухаха.\n" +
                "Я маюсь с этим от скуки. Скоро ваще типо экзамен.\n\n" +
                "Сделано с любовью для фанатов Конаты");

        textArea.setEditable(false);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setBackground(new Color(45, 45, 55));
        textArea.setForeground(Color.WHITE);
        textArea.setFont(new Font("Arial", Font.PLAIN, 13));
        textArea.setCaretPosition(0);

        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(80, 80, 90), 1));
        scrollPane.getVerticalScrollBar().setUI(new javax.swing.plaf.basic.BasicScrollBarUI() {
            @Override
            protected void configureScrollBarColors() {
                this.thumbColor = new Color(100, 100, 120);
                this.trackColor = new Color(45, 45, 55);
            }

            @Override
            protected JButton createDecreaseButton(int orientation) {
                return createZeroButton();
            }

            @Override
            protected JButton createIncreaseButton(int orientation) {
                return createZeroButton();
            }

            private JButton createZeroButton() {
                JButton button = new JButton();
                button.setPreferredSize(new Dimension(0, 0));
                button.setMinimumSize(new Dimension(0, 0));
                button.setMaximumSize(new Dimension(0, 0));
                return button;
            }
        });

        JButton okButton = new JButton("OK");
        okButton.setPreferredSize(new Dimension(100, 35));
        okButton.setBackground(new Color(70, 130, 180));
        okButton.setForeground(Color.WHITE);
        okButton.setFont(new Font("Arial", Font.BOLD, 14));
        okButton.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        okButton.setFocusPainted(false);
        okButton.addActionListener(e -> aboutDialog.dispose());

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(30, 30, 40));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));
        buttonPanel.add(okButton);

        mainPanel.add(titleLabel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        aboutDialog.add(mainPanel);
        aboutDialog.setLocationRelativeTo(this);
        aboutDialog.setVisible(true);
    }

    private Image createTrayImage() {
        try {
            Image trayImage = new ImageIcon("images/icon.png").getImage();
            return trayImage.getScaledInstance(16, 16, Image.SCALE_SMOOTH);
        } catch (Exception e) {
            System.out.println("Не удалось загрузить иконку для трея, создаю стандартную: " + e.getMessage());
            BufferedImage image = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g2d = image.createGraphics();
            g2d.setColor(Color.PINK);
            g2d.fillOval(0, 0, 16, 16);
            g2d.setColor(Color.WHITE);
            g2d.drawString("💃", 2, 12);
            g2d.dispose();
            return image;
        }
    }

    private void setupRightClickMenu() {
        dancerLabel.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (SwingUtilities.isRightMouseButton(e)) {
                    showPopupMenu(e);
                }
            }
        });
    }

    private void showPopupMenu(MouseEvent e) {
        JPopupMenu popupMenu = new JPopupMenu();

        JMenu sizeMenu = new JMenu("Размер");

        JMenuItem minimalItem = new JMenuItem("Минимум (0.5x)");
        minimalItem.addActionListener(ev -> setSize(0.5));

        JMenuItem normalItem = new JMenuItem("Нормальный (1.0x)");
        normalItem.addActionListener(ev -> setSize(1.0));

        JMenuItem bigItem = new JMenuItem("Большой (1.5x)");
        bigItem.addActionListener(ev -> setSize(1.5));

        JMenuItem customItem = new JMenuItem("Свой размер...");
        customItem.addActionListener(ev -> showCustomSizeDialog());

        sizeMenu.add(minimalItem);
        sizeMenu.add(normalItem);
        sizeMenu.add(bigItem);
        sizeMenu.addSeparator();
        sizeMenu.add(customItem);

        JCheckBoxMenuItem onTopItem = new JCheckBoxMenuItem("Поверх всех окон", alwaysOnTop);
        onTopItem.addActionListener(ev -> {
            alwaysOnTop = onTopItem.isSelected();
            setAlwaysOnTop(alwaysOnTop);
            updateTrayMenu();
        });

        JMenuItem aboutItem = new JMenuItem("О программе");
        aboutItem.addActionListener(ev -> showAboutDialog());

        JMenuItem hideItem = new JMenuItem("Скрыть в трей");
        hideItem.addActionListener(ev -> setVisible(false));

        JMenuItem exitItem = new JMenuItem("Выход");
        exitItem.addActionListener(ev -> System.exit(0));

        popupMenu.add(sizeMenu);
        popupMenu.add(onTopItem);
        popupMenu.addSeparator();
        popupMenu.add(aboutItem);
        popupMenu.addSeparator();
        popupMenu.add(hideItem);
        popupMenu.add(exitItem);

        popupMenu.show(dancerLabel, e.getX(), e.getY());
    }

    private void updateTrayMenu() {
        if (trayIcon != null) {
            PopupMenu trayMenu = trayIcon.getPopupMenu();
            for (int i = 0; i < trayMenu.getItemCount(); i++) {
                MenuItem item = trayMenu.getItem(i);
                if (item.getLabel().startsWith("Поверх всех окон:")) {
                    item.setLabel(alwaysOnTop ? "Поверх всех окон: ВКЛ" : "Поверх всех окон: ВЫКЛ");
                    break;
                }
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new DesktopDancer();
        });
    }
}