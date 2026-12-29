package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.internal.o;

/* JADX INFO: compiled from: LinearProgressIndicatorSpec.java */
/* JADX INFO: loaded from: classes.dex */
public final class l extends c {
    public int g;
    public int h;
    boolean i;

    public l(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.d.a.d.b.t);
    }

    @Override // com.google.android.material.progressindicator.c
    void e() {
        if (this.g == 0) {
            if (this.f7534b > 0) {
                throw new IllegalArgumentException("Rounded corners are not supported in contiguous indeterminate animation.");
            }
            if (this.f7535c.length < 3) {
                throw new IllegalArgumentException("Contiguous indeterminate animation must be used with 3 or more indicator colors.");
            }
        }
    }

    public l(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, LinearProgressIndicator.t);
    }

    public l(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        TypedArray typedArrayH = o.h(context, attributeSet, b.d.a.d.l.S1, b.d.a.d.b.t, LinearProgressIndicator.t, new int[0]);
        this.g = typedArrayH.getInt(b.d.a.d.l.T1, 1);
        this.h = typedArrayH.getInt(b.d.a.d.l.U1, 0);
        typedArrayH.recycle();
        e();
        this.i = this.h == 1;
    }
}
