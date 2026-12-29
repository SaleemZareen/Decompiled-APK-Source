package com.google.firebase.installations.q;

/* JADX INFO: compiled from: TokenResult.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: compiled from: TokenResult.java */
    public static abstract class a {
        public abstract f a();

        public abstract a b(b bVar);

        public abstract a c(String str);

        public abstract a d(long j);
    }

    /* JADX INFO: compiled from: TokenResult.java */
    public enum b {
        OK,
        BAD_CONFIG,
        AUTH_ERROR
    }

    public static a a() {
        com.google.firebase.installations.q.b.C0276b c0276b = new com.google.firebase.installations.q.b.C0276b();
        c0276b.d(0L);
        return c0276b;
    }

    public abstract b b();

    public abstract String c();

    public abstract long d();
}
