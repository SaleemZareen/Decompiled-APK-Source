package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: MapEntryLite.java */
/* JADX INFO: loaded from: classes.dex */
public class j0<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a<K, V> f9797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final K f9798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final V f9799c;

    /* JADX INFO: compiled from: MapEntryLite.java */
    static class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final r1.b f9800a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final K f9801b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final r1.b f9802c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final V f9803d;

        public a(r1.b bVar, K k, r1.b bVar2, V v) {
            this.f9800a = bVar;
            this.f9801b = k;
            this.f9802c = bVar2;
            this.f9803d = v;
        }
    }

    private j0(r1.b bVar, K k, r1.b bVar2, V v) {
        this.f9797a = new a<>(bVar, k, bVar2, v);
        this.f9798b = k;
        this.f9799c = v;
    }

    static <K, V> int b(a<K, V> aVar, K k, V v) {
        return t.d(aVar.f9800a, 1, k) + t.d(aVar.f9802c, 2, v);
    }

    public static <K, V> j0<K, V> d(r1.b bVar, K k, r1.b bVar2, V v) {
        return new j0<>(bVar, k, bVar2, v);
    }

    static <K, V> void e(CodedOutputStream codedOutputStream, a<K, V> aVar, K k, V v) throws IOException {
        t.z(codedOutputStream, aVar.f9800a, 1, k);
        t.z(codedOutputStream, aVar.f9802c, 2, v);
    }

    public int a(int i, K k, V v) {
        return CodedOutputStream.U(i) + CodedOutputStream.C(b(this.f9797a, k, v));
    }

    a<K, V> c() {
        return this.f9797a;
    }
}
