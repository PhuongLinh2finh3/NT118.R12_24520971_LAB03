package com.example.lab03.student;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.example.lab03.R;

public class DetailStudentActivity extends AppCompatActivity {

    private EditText etMssv, etName, etEmail, etPhone;
    private Button btnUpdate, btnDelete;
    private Student currentStudent;
    private StudentDatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_student);

        etMssv = findViewById(R.id.et_detail_mssv);
        etName = findViewById(R.id.et_detail_name);
        etEmail = findViewById(R.id.et_detail_email);
        etPhone = findViewById(R.id.et_detail_phone);
        btnUpdate = findViewById(R.id.btn_update);
        btnDelete = findViewById(R.id.btn_delete);

        dbHelper = new StudentDatabaseHelper(this);

        currentStudent = (Student) getIntent().getSerializableExtra("STUDENT_DATA");

        if (currentStudent != null) {
            etMssv.setText(currentStudent.getStudentId());
            etName.setText(currentStudent.getName());
            etEmail.setText(currentStudent.getEmail());
            etPhone.setText(currentStudent.getPhone());
        }

        // Cập nhật sinh viên (Sửa)
        btnUpdate.setOnClickListener(v -> {
            currentStudent.setStudentId(etMssv.getText().toString().trim());
            currentStudent.setName(etName.getText().toString().trim());
            currentStudent.setEmail(etEmail.getText().toString().trim());
            currentStudent.setPhone(etPhone.getText().toString().trim());

            dbHelper.updateStudent(currentStudent);
            Toast.makeText(this, "Cập nhật thành công!", Toast.LENGTH_SHORT).show();
            finish();
        });

        // Xóa sinh viên
        btnDelete.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Xác nhận xóa")
                    .setMessage("Bạn có muốn xóa sinh viên này khỏi CSDL?")
                    .setPositiveButton("Có", (dialog, which) -> {
                        dbHelper.deleteStudent(currentStudent.getId());
                        Toast.makeText(this, "Đã xóa sinh viên!", Toast.LENGTH_SHORT).show();
                        finish();
                    })
                    .setNegativeButton("Hủy", null)
                    .show();
        });
    }
}