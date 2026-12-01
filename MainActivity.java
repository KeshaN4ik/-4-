package com.example.pr4;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
public class MainActivity extends AppCompatActivity {
    //объявляем переменные
    EditText fio, phone, adress;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        // Инициализация полей ввода
        fio = findViewById(R.id.fio);
        phone = findViewById(R.id.phone);
        adress = findViewById(R.id.adress);
    }
    //метод для вывода диалогового окна-подсказки
    public void AlertDialog(String title, String message) {
        AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
        builder.setTitle(title)
                .setMessage(message)
                .setCancelable(false)
                .setNegativeButton("OK", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.cancel();
                    }
                });
        AlertDialog alert = builder.create();
        alert.show();
    }
    //обработчик нажатия на кнопку
    public void OnArrange(View view) {
        //проверка поля ФИО
        if (fio.getText().length() == 0) {
            AlertDialog("Уведомление", "Пожалуйста, укажите Фамилию, Имя и Отчество.");
        }
        //проверка поля Телефон
        else if (phone.getText().length() == 0) {
            AlertDialog("Уведомление", "Пожалуйста, укажите номер телефона.");
        }
        //проверка поля Адрес
        else if (adress.getText().length() == 0) {
            AlertDialog("Уведомление", "Пожалуйста, укажите адрес доставки.");
        }
        //успешное оформление заказа
        else {
            AlertDialog("Уведомление", "Заказ оформлен.");
        }
    }
}
