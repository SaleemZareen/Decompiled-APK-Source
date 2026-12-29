package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
abstract class t2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final t2 f6634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final t2 f6635b;

    static {
        w2 w2Var = null;
        f6634a = new v2();
        f6635b = new y2();
    }

    private t2() {
    }

    static t2 a() {
        return f6634a;
    }

    static t2 c() {
        return f6635b;
    }

    abstract <L> void b(Object obj, Object obj2, long j);

    abstract void d(Object obj, long j);
}
