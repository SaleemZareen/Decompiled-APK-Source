package com.google.android.gms.internal.drive;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class v4<K, V> {
    static <K, V> int a(w4<K, V> w4Var, K k, V v) {
        return s3.e(w4Var.f5687a, 1, k) + s3.e(w4Var.f5688b, 2, v);
    }

    static <K, V> void b(zzjr zzjrVar, w4<K, V> w4Var, K k, V v) throws IOException {
        s3.g(zzjrVar, w4Var.f5687a, 1, k);
        s3.g(zzjrVar, w4Var.f5688b, 2, v);
    }
}
