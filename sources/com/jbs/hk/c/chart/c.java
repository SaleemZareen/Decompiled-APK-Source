package com.jbs.hk.c.chart;

import android.graphics.Color;

/* JADX INFO: compiled from: C2881h.java */
/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float[] f10128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f10129b;

    public c(float f2, float f3, float f4) {
        float[] fArr = {f2, f3, f4};
        this.f10128a = fArr;
        this.f10129b = Color.HSVToColor(fArr);
    }

    public int a() {
        return this.f10129b;
    }
}
