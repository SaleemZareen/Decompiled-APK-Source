package com.google.firebase.crashlytics.d.k;

import java.io.File;
import java.io.FilenameFilter;

/* JADX INFO: compiled from: CrashlyticsReportPersistence.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class c implements FilenameFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c f8502a = new c();

    private c() {
    }

    public static FilenameFilter a() {
        return f8502a;
    }

    @Override // java.io.FilenameFilter
    public boolean accept(File file, String str) {
        return g.t(file, str);
    }
}
