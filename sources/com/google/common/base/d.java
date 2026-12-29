package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: compiled from: Equivalence.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class d<T> {

    /* JADX INFO: compiled from: Equivalence.java */
    static final class a extends d<Object> implements Serializable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final a f7824f = new a();
        private static final long serialVersionUID = 1;

        a() {
        }

        private Object readResolve() {
            return f7824f;
        }

        @Override // com.google.common.base.d
        protected boolean a(Object obj, Object obj2) {
            return obj.equals(obj2);
        }

        @Override // com.google.common.base.d
        protected int b(Object obj) {
            return obj.hashCode();
        }
    }

    /* JADX INFO: compiled from: Equivalence.java */
    static final class b extends d<Object> implements Serializable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final b f7825f = new b();
        private static final long serialVersionUID = 1;

        b() {
        }

        private Object readResolve() {
            return f7825f;
        }

        @Override // com.google.common.base.d
        protected boolean a(Object obj, Object obj2) {
            return false;
        }

        @Override // com.google.common.base.d
        protected int b(Object obj) {
            return System.identityHashCode(obj);
        }
    }

    protected d() {
    }

    public static d<Object> c() {
        return a.f7824f;
    }

    public static d<Object> f() {
        return b.f7825f;
    }

    protected abstract boolean a(T t, T t2);

    protected abstract int b(T t);

    public final boolean d(T t, T t2) {
        if (t == t2) {
            return true;
        }
        if (t == null || t2 == null) {
            return false;
        }
        return a(t, t2);
    }

    public final int e(T t) {
        if (t == null) {
            return 0;
        }
        return b(t);
    }
}
