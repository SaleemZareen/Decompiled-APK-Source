package com.google.firebase.crashlytics.d.g;

import java.io.File;
import java.io.FilenameFilter;

/* JADX INFO: compiled from: CrashlyticsController.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class i implements FilenameFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final i f8160a = new i();

    private i() {
    }

    public static FilenameFilter a() {
        return f8160a;
    }

    @Override // java.io.FilenameFilter
    public boolean accept(File file, String str) {
        return str.startsWith(".ae");
    }
}
