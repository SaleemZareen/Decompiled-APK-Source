package com.bumptech.glide.load.m;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.InputStream;

/* JADX INFO: compiled from: ResourceLoader.java */
/* JADX INFO: loaded from: classes.dex */
public class s<Data> implements n<Integer, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n<Uri, Data> f3428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f3429b;

    /* JADX INFO: compiled from: ResourceLoader.java */
    public static final class a implements o<Integer, AssetFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f3430a;

        public a(Resources resources) {
            this.f3430a = resources;
        }

        @Override // com.bumptech.glide.load.m.o
        public n<Integer, AssetFileDescriptor> b(r rVar) {
            return new s(this.f3430a, rVar.d(Uri.class, AssetFileDescriptor.class));
        }
    }

    /* JADX INFO: compiled from: ResourceLoader.java */
    public static class b implements o<Integer, ParcelFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f3431a;

        public b(Resources resources) {
            this.f3431a = resources;
        }

        @Override // com.bumptech.glide.load.m.o
        public n<Integer, ParcelFileDescriptor> b(r rVar) {
            return new s(this.f3431a, rVar.d(Uri.class, ParcelFileDescriptor.class));
        }
    }

    /* JADX INFO: compiled from: ResourceLoader.java */
    public static class c implements o<Integer, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f3432a;

        public c(Resources resources) {
            this.f3432a = resources;
        }

        @Override // com.bumptech.glide.load.m.o
        public n<Integer, InputStream> b(r rVar) {
            return new s(this.f3432a, rVar.d(Uri.class, InputStream.class));
        }
    }

    /* JADX INFO: compiled from: ResourceLoader.java */
    public static class d implements o<Integer, Uri> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f3433a;

        public d(Resources resources) {
            this.f3433a = resources;
        }

        @Override // com.bumptech.glide.load.m.o
        public n<Integer, Uri> b(r rVar) {
            return new s(this.f3433a, v.c());
        }
    }

    public s(Resources resources, n<Uri, Data> nVar) {
        this.f3429b = resources;
        this.f3428a = nVar;
    }

    private Uri d(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.f3429b.getResourcePackageName(num.intValue()) + '/' + this.f3429b.getResourceTypeName(num.intValue()) + '/' + this.f3429b.getResourceEntryName(num.intValue()));
        } catch (Resources.NotFoundException e2) {
            if (!Log.isLoggable("ResourceLoader", 5)) {
                return null;
            }
            Log.w("ResourceLoader", "Received invalid resource id: " + num, e2);
            return null;
        }
    }

    @Override // com.bumptech.glide.load.m.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<Data> a(Integer num, int i, int i2, com.bumptech.glide.load.h hVar) {
        Uri uriD = d(num);
        if (uriD == null) {
            return null;
        }
        return this.f3428a.a(uriD, i, i2, hVar);
    }

    @Override // com.bumptech.glide.load.m.n
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public boolean b(Integer num) {
        return true;
    }
}
