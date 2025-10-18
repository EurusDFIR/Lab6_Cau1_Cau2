package com.example.lab6_bai2;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText edtName, edtCMND, edtAdditionalInfo;
    private RadioGroup rgEducation;
    private CheckBox cbDocBao, cbDocSach, cbDocCoding;
    private Button btnSubmit;
    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        databaseHelper = new DatabaseHelper(this);

        databaseHelper.getWritableDatabase();

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleSubmit();
            }
        });
    }

    private void initViews() {
        edtName = findViewById(R.id.edtName);
        edtCMND = findViewById(R.id.edtCMND);
        edtAdditionalInfo = findViewById(R.id.edtAdditionalInfo);
        rgEducation = findViewById(R.id.rgEducation);
        cbDocBao = findViewById(R.id.cbDocBao);
        cbDocSach = findViewById(R.id.cbDocSach);
        cbDocCoding = findViewById(R.id.cbDocCoding);
        btnSubmit = findViewById(R.id.btnSubmit);
    }

    private void handleSubmit() {
        String name = edtName.getText().toString().trim();
        String cmnd = edtCMND.getText().toString().trim();
        String additionalInfo = edtAdditionalInfo.getText().toString().trim();

        if (!validateInput(name, cmnd)) {
            return;
        }

        int selectedEducationId = rgEducation.getCheckedRadioButtonId();
        RadioButton selectedEducation = findViewById(selectedEducationId);
        String education = selectedEducation.getText().toString();

        StringBuilder hobbies = new StringBuilder();
        int selectedHobbiesCount = 0;

        if (cbDocBao.isChecked()) {
            hobbies.append("Đọc báo, ");
            selectedHobbiesCount++;
        }
        if (cbDocSach.isChecked()) {
            hobbies.append("Đọc sách, ");
            selectedHobbiesCount++;
        }
        if (cbDocCoding.isChecked()) {
            hobbies.append("Đọc coding, ");
            selectedHobbiesCount++;
        }

        if (selectedHobbiesCount == 0) {
            Toast.makeText(this, "Vui lòng chọn ít nhất 1 sở thích!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (hobbies.length() > 0) {
            hobbies.setLength(hobbies.length() - 2);
        }

        if (databaseHelper.checkPersonExists(cmnd)) {
            Person existingPerson = databaseHelper.getPersonByCMND(cmnd);
            showExistingPersonDialog(existingPerson);
        } else {
            long result = databaseHelper.insertPerson(name, cmnd, education, hobbies.toString(), additionalInfo);
            if (result != -1) {
                showPersonInfoDialog(name, cmnd, education, hobbies.toString(), additionalInfo);
                clearForm();
            } else {
                Toast.makeText(this, "Lỗi khi lưu thông tin!", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private boolean validateInput(String name, String cmnd) {
        if (name.length() < 3) {
            Toast.makeText(this, "Tên phải có ít nhất 3 ký tự!", Toast.LENGTH_SHORT).show();
            edtName.requestFocus();
            return false;
        }

        if (cmnd.length() != 9) {
            Toast.makeText(this, "CMND phải có đúng 9 chữ số!", Toast.LENGTH_SHORT).show();
            edtCMND.requestFocus();
            return false;
        }

        return true;
    }

    private void showPersonInfoDialog(String name, String cmnd, String education, String hobbies,
            String additionalInfo) {
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_person_info, null);

        TextView tvPersonInfo = dialogView.findViewById(R.id.tvPersonInfo);
        Button btnClose = dialogView.findViewById(R.id.btnClose);

        StringBuilder message = new StringBuilder();
        message.append(name).append("\n");
        message.append(cmnd).append("\n");
        message.append(education).append("\n");
        message.append(hobbies);

        if (!additionalInfo.isEmpty()) {
            message.append("\n--------------------------------\n");
            message.append("Thông tin bổ sung:\n");
            message.append(additionalInfo);
            message.append("\n--------------------------------");
        }

        tvPersonInfo.setText(message.toString());

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setView(dialogView);
        AlertDialog dialog = builder.create();

        btnClose.setOnClickListener(v -> dialog.dismiss());

        dialog.show();

        int count = databaseHelper.getPersonCount();
        Toast.makeText(this, "Số người trong DB: " + count, Toast.LENGTH_SHORT).show();
    }

    private void showExistingPersonDialog(Person person) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Thông tin cá nhân đã tồn tại");
        builder.setMessage("Thông tin cá nhân đã tồn tại. Có tiến hành cập nhật không?");

        builder.setPositiveButton("YES", (dialog, which) -> {
            String name = edtName.getText().toString().trim();
            String additionalInfo = edtAdditionalInfo.getText().toString().trim();

            int selectedEducationId = rgEducation.getCheckedRadioButtonId();
            RadioButton selectedEducation = findViewById(selectedEducationId);
            String education = selectedEducation.getText().toString();

            // Get selected hobbies
            StringBuilder hobbies = new StringBuilder();
            if (cbDocBao.isChecked())
                hobbies.append("Đọc báo, ");
            if (cbDocSach.isChecked())
                hobbies.append("Đọc sách, ");
            if (cbDocCoding.isChecked())
                hobbies.append("Đọc coding, ");

            if (hobbies.length() > 0) {
                hobbies.setLength(hobbies.length() - 2);
            }

            int result = databaseHelper.updatePerson(person.getCmnd(), name, education, hobbies.toString(),
                    additionalInfo);
            if (result > 0) {
                showPersonInfoDialog(name, person.getCmnd(), education, hobbies.toString(), additionalInfo);
                clearForm();
            } else {
                Toast.makeText(MainActivity.this, "Lỗi khi cập nhật thông tin!", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("NO", (dialog, which) -> {
            showPersonInfoDialog(person.getName(), person.getCmnd(), person.getEducation(),
                    person.getHobbies(), person.getAdditionalInfo());
        });

        builder.show();
    }

    private void clearForm() {
        edtName.setText("");
        edtCMND.setText("");
        edtAdditionalInfo.setText("");
        rgEducation.check(R.id.rbDaiHoc);
        cbDocBao.setChecked(true);
        cbDocSach.setChecked(false);
        cbDocCoding.setChecked(true);
    }
}