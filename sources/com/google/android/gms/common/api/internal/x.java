package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class x implements com.google.android.gms.common.api.e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ BasePendingResult f4946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ z f4947b;

    x(z zVar, BasePendingResult basePendingResult) {
        this.f4947b = zVar;
        this.f4946a = basePendingResult;
    }

    @Override // com.google.android.gms.common.api.e.a
    public final void a(Status status) {
        this.f4947b.f4959a.remove(this.f4946a);
    }
}
