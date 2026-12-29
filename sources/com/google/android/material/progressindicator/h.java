package com.google.android.material.progressindicator;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import com.google.android.material.progressindicator.c;

/* JADX INFO: compiled from: IndeterminateDrawable.java */
/* JADX INFO: loaded from: classes.dex */
public final class h<S extends c> extends e {
    private f<S> u;
    private g<ObjectAnimator> v;

    h(Context context, c cVar, f<S> fVar, g<ObjectAnimator> gVar) {
        super(context, cVar);
        w(fVar);
        v(gVar);
    }

    public static h<l> s(Context context, l lVar) {
        return new h<>(context, lVar, new i(lVar), lVar.g == 0 ? new j(lVar) : new k(context, lVar));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect rect = new Rect();
        if (getBounds().isEmpty() || !isVisible() || !canvas.getClipBounds(rect)) {
            return;
        }
        canvas.save();
        this.u.g(canvas, g());
        this.u.c(canvas, this.r);
        int i = 0;
        while (true) {
            g<ObjectAnimator> gVar = this.v;
            int[] iArr = gVar.f7546c;
            if (i >= iArr.length) {
                canvas.restore();
                return;
            }
            f<S> fVar = this.u;
            Paint paint = this.r;
            float[] fArr = gVar.f7545b;
            int i2 = i * 2;
            fVar.b(canvas, paint, fArr[i2], fArr[i2 + 1], iArr[i]);
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.u.d();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.u.e();
    }

    @Override // com.google.android.material.progressindicator.e
    boolean q(boolean z, boolean z2, boolean z3) {
        boolean zQ = super.q(z, z2, z3);
        if (!isRunning()) {
            this.v.a();
        }
        float fA = this.h.a(this.f7539f.getContentResolver());
        if (z && (z3 || (Build.VERSION.SDK_INT <= 21 && fA > 0.0f))) {
            this.v.g();
        }
        return zQ;
    }

    g<ObjectAnimator> t() {
        return this.v;
    }

    f<S> u() {
        return this.u;
    }

    void v(g<ObjectAnimator> gVar) {
        this.v = gVar;
        gVar.e(this);
    }

    void w(f<S> fVar) {
        this.u = fVar;
        fVar.f(this);
    }
}
