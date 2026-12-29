package com.google.firebase.crashlytics.d.i.x;

import android.util.JsonReader;

/* JADX INFO: compiled from: CrashlyticsReportJsonTransform.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class c implements h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c f8489a = new c();

    private c() {
    }

    public static h.a b() {
        return f8489a;
    }

    @Override // com.google.firebase.crashlytics.d.i.x.h.a
    public Object a(JsonReader jsonReader) {
        return h.l(jsonReader);
    }
}
