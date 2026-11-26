package com.example.ffdemo;

import android.content.Context;
import android.graphics.*;
import android.view.View;
import java.util.*;

public class DemoView extends View {
    private final Paint p = new Paint(3);
    private final Random random = new Random(8);
    private final float[][] targets = new float[3][2];
    private final boolean[] enabled = {true,true,false,true,true,false};
    private int fov = 120;
    private long start = System.currentTimeMillis();

    public DemoView(Context c) {
        super(c);
        for (int i=0;i<targets.length;i++) {
            targets[i][0] = .22f + i*.27f;
            targets[i][1] = .38f + (i%2)*.10f;
        }
        setLayerType(View.LAYER_TYPE_SOFTWARE, null);
    }

    public void setFeature(int id, boolean value) { enabled[id] = value; invalidate(); }
    public void setFov(int value) { fov = value; invalidate(); }
    public void resetDemo() {
        start = System.currentTimeMillis();
        for (int i=0;i<targets.length;i++) {
            targets[i][0] = .22f + i*.27f;
            targets[i][1] = .38f + (i%2)*.10f;
        }
        invalidate();
    }

    @Override protected void onDraw(Canvas c) {
        super.onDraw(c);
        float w=getWidth(), h=getHeight();
        p.setColor(Color.rgb(22,27,32)); c.drawRect(0,0,w,h,p);
        p.setColor(Color.rgb(34,43,48)); p.setStyle(Paint.Style.STROKE); p.setStrokeWidth(2);
        for(int i=0;i<9;i++) c.drawLine(0,h*i/8f,w,h*i/8f,p);
        for(int i=0;i<7;i++) c.drawLine(w*i/6f,0,w*i/6f,h,p);
        p.setStyle(Paint.Style.FILL);
        p.setColor(Color.WHITE); p.setTextSize(13);
        c.drawText("CAMPO DE TESTE • ALVOS FICTÍCIOS", 14, 22, p);

        float cx=w/2, cy=h*.53f;
        if(enabled[4]) {
            p.setColor(Color.argb(45,255,70,70)); p.setStyle(Paint.Style.FILL);
            c.drawCircle(cx,cy,fov*.65f,p);
            p.setColor(Color.rgb(255,80,80)); p.setStyle(Paint.Style.STROKE); p.setStrokeWidth(2);
            c.drawCircle(cx,cy,fov*.65f,p);
            c.drawLine(cx-10,cy,cx+10,cy,p); c.drawLine(cx,cy-10,cx,cy+10,p);
            p.setStyle(Paint.Style.FILL);
        }

        float phase=(System.currentTimeMillis()-start)/1000f;
        for(int i=0;i<targets.length;i++) {
            float x=targets[i][0]*w + (float)Math.sin(phase*.8f+i)*w*.025f;
            float y=targets[i][1]*h + (float)Math.cos(phase*.7f+i)*h*.018f;
            float bw=48, bh=92;
            float left=x-bw/2, top=y-bh/2;
            if(enabled[1]) {
                p.setColor(Color.rgb(255,210,60)); p.setStrokeWidth(2);
                c.drawLine(cx,h-18,x,y+bh/2,p);
            }
            if(enabled[0]) {
                p.setColor(Color.rgb(80,255,130)); p.setStyle(Paint.Style.STROKE); p.setStrokeWidth(2);
                c.drawRect(left,top,left+bw,top+bh,p); p.setStyle(Paint.Style.FILL);
            }
            p.setColor(Color.rgb(210,190,170)); c.drawCircle(x,top+13,9,p);
            p.setColor(Color.rgb(80,130,190)); c.drawRoundRect(left+9,top+25,left+bw-9,top+65,8,8,p);
            p.setColor(Color.rgb(70,80,95)); c.drawRect(left+11,top+65,left+21,top+bh,p); c.drawRect(left+27,top+65,left+37,top+bh,p);

            if(enabled[2]) {
                p.setColor(Color.CYAN); p.setStrokeWidth(2);
                c.drawLine(x,top+22,x,top+64,p);
                c.drawLine(x,top+32,x-17,top+48,p); c.drawLine(x,top+32,x+17,top+48,p);
                c.drawLine(x,top+64,x-13,top+bh,p); c.drawLine(x,top+64,x+13,top+bh,p);
            }
            if(enabled[3]) {
                p.setColor(Color.WHITE); p.setTextSize(12);
                c.drawText("BOT_"+(i+1)+"  •  "+(12+i*8)+"m",left-12,top-7,p);
            }
            if(enabled[5] && i==1) {
                p.setColor(Color.MAGENTA); p.setStyle(Paint.Style.STROKE); p.setStrokeWidth(3);
                c.drawCircle(x,y,35,p); p.setStyle(Paint.Style.FILL);
                p.setColor(Color.WHITE); p.setTextSize(11);
                c.drawText("LOCK DEMO",x-31,y+bh/2+16,p);
            }
        }
        p.setColor(Color.LTGRAY); p.setTextSize(11);
        c.drawText("Alvos animados localmente • sem acesso a outros apps",14,h-12,p);
        postInvalidateDelayed(33);
    }
              }
