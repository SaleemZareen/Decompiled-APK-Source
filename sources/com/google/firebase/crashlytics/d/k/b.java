package com.google.firebase.crashlytics.d.k;

import java.io.File;
import java.io.FileFilter;

/* JADX INFO: compiled from: CrashlyticsReportPersistence.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class b implements FileFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8501a;

    private b(String str) {
        this.f8501a = str;
    }

    public static FileFilter a(String str) {
        return new b(str);
    }

    @Override // java.io.FileFilter
    public boolean accept(File file) {
        return g.u(this.f8501a, file);
    }
}
