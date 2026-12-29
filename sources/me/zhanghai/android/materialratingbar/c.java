package me.zhanghai.android.materialratingbar;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;

/* JADX INFO: compiled from: MaterialRatingDrawable.java */
/* JADX INFO: loaded from: classes2.dex */
public class c extends LayerDrawable {
    /* JADX WARN: Illegal instructions before constructor call */
    public c(Context context, boolean z) {
        Drawable[] drawableArr = new Drawable[3];
        drawableArr[0] = c(z ? e.f12266b : e.f12265a, z ? d.f12263b : d.f12264c, context);
        drawableArr[1] = z ? b(e.f12266b, 0, context) : a(e.f12265a, d.f12262a, context);
        drawableArr[2] = a(e.f12266b, d.f12262a, context);
        super(drawableArr);
        setId(0, R.id.background);
        setId(1, R.id.secondaryProgress);
        setId(2, R.id.progress);
    }

    @SuppressLint({"RtlHardcoded"})
    private static Drawable a(int i, int i2, Context context) {
        return new b(c(i, i2, context), 3, 1);
    }

    @SuppressLint({"RtlHardcoded"})
    private static Drawable b(int i, int i2, Context context) {
        return new b(d(i, i2, context), 3, 1);
    }

    private static Drawable c(int i, int i2, Context context) {
        return d(i, me.zhanghai.android.materialratingbar.i.b.a(i2, context), context);
    }

    private static Drawable d(int i, int i2, Context context) {
        g gVar = new g(a.a.k.a.a.d(context, i));
        gVar.mutate();
        gVar.setTint(i2);
        return gVar;
    }

    @SuppressLint({"NewApi"})
    private g e(int i) {
        Drawable drawableFindDrawableByLayerId = findDrawableByLayerId(i);
        if (i == 16908288) {
            return (g) drawableFindDrawableByLayerId;
        }
        if (i == 16908301 || i == 16908303) {
            return (g) ((b) drawableFindDrawableByLayerId).getDrawable();
        }
        throw new RuntimeException();
    }

    public float f() {
        Drawable drawableD = e(R.id.progress).d();
        return drawableD.getIntrinsicWidth() / drawableD.getIntrinsicHeight();
    }

    public void g(int i) {
        e(R.id.background).e(i);
        e(R.id.secondaryProgress).e(i);
        e(R.id.progress).e(i);
    }
}
