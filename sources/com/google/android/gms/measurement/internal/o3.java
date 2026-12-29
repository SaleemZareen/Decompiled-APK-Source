package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class o3 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final n3 f7002f;
    private final int g;
    private final Throwable h;
    private final byte[] i;
    private final String j;
    private final Map<String, List<String>> k;

    /* synthetic */ o3(String str, n3 n3Var, int i, Throwable th, byte[] bArr, Map map, m3 m3Var) {
        com.google.android.gms.common.internal.p.k(n3Var);
        this.f7002f = n3Var;
        this.g = i;
        this.h = th;
        this.i = bArr;
        this.j = str;
        this.k = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7002f.a(this.j, this.g, this.h, this.i, this.k);
    }
}
