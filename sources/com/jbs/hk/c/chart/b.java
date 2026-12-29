package com.jbs.hk.c.chart;

import android.graphics.Bitmap;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: C2875b.java */
/* JADX INFO: loaded from: classes2.dex */
public class b extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected double f10122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f10123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f10124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f10125d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f10126e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f10127f;
    private Bitmap g;

    public b() {
        this.f10126e = false;
    }

    public Bitmap a() {
        return this.g;
    }

    public void b(double d2) {
        this.f10122a = d2;
    }

    public void c(float f2, float f3) {
        this.f10127f = f3;
        this.f10124c = f2;
        this.f10125d = f2 + f3;
    }

    public void d(boolean z) {
        this.f10126e = z;
    }

    public int e() {
        return this.f10123b;
    }

    public float f() {
        return this.f10125d;
    }

    public double g() {
        return this.f10122a;
    }

    public float h() {
        return this.f10124c;
    }

    public float i() {
        return this.f10127f;
    }

    public boolean j() {
        return this.f10126e;
    }

    public String toString() {
        return BuildConfig.FLAVOR + this.f10122a;
    }

    public b(double d2, int i, String str, int i2, Bitmap bitmap) {
        super(i2);
        this.f10126e = false;
        this.f10122a = d2;
        this.f10123b = i;
        this.g = bitmap;
    }
}
