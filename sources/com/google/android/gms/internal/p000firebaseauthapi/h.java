package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final h f5887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final h f5888b;

    static {
        e eVar = null;
        f5887a = new f(eVar);
        f5888b = new g(eVar);
    }

    /* synthetic */ h(e eVar) {
    }

    static h d() {
        return f5887a;
    }

    static h e() {
        return f5888b;
    }

    abstract <L> List<L> a(Object obj, long j);

    abstract void b(Object obj, long j);

    abstract <L> void c(Object obj, Object obj2, long j);
}
