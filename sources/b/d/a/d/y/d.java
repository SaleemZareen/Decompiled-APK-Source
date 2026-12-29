package b.d.a.d.y;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextPaint;
import android.util.Log;
import b.d.a.d.l;

/* JADX INFO: compiled from: TextAppearance.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorStateList f2667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ColorStateList f2668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2670d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2671e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f2672f;
    public final float g;
    public final float h;
    public final boolean i;
    public final float j;
    public float k;
    private final int l;
    private boolean m = false;
    private Typeface n;

    /* JADX INFO: compiled from: TextAppearance.java */
    class a extends androidx.core.content.d.f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f2673a;

        a(f fVar) {
            this.f2673a = fVar;
        }

        @Override // androidx.core.content.d.f.a
        public void c(int i) {
            d.this.m = true;
            this.f2673a.a(i);
        }

        @Override // androidx.core.content.d.f.a
        public void d(Typeface typeface) {
            d dVar = d.this;
            dVar.n = Typeface.create(typeface, dVar.f2670d);
            d.this.m = true;
            this.f2673a.b(d.this.n, false);
        }
    }

    /* JADX INFO: compiled from: TextAppearance.java */
    class b extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextPaint f2675a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f2676b;

        b(TextPaint textPaint, f fVar) {
            this.f2675a = textPaint;
            this.f2676b = fVar;
        }

        @Override // b.d.a.d.y.f
        public void a(int i) {
            this.f2676b.a(i);
        }

        @Override // b.d.a.d.y.f
        public void b(Typeface typeface, boolean z) {
            d.this.l(this.f2675a, typeface);
            this.f2676b.b(typeface, z);
        }
    }

    public d(Context context, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, l.F4);
        this.k = typedArrayObtainStyledAttributes.getDimension(l.G4, 0.0f);
        this.f2667a = c.a(context, typedArrayObtainStyledAttributes, l.J4);
        c.a(context, typedArrayObtainStyledAttributes, l.K4);
        c.a(context, typedArrayObtainStyledAttributes, l.L4);
        this.f2670d = typedArrayObtainStyledAttributes.getInt(l.I4, 0);
        this.f2671e = typedArrayObtainStyledAttributes.getInt(l.H4, 1);
        int iE = c.e(typedArrayObtainStyledAttributes, l.R4, l.Q4);
        this.l = typedArrayObtainStyledAttributes.getResourceId(iE, 0);
        this.f2669c = typedArrayObtainStyledAttributes.getString(iE);
        typedArrayObtainStyledAttributes.getBoolean(l.S4, false);
        this.f2668b = c.a(context, typedArrayObtainStyledAttributes, l.M4);
        this.f2672f = typedArrayObtainStyledAttributes.getFloat(l.N4, 0.0f);
        this.g = typedArrayObtainStyledAttributes.getFloat(l.O4, 0.0f);
        this.h = typedArrayObtainStyledAttributes.getFloat(l.P4, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        if (Build.VERSION.SDK_INT < 21) {
            this.i = false;
            this.j = 0.0f;
            return;
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i, l.Y2);
        int i2 = l.Z2;
        this.i = typedArrayObtainStyledAttributes2.hasValue(i2);
        this.j = typedArrayObtainStyledAttributes2.getFloat(i2, 0.0f);
        typedArrayObtainStyledAttributes2.recycle();
    }

    private void d() {
        String str;
        if (this.n == null && (str = this.f2669c) != null) {
            this.n = Typeface.create(str, this.f2670d);
        }
        if (this.n == null) {
            int i = this.f2671e;
            if (i == 1) {
                this.n = Typeface.SANS_SERIF;
            } else if (i == 2) {
                this.n = Typeface.SERIF;
            } else if (i != 3) {
                this.n = Typeface.DEFAULT;
            } else {
                this.n = Typeface.MONOSPACE;
            }
            this.n = Typeface.create(this.n, this.f2670d);
        }
    }

    private boolean i(Context context) {
        return e.a();
    }

    public Typeface e() {
        d();
        return this.n;
    }

    public Typeface f(Context context) {
        if (this.m) {
            return this.n;
        }
        if (!context.isRestricted()) {
            try {
                Typeface typefaceB = androidx.core.content.d.f.b(context, this.l);
                this.n = typefaceB;
                if (typefaceB != null) {
                    this.n = Typeface.create(typefaceB, this.f2670d);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e2) {
                Log.d("TextAppearance", "Error loading font " + this.f2669c, e2);
            }
        }
        d();
        this.m = true;
        return this.n;
    }

    public void g(Context context, TextPaint textPaint, f fVar) {
        l(textPaint, e());
        h(context, new b(textPaint, fVar));
    }

    public void h(Context context, f fVar) {
        if (i(context)) {
            f(context);
        } else {
            d();
        }
        int i = this.l;
        if (i == 0) {
            this.m = true;
        }
        if (this.m) {
            fVar.b(this.n, true);
            return;
        }
        try {
            androidx.core.content.d.f.d(context, i, new a(fVar), null);
        } catch (Resources.NotFoundException unused) {
            this.m = true;
            fVar.a(1);
        } catch (Exception e2) {
            Log.d("TextAppearance", "Error loading font " + this.f2669c, e2);
            this.m = true;
            fVar.a(-3);
        }
    }

    public void j(Context context, TextPaint textPaint, f fVar) {
        k(context, textPaint, fVar);
        ColorStateList colorStateList = this.f2667a;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        float f2 = this.h;
        float f3 = this.f2672f;
        float f4 = this.g;
        ColorStateList colorStateList2 = this.f2668b;
        textPaint.setShadowLayer(f2, f3, f4, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public void k(Context context, TextPaint textPaint, f fVar) {
        if (i(context)) {
            l(textPaint, f(context));
        } else {
            g(context, textPaint, fVar);
        }
    }

    public void l(TextPaint textPaint, Typeface typeface) {
        textPaint.setTypeface(typeface);
        int style = (typeface.getStyle() ^ (-1)) & this.f2670d;
        textPaint.setFakeBoldText((style & 1) != 0);
        textPaint.setTextSkewX((style & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.k);
        if (Build.VERSION.SDK_INT < 21 || !this.i) {
            return;
        }
        textPaint.setLetterSpacing(this.j);
    }
}
