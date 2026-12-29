package com.google.firebase.crashlytics.d.g;

import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: CrashlyticsFileMarker.java */
/* JADX INFO: loaded from: classes.dex */
class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.crashlytics.d.k.h f8192b;

    public m(String str, com.google.firebase.crashlytics.d.k.h hVar) {
        this.f8191a = str;
        this.f8192b = hVar;
    }

    private File b() {
        return new File(this.f8192b.b(), this.f8191a);
    }

    public boolean a() {
        try {
            return b().createNewFile();
        } catch (IOException e2) {
            com.google.firebase.crashlytics.d.b.f().e("Error creating marker: " + this.f8191a, e2);
            return false;
        }
    }

    public boolean c() {
        return b().exists();
    }

    public boolean d() {
        return b().delete();
    }
}
