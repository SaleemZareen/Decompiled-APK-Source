package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.Feature;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b<?> f4867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Feature f4868b;

    /* synthetic */ l1(b bVar, Feature feature, k1 k1Var) {
        this.f4867a = bVar;
        this.f4868b = feature;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof l1)) {
            l1 l1Var = (l1) obj;
            if (com.google.android.gms.common.internal.n.b(this.f4867a, l1Var.f4867a) && com.google.android.gms.common.internal.n.b(this.f4868b, l1Var.f4868b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return com.google.android.gms.common.internal.n.c(this.f4867a, this.f4868b);
    }

    public final String toString() {
        com.google.android.gms.common.internal.n.a aVarD = com.google.android.gms.common.internal.n.d(this);
        aVarD.a("key", this.f4867a);
        aVarD.a("feature", this.f4868b);
        return aVarD.toString();
    }
}
