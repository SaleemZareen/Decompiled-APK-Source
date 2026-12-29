package com.google.android.gms.common.api.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
final class s3 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ LifecycleCallback f4913f;
    final /* synthetic */ String g;
    final /* synthetic */ t3 h;

    s3(t3 t3Var, LifecycleCallback lifecycleCallback, String str) {
        this.h = t3Var;
        this.f4913f = lifecycleCallback;
        this.g = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t3 t3Var = this.h;
        if (t3Var.g > 0) {
            this.f4913f.f(t3Var.h != null ? t3Var.h.getBundle(this.g) : null);
        }
        if (this.h.g >= 2) {
            this.f4913f.j();
        }
        if (this.h.g >= 3) {
            this.f4913f.h();
        }
        if (this.h.g >= 4) {
            this.f4913f.k();
        }
        if (this.h.g >= 5) {
            this.f4913f.g();
        }
    }
}
