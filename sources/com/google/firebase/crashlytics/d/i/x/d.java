package com.google.firebase.crashlytics.d.i.x;

import android.util.JsonReader;

/* JADX INFO: compiled from: CrashlyticsReportJsonTransform.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class d implements h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final d f8490a = new d();

    private d() {
    }

    public static h.a b() {
        return f8490a;
    }

    @Override // com.google.firebase.crashlytics.d.i.x.h.a
    public Object a(JsonReader jsonReader) {
        return h.w(jsonReader);
    }
}
