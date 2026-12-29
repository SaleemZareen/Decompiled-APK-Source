package com.bumptech.glide.load.n.c;

import android.graphics.Bitmap;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: StreamBitmapDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public class t implements com.bumptech.glide.load.i<InputStream, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f3499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.z.b f3500b;

    /* JADX INFO: compiled from: StreamBitmapDecoder.java */
    static class a implements k.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final r f3501a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.bumptech.glide.r.d f3502b;

        a(r rVar, com.bumptech.glide.r.d dVar) {
            this.f3501a = rVar;
            this.f3502b = dVar;
        }

        @Override // com.bumptech.glide.load.n.c.k.b
        public void a(com.bumptech.glide.load.engine.z.e eVar, Bitmap bitmap) throws IOException {
            IOException iOExceptionA = this.f3502b.a();
            if (iOExceptionA != null) {
                if (bitmap == null) {
                    throw iOExceptionA;
                }
                eVar.d(bitmap);
                throw iOExceptionA;
            }
        }

        @Override // com.bumptech.glide.load.n.c.k.b
        public void b() {
            this.f3501a.b();
        }
    }

    public t(k kVar, com.bumptech.glide.load.engine.z.b bVar) {
        this.f3499a = kVar;
        this.f3500b = bVar;
    }

    @Override // com.bumptech.glide.load.i
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public com.bumptech.glide.load.engine.u<Bitmap> a(InputStream inputStream, int i, int i2, com.bumptech.glide.load.h hVar) throws IOException {
        r rVar;
        boolean z;
        if (inputStream instanceof r) {
            rVar = (r) inputStream;
            z = false;
        } else {
            rVar = new r(inputStream, this.f3500b);
            z = true;
        }
        com.bumptech.glide.r.d dVarB = com.bumptech.glide.r.d.b(rVar);
        try {
            return this.f3499a.e(new com.bumptech.glide.r.h(dVarB), i, i2, hVar, new a(rVar, dVarB));
        } finally {
            dVarB.d();
            if (z) {
                rVar.d();
            }
        }
    }

    @Override // com.bumptech.glide.load.i
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(InputStream inputStream, com.bumptech.glide.load.h hVar) {
        return this.f3499a.m(inputStream);
    }
}
