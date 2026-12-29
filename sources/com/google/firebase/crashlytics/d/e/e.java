package com.google.firebase.crashlytics.d.e;

import android.os.Bundle;

/* JADX INFO: compiled from: CrashlyticsOriginAnalyticsEventLogger.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.analytics.a.a f8122a;

    public e(com.google.firebase.analytics.a.a aVar) {
        this.f8122a = aVar;
    }

    @Override // com.google.firebase.crashlytics.d.e.a
    public void a(String str, Bundle bundle) {
        this.f8122a.f("clx", str, bundle);
    }
}
