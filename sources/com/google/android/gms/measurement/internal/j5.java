package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
abstract class j5 extends i5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f6916b;

    j5(o4 o4Var) {
        super(o4Var);
        this.f6902a.o();
    }

    protected abstract boolean i();

    protected void j() {
    }

    final boolean k() {
        return this.f6916b;
    }

    protected final void l() {
        if (!k()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void m() {
        if (this.f6916b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (i()) {
            return;
        }
        this.f6902a.p();
        this.f6916b = true;
    }

    public final void n() {
        if (this.f6916b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        j();
        this.f6902a.p();
        this.f6916b = true;
    }
}
