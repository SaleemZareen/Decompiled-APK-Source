package com.jbs.hk.c.chart;

import android.graphics.Paint;
import android.graphics.RectF;

/* JADX INFO: compiled from: C4076a.java */
/* JADX INFO: loaded from: classes2.dex */
public class d extends g<b> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected float f10130e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected float f10131f;
    protected float g;
    protected float h;
    protected float i;
    protected float j;
    protected RectF k;
    protected Paint l;
    protected e m;
    protected Paint n;
    protected float o;
    protected float p;
    protected float q;
    protected RectF r;
    protected Paint s;

    public d(e eVar) {
        this.m = eVar;
    }

    public void b() {
        new Paint().setAntiAlias(true);
        int i = this.f10139a;
        float f2 = i / 2;
        this.f10130e = f2;
        int i2 = this.f10140b;
        float f3 = i2 / 2;
        this.f10131f = f3;
        if (i > i2) {
            this.i = f3;
        } else {
            this.i = f2;
        }
        float fD = this.m.d();
        float fA = ((this.i - this.m.a()) - this.m.b()) - this.m.d();
        this.p = fA;
        this.o = fA + (this.m.a() / 2.0f);
        float f4 = this.p;
        float f5 = f4 / 2.0f;
        this.g = f5;
        float f6 = f4 / 18.0f;
        this.q = f6 * 2.0f;
        this.h = (f4 / 3.0f) + f6;
        float f7 = this.f10130e;
        float f8 = f7 - f5;
        float f9 = this.f10131f;
        float f10 = f9 - f5;
        float f11 = f7 + f5;
        float f12 = f9 + f5;
        this.k = new RectF(f8, f10, f11, f12);
        float f13 = this.f10130e;
        float f14 = this.h;
        float f15 = this.f10131f;
        this.r = new RectF(f13 - f14, f15 - f14, f13 + f14, f15 + f14);
        float f16 = this.g / 2.0f;
        new RectF(f8 + f16, f10 + f16, f11 - f16, f12 - f16);
        float f17 = this.f10130e;
        float f18 = this.g;
        new RectF(f17 - f18, fD, f17 + f18, this.f10140b - fD);
        Paint paint = new Paint();
        this.l = paint;
        paint.setAntiAlias(true);
        this.l.setStyle(Paint.Style.STROKE);
        this.l.setStrokeWidth(this.p / 3.0f);
        Paint paint2 = new Paint();
        this.n = paint2;
        paint2.setAntiAlias(true);
        this.n.setStyle(Paint.Style.STROKE);
        Paint paint3 = new Paint();
        this.s = paint3;
        paint3.setAntiAlias(true);
        this.s.setColor(-16777216);
        this.s.setAlpha(75);
        this.s.setStyle(Paint.Style.STROKE);
        this.s.setStrokeWidth(this.q);
    }
}
