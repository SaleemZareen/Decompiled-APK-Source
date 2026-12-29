package com.afollestad.materialdialogs.internal;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import com.afollestad.materialdialogs.e;

/* JADX INFO: compiled from: ThemeSingleton.java */
/* JADX INFO: loaded from: classes.dex */
public class c {
    private static c w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2982a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2983b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2984c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ColorStateList f2985d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f2986e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ColorStateList f2987f = null;
    public int g = 0;
    public int h = 0;
    public Drawable i = null;
    public int j = 0;
    public int k = 0;
    public ColorStateList l = null;
    public int m = 0;
    public int n = 0;
    public int o = 0;
    public int p = 0;
    public int q = 0;
    public e r;
    public e s;
    public e t;
    public e u;
    public e v;

    public c() {
        e eVar = e.START;
        this.r = eVar;
        this.s = eVar;
        this.t = e.END;
        this.u = eVar;
        this.v = eVar;
    }

    public static c a() {
        return b(true);
    }

    public static c b(boolean z) {
        if (w == null && z) {
            w = new c();
        }
        return w;
    }
}
