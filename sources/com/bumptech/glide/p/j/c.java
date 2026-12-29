package com.bumptech.glide.p.j;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.r.k;

/* JADX INFO: compiled from: CustomTarget.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class c<T> implements i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f3607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.bumptech.glide.p.c f3609c;

    public c() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // com.bumptech.glide.p.j.i
    public final void a(h hVar) {
    }

    @Override // com.bumptech.glide.p.j.i
    public void c(Drawable drawable) {
    }

    @Override // com.bumptech.glide.m.i
    public void d() {
    }

    @Override // com.bumptech.glide.p.j.i
    public void e(Drawable drawable) {
    }

    @Override // com.bumptech.glide.m.i
    public void f() {
    }

    @Override // com.bumptech.glide.p.j.i
    public final com.bumptech.glide.p.c g() {
        return this.f3609c;
    }

    @Override // com.bumptech.glide.m.i
    public void i() {
    }

    @Override // com.bumptech.glide.p.j.i
    public final void j(h hVar) {
        hVar.h(this.f3607a, this.f3608b);
    }

    @Override // com.bumptech.glide.p.j.i
    public final void k(com.bumptech.glide.p.c cVar) {
        this.f3609c = cVar;
    }

    public c(int i, int i2) {
        if (k.r(i, i2)) {
            this.f3607a = i;
            this.f3608b = i2;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + i + " and height: " + i2);
    }
}
