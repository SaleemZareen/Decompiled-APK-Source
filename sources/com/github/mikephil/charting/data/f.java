package com.github.mikephil.charting.data;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: BaseEntry.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f4409f;
    private Object g;
    private Drawable h;

    public f() {
        this.f4409f = 0.0f;
        this.g = null;
        this.h = null;
    }

    public Object a() {
        return this.g;
    }

    public Drawable b() {
        return this.h;
    }

    public float c() {
        return this.f4409f;
    }

    public void d(Object obj) {
        this.g = obj;
    }

    public void e(float f2) {
        this.f4409f = f2;
    }

    public f(float f2) {
        this.f4409f = 0.0f;
        this.g = null;
        this.h = null;
        this.f4409f = f2;
    }

    public f(float f2, Object obj) {
        this(f2);
        this.g = obj;
    }
}
