package com.google.firebase.components;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<T>] */
/* JADX INFO: compiled from: OptionalProvider.java */
/* JADX INFO: loaded from: classes.dex */
class x<T> implements com.google.firebase.o.b<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.firebase.o.a<Object> f8097c = v.b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.firebase.o.b<Object> f8098d = w.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.google.firebase.o.a<T> f8099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile com.google.firebase.o.b<T> f8100b;

    private x(com.google.firebase.o.a<T> aVar, com.google.firebase.o.b<T> bVar) {
        this.f8099a = aVar;
        this.f8100b = bVar;
    }

    static <T> x<T> a() {
        return new x<>(f8097c, f8098d);
    }

    static /* synthetic */ void b(com.google.firebase.o.b bVar) {
    }

    static /* synthetic */ Object c() {
        return null;
    }

    void d(com.google.firebase.o.b<T> bVar) {
        com.google.firebase.o.a<T> aVar;
        if (this.f8100b != f8098d) {
            throw new IllegalStateException("provide() can be called only once.");
        }
        synchronized (this) {
            aVar = this.f8099a;
            this.f8099a = null;
            this.f8100b = bVar;
        }
        aVar.a(bVar);
    }

    @Override // com.google.firebase.o.b
    public T get() {
        return this.f8100b.get();
    }
}
