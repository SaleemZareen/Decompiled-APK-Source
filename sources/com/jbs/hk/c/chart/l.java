package com.jbs.hk.c.chart;

import android.graphics.Bitmap;
import com.jbs.hk.c.database.Hkb_category;
import java.util.List;

/* JADX INFO: compiled from: ChartViewModel.java */
/* JADX INFO: loaded from: classes2.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f10148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f10149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f10150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Bitmap f10151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<Hkb_category> f10152e;

    public l(String str, float f2, Bitmap bitmap) {
        this(str, f2, -1, bitmap);
    }

    public Bitmap a() {
        return this.f10151d;
    }

    public int b() {
        return this.f10150c;
    }

    public String c() {
        return this.f10148a;
    }

    public float d() {
        return this.f10149b;
    }

    public String toString() {
        return "ChartViewModel{f7862a='" + this.f10148a + "', f7863b=" + this.f10149b + ", f7864c=" + this.f10150c + ", f7865d=" + this.f10151d + ", hkb_categories=" + this.f10152e + '}';
    }

    public l(String str, float f2, int i, Bitmap bitmap) {
        this.f10148a = str;
        this.f10149b = f2;
        this.f10150c = i;
        this.f10151d = bitmap;
    }
}
