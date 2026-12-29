package com.bumptech.glide.load.m;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.io.FileNotFoundException;

/* JADX INFO: compiled from: MediaStoreFileLoader.java */
/* JADX INFO: loaded from: classes.dex */
public final class k implements n<Uri, File> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f3401a;

    /* JADX INFO: compiled from: MediaStoreFileLoader.java */
    public static final class a implements o<Uri, File> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f3402a;

        public a(Context context) {
            this.f3402a = context;
        }

        @Override // com.bumptech.glide.load.m.o
        public n<Uri, File> b(r rVar) {
            return new k(this.f3402a);
        }
    }

    /* JADX INFO: compiled from: MediaStoreFileLoader.java */
    private static class b implements com.bumptech.glide.load.l.d<File> {
        private static final String[] h = {"_data"};

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Context f3403f;
        private final Uri g;

        b(Context context, Uri uri) {
            this.f3403f = context;
            this.g = uri;
        }

        @Override // com.bumptech.glide.load.l.d
        public Class<File> a() {
            return File.class;
        }

        @Override // com.bumptech.glide.load.l.d
        public void b() {
        }

        @Override // com.bumptech.glide.load.l.d
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.l.d
        public com.bumptech.glide.load.a e() {
            return com.bumptech.glide.load.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.l.d
        public void f(com.bumptech.glide.g gVar, com.bumptech.glide.load.l.d.a<? super File> aVar) {
            Cursor cursorQuery = this.f3403f.getContentResolver().query(this.g, h, null, null, null);
            String string = null;
            if (cursorQuery != null) {
                try {
                    string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")) : null;
                    cursorQuery.close();
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
            if (!TextUtils.isEmpty(string)) {
                aVar.d(new File(string));
                return;
            }
            aVar.c(new FileNotFoundException("Failed to find file path for: " + this.g));
        }
    }

    public k(Context context) {
        this.f3401a = context;
    }

    @Override // com.bumptech.glide.load.m.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<File> a(Uri uri, int i, int i2, com.bumptech.glide.load.h hVar) {
        return new n.a<>(new com.bumptech.glide.q.c(uri), new b(this.f3401a, uri));
    }

    @Override // com.bumptech.glide.load.m.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(Uri uri) {
        return com.bumptech.glide.load.l.o.b.b(uri);
    }
}
