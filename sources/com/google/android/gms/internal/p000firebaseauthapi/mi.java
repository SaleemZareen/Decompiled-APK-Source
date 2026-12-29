package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class mi implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ oi f5984f;
    final /* synthetic */ ni g;

    mi(ni niVar, oi oiVar) {
        this.g = niVar;
        this.f5984f = oiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.g.f6011f.g) {
            if (!this.g.f6011f.g.isEmpty()) {
                this.f5984f.a(this.g.f6011f.g.get(0), new Object[0]);
            }
        }
    }
}
