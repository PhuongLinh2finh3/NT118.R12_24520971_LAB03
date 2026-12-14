package com.example.lab03.student;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.lab03.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.List;

public class StudentListActivity extends AppCompatActivity {

    private RecyclerView rvStudents;
    private StudentAdapter adapter;
    private StudentDatabaseHelper dbHelper;
    private List<Student> studentList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_list);

        rvStudents = findViewById(R.id.rv_students);
        FloatingActionButton fabAdd = findViewById(R.id.fab_add);
        dbHelper = new StudentDatabaseHelper(this);

        rvStudents.setLayoutManager(new LinearLayoutManager(this));

        // Khởi tạo dữ liệu sinh viên mẫu nếu CSDL trống
        if (dbHelper.getAllStudents().isEmpty()) {
            dbHelper.addStudent(new Student("24520971", "Trần Thị Phương Linh", "linh@gmail.com", "0901234567"));
            dbHelper.addStudent(new Student("24520001", "Nguyễn Đăng Khánh", "khanh@gmail.com", "0902345678"));
        }

        fabAdd.setOnClickListener(v -> showAddDialog());
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadStudentData();
    }

    private void loadStudentData() {
        studentList = dbHelper.getAllStudents();
        adapter = new StudentAdapter(studentList, student -> {
            Intent intent = new Intent(StudentListActivity.this, DetailStudentActivity.class);
            intent.putExtra("STUDENT_DATA", student);
            startActivity(intent);
        });
        rvStudents.setAdapter(adapter);
    }

    private void showAddDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Thêm Sinh Viên Mới");

        View view = LayoutInflater.from(this).inflate(R.layout.dialog_add_student, null);
        EditText etMssv = view.findViewById(R.id.et_dialog_mssv);
        EditText etName = view.findViewById(R.id.et_dialog_name);
        EditText etEmail = view.findViewById(R.id.et_dialog_email);
        EditText etPhone = view.findViewById(R.id.et_dialog_phone);

        builder.setView(view);
        builder.setPositiveButton("Thêm", (dialog, which) -> {
            String mssv = etMssv.getText().toString().trim();
            String name = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();

            if (!mssv.isEmpty() && !name.isEmpty()) {
                dbHelper.addStudent(new Student(mssv, name, email, phone));
                loadStudentData();
                Toast.makeText(this, "Đã thêm thành công!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Vui lòng nhập MSSV và Họ Tên", Toast.LENGTH_SHORT).show();
            }
        });
        builder.setNegativeButton("Hủy", null);
        builder.show();
    }
}