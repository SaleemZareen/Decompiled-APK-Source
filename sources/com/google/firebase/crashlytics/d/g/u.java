package com.google.firebase.crashlytics.d.g;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: compiled from: FileBackedNativeSessionFile.java */
/* JADX INFO: loaded from: classes.dex */
class u implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f8213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f8215c;

    u(String str, String str2, File file) {
        this.f8214b = str;
        this.f8215c = str2;
        this.f8213a = file;
    }

    private byte[] d() {
        byte[] bArr = new byte[8192];
        try {
            InputStream inputStreamA = a();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    if (inputStreamA == null) {
                        gZIPOutputStream.close();
                        byteArrayOutputStream.close();
                        if (inputStreamA != null) {
                            inputStreamA.close();
                        }
                        return null;
                    }
                    while (true) {
                        try {
                            int i = inputStreamA.read(bArr);
                            if (i <= 0) {
                                break;
                            }
                            gZIPOutputStream.write(bArr, 0, i);
                        } catch (Throwable th) {
                            try {
                                gZIPOutputStream.close();
                            } catch (Throwable unused) {
                            }
                            throw th;
                        }
                    }
                    gZIPOutputStream.finish();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    gZIPOutputStream.close();
                    byteArrayOutputStream.close();
                    if (inputStreamA != null) {
                        inputStreamA.close();
                    }
                    return byteArray;
                } catch (Throwable th2) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable unused2) {
                    }
                    throw th2;
                }
            } catch (Throwable th3) {
                if (inputStreamA != null) {
                    try {
                        inputStreamA.close();
                    } catch (Throwable unused3) {
                    }
                }
                throw th3;
            }
        } catch (IOException unused4) {
            return null;
        }
    }

    @Override // com.google.firebase.crashlytics.d.g.z
    public InputStream a() {
        if (this.f8213a.exists() && this.f8213a.isFile()) {
            try {
                return new FileInputStream(this.f8213a);
            } catch (FileNotFoundException unused) {
            }
        }
        return null;
    }

    @Override // com.google.firebase.crashlytics.d.g.z
    public String b() {
        return this.f8215c;
    }

    @Override // com.google.firebase.crashlytics.d.g.z
    public com.google.firebase.crashlytics.d.i.v.c.b c() {
        byte[] bArrD = d();
        if (bArrD == null) {
            return null;
        }
        com.google.firebase.crashlytics.d.i.v.c.b.a aVarA = com.google.firebase.crashlytics.d.i.v.c.b.a();
        aVarA.b(bArrD);
        aVarA.c(this.f8214b);
        return aVarA.a();
    }
}
