package com.google.firebase.crashlytics.d.i.x;

import android.util.JsonReader;

/* JADX INFO: compiled from: CrashlyticsReportJsonTransform.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class g implements h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g f8493a = new g();

    private g() {
    }

    public static h.a b() {
        return f8493a;
    }

    @Override // com.google.firebase.crashlytics.d.i.x.h.a
    public Object a(JsonReader jsonReader) {
        return h.t(jsonReader);
    }
}
