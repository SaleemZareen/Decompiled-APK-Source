package com.google.firebase.crashlytics.d.g;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: compiled from: BytesBackedNativeSessionFile.java */
/* JADX INFO: loaded from: classes.dex */
class e implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f8140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f8142c;

    e(String str, String str2, byte[] bArr) {
        this.f8141b = str;
        this.f8142c = str2;
        this.f8140a = bArr;
    }

    private byte[] d() {
        if (e()) {
            return null;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                try {
                    gZIPOutputStream.write(this.f8140a);
                    gZIPOutputStream.finish();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    gZIPOutputStream.close();
                    byteArrayOutputStream.close();
                    return byteArray;
                } catch (Throwable th) {
                    try {
                        gZIPOutputStream.close();
                    } catch (Throwable unused) {
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable unused2) {
                }
                throw th2;
            }
        } catch (IOException unused3) {
            return null;
        }
    }

    private boolean e() {
        byte[] bArr = this.f8140a;
        return bArr == null || bArr.length == 0;
    }

    @Override // com.google.firebase.crashlytics.d.g.z
    public InputStream a() {
        if (e()) {
            return null;
        }
        return new ByteArrayInputStream(this.f8140a);
    }

    @Override // com.google.firebase.crashlytics.d.g.z
    public String b() {
        return this.f8142c;
    }

    @Override // com.google.firebase.crashlytics.d.g.z
    public com.google.firebase.crashlytics.d.i.v.c.b c() {
        byte[] bArrD = d();
        if (bArrD == null) {
            return null;
        }
        com.google.firebase.crashlytics.d.i.v.c.b.a aVarA = com.google.firebase.crashlytics.d.i.v.c.b.a();
        aVarA.b(bArrD);
        aVarA.c(this.f8141b);
        return aVarA.a();
    }
}
