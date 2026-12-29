package com.google.firebase.auth;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class u implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ com.google.firebase.p.b f8025f;
    final /* synthetic */ FirebaseAuth g;

    u(FirebaseAuth firebaseAuth, com.google.firebase.p.b bVar) {
        this.g = firebaseAuth;
        this.f8025f = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator it = this.g.f7932c.iterator();
        while (it.hasNext()) {
            ((com.google.firebase.auth.internal.a) it.next()).a(this.f8025f);
        }
        Iterator it2 = this.g.f7931b.iterator();
        while (it2.hasNext()) {
            ((FirebaseAuth.b) it2.next()).a(this.g);
        }
    }
}
