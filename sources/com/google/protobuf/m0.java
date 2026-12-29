package com.google.protobuf;

import java.util.Map;

/* JADX INFO: compiled from: MapFieldSchemaLite.java */
/* JADX INFO: loaded from: classes.dex */
class m0 implements l0 {
    m0() {
    }

    private static <K, V> int a(int i, Object obj, Object obj2) {
        k0 k0Var = (k0) obj;
        j0 j0Var = (j0) obj2;
        int iA = 0;
        if (k0Var.isEmpty()) {
            return 0;
        }
        for (Map.Entry<K, V> entry : k0Var.entrySet()) {
            iA += j0Var.a(i, entry.getKey(), entry.getValue());
        }
        return iA;
    }

    private static <K, V> k0<K, V> b(Object obj, Object obj2) {
        k0<K, V> k0VarP = (k0) obj;
        k0<K, V> k0Var = (k0) obj2;
        if (!k0Var.isEmpty()) {
            if (!k0VarP.k()) {
                k0VarP = k0VarP.p();
            }
            k0VarP.m(k0Var);
        }
        return k0VarP;
    }

    @Override // com.google.protobuf.l0
    public Object c(Object obj, Object obj2) {
        return b(obj, obj2);
    }

    @Override // com.google.protobuf.l0
    public Object d(Object obj) {
        return k0.e().p();
    }

    @Override // com.google.protobuf.l0
    public int e(int i, Object obj, Object obj2) {
        return a(i, obj, obj2);
    }

    @Override // com.google.protobuf.l0
    public boolean f(Object obj) {
        return !((k0) obj).k();
    }

    @Override // com.google.protobuf.l0
    public Object g(Object obj) {
        ((k0) obj).l();
        return obj;
    }

    @Override // com.google.protobuf.l0
    public j0.a<?, ?> h(Object obj) {
        return ((j0) obj).c();
    }

    @Override // com.google.protobuf.l0
    public Map<?, ?> i(Object obj) {
        return (k0) obj;
    }

    @Override // com.google.protobuf.l0
    public Map<?, ?> j(Object obj) {
        return (k0) obj;
    }
}
