package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.google.android.material.progressindicator.c;

/* JADX INFO: compiled from: DrawingDelegate.java */
/* JADX INFO: loaded from: classes.dex */
abstract class f<S extends c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    S f7542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected e f7543b;

    public f(S s) {
        this.f7542a = s;
    }

    abstract void a(Canvas canvas, float f2);

    abstract void b(Canvas canvas, Paint paint, float f2, float f3, int i);

    abstract void c(Canvas canvas, Paint paint);

    abstract int d();

    abstract int e();

    protected void f(e eVar) {
        this.f7543b = eVar;
    }

    void g(Canvas canvas, float f2) {
        this.f7542a.e();
        a(canvas, f2);
    }
}
