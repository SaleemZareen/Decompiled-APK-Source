package com.google.firebase.crashlytics.d.k;

import java.io.File;
import java.io.FilenameFilter;

/* JADX INFO: compiled from: CrashlyticsReportPersistence.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class f implements FilenameFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f f8505a = new f();

    private f() {
    }

    public static FilenameFilter a() {
        return f8505a;
    }

    @Override // java.io.FilenameFilter
    public boolean accept(File file, String str) {
        return str.startsWith("event");
    }
}
