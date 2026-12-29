package com.bumptech.glide.load.m.y;

import android.content.Context;
import android.net.Uri;
import com.bumptech.glide.load.h;
import com.bumptech.glide.load.m.n;
import com.bumptech.glide.load.m.o;
import com.bumptech.glide.load.m.r;
import java.io.InputStream;

/* JADX INFO: compiled from: MediaStoreImageThumbLoader.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements n<Uri, InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f3451a;

    /* JADX INFO: compiled from: MediaStoreImageThumbLoader.java */
    public static class a implements o<Uri, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f3452a;

        public a(Context context) {
            this.f3452a = context;
        }

        @Override // com.bumptech.glide.load.m.o
        public n<Uri, InputStream> b(r rVar) {
            return new c(this.f3452a);
        }
    }

    public c(Context context) {
        this.f3451a = context.getApplicationContext();
    }

    @Override // com.bumptech.glide.load.m.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<InputStream> a(Uri uri, int i, int i2, h hVar) {
        if (com.bumptech.glide.load.l.o.b.d(i, i2)) {
            return new n.a<>(new com.bumptech.glide.q.c(uri), com.bumptech.glide.load.l.o.c.d(this.f3451a, uri));
        }
        return null;
    }

    @Override // com.bumptech.glide.load.m.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(Uri uri) {
        return com.bumptech.glide.load.l.o.b.a(uri);
    }
}
