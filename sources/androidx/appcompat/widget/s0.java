package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;

/* JADX INFO: compiled from: TintTypedArray.java */
/* JADX INFO: loaded from: classes.dex */
public class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypedArray f1187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TypedValue f1188c;

    private s0(Context context, TypedArray typedArray) {
        this.f1186a = context;
        this.f1187b = typedArray;
    }

    public static s0 t(Context context, int i, int[] iArr) {
        return new s0(context, context.obtainStyledAttributes(i, iArr));
    }

    public static s0 u(Context context, AttributeSet attributeSet, int[] iArr) {
        return new s0(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static s0 v(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2) {
        return new s0(context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }

    public boolean a(int i, boolean z) {
        return this.f1187b.getBoolean(i, z);
    }

    public int b(int i, int i2) {
        return this.f1187b.getColor(i, i2);
    }

    public ColorStateList c(int i) {
        int resourceId;
        ColorStateList colorStateListC;
        return (!this.f1187b.hasValue(i) || (resourceId = this.f1187b.getResourceId(i, 0)) == 0 || (colorStateListC = a.a.k.a.a.c(this.f1186a, resourceId)) == null) ? this.f1187b.getColorStateList(i) : colorStateListC;
    }

    public float d(int i, float f2) {
        return this.f1187b.getDimension(i, f2);
    }

    public int e(int i, int i2) {
        return this.f1187b.getDimensionPixelOffset(i, i2);
    }

    public int f(int i, int i2) {
        return this.f1187b.getDimensionPixelSize(i, i2);
    }

    public Drawable g(int i) {
        int resourceId;
        return (!this.f1187b.hasValue(i) || (resourceId = this.f1187b.getResourceId(i, 0)) == 0) ? this.f1187b.getDrawable(i) : a.a.k.a.a.d(this.f1186a, resourceId);
    }

    public Drawable h(int i) {
        int resourceId;
        if (!this.f1187b.hasValue(i) || (resourceId = this.f1187b.getResourceId(i, 0)) == 0) {
            return null;
        }
        return h.b().d(this.f1186a, resourceId, true);
    }

    public float i(int i, float f2) {
        return this.f1187b.getFloat(i, f2);
    }

    public Typeface j(int i, int i2, androidx.core.content.d.f.a aVar) {
        int resourceId = this.f1187b.getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f1188c == null) {
            this.f1188c = new TypedValue();
        }
        return androidx.core.content.d.f.c(this.f1186a, resourceId, this.f1188c, i2, aVar);
    }

    public int k(int i, int i2) {
        return this.f1187b.getInt(i, i2);
    }

    public int l(int i, int i2) {
        return this.f1187b.getInteger(i, i2);
    }

    public int m(int i, int i2) {
        return this.f1187b.getLayoutDimension(i, i2);
    }

    public int n(int i, int i2) {
        return this.f1187b.getResourceId(i, i2);
    }

    public String o(int i) {
        return this.f1187b.getString(i);
    }

    public CharSequence p(int i) {
        return this.f1187b.getText(i);
    }

    public CharSequence[] q(int i) {
        return this.f1187b.getTextArray(i);
    }

    public TypedArray r() {
        return this.f1187b;
    }

    public boolean s(int i) {
        return this.f1187b.hasValue(i);
    }

    public void w() {
        this.f1187b.recycle();
    }
}
