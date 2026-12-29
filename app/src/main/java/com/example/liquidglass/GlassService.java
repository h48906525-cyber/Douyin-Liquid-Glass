package com.example.liquidglass;
import android.accessibilityservice.AccessibilityService; import android.graphics.*; import android.graphics.drawable.GradientDrawable; import android.view.*; import android.view.accessibility.AccessibilityEvent; import android.provider.Settings;
public class GlassService extends AccessibilityService {
 View layer; WindowManager wm;
 public void onAccessibilityEvent(AccessibilityEvent e){ if(e.getEventType()!=AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED||e.getPackageName()==null)return; String p=e.getPackageName().toString(); if(p.equals("com.ss.android.ugc.aweme"))show(); else hide(); }
 public void onInterrupt(){hide();}
 void hide(){if(layer!=null&&wm!=null){try{wm.removeView(layer);}catch(Exception ignored){} layer=null;}}
 void show(){if(layer!=null||!Settings.canDrawOverlays(this))return; wm=(WindowManager)getSystemService(WINDOW_SERVICE); final int a=getSharedPreferences("MainActivity",0).getInt("alpha",40); final boolean side=getSharedPreferences("MainActivity",0).getBoolean("side",true);
 layer=new View(this){Paint p=new Paint(3); void capsule(Canvas c,float x,float y,float w,float h){p.setColor(Color.argb(a,225,242,255)); c.drawRoundRect(x,y,x+w,y+h,h/2,h/2,p); p.setStyle(Paint.Style.STROKE); p.setStrokeWidth(2); p.setColor(0x55FFFFFF); c.drawRoundRect(x,y,x+w,y+h,h/2,h/2,p); p.setStyle(Paint.Style.FILL); p.setColor(0x44FFFFFF); c.drawLine(x+h/2,y+2,x+w-h/2,y+2,p);}
 protected void onDraw(Canvas c){float d=getResources().getDisplayMetrics().density,w=getWidth(),h=getHeight(); capsule(c,18*d,h-70*d,w-36*d,44*d); if(side)for(int i=0;i<4;i++)capsule(c,w-54*d,h-(340-i*65)*d,42*d,42*d);}};
 WindowManager.LayoutParams lp=new WindowManager.LayoutParams(-1,-1,WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE|WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE|WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL|WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,PixelFormat.TRANSLUCENT);
 try{wm.addView(layer,lp);}catch(Exception ex){layer=null;}
 }
 public void onDestroy(){hide();super.onDestroy();}
}
