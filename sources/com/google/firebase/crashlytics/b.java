package com.google.firebase.crashlytics;

import com.google.firebase.components.e;
import com.google.firebase.components.h;

/* JADX INFO: compiled from: CrashlyticsRegistrar.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class b implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CrashlyticsRegistrar f8110a;

    private b(CrashlyticsRegistrar crashlyticsRegistrar) {
        this.f8110a = crashlyticsRegistrar;
    }

    public static h b(CrashlyticsRegistrar crashlyticsRegistrar) {
        return new b(crashlyticsRegistrar);
    }

    @Override // com.google.firebase.components.h
    public Object a(e eVar) {
        return this.f8110a.b(eVar);
    }
}
