package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class jc extends gc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ic f5920a = new ic();

    jc() {
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.gc
    public final void a(Throwable th, Throwable th2) {
        if (th2 == th) {
            throw new IllegalArgumentException("Self suppression is not allowed.", th2);
        }
        this.f5920a.a(th, true).add(th2);
    }
}
