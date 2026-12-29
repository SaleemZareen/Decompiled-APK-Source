package com.google.android.datatransport.cct.f;

/* JADX INFO: compiled from: LogEvent.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: compiled from: LogEvent.java */
    public static abstract class a {
        public abstract l a();

        public abstract a b(Integer num);

        public abstract a c(long j);

        public abstract a d(long j);

        public abstract a e(o oVar);

        abstract a f(byte[] bArr);

        abstract a g(String str);

        public abstract a h(long j);
    }

    private static a a() {
        return new f.b();
    }

    public static a i(String str) {
        a aVarA = a();
        aVarA.g(str);
        return aVarA;
    }

    public static a j(byte[] bArr) {
        a aVarA = a();
        aVarA.f(bArr);
        return aVarA;
    }

    public abstract Integer b();

    public abstract long c();

    public abstract long d();

    public abstract o e();

    public abstract byte[] f();

    public abstract String g();

    public abstract long h();
}
