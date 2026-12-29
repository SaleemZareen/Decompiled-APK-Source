package com.google.firebase.crashlytics.d.g;

import java.io.File;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: MetaDataStore.java */
/* JADX INFO: loaded from: classes.dex */
class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f8223a;

    static {
        Charset.forName("UTF-8");
    }

    public y(File file) {
        this.f8223a = file;
    }

    public File a(String str) {
        return new File(this.f8223a, str + "keys.meta");
    }

    public File b(String str) {
        return new File(this.f8223a, str + "user.meta");
    }
}
