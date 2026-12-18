package com.example.surveyapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*

class MainActivity : AppCompatActivity() {
    // (4) lateinit var: 객체를 나중에 초기화하는 변경 가능한 변수이다.
    private lateinit var radioGroupGrade: RadioGroup
    private lateinit var chkAndroid: CheckBox
    private lateinit var chkWebApp: CheckBox
    private lateinit var chkJs: CheckBox
    private lateinit var chkPython: CheckBox
    private lateinit var chkAi: CheckBox
    private lateinit var btnSubmit: Button
    private lateinit var textResult: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // (5) XML 레이아웃을 액티비티 화면에 연결한다.
        setContentView(R.layout.activity_main)

        radioGroupGrade = findViewById(R.id.radioGroupGrade)
        chkAndroid = findViewById(R.id.chkAndroid)
        chkWebApp = findViewById(R.id.chkWebApp)
        chkJs = findViewById(R.id.chkJs)
        chkPython = findViewById(R.id.chkPython)
        chkAi = findViewById(R.id.chkAi)
        btnSubmit = findViewById(R.id.btnSubmit)
        textResult = findViewById(R.id.textResult)

        // (6) 제출 버튼 클릭 시 람다 내부 코드를 실행한다.
        btnSubmit.setOnClickListener {
            // (7) 선택된 RadioButton의 ID를 가져온다. 미선택 시 -1이다.
            val selectedRadioId = radioGroupGrade.checkedRadioButtonId
            val gradeText = if (selectedRadioId != -1) {
                findViewById<RadioButton>(selectedRadioId).text.toString()
            } else { "미선택" }

            val selectedSubjects = mutableListOf<String>()
            // (8) isChecked로 체크 여부를 확인하고 add로 과목을 추가한다.
            if (chkAndroid.isChecked) selectedSubjects.add("안드로이드앱")
            if (chkWebApp.isChecked) selectedSubjects.add("웹앱")
            if (chkJs.isChecked) selectedSubjects.add("자바스크립트")
            if (chkPython.isChecked) selectedSubjects.add("파이썬")
            if (chkAi.isChecked) selectedSubjects.add("인공지능")

            // (9) size로 선택한 과목 수를 확인하여 2개 미만이면 실패 처리한다.
            if (selectedSubjects.size < 2) {
                Toast.makeText(applicationContext, "⚠ 2개 이상 선택해 주세요!", Toast.LENGTH_SHORT).show()
                textResult.text = "⚠ 제출 실패: 최소 2개 이상 선택해야 합니다."
                // (10) 클릭 람다를 조기 종료하여 성공 코드 실행을 막는다.
                return@setOnClickListener
            }

            val subjectText = selectedSubjects.joinToString(", ")
            textResult.text = "=== [제출 성공] ===\n• 학년: $gradeText\n• 과목: $subjectText"
            Toast.makeText(applicationContext, "설문이 제출되었습니다!", Toast.LENGTH_SHORT).show()
        }
    }
}
