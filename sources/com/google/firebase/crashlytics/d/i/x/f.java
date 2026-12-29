package com.google.firebase.crashlytics.d.i.x;

import android.util.JsonReader;

/* JADX INFO: compiled from: CrashlyticsReportJsonTransform.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class f implements h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f f8492a = new f();

    private f() {
    }

    public static h.a b() {
        return f8492a;
    }

    @Override // com.google.firebase.crashlytics.d.i.x.h.a
    public Object a(JsonReader jsonReader) {
        return h.t(jsonReader);
    }
}
