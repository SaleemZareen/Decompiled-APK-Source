package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;

/* JADX INFO: compiled from: CalendarStyle.java */
/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final a f7380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final a f7381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final a f7382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final a f7383d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final a f7384e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final a f7385f;
    final a g;
    final Paint h;

    b(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(b.d.a.d.y.b.c(context, b.d.a.d.b.w, e.class.getCanonicalName()), b.d.a.d.l.v2);
        this.f7380a = a.a(context, typedArrayObtainStyledAttributes.getResourceId(b.d.a.d.l.y2, 0));
        this.g = a.a(context, typedArrayObtainStyledAttributes.getResourceId(b.d.a.d.l.w2, 0));
        this.f7381b = a.a(context, typedArrayObtainStyledAttributes.getResourceId(b.d.a.d.l.x2, 0));
        this.f7382c = a.a(context, typedArrayObtainStyledAttributes.getResourceId(b.d.a.d.l.z2, 0));
        ColorStateList colorStateListA = b.d.a.d.y.c.a(context, typedArrayObtainStyledAttributes, b.d.a.d.l.A2);
        this.f7383d = a.a(context, typedArrayObtainStyledAttributes.getResourceId(b.d.a.d.l.C2, 0));
        this.f7384e = a.a(context, typedArrayObtainStyledAttributes.getResourceId(b.d.a.d.l.B2, 0));
        this.f7385f = a.a(context, typedArrayObtainStyledAttributes.getResourceId(b.d.a.d.l.D2, 0));
        Paint paint = new Paint();
        this.h = paint;
        paint.setColor(colorStateListA.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
