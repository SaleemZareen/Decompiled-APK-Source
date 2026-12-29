package com.bumptech.glide.load.n.c;

import android.annotation.TargetApi;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: compiled from: VideoDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public class w<T> implements com.bumptech.glide.load.i<T, Bitmap> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.bumptech.glide.load.g<Long> f3508d = com.bumptech.glide.load.g.a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new a());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.bumptech.glide.load.g<Integer> f3509e = com.bumptech.glide.load.g.a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new b());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final d f3510f = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e<T> f3511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.z.e f3512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f3513c;

    /* JADX INFO: compiled from: VideoDecoder.java */
    class a implements com.bumptech.glide.load.g.b<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteBuffer f3514a = ByteBuffer.allocate(8);

        a() {
        }

        @Override // com.bumptech.glide.load.g.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(byte[] bArr, Long l, MessageDigest messageDigest) {
            messageDigest.update(bArr);
            synchronized (this.f3514a) {
                this.f3514a.position(0);
                messageDigest.update(this.f3514a.putLong(l.longValue()).array());
            }
        }
    }

    /* JADX INFO: compiled from: VideoDecoder.java */
    class b implements com.bumptech.glide.load.g.b<Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteBuffer f3515a = ByteBuffer.allocate(4);

        b() {
        }

        @Override // com.bumptech.glide.load.g.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(byte[] bArr, Integer num, MessageDigest messageDigest) {
            if (num == null) {
                return;
            }
            messageDigest.update(bArr);
            synchronized (this.f3515a) {
                this.f3515a.position(0);
                messageDigest.update(this.f3515a.putInt(num.intValue()).array());
            }
        }
    }

    /* JADX INFO: compiled from: VideoDecoder.java */
    private static final class c implements e<AssetFileDescriptor> {
        private c() {
        }

        @Override // com.bumptech.glide.load.n.c.w.e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(MediaMetadataRetriever mediaMetadataRetriever, AssetFileDescriptor assetFileDescriptor) {
            mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
        }

        /* synthetic */ c(a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: VideoDecoder.java */
    static class d {
        d() {
        }

        public MediaMetadataRetriever a() {
            return new MediaMetadataRetriever();
        }
    }

    /* JADX INFO: compiled from: VideoDecoder.java */
    interface e<T> {
        void a(MediaMetadataRetriever mediaMetadataRetriever, T t);
    }

    /* JADX INFO: compiled from: VideoDecoder.java */
    static final class f implements e<ParcelFileDescriptor> {
        f() {
        }

        @Override // com.bumptech.glide.load.n.c.w.e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(MediaMetadataRetriever mediaMetadataRetriever, ParcelFileDescriptor parcelFileDescriptor) {
            mediaMetadataRetriever.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }
    }

    w(com.bumptech.glide.load.engine.z.e eVar, e<T> eVar2) {
        this(eVar, eVar2, f3510f);
    }

    public static com.bumptech.glide.load.i<AssetFileDescriptor, Bitmap> c(com.bumptech.glide.load.engine.z.e eVar) {
        return new w(eVar, new c(null));
    }

    private static Bitmap d(MediaMetadataRetriever mediaMetadataRetriever, long j, int i, int i2, int i3, j jVar) {
        Bitmap bitmapF = (Build.VERSION.SDK_INT < 27 || i2 == Integer.MIN_VALUE || i3 == Integer.MIN_VALUE || jVar == j.f3477d) ? null : f(mediaMetadataRetriever, j, i, i2, i3, jVar);
        return bitmapF == null ? e(mediaMetadataRetriever, j, i) : bitmapF;
    }

    private static Bitmap e(MediaMetadataRetriever mediaMetadataRetriever, long j, int i) {
        return mediaMetadataRetriever.getFrameAtTime(j, i);
    }

    @TargetApi(27)
    private static Bitmap f(MediaMetadataRetriever mediaMetadataRetriever, long j, int i, int i2, int i3, j jVar) {
        try {
            int i4 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
            int i5 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
            int i6 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
            if (i6 == 90 || i6 == 270) {
                i5 = i4;
                i4 = i5;
            }
            float fB = jVar.b(i4, i5, i2, i3);
            return mediaMetadataRetriever.getScaledFrameAtTime(j, i, Math.round(i4 * fB), Math.round(fB * i5));
        } catch (Throwable th) {
            if (!Log.isLoggable("VideoDecoder", 3)) {
                return null;
            }
            Log.d("VideoDecoder", "Exception trying to decode frame on oreo+", th);
            return null;
        }
    }

    public static com.bumptech.glide.load.i<ParcelFileDescriptor, Bitmap> g(com.bumptech.glide.load.engine.z.e eVar) {
        return new w(eVar, new f());
    }

    @Override // com.bumptech.glide.load.i
    public com.bumptech.glide.load.engine.u<Bitmap> a(T t, int i, int i2, com.bumptech.glide.load.h hVar) throws IOException {
        long jLongValue = ((Long) hVar.c(f3508d)).longValue();
        if (jLongValue < 0 && jLongValue != -1) {
            throw new IllegalArgumentException("Requested frame must be non-negative, or DEFAULT_FRAME, given: " + jLongValue);
        }
        Integer num = (Integer) hVar.c(f3509e);
        if (num == null) {
            num = 2;
        }
        j jVar = (j) hVar.c(j.f3479f);
        if (jVar == null) {
            jVar = j.f3478e;
        }
        j jVar2 = jVar;
        MediaMetadataRetriever mediaMetadataRetrieverA = this.f3513c.a();
        try {
            try {
                this.f3511a.a(mediaMetadataRetrieverA, t);
                Bitmap bitmapD = d(mediaMetadataRetrieverA, jLongValue, num.intValue(), i, i2, jVar2);
                mediaMetadataRetrieverA.release();
                return com.bumptech.glide.load.n.c.d.c(bitmapD, this.f3512b);
            } catch (RuntimeException e2) {
                throw new IOException(e2);
            }
        } catch (Throwable th) {
            mediaMetadataRetrieverA.release();
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.i
    public boolean b(T t, com.bumptech.glide.load.h hVar) {
        return true;
    }

    w(com.bumptech.glide.load.engine.z.e eVar, e<T> eVar2, d dVar) {
        this.f3512b = eVar;
        this.f3511a = eVar2;
        this.f3513c = dVar;
    }
}
