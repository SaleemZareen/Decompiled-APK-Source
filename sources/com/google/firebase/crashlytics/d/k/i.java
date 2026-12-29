package com.google.firebase.crashlytics.d.k;

import android.content.Context;
import java.io.File;

/* JADX INFO: compiled from: FileStoreImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class i implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f8512a;

    public i(Context context) {
        this.f8512a = context;
    }

    @Override // com.google.firebase.crashlytics.d.k.h
    public String a() {
        return new File(this.f8512a.getFilesDir(), ".com.google.firebase.crashlytics").getPath();
    }

    @Override // com.google.firebase.crashlytics.d.k.h
    public File b() {
        return c(new File(this.f8512a.getFilesDir(), ".com.google.firebase.crashlytics"));
    }

    File c(File file) {
        if (file == null) {
            com.google.firebase.crashlytics.d.b.f().b("Null File");
            return null;
        }
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        com.google.firebase.crashlytics.d.b.f().k("Couldn't create file");
        return null;
    }
}
