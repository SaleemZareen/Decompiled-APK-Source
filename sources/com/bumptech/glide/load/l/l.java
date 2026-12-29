package com.bumptech.glide.load.l;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: compiled from: LocalUriFetcher.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class l<T> implements d<T> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Uri f3363f;
    private final ContentResolver g;
    private T h;

    public l(ContentResolver contentResolver, Uri uri) {
        this.g = contentResolver;
        this.f3363f = uri;
    }

    @Override // com.bumptech.glide.load.l.d
    public void b() {
        T t = this.h;
        if (t != null) {
            try {
                c(t);
            } catch (IOException unused) {
            }
        }
    }

    protected abstract void c(T t) throws IOException;

    @Override // com.bumptech.glide.load.l.d
    public void cancel() {
    }

    protected abstract T d(Uri uri, ContentResolver contentResolver) throws FileNotFoundException;

    @Override // com.bumptech.glide.load.l.d
    public com.bumptech.glide.load.a e() {
        return com.bumptech.glide.load.a.LOCAL;
    }

    @Override // com.bumptech.glide.load.l.d
    public final void f(com.bumptech.glide.g gVar, d.a<? super T> aVar) {
        try {
            T tD = d(this.f3363f, this.g);
            this.h = tD;
            aVar.d(tD);
        } catch (FileNotFoundException e2) {
            if (Log.isLoggable("LocalUriFetcher", 3)) {
                Log.d("LocalUriFetcher", "Failed to open Uri", e2);
            }
            aVar.c(e2);
        }
    }
}
