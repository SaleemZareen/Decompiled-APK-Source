package com.google.firebase.auth;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class v implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ FirebaseAuth f8026f;

    v(FirebaseAuth firebaseAuth) {
        this.f8026f = firebaseAuth;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator it = this.f8026f.f7933d.iterator();
        while (it.hasNext()) {
            ((FirebaseAuth.a) it.next()).a(this.f8026f);
        }
    }
}
