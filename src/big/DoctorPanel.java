package big;

import big.model.Doctor;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class DoctorPanel extends JPanel {
    private DoctorDAO doctorDAO;
    private JTable doctorTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;

    public DoctorPanel() {
        doctorDAO = new DoctorDAO();
        initializeUI();
        loadDoctorData();
    }

    private void initializeUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        setBackground(Color.WHITE);

        // 顶部搜索栏
        add(createSearchPanel(), BorderLayout.NORTH);

        // 中间表格
        add(createTablePanel(), BorderLayout.CENTER);
    }

    private JPanel createSearchPanel() {
        JPanel searchPanel = new JPanel(new BorderLayout(10, 0));
        searchPanel.setBackground(Color.WHITE);
        searchPanel.setBorder(BorderFactory.createTitledBorder("医生信息查询"));

        // 搜索框和按钮
        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        inputPanel.setBackground(Color.WHITE);

        searchField = new JTextField(20);
        searchField.setPreferredSize(new Dimension(200, 30));

        JButton searchButton = createStyledButton("搜索", new Color(79, 129, 189));
        JButton addButton = createStyledButton("新增医生", new Color(92, 184, 92));
        JButton refreshButton = createStyledButton("刷新", new Color(91, 192, 222));

        searchButton.addActionListener(e -> searchDoctors());
        addButton.addActionListener(e -> addDoctor());
        refreshButton.addActionListener(e -> loadDoctorData());

        inputPanel.add(new JLabel("请输入姓名查询:"));
        inputPanel.add(searchField);
        inputPanel.add(searchButton);
        inputPanel.add(addButton);
        inputPanel.add(refreshButton);

        searchPanel.add(inputPanel, BorderLayout.CENTER);
        return searchPanel;
    }

    private JPanel createTablePanel() {
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(Color.WHITE);

        // 创建表格
        String[] columnNames = {"医生编号", "姓名", "性别", "年龄", "职位", "地址", "电话", "操作"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 7; // 只有操作列可点击
            }

            @Override
            public Class<?> getColumnClass(int column) {
                return column == 7 ? JPanel.class : Object.class;
            }
        };

        doctorTable = new JTable(tableModel);
        doctorTable.setRowHeight(50); // 增加行高，让按钮有更多空间
        doctorTable.getTableHeader().setFont(new Font("微软雅黑", Font.BOLD, 14));
        doctorTable.setFont(new Font("微软雅黑", Font.PLAIN, 12));
        doctorTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // 设置操作列渲染器和编辑器
        doctorTable.getColumnModel().getColumn(7).setCellRenderer(new ButtonRenderer());
        doctorTable.getColumnModel().getColumn(7).setCellEditor(new ButtonEditor(new JCheckBox()));

        JScrollPane scrollPane = new JScrollPane(doctorTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("医生信息列表"));
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        return tablePanel;
    }

    private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setFont(new Font("微软雅黑", Font.BOLD, 12));
        button.setPreferredSize(new Dimension(100, 30));
        return button;
    }

    private void loadDoctorData() {
        tableModel.setRowCount(0);
        List<Doctor> doctors = doctorDAO.getAllDoctors();

        for (Doctor doctor : doctors) {
            Object[] rowData = {
                    doctor.getDocId(),
                    doctor.getDocName(),
                    doctor.getDocSex(),
                    doctor.getDocAge(),
                    doctor.getDocProfessional(),
                    doctor.getDocAddress(),
                    doctor.getDocTelephone(),
                    null // 操作列
            };
            tableModel.addRow(rowData);
        }
    }

    private void searchDoctors() {
        String keyword = searchField.getText().trim();
        if (keyword.isEmpty()) {
            loadDoctorData();
            return;
        }

        tableModel.setRowCount(0);
        List<Doctor> doctors = doctorDAO.getAllDoctors();

        for (Doctor doctor : doctors) {
            if (doctor.getDocName().contains(keyword)) {
                Object[] rowData = {
                        doctor.getDocId(),
                        doctor.getDocName(),
                        doctor.getDocSex(),
                        doctor.getDocAge(),
                        doctor.getDocProfessional(),
                        doctor.getDocAddress(),
                        doctor.getDocTelephone(),
                        null
                };
                tableModel.addRow(rowData);
            }
        }
    }

    private void addDoctor() {
        // 打开新增医生对话框
        DoctorDialog dialog = new DoctorDialog((JFrame) SwingUtilities.getWindowAncestor(this),
                "新增医生", null);
        dialog.setVisible(true);
        if (dialog.isSuccess()) {
            loadDoctorData();
        }
    }

    private void editDoctor(String docId) {
        Doctor doctor = doctorDAO.getDoctorById(docId);
        if (doctor != null) {
            DoctorDialog dialog = new DoctorDialog((JFrame) SwingUtilities.getWindowAncestor(this),
                    "编辑医生", doctor);
            dialog.setVisible(true);
            if (dialog.isSuccess()) {
                loadDoctorData();
            }
        }
    }

    private void deleteDoctor(String docId, String docName) {
        int result = JOptionPane.showConfirmDialog(this,
                "确定要删除医生 " + docName + " (" + docId + ") 吗?",
                "确认删除", JOptionPane.YES_NO_OPTION);

        if (result == JOptionPane.YES_OPTION) {
            if (doctorDAO.deleteDoctor(docId)) {
                JOptionPane.showMessageDialog(this, "删除成功!");
                loadDoctorData();
            } else {
                JOptionPane.showMessageDialog(this, "删除失败!");
            }
        }
    }

    // 操作列渲染器
    class ButtonRenderer extends JPanel implements javax.swing.table.TableCellRenderer {
        private JButton editButton;
        private JButton deleteButton;

        public ButtonRenderer() {
            setLayout(new FlowLayout(FlowLayout.CENTER, 8, 10)); // 水平间距8，垂直间距10确保居中
            setOpaque(true);

            editButton = new JButton("编辑");
            deleteButton = new JButton("删除");

            // 设置按钮样式
            editButton.setBackground(new Color(92, 184, 92));
            deleteButton.setBackground(new Color(217, 83, 79));
            editButton.setForeground(Color.WHITE);
            deleteButton.setForeground(Color.WHITE);
            editButton.setFocusPainted(false);
            deleteButton.setFocusPainted(false);
            editButton.setBorder(BorderFactory.createLineBorder(new Color(76, 154, 76), 1));
            deleteButton.setBorder(BorderFactory.createLineBorder(new Color(190, 53, 49), 1));

            // 设置按钮尺寸
            editButton.setPreferredSize(new Dimension(50, 28));
            deleteButton.setPreferredSize(new Dimension(50, 28));
            editButton.setFont(new Font("微软雅黑", Font.BOLD, 12));
            deleteButton.setFont(new Font("微软雅黑", Font.BOLD, 12));

            add(editButton);
            add(deleteButton);
        }

        public Component getTableCellRendererComponent(JTable table, Object value,
                                                       boolean isSelected, boolean hasFocus, int row, int column) {
            return this;
        }
    }
    // 操作列编辑器
    class ButtonEditor extends DefaultCellEditor {
        private JPanel panel;
        private JButton editButton;
        private JButton deleteButton;
        private String currentDocId;
        private String currentDocName;

        public ButtonEditor(JCheckBox checkBox) {
            super(checkBox);
            panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 10)); // 使用相同的布局参数

            editButton = new JButton("编辑");
            deleteButton = new JButton("删除");

            // 设置按钮样式
            editButton.setBackground(new Color(92, 184, 92));
            deleteButton.setBackground(new Color(217, 83, 79));
            editButton.setForeground(Color.WHITE);
            deleteButton.setForeground(Color.WHITE);
            editButton.setFocusPainted(false);
            deleteButton.setFocusPainted(false);
            editButton.setBorder(BorderFactory.createLineBorder(new Color(76, 154, 76), 1));
            deleteButton.setBorder(BorderFactory.createLineBorder(new Color(190, 53, 49), 1));

            // 设置按钮尺寸
            editButton.setPreferredSize(new Dimension(50, 28));
            deleteButton.setPreferredSize(new Dimension(50, 28));
            editButton.setFont(new Font("微软雅黑", Font.BOLD, 12));
            deleteButton.setFont(new Font("微软雅黑", Font.BOLD, 12));

            // 添加按钮事件
            editButton.addActionListener(e -> {
                fireEditingStopped();
                editDoctor(currentDocId);
            });

            deleteButton.addActionListener(e -> {
                fireEditingStopped();
                deleteDoctor(currentDocId, currentDocName);
            });

            panel.add(editButton);
            panel.add(deleteButton);
        }

        public Component getTableCellEditorComponent(JTable table, Object value,
                                                     boolean isSelected, int row, int column) {
            currentDocId = table.getValueAt(row, 0).toString();
            currentDocName = table.getValueAt(row, 1).toString();
            return panel;
        }

        public Object getCellEditorValue() {
            return null;
        }
    }
}