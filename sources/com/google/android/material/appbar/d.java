package com.google.android.material.appbar;

import a.h.l.u;
import android.view.View;

/* JADX INFO: compiled from: ViewOffsetHelper.java */
/* JADX INFO: loaded from: classes.dex */
class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f7288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f7289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f7290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f7291d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f7292e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f7293f = true;
    private boolean g = true;

    public d(View view) {
        this.f7288a = view;
    }

    void a() {
        View view = this.f7288a;
        u.Y(view, this.f7291d - (view.getTop() - this.f7289b));
        View view2 = this.f7288a;
        u.X(view2, this.f7292e - (view2.getLeft() - this.f7290c));
    }

    public int b() {
        return this.f7289b;
    }

    public int c() {
        return this.f7291d;
    }

    void d() {
        this.f7289b = this.f7288a.getTop();
        this.f7290c = this.f7288a.getLeft();
    }

    public boolean e(int i) {
        if (!this.g || this.f7292e == i) {
            return false;
        }
        this.f7292e = i;
        a();
        return true;
    }

    public boolean f(int i) {
        if (!this.f7293f || this.f7291d == i) {
            return false;
        }
        this.f7291d = i;
        a();
        return true;
    }
}
