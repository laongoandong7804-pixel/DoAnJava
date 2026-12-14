package qlsv;

import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class MainFrame extends JFrame {
    private static final Color NAVY = new Color(25, 48, 78);
    private static final Color BLUE = new Color(45, 112, 220);
    private static final Color SIDEBAR = new Color(31, 42, 68);
    private static final Color SIDEBAR_ACTIVE = new Color(67, 97, 150);
    private static final Color MUTED = new Color(112, 126, 145);

    public MainFrame() {
        setTitle("Phần mềm quản lý sinh viên");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1240, 820);
        setMinimumSize(new Dimension(1050, 700));
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(245, 247, 251));
        setLayout(new BorderLayout());

        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(228, 0));
        sidebar.setBackground(SIDEBAR);
        sidebar.setLayout(new BorderLayout());
        sidebar.setBorder(new EmptyBorder(18, 14, 18, 14));

        JPanel brand = new JPanel();
        brand.setOpaque(false);
        brand.setLayout(new BoxLayout(brand, BoxLayout.Y_AXIS));
        brand.setBorder(new EmptyBorder(0, 6, 26, 6));

        JLabel brandMark = new JLabel("QLSV");
        brandMark.setForeground(Color.WHITE);
        brandMark.setFont(new Font("Segoe UI", Font.BOLD, 24));
        JLabel brandSub = new JLabel("Hệ thống đào tạo");
        brandSub.setForeground(new Color(174, 188, 212));
        brandSub.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        brand.add(brandMark);
        brand.add(Box.createVerticalStrut(4));
        brand.add(brandSub);
        sidebar.add(brand, BorderLayout.NORTH);

        JPanel nav = new JPanel();
        nav.setOpaque(false);
        nav.setLayout(new BoxLayout(nav, BoxLayout.Y_AXIS));

        String[] names = {"Sinh viên", "Giảng viên", "Môn học", "Điểm"};
        String[] icons = {"SV", "GV", "MH", "Ð"};
        CardLayout cardLayout = new CardLayout();
        JPanel pages = new JPanel(cardLayout);
        pages.setBackground(new Color(245, 247, 251));
        pages.setBorder(new EmptyBorder(16, 18, 12, 18));

        CrudPanel studentPanel = new CrudPanel("QUẢN LÝ SINH VIÊN",
                "sinh_vien", "ma_sv",
                new ColumnInfo("ma_sv", "Mã sinh viên", ColumnInfo.DataType.STRING),
                new ColumnInfo("ho_ten", "Họ và tên", ColumnInfo.DataType.STRING),
                new ColumnInfo("ngay_sinh", "Ngày sinh (yyyy-MM-dd)", ColumnInfo.DataType.DATE),
                new ColumnInfo("gioi_tinh", "Giới tính", ColumnInfo.DataType.STRING),
                new ColumnInfo("email", "Email", ColumnInfo.DataType.STRING),
                new ColumnInfo("so_dien_thoai", "Số điện thoại", ColumnInfo.DataType.STRING),
                new ColumnInfo("dia_chi", "Địa chỉ", ColumnInfo.DataType.STRING));
        CrudPanel teacherPanel = new CrudPanel("QUẢN LÝ GIẢNG VIÊN",
                "giang_vien", "ma_gv",
                new ColumnInfo("ma_gv", "Mã giảng viên", ColumnInfo.DataType.STRING),
                new ColumnInfo("ho_ten", "Họ và tên", ColumnInfo.DataType.STRING),
                new ColumnInfo("email", "Email", ColumnInfo.DataType.STRING),
                new ColumnInfo("so_dien_thoai", "Số điện thoại", ColumnInfo.DataType.STRING),
                new ColumnInfo("khoa", "Khoa", ColumnInfo.DataType.STRING));
        CrudPanel coursePanel = new CrudPanel("QUẢN LÝ MÔN HỌC",
                "mon_hoc", "ma_mh",
                new ColumnInfo("ma_mh", "Mã môn học", ColumnInfo.DataType.STRING),
                new ColumnInfo("ten_mh", "Tên môn học", ColumnInfo.DataType.STRING),
                new ColumnInfo("so_tin_chi", "Số tín chỉ", ColumnInfo.DataType.INTEGER),
                new ColumnInfo("ma_gv", "Mã giảng viên (có thể trống)", ColumnInfo.DataType.STRING));
        CrudPanel scorePanel = new CrudPanel("QUẢN LÝ ĐIỂM",
                "diem", "ma_diem",
                new ColumnInfo("ma_diem", "Mã điểm (để trống khi thêm)", ColumnInfo.DataType.INTEGER),
                new ColumnInfo("ma_sv", "Mã sinh viên", ColumnInfo.DataType.STRING),
                new ColumnInfo("ma_mh", "Mã môn học", ColumnInfo.DataType.STRING),
                new ColumnInfo("diem_qua_trinh", "Điểm quá trình (0-10)", ColumnInfo.DataType.DECIMAL),
                new ColumnInfo("diem_thi", "Điểm thi (0-10)", ColumnInfo.DataType.DECIMAL));

        pages.add(studentPanel, "Sinh viên");
        pages.add(teacherPanel, "Giảng viên");
        pages.add(coursePanel, "Môn học");
        pages.add(scorePanel, "Điểm");

        JButton[] navButtons = new JButton[names.length];
        for (int i = 0; i < names.length; i++) {
            JButton item = createNavButton(icons[i], names[i]);
            final int index = i;
            item.addActionListener(e -> {
                cardLayout.show(pages, names[index]);
                for (JButton button : navButtons) setNavActive(button, button == item);
            });
            navButtons[i] = item;
            nav.add(item);
            nav.add(Box.createVerticalStrut(6));
        }
        setNavActive(navButtons[0], true);
        sidebar.add(nav, BorderLayout.CENTER);

        JPanel sidebarFooter = new JPanel(new BorderLayout());
        sidebarFooter.setOpaque(false);
        JLabel connectionStatus = new JLabel("●  Đang kết nối cơ sở dữ liệu");
        connectionStatus.setForeground(new Color(145, 210, 181));
        connectionStatus.setFont(new Font("Segoe UI", Font.BOLD, 11));
        sidebarFooter.add(connectionStatus, BorderLayout.SOUTH);
        sidebar.add(sidebarFooter, BorderLayout.SOUTH);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(new Color(245, 247, 251));

        JPanel topbar = new JPanel(new BorderLayout());
        topbar.setBackground(Color.WHITE);
        topbar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(228, 233, 240)),
                new EmptyBorder(14, 22, 14, 22)));
        JLabel appTitle = new JLabel("Quản lý đào tạo");
        appTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        appTitle.setForeground(NAVY);
        JLabel appSub = new JLabel("Khoa Công nghệ thông tin");
        appSub.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        appSub.setForeground(MUTED);
        JPanel topText = new JPanel();
        topText.setOpaque(false);
        topText.setLayout(new BoxLayout(topText, BoxLayout.Y_AXIS));
        topText.add(appTitle);
        topText.add(appSub);
        topbar.add(topText, BorderLayout.WEST);
        JLabel dateLabel = new JLabel("●  Hệ thống hoạt động");
        dateLabel.setForeground(new Color(22, 163, 110));
        dateLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
        topbar.add(dateLabel, BorderLayout.EAST);

        main.add(topbar, BorderLayout.NORTH);
        main.add(pages, BorderLayout.CENTER);
        add(sidebar, BorderLayout.WEST);
        add(main, BorderLayout.CENTER);

        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Hệ thống");
        JMenuItem about = new JMenuItem("Thông tin phần mềm");
        JMenuItem exit = new JMenuItem("Thoát");
        about.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "Phần mềm Quản lý sinh viên\nJava Swing + MySQL\nĐồ án môn học"));
        exit.addActionListener(e -> dispose());
        menu.add(about);
        menu.addSeparator();
        menu.add(exit);
        menuBar.add(menu);
        setJMenuBar(menuBar);
    }

    private JButton createNavButton(String icon, String text) {
        JButton button = new JButton();
        button.setLayout(new BorderLayout(10, 0));
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setForeground(new Color(214, 223, 238));
        button.setBackground(SIDEBAR);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(11, 12, 11, 10));
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JLabel iconLabel = new JLabel(icon);
        iconLabel.setOpaque(true);
        iconLabel.setBackground(new Color(49, 62, 91));
        iconLabel.setForeground(Color.WHITE);
        iconLabel.setHorizontalAlignment(SwingConstants.CENTER);
        iconLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
        iconLabel.setPreferredSize(new Dimension(34, 34));
        JLabel textLabel = new JLabel(text);
        textLabel.setForeground(new Color(214, 223, 238));
        textLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.add(iconLabel, BorderLayout.WEST);
        button.add(textLabel, BorderLayout.CENTER);
        return button;
    }

    private void setNavActive(JButton button, boolean active) {
        button.setBackground(active ? SIDEBAR_ACTIVE : SIDEBAR);
        for (Component component : button.getComponents()) {
            if (component instanceof JLabel label) {
                label.setForeground(Color.WHITE);
            }
        }
    }

    public static void applyTheme() {
        try {
            FlatLightLaf.setup();
            UIManager.put("Component.arc", 10);
            UIManager.put("Button.arc", 10);
            UIManager.put("TextComponent.arc", 8);
            UIManager.put("TabbedPane.selectedBackground", Color.WHITE);
            UIManager.put("TabbedPane.underlineColor", BLUE);
            UIManager.put("TabbedPane.showTabSeparators", true);
            UIManager.put("Table.selectionBackground", new Color(219, 234, 254));
            UIManager.put("Table.selectionForeground", NAVY);
            UIManager.put("defaultFont", new Font("Segoe UI", Font.PLAIN, 13));
        } catch (Exception ex) {
            System.err.println("Không thể áp dụng giao diện FlatLaf: " + ex.getMessage());
        }
    }
}
