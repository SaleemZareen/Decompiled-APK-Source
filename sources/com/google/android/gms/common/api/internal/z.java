package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<BasePendingResult<?>, Boolean> f4959a = Collections.synchronizedMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<com.google.android.gms.tasks.k<?>, Boolean> f4960b = Collections.synchronizedMap(new WeakHashMap());

    private final void h(boolean z, Status status) {
        HashMap map;
        HashMap map2;
        synchronized (this.f4959a) {
            map = new HashMap(this.f4959a);
        }
        synchronized (this.f4960b) {
            map2 = new HashMap(this.f4960b);
        }
        for (Map.Entry entry : map.entrySet()) {
            if (z || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).g(status);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (z || ((Boolean) entry2.getValue()).booleanValue()) {
                ((com.google.android.gms.tasks.k) entry2.getKey()).d(new ApiException(status));
            }
        }
    }

    final void c(BasePendingResult<? extends com.google.android.gms.common.api.h> basePendingResult, boolean z) {
        this.f4959a.put(basePendingResult, Boolean.valueOf(z));
        basePendingResult.b(new x(this, basePendingResult));
    }

    final <TResult> void d(com.google.android.gms.tasks.k<TResult> kVar, boolean z) {
        this.f4960b.put(kVar, Boolean.valueOf(z));
        kVar.a().b(new y(this, kVar));
    }

    final void e(int i, String str) {
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i == 1) {
            sb.append(" due to service disconnection.");
        } else if (i == 3) {
            sb.append(" due to dead object exception.");
        }
        if (str != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(str);
        }
        h(true, new Status(20, sb.toString()));
    }

    public final void f() {
        h(false, g.r);
    }

    final boolean g() {
        return (this.f4959a.isEmpty() && this.f4960b.isEmpty()) ? false : true;
    }
}
