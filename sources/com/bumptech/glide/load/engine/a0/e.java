package com.bumptech.glide.load.engine.a0;

import android.util.Log;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: DiskLruCacheWrapper.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f3195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f3196c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.bumptech.glide.k.a f3198e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f3197d = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f3194a = new j();

    @Deprecated
    protected e(File file, long j) {
        this.f3195b = file;
        this.f3196c = j;
    }

    public static a c(File file, long j) {
        return new e(file, j);
    }

    private synchronized com.bumptech.glide.k.a d() throws IOException {
        if (this.f3198e == null) {
            this.f3198e = com.bumptech.glide.k.a.x(this.f3195b, 1, 1, this.f3196c);
        }
        return this.f3198e;
    }

    @Override // com.bumptech.glide.load.engine.a0.a
    public void a(com.bumptech.glide.load.f fVar, a.b bVar) {
        String strB = this.f3194a.b(fVar);
        this.f3197d.a(strB);
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + strB + " for for Key: " + fVar);
            }
            try {
                com.bumptech.glide.k.a aVarD = d();
                if (aVarD.u(strB) != null) {
                    this.f3197d.b(strB);
                    return;
                }
                com.bumptech.glide.k.a.c cVarP = aVarD.p(strB);
                if (cVarP == null) {
                    throw new IllegalStateException("Had two simultaneous puts for: " + strB);
                }
                try {
                    if (bVar.a(cVarP.f(0))) {
                        cVarP.e();
                    }
                    cVarP.b();
                    this.f3197d.b(strB);
                } catch (Throwable th) {
                    cVarP.b();
                    throw th;
                }
            } catch (IOException e2) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e2);
                }
            }
        } catch (Throwable th2) {
            this.f3197d.b(strB);
            throw th2;
        }
    }

    @Override // com.bumptech.glide.load.engine.a0.a
    public File b(com.bumptech.glide.load.f fVar) {
        String strB = this.f3194a.b(fVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + strB + " for for Key: " + fVar);
        }
        try {
            com.bumptech.glide.k.a.e eVarU = d().u(strB);
            if (eVarU != null) {
                return eVarU.a(0);
            }
            return null;
        } catch (IOException e2) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e2);
            return null;
        }
    }
}
