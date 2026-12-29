package com.google.firebase.dynamiclinks.internal;

import android.os.Bundle;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.u;

/* JADX INFO: loaded from: classes.dex */
final class h extends g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.gms.tasks.k<com.google.firebase.j.c> f9058f;
    private final com.google.firebase.analytics.a.a g;

    public h(com.google.firebase.analytics.a.a aVar, com.google.android.gms.tasks.k<com.google.firebase.j.c> kVar) {
        this.g = aVar;
        this.f9058f = kVar;
    }

    @Override // com.google.firebase.dynamiclinks.internal.i
    public final void e1(Status status, DynamicLinkData dynamicLinkData) {
        Bundle bundle;
        u.b(status, dynamicLinkData == null ? null : new com.google.firebase.j.c(dynamicLinkData), this.f9058f);
        if (dynamicLinkData == null || (bundle = dynamicLinkData.Z1().getBundle("scionData")) == null || bundle.keySet() == null || this.g == null) {
            return;
        }
        for (String str : bundle.keySet()) {
            this.g.f("fdl", str, bundle.getBundle(str));
        }
    }
}
