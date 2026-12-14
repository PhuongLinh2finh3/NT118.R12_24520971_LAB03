package com.example.lab03;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ListView lvContacts;
    private DatabaseHandler db;
    private List<Contact> contactList;
    private ArrayAdapter<Contact> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        lvContacts = findViewById(R.id.lv_contacts);
        db = new DatabaseHandler(this);

        // Khởi tạo dữ liệu mẫu nếu CSDL trống
        if (db.getAllContacts().isEmpty()) {
            db.addContact(new Contact("Trần Thị Phương Linh", "24520971"));
            db.addContact(new Contact("Nguyễn Đăng Khánh", "2452xxxx"));
            db.addContact(new Contact("Nguyễn Trần Khánh Đan", "2452xxxx"));
            db.addContact(new Contact("Nguyễn Trần Linh Phúc", "2452xxxx"));
        }

        loadData();

        // Xử lý sự kiện Long Click (nhấn giữ lâu) để xóa khỏi SQLite
        lvContacts.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                Contact selectedContact = contactList.get(position);

                new AlertDialog.Builder(MainActivity.this)
                        .setTitle("Xóa Liên Hệ")
                        .setMessage("Bạn có chắc chắn muốn xóa " + selectedContact.getName() + " không?")
                        .setPositiveButton("Xóa", (dialog, which) -> {
                            db.deleteContact(selectedContact);
                            Toast.makeText(MainActivity.this, "Đã xóa " + selectedContact.getName(), Toast.LENGTH_SHORT).show();
                            loadData(); // Cập nhật lại danh sách
                        })
                        .setNegativeButton("Hủy", null)
                        .show();

                return true;
            }
        });
    }

    private void loadData() {
        contactList = db.getAllContacts();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, contactList);
        lvContacts.setAdapter(adapter);
    }
}
