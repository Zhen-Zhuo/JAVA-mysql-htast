package big;

import javax.swing.*;
import java.awt.*;

public class HospitalMainGUI extends JFrame {
    private JPanel sidePanel;
    private JPanel contentPanel;
    private CardLayout cardLayout;

    // 不同模块的面板
    private DoctorPanel doctorPanel;

    public HospitalMainGUI() {
        initializeUI();
        createSidebar();
        createContentArea();
        showDefaultContent();
    }

    private void initializeUI() {
        setTitle("医院管理系统");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 700);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // 设置现代外观
        setModernLookAndFeel();
    }

    private void setModernLookAndFeel() {
        try {
            UIManager.put("Panel.background", new Color(245, 245, 245));
            UIManager.put("Button.background", new Color(79, 129, 189));
            UIManager.put("Button.foreground", Color.WHITE);
            UIManager.put("Button.focus", new Color(60, 100, 150));
            UIManager.put("TextField.background", Color.WHITE);
            UIManager.put("Table.background", Color.WHITE);
            UIManager.put("TableHeader.background", new Color(79, 129, 189));
            UIManager.put("TableHeader.foreground", Color.WHITE);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void createSidebar() {
        sidePanel = new JPanel();
        sidePanel.setLayout(new BoxLayout(sidePanel, BoxLayout.Y_AXIS));
        sidePanel.setBackground(new Color(51, 51, 51));
        sidePanel.setPreferredSize(new Dimension(200, getHeight()));

        // 标题
        JLabel titleLabel = new JLabel("医院管理系统");
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("微软雅黑", Font.BOLD, 16));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 10, 30, 10));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        sidePanel.add(titleLabel);

        // 菜单项
        String[] menuItems = {
                "医生信息管理", "患者信息管理", "挂号信息管理",
                "药物信息管理", "检查项目管理", "病床信息管理"
        };

        for (String menuItem : menuItems) {
            JButton menuButton = createMenuButton(menuItem);
            sidePanel.add(menuButton);
            sidePanel.add(Box.createRigidArea(new Dimension(0, 5)));
        }

        sidePanel.add(Box.createVerticalGlue());
        add(sidePanel, BorderLayout.WEST);
    }

    private JButton createMenuButton(String text) {
        JButton button = new JButton(text);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(180, 40));
        button.setPreferredSize(new Dimension(180, 40));
        button.setBackground(new Color(70, 70, 70));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        button.setFont(new Font("微软雅黑", Font.PLAIN, 14));

        // 设置鼠标悬停效果
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(90, 90, 90));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(70, 70, 70));
            }
        });

        // 添加点击事件
        button.addActionListener(e -> handleMenuClick(text));

        return button;
    }

    private void handleMenuClick(String menuText) {
        switch (menuText) {
            case "医生信息管理":
                showDoctorPanel();
                break;
            case "患者信息管理":
                JOptionPane.showMessageDialog(this, "患者信息管理功能开发中...");
                break;
            case "挂号信息管理":
                JOptionPane.showMessageDialog(this, "挂号信息管理功能开发中...");
                break;
            default:
                JOptionPane.showMessageDialog(this, menuText + "功能开发中...");
        }
    }

    private void createContentArea() {
        contentPanel = new JPanel();
        cardLayout = new CardLayout();
        contentPanel.setLayout(cardLayout);
        contentPanel.setBackground(Color.WHITE);

        // 创建各个功能面板
        doctorPanel = new DoctorPanel();
        contentPanel.add(doctorPanel, "DOCTOR");

        add(contentPanel, BorderLayout.CENTER);
    }

    private void showDefaultContent() {
        showDoctorPanel();
    }

    private void showDoctorPanel() {
        cardLayout.show(contentPanel, "DOCTOR");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                new HospitalMainGUI().setVisible(true);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "程序启动失败: " + e.getMessage(),
                        "错误", JOptionPane.ERROR_MESSAGE);
                e.printStackTrace();
            }
        });
    }
}