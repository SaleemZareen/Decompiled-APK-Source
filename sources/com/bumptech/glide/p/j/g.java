package com.bumptech.glide.p.j;

import com.bumptech.glide.r.k;

/* JADX INFO: compiled from: SimpleTarget.java */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class g<Z> extends a<Z> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f3611c;

    public g() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // com.bumptech.glide.p.j.i
    public void a(h hVar) {
    }

    @Override // com.bumptech.glide.p.j.i
    public final void j(h hVar) {
        if (k.r(this.f3610b, this.f3611c)) {
            hVar.h(this.f3610b, this.f3611c);
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + this.f3610b + " and height: " + this.f3611c + ", either provide dimensions in the constructor or call override()");
    }

    public g(int i, int i2) {
        this.f3610b = i;
        this.f3611c = i2;
    }
}
