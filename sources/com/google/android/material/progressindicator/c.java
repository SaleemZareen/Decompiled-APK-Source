package com.google.android.material.progressindicator;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.internal.o;

/* JADX INFO: compiled from: BaseProgressIndicatorSpec.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f7535c = new int[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7536d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7537e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7538f;

    protected c(Context context, AttributeSet attributeSet, int i, int i2) {
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(b.d.a.d.d.U);
        TypedArray typedArrayH = o.h(context, attributeSet, b.d.a.d.l.u, i, i2, new int[0]);
        this.f7533a = b.d.a.d.y.c.c(context, typedArrayH, b.d.a.d.l.C, dimensionPixelSize);
        this.f7534b = Math.min(b.d.a.d.y.c.c(context, typedArrayH, b.d.a.d.l.B, 0), this.f7533a / 2);
        this.f7537e = typedArrayH.getInt(b.d.a.d.l.y, 0);
        this.f7538f = typedArrayH.getInt(b.d.a.d.l.v, 0);
        c(context, typedArrayH);
        d(context, typedArrayH);
        typedArrayH.recycle();
    }

    private void c(Context context, TypedArray typedArray) {
        int i = b.d.a.d.l.w;
        if (!typedArray.hasValue(i)) {
            this.f7535c = new int[]{b.d.a.d.r.a.b(context, b.d.a.d.b.l, -1)};
            return;
        }
        if (typedArray.peekValue(i).type != 1) {
            this.f7535c = new int[]{typedArray.getColor(i, -1)};
            return;
        }
        int[] intArray = context.getResources().getIntArray(typedArray.getResourceId(i, -1));
        this.f7535c = intArray;
        if (intArray.length == 0) {
            throw new IllegalArgumentException("indicatorColors cannot be empty when indicatorColor is not used.");
        }
    }

    private void d(Context context, TypedArray typedArray) {
        int i = b.d.a.d.l.A;
        if (typedArray.hasValue(i)) {
            this.f7536d = typedArray.getColor(i, -1);
            return;
        }
        this.f7536d = this.f7535c[0];
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.disabledAlpha});
        float f2 = typedArrayObtainStyledAttributes.getFloat(0, 0.2f);
        typedArrayObtainStyledAttributes.recycle();
        this.f7536d = b.d.a.d.r.a.a(this.f7536d, (int) (f2 * 255.0f));
    }

    public boolean a() {
        return this.f7538f != 0;
    }

    public boolean b() {
        return this.f7537e != 0;
    }

    abstract void e();
}
