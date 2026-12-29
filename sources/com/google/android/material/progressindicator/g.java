package com.google.android.material.progressindicator;

import android.animation.Animator;

/* JADX INFO: compiled from: IndeterminateAnimatorDelegate.java */
/* JADX INFO: loaded from: classes.dex */
abstract class g<T extends Animator> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected h f7544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final float[] f7545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int[] f7546c;

    protected g(int i) {
        this.f7545b = new float[i * 2];
        this.f7546c = new int[i];
    }

    abstract void a();

    protected float b(int i, int i2, int i3) {
        return (i - i2) / i3;
    }

    public abstract void c();

    public abstract void d(a.u.a.a.b bVar);

    protected void e(h hVar) {
        this.f7544a = hVar;
    }

    abstract void f();

    abstract void g();

    public abstract void h();
}
