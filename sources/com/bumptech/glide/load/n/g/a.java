package com.bumptech.glide.load.n.g;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.r.k;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;

/* JADX INFO: compiled from: ByteBufferGifDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements com.bumptech.glide.load.i<ByteBuffer, c> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final C0129a f3521f = new C0129a();
    private static final b g = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f3522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<ImageHeaderParser> f3523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f3524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C0129a f3525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.bumptech.glide.load.n.g.b f3526e;

    /* JADX INFO: renamed from: com.bumptech.glide.load.n.g.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ByteBufferGifDecoder.java */
    static class C0129a {
        C0129a() {
        }

        com.bumptech.glide.l.a a(com.bumptech.glide.l.a.InterfaceC0114a interfaceC0114a, com.bumptech.glide.l.c cVar, ByteBuffer byteBuffer, int i) {
            return new com.bumptech.glide.l.e(interfaceC0114a, cVar, byteBuffer, i);
        }
    }

    /* JADX INFO: compiled from: ByteBufferGifDecoder.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Queue<com.bumptech.glide.l.d> f3527a = k.e(0);

        b() {
        }

        synchronized com.bumptech.glide.l.d a(ByteBuffer byteBuffer) {
            com.bumptech.glide.l.d dVarPoll;
            dVarPoll = this.f3527a.poll();
            if (dVarPoll == null) {
                dVarPoll = new com.bumptech.glide.l.d();
            }
            dVarPoll.p(byteBuffer);
            return dVarPoll;
        }

        synchronized void b(com.bumptech.glide.l.d dVar) {
            dVar.a();
            this.f3527a.offer(dVar);
        }
    }

    public a(Context context, List<ImageHeaderParser> list, com.bumptech.glide.load.engine.z.e eVar, com.bumptech.glide.load.engine.z.b bVar) {
        this(context, list, eVar, bVar, g, f3521f);
    }

    private e c(ByteBuffer byteBuffer, int i, int i2, com.bumptech.glide.l.d dVar, com.bumptech.glide.load.h hVar) {
        long jB = com.bumptech.glide.r.f.b();
        try {
            com.bumptech.glide.l.c cVarC = dVar.c();
            if (cVarC.b() > 0 && cVarC.c() == 0) {
                Bitmap.Config config = hVar.c(i.f3544a) == com.bumptech.glide.load.b.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                com.bumptech.glide.l.a aVarA = this.f3525d.a(this.f3526e, cVarC, byteBuffer, e(cVarC, i, i2));
                aVarA.g(config);
                aVarA.c();
                Bitmap bitmapB = aVarA.b();
                if (bitmapB == null) {
                    return null;
                }
                return new e(new c(this.f3522a, aVarA, com.bumptech.glide.load.n.b.c(), i, i2, bitmapB));
            }
            return null;
        } finally {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + com.bumptech.glide.r.f.a(jB));
            }
        }
    }

    private static int e(com.bumptech.glide.l.c cVar, int i, int i2) {
        int iMin = Math.min(cVar.a() / i2, cVar.d() / i);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        if (Log.isLoggable("BufferGifDecoder", 2) && iMax > 1) {
            Log.v("BufferGifDecoder", "Downsampling GIF, sampleSize: " + iMax + ", target dimens: [" + i + "x" + i2 + "], actual dimens: [" + cVar.d() + "x" + cVar.a() + "]");
        }
        return iMax;
    }

    @Override // com.bumptech.glide.load.i
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public e a(ByteBuffer byteBuffer, int i, int i2, com.bumptech.glide.load.h hVar) {
        com.bumptech.glide.l.d dVarA = this.f3524c.a(byteBuffer);
        try {
            return c(byteBuffer, i, i2, dVarA, hVar);
        } finally {
            this.f3524c.b(dVarA);
        }
    }

    @Override // com.bumptech.glide.load.i
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean b(ByteBuffer byteBuffer, com.bumptech.glide.load.h hVar) throws IOException {
        return !((Boolean) hVar.c(i.f3545b)).booleanValue() && com.bumptech.glide.load.e.c(this.f3523b, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }

    a(Context context, List<ImageHeaderParser> list, com.bumptech.glide.load.engine.z.e eVar, com.bumptech.glide.load.engine.z.b bVar, b bVar2, C0129a c0129a) {
        this.f3522a = context.getApplicationContext();
        this.f3523b = list;
        this.f3525d = c0129a;
        this.f3526e = new com.bumptech.glide.load.n.g.b(eVar, bVar);
        this.f3524c = bVar2;
    }
}
