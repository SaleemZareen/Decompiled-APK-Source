package com.google.firebase.auth.internal;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class z implements com.google.android.gms.common.api.internal.c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ a0 f8016a;

    z(a0 a0Var) {
        this.f8016a = a0Var;
    }

    @Override // com.google.android.gms.common.api.internal.c.a
    public final void a(boolean z) {
        if (z) {
            this.f8016a.f7959c = true;
            this.f8016a.c();
        } else {
            this.f8016a.f7959c = false;
            if (this.f8016a.g()) {
                this.f8016a.f7958b.a();
            }
        }
    }
}
