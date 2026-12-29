package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AvailabilityException;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class b3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a.e.a<b<?>, ConnectionResult> f4809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a.e.a<b<?>, String> f4810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.tasks.k<Map<b<?>, String>> f4811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4812d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f4813e;

    public final Set<b<?>> a() {
        return this.f4809a.keySet();
    }

    public final void b(b<?> bVar, ConnectionResult connectionResult, String str) {
        this.f4809a.put(bVar, connectionResult);
        this.f4810b.put(bVar, str);
        this.f4812d--;
        if (!connectionResult.a2()) {
            this.f4813e = true;
        }
        if (this.f4812d == 0) {
            if (!this.f4813e) {
                this.f4811c.c(this.f4810b);
            } else {
                this.f4811c.b(new AvailabilityException(this.f4809a));
            }
        }
    }
}
