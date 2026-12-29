package com.google.android.datatransport.runtime.backends;

/* JADX INFO: compiled from: BackendRequest.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: compiled from: BackendRequest.java */
    public static abstract class a {
        public abstract f a();

        public abstract a b(Iterable<b.d.a.a.i.h> iterable);

        public abstract a c(byte[] bArr);
    }

    public static a a() {
        return new com.google.android.datatransport.runtime.backends.a.b();
    }

    public abstract Iterable<b.d.a.a.i.h> b();

    public abstract byte[] c();
}
