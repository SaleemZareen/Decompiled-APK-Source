package com.bumptech.glide.load.m;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: UriLoader.java */
/* JADX INFO: loaded from: classes.dex */
public class w<Data> implements n<Uri, Data> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set<String> f3439b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "android.resource", "content")));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c<Data> f3440a;

    /* JADX INFO: compiled from: UriLoader.java */
    public static final class a implements o<Uri, AssetFileDescriptor>, c<AssetFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f3441a;

        public a(ContentResolver contentResolver) {
            this.f3441a = contentResolver;
        }

        @Override // com.bumptech.glide.load.m.w.c
        public com.bumptech.glide.load.l.d<AssetFileDescriptor> a(Uri uri) {
            return new com.bumptech.glide.load.l.a(this.f3441a, uri);
        }

        @Override // com.bumptech.glide.load.m.o
        public n<Uri, AssetFileDescriptor> b(r rVar) {
            return new w(this);
        }
    }

    /* JADX INFO: compiled from: UriLoader.java */
    public static class b implements o<Uri, ParcelFileDescriptor>, c<ParcelFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f3442a;

        public b(ContentResolver contentResolver) {
            this.f3442a = contentResolver;
        }

        @Override // com.bumptech.glide.load.m.w.c
        public com.bumptech.glide.load.l.d<ParcelFileDescriptor> a(Uri uri) {
            return new com.bumptech.glide.load.l.i(this.f3442a, uri);
        }

        @Override // com.bumptech.glide.load.m.o
        public n<Uri, ParcelFileDescriptor> b(r rVar) {
            return new w(this);
        }
    }

    /* JADX INFO: compiled from: UriLoader.java */
    public interface c<Data> {
        com.bumptech.glide.load.l.d<Data> a(Uri uri);
    }

    /* JADX INFO: compiled from: UriLoader.java */
    public static class d implements o<Uri, InputStream>, c<InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f3443a;

        public d(ContentResolver contentResolver) {
            this.f3443a = contentResolver;
        }

        @Override // com.bumptech.glide.load.m.w.c
        public com.bumptech.glide.load.l.d<InputStream> a(Uri uri) {
            return new com.bumptech.glide.load.l.n(this.f3443a, uri);
        }

        @Override // com.bumptech.glide.load.m.o
        public n<Uri, InputStream> b(r rVar) {
            return new w(this);
        }
    }

    public w(c<Data> cVar) {
        this.f3440a = cVar;
    }

    @Override // com.bumptech.glide.load.m.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<Data> a(Uri uri, int i, int i2, com.bumptech.glide.load.h hVar) {
        return new n.a<>(new com.bumptech.glide.q.c(uri), this.f3440a.a(uri));
    }

    @Override // com.bumptech.glide.load.m.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(Uri uri) {
        return f3439b.contains(uri.getScheme());
    }
}
