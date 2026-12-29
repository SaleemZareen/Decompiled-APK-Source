package com.bumptech.glide.load.n;

import android.content.Context;
import com.bumptech.glide.load.engine.u;
import com.bumptech.glide.load.k;
import java.security.MessageDigest;

/* JADX INFO: compiled from: UnitTransformation.java */
/* JADX INFO: loaded from: classes.dex */
public final class b<T> implements k<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final k<?> f3457b = new b();

    private b() {
    }

    public static <T> b<T> c() {
        return (b) f3457b;
    }

    @Override // com.bumptech.glide.load.k
    public u<T> a(Context context, u<T> uVar, int i, int i2) {
        return uVar;
    }

    @Override // com.bumptech.glide.load.f
    public void b(MessageDigest messageDigest) {
    }
}
