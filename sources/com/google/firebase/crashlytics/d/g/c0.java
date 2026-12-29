package com.google.firebase.crashlytics.d.g;

import java.util.Comparator;

/* JADX INFO: compiled from: SessionReportingCoordinator.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class c0 implements Comparator {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final c0 f8132f = new c0();

    private c0() {
    }

    public static Comparator a() {
        return f8132f;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return ((com.google.firebase.crashlytics.d.i.v.b) obj).b().compareTo(((com.google.firebase.crashlytics.d.i.v.b) obj2).b());
    }
}
