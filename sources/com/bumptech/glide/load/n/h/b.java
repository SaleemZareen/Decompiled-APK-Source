package com.bumptech.glide.load.n.h;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.engine.u;
import com.bumptech.glide.load.h;
import com.bumptech.glide.load.n.c.q;
import com.bumptech.glide.r.j;

/* JADX INFO: compiled from: BitmapDrawableTranscoder.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements e<Bitmap, BitmapDrawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f3551a;

    public b(Resources resources) {
        j.d(resources);
        this.f3551a = resources;
    }

    @Override // com.bumptech.glide.load.n.h.e
    public u<BitmapDrawable> a(u<Bitmap> uVar, h hVar) {
        return q.c(this.f3551a, uVar);
    }
}
