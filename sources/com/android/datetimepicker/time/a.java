package com.android.datetimepicker.time;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;

/* JADX INFO: compiled from: AmPmCirclesView.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends View {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Paint f3018f;
    private int g;
    private int h;
    private int i;
    private int j;
    private float k;
    private float l;
    private String m;
    private String n;
    private boolean o;
    private boolean p;
    private int q;
    private int r;
    private int s;
    private int t;
    private int u;
    private int v;

    public a(Context context) {
        super(context);
        this.f3018f = new Paint();
        this.o = false;
    }

    public int a(float f2, float f3) {
        if (!this.p) {
            return -1;
        }
        int i = this.t;
        int i2 = (int) ((f3 - i) * (f3 - i));
        int i3 = this.r;
        float f4 = i2;
        if (((int) Math.sqrt(((f2 - i3) * (f2 - i3)) + f4)) <= this.q) {
            return 0;
        }
        int i4 = this.s;
        return ((int) Math.sqrt((double) (((f2 - ((float) i4)) * (f2 - ((float) i4))) + f4))) <= this.q ? 1 : -1;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        int i2;
        if (getWidth() == 0 || !this.o) {
            return;
        }
        if (!this.p) {
            int width = getWidth() / 2;
            int height = getHeight() / 2;
            int iMin = (int) (Math.min(width, height) * this.k);
            int i3 = (int) (iMin * this.l);
            this.q = i3;
            this.f3018f.setTextSize((i3 * 3) / 4);
            int i4 = this.q;
            this.t = (height - (i4 / 2)) + iMin;
            this.r = (width - iMin) + i4;
            this.s = (width + iMin) - i4;
            this.p = true;
        }
        int i5 = this.h;
        int i6 = this.u;
        int i7 = 255;
        if (i6 == 0) {
            int i8 = this.j;
            i7 = this.g;
            i2 = 255;
            i = i5;
            i5 = i8;
        } else if (i6 == 1) {
            i = this.j;
            i2 = this.g;
        } else {
            i = i5;
            i2 = 255;
        }
        int i9 = this.v;
        if (i9 == 0) {
            i5 = this.j;
            i7 = this.g;
        } else if (i9 == 1) {
            i = this.j;
            i2 = this.g;
        }
        this.f3018f.setColor(i5);
        this.f3018f.setAlpha(i7);
        canvas.drawCircle(this.r, this.t, this.q, this.f3018f);
        this.f3018f.setColor(i);
        this.f3018f.setAlpha(i2);
        canvas.drawCircle(this.s, this.t, this.q, this.f3018f);
        this.f3018f.setColor(this.i);
        float fDescent = this.t - (((int) (this.f3018f.descent() + this.f3018f.ascent())) / 2);
        canvas.drawText(this.m, this.r, fDescent, this.f3018f);
        canvas.drawText(this.n, this.s, fDescent, this.f3018f);
    }

    public void setAmOrPm(int i) {
        this.u = i;
    }

    public void setAmOrPmPressed(int i) {
        this.v = i;
    }
}
