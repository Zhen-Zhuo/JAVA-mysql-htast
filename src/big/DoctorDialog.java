package big;

import big.model.Doctor;
import javax.swing.*;
import java.awt.*;

public class DoctorDialog extends JDialog {
    private Doctor doctor;
    private boolean success = false;

    private JTextField idField, nameField, ageField, professionalField, addressField, telephoneField;
    private JComboBox<String> sexComboBox;

    public DoctorDialog(JFrame parent, String title, Doctor doctor) {
        super(parent, title, true);
        this.doctor = doctor;
        initializeUI();
        if (doctor != null) {
            fillData();
        }
    }

    private void initializeUI() {
        setSize(400, 350);
        setLocationRelativeTo(getParent());
        setLayout(new BorderLayout(10, 10));
        setResizable(false);

        // 表单面板
        JPanel formPanel = new JPanel(new GridLayout(7, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // 创建表单字段
        formPanel.add(new JLabel("医生编号:"));
        idField = new JTextField();
        formPanel.add(idField);

        formPanel.add(new JLabel("姓名:"));
        nameField = new JTextField();
        formPanel.add(nameField);

        formPanel.add(new JLabel("性别:"));
        sexComboBox = new JComboBox<>(new String[]{"男", "女"});
        formPanel.add(sexComboBox);

        formPanel.add(new JLabel("年龄:"));
        ageField = new JTextField();
        formPanel.add(ageField);

        formPanel.add(new JLabel("职位:"));
        professionalField = new JTextField();
        formPanel.add(professionalField);

        formPanel.add(new JLabel("地址:"));
        addressField = new JTextField();
        formPanel.add(addressField);

        formPanel.add(new JLabel("电话:"));
        telephoneField = new JTextField();
        formPanel.add(telephoneField);

        add(formPanel, BorderLayout.CENTER);

        // 按钮面板
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton saveButton = new JButton("保存");
        JButton cancelButton = new JButton("取消");

        saveButton.setBackground(new Color(92, 184, 92));
        cancelButton.setBackground(new Color(217, 83, 79));
        saveButton.setForeground(Color.WHITE);
        cancelButton.setForeground(Color.WHITE);
        saveButton.setFocusPainted(false);
        cancelButton.setFocusPainted(false);

        saveButton.addActionListener(e -> saveDoctor());
        cancelButton.addActionListener(e -> dispose());

        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void fillData() {
        idField.setText(doctor.getDocId());
        idField.setEditable(false); // 编辑时不允许修改ID
        nameField.setText(doctor.getDocName());
        sexComboBox.setSelectedItem(doctor.getDocSex());
        ageField.setText(String.valueOf(doctor.getDocAge()));
        professionalField.setText(doctor.getDocProfessional());
        addressField.setText(doctor.getDocAddress());
        telephoneField.setText(doctor.getDocTelephone());
    }

    private void saveDoctor() {
        try {
            Doctor newDoctor = getDoctorFromInput();
            if (newDoctor != null) {
                DoctorDAO dao = new DoctorDAO();
                boolean result;

                if (doctor == null) {
                    result = dao.addDoctor(newDoctor);
                } else {
                    result = dao.updateDoctor(newDoctor);
                }

                if (result) {
                    success = true;
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "保存失败!");
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "输入数据有误: " + e.getMessage());
        }
    }

    private Doctor getDoctorFromInput() throws Exception {
        String docId = idField.getText().trim();
        String docName = nameField.getText().trim();
        String docSex = sexComboBox.getSelectedItem().toString();
        String ageText = ageField.getText().trim();
        String docProfessional = professionalField.getText().trim();
        String docAddress = addressField.getText().trim();
        String docTelephone = telephoneField.getText().trim();

        // 验证输入
        if (docId.isEmpty() || docName.isEmpty() || ageText.isEmpty()) {
            throw new Exception("医生编号、姓名和年龄不能为空!");
        }

        int docAge;
        try {
            docAge = Integer.parseInt(ageText);
            if (docAge < 0 || docAge > 150) {
                throw new Exception("年龄必须在0-150之间!");
            }
        } catch (NumberFormatException e) {
            throw new Exception("年龄必须是数字!");
        }

        return new Doctor(docId, docName, docSex, docAge, docProfessional, docAddress, docTelephone);
    }

    public boolean isSuccess() {
        return success;
    }
}