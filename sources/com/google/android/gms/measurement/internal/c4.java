package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
abstract class c4 extends b3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f6795b;

    c4(o4 o4Var) {
        super(o4Var);
        this.f6902a.o();
    }

    final boolean i() {
        return this.f6795b;
    }

    protected final void j() {
        if (!i()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void k() {
        if (this.f6795b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (m()) {
            return;
        }
        this.f6902a.p();
        this.f6795b = true;
    }

    public final void l() {
        if (this.f6795b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        n();
        this.f6902a.p();
        this.f6795b = true;
    }

    protected abstract boolean m();

    protected void n() {
    }
}
