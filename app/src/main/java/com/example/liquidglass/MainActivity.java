package com.example.liquidglass;
import android.app.*; import android.os.*; import android.content.*; import android.provider.Settings; import android.net.Uri; import android.view.*; import android.widget.*;
public class MainActivity extends Activity {
 public void onCreate(Bundle b){super.onCreate(b); LinearLayout l=new LinearLayout(this); l.setPadding(40,70,40,30); l.setOrientation(1); setContentView(l);
 TextView t=new TextView(this); t.setText("液态玻璃 V2 · 抖音\n\n免 Root 装饰悬浮层\n不修改抖音，不读取聊天内容。"); t.setTextSize(22); l.addView(t);
 Button overlay=new Button(this); overlay.setText("1. 开启悬浮窗权限"); l.addView(overlay); overlay.setOnClickListener(v->startActivity(new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,Uri.parse("package:"+getPackageName()))));
 Button access=new Button(this); access.setText("2. 开启无障碍自动识别"); l.addView(access); access.setOnClickListener(v->startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)));
 TextView label=new TextView(this); label.setText("玻璃强度（模拟透明效果）"); l.addView(label);
 SeekBar bar=new SeekBar(this); bar.setMax(70); bar.setProgress(getPreferences(0).getInt("alpha",40)); l.addView(bar); bar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(){public void onProgressChanged(SeekBar s,int p,boolean u){getPreferences(0).edit().putInt("alpha",p).apply();} public void onStartTrackingTouch(SeekBar s){} public void onStopTrackingTouch(SeekBar s){}});
 Switch side=new Switch(this); side.setText("显示右侧玻璃装饰"); side.setChecked(getPreferences(0).getBoolean("side",true)); l.addView(side); side.setOnCheckedChangeListener((v,c)->getPreferences(0).edit().putBoolean("side",c).apply());
 TextView tip=new TextView(this); tip.setText("设置后打开抖音即可。悬浮层不接收触摸；部分机型可能阻止叠加显示。若无法隐藏，请关闭无障碍服务。"); l.addView(tip);
 }
}
