package com.facebook.v.t;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;

/* JADX INFO: compiled from: SourceApplicationInfo.java */
/* JADX INFO: loaded from: classes.dex */
class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f4192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f4193b;

    private k(String str, boolean z) {
        this.f4192a = str;
        this.f4193b = z;
    }

    public static void a() {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(com.facebook.h.e()).edit();
        editorEdit.remove("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage");
        editorEdit.remove("com.facebook.appevents.SourceApplicationInfo.openedByApplink");
        editorEdit.apply();
    }

    public static k b() {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(com.facebook.h.e());
        if (defaultSharedPreferences.contains("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage")) {
            return new k(defaultSharedPreferences.getString("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage", null), defaultSharedPreferences.getBoolean("com.facebook.appevents.SourceApplicationInfo.openedByApplink", false));
        }
        return null;
    }

    public void c() {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(com.facebook.h.e()).edit();
        editorEdit.putString("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage", this.f4192a);
        editorEdit.putBoolean("com.facebook.appevents.SourceApplicationInfo.openedByApplink", this.f4193b);
        editorEdit.apply();
    }

    public String toString() {
        String str = this.f4193b ? "Applink" : "Unclassified";
        if (this.f4192a == null) {
            return str;
        }
        return str + "(" + this.f4192a + ")";
    }
}
