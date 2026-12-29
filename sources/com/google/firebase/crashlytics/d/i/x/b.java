package com.google.firebase.crashlytics.d.i.x;

import android.util.JsonReader;

/* JADX INFO: compiled from: CrashlyticsReportJsonTransform.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class b implements h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final b f8488a = new b();

    private b() {
    }

    public static h.a b() {
        return f8488a;
    }

    @Override // com.google.firebase.crashlytics.d.i.x.h.a
    public Object a(JsonReader jsonReader) {
        return h.x(jsonReader);
    }
}
