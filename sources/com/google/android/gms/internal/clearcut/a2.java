package com.google.android.gms.internal.clearcut;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class a2<K, V> {
    static <K, V> int a(b2<K, V> b2Var, K k, V v) {
        return v0.f(b2Var.f5386a, 1, k) + v0.f(b2Var.f5388c, 2, v);
    }

    static <K, V> void b(zzbn zzbnVar, b2<K, V> b2Var, K k, V v) throws IOException {
        v0.h(zzbnVar, b2Var.f5386a, 1, k);
        v0.h(zzbnVar, b2Var.f5388c, 2, v);
    }
}
