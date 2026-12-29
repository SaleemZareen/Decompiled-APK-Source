package com.google.firebase.components;

/* JADX INFO: compiled from: Lazy.java */
/* JADX INFO: loaded from: classes.dex */
public class t<T> implements com.google.firebase.o.b<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f8090c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Object f8091a = f8090c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile com.google.firebase.o.b<T> f8092b;

    public t(com.google.firebase.o.b<T> bVar) {
        this.f8092b = bVar;
    }

    @Override // com.google.firebase.o.b
    public T get() {
        T t = (T) this.f8091a;
        Object obj = f8090c;
        if (t == obj) {
            synchronized (this) {
                t = (T) this.f8091a;
                if (t == obj) {
                    t = this.f8092b.get();
                    this.f8091a = t;
                    this.f8092b = null;
                }
            }
        }
        return t;
    }
}
