package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Status;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class t2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Status f4922c = new Status(8, "The connection to Google Play services was lost");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Set<BasePendingResult<?>> f4923a = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s2 f4924b = new s2(this);

    final void a(BasePendingResult<? extends com.google.android.gms.common.api.h> basePendingResult) {
        this.f4923a.add(basePendingResult);
        basePendingResult.r(this.f4924b);
    }

    public final void b() {
        for (BasePendingResult basePendingResult : (BasePendingResult[]) this.f4923a.toArray(new BasePendingResult[0])) {
            basePendingResult.r(null);
            if (basePendingResult.q()) {
                this.f4923a.remove(basePendingResult);
            }
        }
    }
}
