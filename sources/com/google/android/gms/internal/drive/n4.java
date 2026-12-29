package com.google.android.gms.internal.drive;

/* JADX INFO: loaded from: classes.dex */
abstract class n4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final n4 f5630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final n4 f5631b;

    static {
        o4 o4Var = null;
        f5630a = new p4();
        f5631b = new q4();
    }

    private n4() {
    }

    static n4 c() {
        return f5630a;
    }

    static n4 d() {
        return f5631b;
    }

    abstract void a(Object obj, long j);

    abstract <L> void b(Object obj, Object obj2, long j);
}
