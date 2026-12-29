package com.jbs.hk.c.components.custom_fonts;

import android.content.Context;
import android.graphics.Typeface;

/* JADX INFO: compiled from: TypeFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Typeface f10186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Typeface f10187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Typeface f10188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Typeface f10189d;

    public a(Context context) {
        this.f10186a = Typeface.createFromAsset(context.getAssets(), "fonts/Poppins-Regular.otf");
        this.f10187b = Typeface.createFromAsset(context.getAssets(), "fonts/Poppins-Medium.otf");
        this.f10188c = Typeface.createFromAsset(context.getAssets(), "fonts/Poppins-Black.otf");
        this.f10189d = Typeface.createFromAsset(context.getAssets(), "fonts/Poppins-SemiBold.otf");
    }

    public Typeface a() {
        return this.f10187b;
    }

    public Typeface b() {
        return this.f10188c;
    }

    public Typeface c() {
        return this.f10186a;
    }

    public Typeface d() {
        return this.f10189d;
    }
}
