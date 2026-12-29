package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
abstract class v6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final v6 f6486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final v6 f6487b;

    static {
        s6 s6Var = null;
        f6486a = new t6(s6Var);
        f6487b = new u6(s6Var);
    }

    /* synthetic */ v6(s6 s6Var) {
    }

    static v6 c() {
        return f6486a;
    }

    static v6 d() {
        return f6487b;
    }

    abstract void a(Object obj, long j);

    abstract <L> void b(Object obj, Object obj2, long j);
}
