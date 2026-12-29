package com.google.android.gms.internal.vision;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
public final class b3<K, V> {
    static <K, V> int a(e3<K, V> e3Var, K k, V v) {
        return v1.a(e3Var.f6560a, 1, k) + v1.a(e3Var.f6562c, 2, v);
    }

    static <K, V> void b(zzii zziiVar, e3<K, V> e3Var, K k, V v) throws IOException {
        v1.f(zziiVar, e3Var.f6560a, 1, k);
        v1.f(zziiVar, e3Var.f6562c, 2, v);
    }
}
