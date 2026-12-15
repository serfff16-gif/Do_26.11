package com.example.myapplication;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.transition.TransitionManager;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;


public class MainActivity extends AppCompatActivity {
    // Координата X в момент нажатия ACTION_UP
    int start_x = 0;
    // Координата Y в момент нажатия ACTION_DOWN
    int end_x = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }
    // Метод обработки касаний экрана
    @Override
    public boolean onTouchEvent(MotionEvent event) {
        switch (event.getAction()) {
            case MotionEvent.ACTION_UP:
                // Фиксируем координату X при нажатии
                start_x = (int) event.getX();
                break;
            case MotionEvent.ACTION_DOWN:
                // Фиксируем координату X при отпускании
                end_x = (int) event.getX();
                break;
        }
        // Если обе координаты получены
        if (start_x != 0 && end_x != 0) {
            if (start_x > end_x) {
                // свайп влево экран авторизации
                changeScreen(R.layout.activity_main);
            } else if (start_x < end_x) {
                // свайп вправо экран регистрации
                changeScreen(R.layout.regin);
            }
            // Сбрасываем координаты для следующего касания
            start_x = 0;
            end_x = 0;
        }

        return false;
    }
    // Метод смены экрана с плавной анимацией
    private void changeScreen(int layoutRes) {
        // Корневой контейнер текущей Activity
        ViewGroup root = findViewById(android.R.id.content);
        // Запускаем отложенный переход
        TransitionManager.beginDelayedTransition(root);
        // Устанавливаем новый layout
        setContentView(layoutRes);
    }
}