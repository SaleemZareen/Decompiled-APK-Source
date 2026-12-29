package com.bumptech.glide.load.m;

import android.content.res.AssetManager;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.InputStream;

/* JADX INFO: compiled from: AssetUriLoader.java */
/* JADX INFO: loaded from: classes.dex */
public class a<Data> implements n<Uri, Data> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f3375c = 22;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AssetManager f3376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0123a<Data> f3377b;

    /* JADX INFO: renamed from: com.bumptech.glide.load.m.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AssetUriLoader.java */
    public interface InterfaceC0123a<Data> {
        com.bumptech.glide.load.l.d<Data> a(AssetManager assetManager, String str);
    }

    /* JADX INFO: compiled from: AssetUriLoader.java */
    public static class b implements o<Uri, ParcelFileDescriptor>, InterfaceC0123a<ParcelFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AssetManager f3378a;

        public b(AssetManager assetManager) {
            this.f3378a = assetManager;
        }

        @Override // com.bumptech.glide.load.m.a.InterfaceC0123a
        public com.bumptech.glide.load.l.d<ParcelFileDescriptor> a(AssetManager assetManager, String str) {
            return new com.bumptech.glide.load.l.h(assetManager, str);
        }

        @Override // com.bumptech.glide.load.m.o
        public n<Uri, ParcelFileDescriptor> b(r rVar) {
            return new a(this.f3378a, this);
        }
    }

    /* JADX INFO: compiled from: AssetUriLoader.java */
    public static class c implements o<Uri, InputStream>, InterfaceC0123a<InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AssetManager f3379a;

        public c(AssetManager assetManager) {
            this.f3379a = assetManager;
        }

        @Override // com.bumptech.glide.load.m.a.InterfaceC0123a
        public com.bumptech.glide.load.l.d<InputStream> a(AssetManager assetManager, String str) {
            return new com.bumptech.glide.load.l.m(assetManager, str);
        }

        @Override // com.bumptech.glide.load.m.o
        public n<Uri, InputStream> b(r rVar) {
            return new a(this.f3379a, this);
        }
    }

    public a(AssetManager assetManager, InterfaceC0123a<Data> interfaceC0123a) {
        this.f3376a = assetManager;
        this.f3377b = interfaceC0123a;
    }

    @Override // com.bumptech.glide.load.m.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<Data> a(Uri uri, int i, int i2, com.bumptech.glide.load.h hVar) {
        return new n.a<>(new com.bumptech.glide.q.c(uri), this.f3377b.a(this.f3376a, uri.toString().substring(f3375c)));
    }

    @Override // com.bumptech.glide.load.m.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(Uri uri) {
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }
}
