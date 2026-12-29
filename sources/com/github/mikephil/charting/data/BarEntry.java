package com.github.mikephil.charting.data;

import android.annotation.SuppressLint;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ParcelCreator"})
public class BarEntry extends Entry {
    private float[] j;
    private b.c.a.a.e.i[] k;
    private float l;
    private float m;

    public BarEntry(float f2, float f3) {
        super(f2, f3);
    }

    @Override // com.github.mikephil.charting.data.f
    public float c() {
        return super.c();
    }

    public float g() {
        return this.l;
    }

    public float h() {
        return this.m;
    }

    public b.c.a.a.e.i[] i() {
        return this.k;
    }

    public float[] j() {
        return this.j;
    }

    public boolean k() {
        return this.j != null;
    }

    public BarEntry(float f2, float f3, Object obj) {
        super(f2, f3, obj);
    }
}
