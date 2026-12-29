package com.google.android.gms.dynamic;

import android.app.Activity;
import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class g implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Activity f5202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Bundle f5203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ Bundle f5204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ a f5205d;

    g(a aVar, Activity activity, Bundle bundle, Bundle bundle2) {
        this.f5205d = aVar;
        this.f5202a = activity;
        this.f5203b = bundle;
        this.f5204c = bundle2;
    }

    @Override // com.google.android.gms.dynamic.m
    public final int b() {
        return 0;
    }

    @Override // com.google.android.gms.dynamic.m
    public final void c(c cVar) {
        this.f5205d.f5196a.x(this.f5202a, this.f5203b, this.f5204c);
    }
}
