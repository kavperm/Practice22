package com.example.practice22;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Инициализируем кнопки
        Button btnFirst = findViewById(R.id.btn_first);
        Button btnSecond = findViewById(R.id.btn_second);
        Button btnThird = findViewById(R.id.btn_third);

        // Устанавливаем начальный фрагмент в динамический контейнер (например, FirstFragment)
        if (savedInstanceState == null) {
            // Загружаем первый фрагмент при первом создании активности
            loadFragment(new FirstFragment());
        }

        // Обработчики нажатий
        btnFirst.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loadFragment(new FirstFragment());
            }
        });

        btnSecond.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loadFragment(new SecondFragment());
            }
        });

        btnThird.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loadFragment(new ThirdFragment());
            }
        });
    }

    // Метод для загрузки фрагмента в динамический контейнер
    private void loadFragment(Fragment fragment) {
        FragmentManager fm = getSupportFragmentManager();
        FragmentTransaction transaction = fm.beginTransaction();
        transaction.replace(R.id.container_dynamic, fragment);
        // Добавляем транзакцию в back stack, чтобы при нажатии "Назад" возвращаться к предыдущему фрагменту
        transaction.addToBackStack(null);
        transaction.commit();
    }
}