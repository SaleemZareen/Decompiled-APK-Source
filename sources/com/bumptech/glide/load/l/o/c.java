package com.bumptech.glide.load.l.o;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import com.bumptech.glide.load.l.g;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: ThumbFetcher.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements com.bumptech.glide.load.l.d<InputStream> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Uri f3364f;
    private final e g;
    private InputStream h;

    /* JADX INFO: compiled from: ThumbFetcher.java */
    static class a implements d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String[] f3365b = {"_data"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f3366a;

        a(ContentResolver contentResolver) {
            this.f3366a = contentResolver;
        }

        @Override // com.bumptech.glide.load.l.o.d
        public Cursor a(Uri uri) {
            return this.f3366a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f3365b, "kind = 1 AND image_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    /* JADX INFO: compiled from: ThumbFetcher.java */
    static class b implements d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String[] f3367b = {"_data"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f3368a;

        b(ContentResolver contentResolver) {
            this.f3368a = contentResolver;
        }

        @Override // com.bumptech.glide.load.l.o.d
        public Cursor a(Uri uri) {
            return this.f3368a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f3367b, "kind = 1 AND video_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    c(Uri uri, e eVar) {
        this.f3364f = uri;
        this.g = eVar;
    }

    private static c c(Context context, Uri uri, d dVar) {
        return new c(uri, new e(com.bumptech.glide.c.c(context).j().g(), dVar, com.bumptech.glide.c.c(context).e(), context.getContentResolver()));
    }

    public static c d(Context context, Uri uri) {
        return c(context, uri, new a(context.getContentResolver()));
    }

    public static c g(Context context, Uri uri) {
        return c(context, uri, new b(context.getContentResolver()));
    }

    private InputStream h() throws FileNotFoundException {
        InputStream inputStreamD = this.g.d(this.f3364f);
        int iA = inputStreamD != null ? this.g.a(this.f3364f) : -1;
        return iA != -1 ? new g(inputStreamD, iA) : inputStreamD;
    }

    @Override // com.bumptech.glide.load.l.d
    public Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.l.d
    public void b() {
        InputStream inputStream = this.h;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.bumptech.glide.load.l.d
    public void cancel() {
    }

    @Override // com.bumptech.glide.load.l.d
    public com.bumptech.glide.load.a e() {
        return com.bumptech.glide.load.a.LOCAL;
    }

    @Override // com.bumptech.glide.load.l.d
    public void f(com.bumptech.glide.g gVar, com.bumptech.glide.load.l.d.a<? super InputStream> aVar) {
        try {
            InputStream inputStreamH = h();
            this.h = inputStreamH;
            aVar.d(inputStreamH);
        } catch (FileNotFoundException e2) {
            if (Log.isLoggable("MediaStoreThumbFetcher", 3)) {
                Log.d("MediaStoreThumbFetcher", "Failed to find thumbnail file", e2);
            }
            aVar.c(e2);
        }
    }
}
