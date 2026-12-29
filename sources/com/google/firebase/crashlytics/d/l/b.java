package com.google.firebase.crashlytics.d.l;

import b.d.a.a.e;
import com.google.firebase.crashlytics.d.i.v;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: DataTransportCrashlyticsReportSender.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final b f8515a = new b();

    private b() {
    }

    public static e a() {
        return f8515a;
    }

    @Override // b.d.a.a.e
    public Object apply(Object obj) {
        return c.f8516b.E((v) obj).getBytes(Charset.forName("UTF-8"));
    }
}
