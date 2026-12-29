package com.facebook.internal;

/* JADX INFO: compiled from: InternalSettings.java */
/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile String f3842a;

    public static String a() {
        return f3842a;
    }

    public static boolean b() {
        return f3842a != null && f3842a.startsWith("Unity.");
    }
}
