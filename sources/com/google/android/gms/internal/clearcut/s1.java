package com.google.android.gms.internal.clearcut;

/* JADX INFO: loaded from: classes.dex */
abstract class s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final s1 f5482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final s1 f5483b;

    static {
        t1 t1Var = null;
        f5482a = new u1();
        f5483b = new v1();
    }

    private s1() {
    }

    static s1 c() {
        return f5482a;
    }

    static s1 d() {
        return f5483b;
    }

    abstract void a(Object obj, long j);

    abstract <L> void b(Object obj, Object obj2, long j);
}
