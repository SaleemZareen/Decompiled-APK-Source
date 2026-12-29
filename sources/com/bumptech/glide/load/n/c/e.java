package com.bumptech.glide.load.n.c;

import android.content.Context;
import android.graphics.Bitmap;

/* JADX INFO: compiled from: BitmapTransformation.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class e implements com.bumptech.glide.load.k<Bitmap> {
    @Override // com.bumptech.glide.load.k
    public final com.bumptech.glide.load.engine.u<Bitmap> a(Context context, com.bumptech.glide.load.engine.u<Bitmap> uVar, int i, int i2) {
        if (!com.bumptech.glide.r.k.r(i, i2)) {
            throw new IllegalArgumentException("Cannot apply transformation on width: " + i + " or height: " + i2 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
        }
        com.bumptech.glide.load.engine.z.e eVarF = com.bumptech.glide.c.c(context).f();
        Bitmap bitmap = uVar.get();
        if (i == Integer.MIN_VALUE) {
            i = bitmap.getWidth();
        }
        if (i2 == Integer.MIN_VALUE) {
            i2 = bitmap.getHeight();
        }
        Bitmap bitmapC = c(eVarF, bitmap, i, i2);
        return bitmap.equals(bitmapC) ? uVar : d.c(bitmapC, eVarF);
    }

    protected abstract Bitmap c(com.bumptech.glide.load.engine.z.e eVar, Bitmap bitmap, int i, int i2);
}
