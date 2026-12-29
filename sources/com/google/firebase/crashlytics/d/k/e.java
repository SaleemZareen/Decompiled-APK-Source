package com.google.firebase.crashlytics.d.k;

import java.io.File;
import java.util.Comparator;

/* JADX INFO: compiled from: CrashlyticsReportPersistence.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class e implements Comparator {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final e f8504f = new e();

    private e() {
    }

    public static Comparator a() {
        return f8504f;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return ((File) obj2).getName().compareTo(((File) obj).getName());
    }
}
