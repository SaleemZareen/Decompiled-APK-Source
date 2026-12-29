package com.bumptech.glide.load.l;

import android.content.res.AssetManager;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: AssetPathFetcher.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b<T> implements d<T> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f3354f;
    private final AssetManager g;
    private T h;

    public b(AssetManager assetManager, String str) {
        this.g = assetManager;
        this.f3354f = str;
    }

    @Override // com.bumptech.glide.load.l.d
    public void b() {
        T t = this.h;
        if (t == null) {
            return;
        }
        try {
            c(t);
        } catch (IOException unused) {
        }
    }

    protected abstract void c(T t) throws IOException;

    @Override // com.bumptech.glide.load.l.d
    public void cancel() {
    }

    protected abstract T d(AssetManager assetManager, String str) throws IOException;

    @Override // com.bumptech.glide.load.l.d
    public com.bumptech.glide.load.a e() {
        return com.bumptech.glide.load.a.LOCAL;
    }

    @Override // com.bumptech.glide.load.l.d
    public void f(com.bumptech.glide.g gVar, d.a<? super T> aVar) {
        try {
            T tD = d(this.g, this.f3354f);
            this.h = tD;
            aVar.d(tD);
        } catch (IOException e2) {
            if (Log.isLoggable("AssetPathFetcher", 3)) {
                Log.d("AssetPathFetcher", "Failed to load data from asset manager", e2);
            }
            aVar.c(e2);
        }
    }
}
