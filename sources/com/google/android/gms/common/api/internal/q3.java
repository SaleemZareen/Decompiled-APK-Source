package com.google.android.gms.common.api.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
final class q3 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ LifecycleCallback f4902f;
    final /* synthetic */ String g;
    final /* synthetic */ r3 h;

    q3(r3 r3Var, LifecycleCallback lifecycleCallback, String str) {
        this.h = r3Var;
        this.f4902f = lifecycleCallback;
        this.g = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r3 r3Var = this.h;
        if (r3Var.g > 0) {
            this.f4902f.f(r3Var.h != null ? r3Var.h.getBundle(this.g) : null);
        }
        if (this.h.g >= 2) {
            this.f4902f.j();
        }
        if (this.h.g >= 3) {
            this.f4902f.h();
        }
        if (this.h.g >= 4) {
            this.f4902f.k();
        }
        if (this.h.g >= 5) {
            this.f4902f.g();
        }
    }
}
