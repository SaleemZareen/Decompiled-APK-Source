package com.google.firebase.crashlytics.d.k;

import java.io.File;
import java.util.Comparator;

/* JADX INFO: compiled from: CrashlyticsReportPersistence.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class d implements Comparator {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final d f8503f = new d();

    private d() {
    }

    public static Comparator a() {
        return f8503f;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return g.B((File) obj, (File) obj2);
    }
}
