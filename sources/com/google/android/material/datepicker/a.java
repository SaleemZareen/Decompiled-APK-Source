package com.google.android.material.datepicker;

import a.h.l.u;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.widget.TextView;

/* JADX INFO: compiled from: CalendarItemStyle.java */
/* JADX INFO: loaded from: classes.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Rect f7374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ColorStateList f7375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ColorStateList f7376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ColorStateList f7377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f7378e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b.d.a.d.b0.k f7379f;

    private a(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i, b.d.a.d.b0.k kVar, Rect rect) {
        a.h.k.h.b(rect.left);
        a.h.k.h.b(rect.top);
        a.h.k.h.b(rect.right);
        a.h.k.h.b(rect.bottom);
        this.f7374a = rect;
        this.f7375b = colorStateList2;
        this.f7376c = colorStateList;
        this.f7377d = colorStateList3;
        this.f7378e = i;
        this.f7379f = kVar;
    }

    static a a(Context context, int i) {
        a.h.k.h.a(i != 0, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, b.d.a.d.l.E2);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(b.d.a.d.l.F2, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(b.d.a.d.l.H2, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(b.d.a.d.l.G2, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(b.d.a.d.l.I2, 0));
        ColorStateList colorStateListA = b.d.a.d.y.c.a(context, typedArrayObtainStyledAttributes, b.d.a.d.l.J2);
        ColorStateList colorStateListA2 = b.d.a.d.y.c.a(context, typedArrayObtainStyledAttributes, b.d.a.d.l.O2);
        ColorStateList colorStateListA3 = b.d.a.d.y.c.a(context, typedArrayObtainStyledAttributes, b.d.a.d.l.M2);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(b.d.a.d.l.N2, 0);
        b.d.a.d.b0.k kVarM = b.d.a.d.b0.k.b(context, typedArrayObtainStyledAttributes.getResourceId(b.d.a.d.l.K2, 0), typedArrayObtainStyledAttributes.getResourceId(b.d.a.d.l.L2, 0)).m();
        typedArrayObtainStyledAttributes.recycle();
        return new a(colorStateListA, colorStateListA2, colorStateListA3, dimensionPixelSize, kVarM, rect);
    }

    int b() {
        return this.f7374a.bottom;
    }

    int c() {
        return this.f7374a.top;
    }

    void d(TextView textView) {
        b.d.a.d.b0.g gVar = new b.d.a.d.b0.g();
        b.d.a.d.b0.g gVar2 = new b.d.a.d.b0.g();
        gVar.setShapeAppearanceModel(this.f7379f);
        gVar2.setShapeAppearanceModel(this.f7379f);
        gVar.X(this.f7376c);
        gVar.e0(this.f7378e, this.f7377d);
        textView.setTextColor(this.f7375b);
        Drawable rippleDrawable = Build.VERSION.SDK_INT >= 21 ? new RippleDrawable(this.f7375b.withAlpha(30), gVar, gVar2) : gVar;
        Rect rect = this.f7374a;
        u.p0(textView, new InsetDrawable(rippleDrawable, rect.left, rect.top, rect.right, rect.bottom));
    }
}
