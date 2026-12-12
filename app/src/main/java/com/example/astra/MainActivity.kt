package com.example.astra
import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.provider.Settings
import android.widget.*
import android.view.Gravity
import android.graphics.Color
class MainActivity : Activity() {
 override fun onCreate(savedInstanceState: Bundle?) {
  super.onCreate(savedInstanceState)
  val root=LinearLayout(this).apply { orientation=1; setPadding(28,32,28,24); setBackgroundColor(Color.rgb(15,17,28)) }
  fun label(s:String,size:Float)=TextView(this).apply { text=s; textSize=size; setTextColor(Color.WHITE); gravity=Gravity.CENTER; setPadding(0,12,0,18) }
  val title=label("ASTRA AI",28f)
  val key=EditText(this).apply { hint="Chave de API"; setTextColor(-1); setHintTextColor(0xffaaaaaa.toInt()); inputType=129 }
  val prompt=EditText(this).apply { hint="O que você quer fazer?"; setTextColor(-1); setHintTextColor(0xffaaaaaa.toInt()) }
  val info=label("Protótipo inicial. Integração com IA e execução de tarefas ainda não implementadas.",14f)
  val access=Button(this).apply { text="Abrir configurações de acessibilidade"; setOnClickListener { startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) } }
  root.addView(title); root.addView(key); root.addView(prompt); root.addView(access); root.addView(info)
  setContentView(root)
 }
}