package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* JADX INFO: compiled from: LinearDrawingDelegate.java */
/* JADX INFO: loaded from: classes.dex */
final class i extends f<l> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f7547c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f7548d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f7549e;

    public i(l lVar) {
        super(lVar);
        this.f7547c = 300.0f;
    }

    private static void h(Canvas canvas, Paint paint, float f2, float f3, float f4, boolean z, RectF rectF) {
        canvas.save();
        canvas.translate(f4, 0.0f);
        if (!z) {
            canvas.rotate(180.0f);
        }
        float f5 = ((-f2) / 2.0f) + f3;
        float f6 = (f2 / 2.0f) - f3;
        canvas.drawRect(-f3, f5, 0.0f, f6, paint);
        canvas.save();
        canvas.translate(0.0f, f5);
        canvas.drawArc(rectF, 180.0f, 90.0f, true, paint);
        canvas.restore();
        canvas.translate(0.0f, f6);
        canvas.drawArc(rectF, 180.0f, -90.0f, true, paint);
        canvas.restore();
    }

    @Override // com.google.android.material.progressindicator.f
    public void a(Canvas canvas, float f2) {
        Rect clipBounds = canvas.getClipBounds();
        this.f7547c = clipBounds.width();
        float f3 = ((l) this.f7542a).f7533a;
        canvas.translate(clipBounds.width() / 2.0f, (clipBounds.height() / 2.0f) + Math.max(0.0f, (clipBounds.height() - ((l) this.f7542a).f7533a) / 2.0f));
        if (((l) this.f7542a).i) {
            canvas.scale(-1.0f, 1.0f);
        }
        if ((this.f7543b.j() && ((l) this.f7542a).f7537e == 1) || (this.f7543b.i() && ((l) this.f7542a).f7538f == 2)) {
            canvas.scale(1.0f, -1.0f);
        }
        if (this.f7543b.j() || this.f7543b.i()) {
            canvas.translate(0.0f, (((l) this.f7542a).f7533a * (f2 - 1.0f)) / 2.0f);
        }
        float f4 = this.f7547c;
        canvas.clipRect((-f4) / 2.0f, (-f3) / 2.0f, f4 / 2.0f, f3 / 2.0f);
        S s = this.f7542a;
        this.f7548d = ((l) s).f7533a * f2;
        this.f7549e = ((l) s).f7534b * f2;
    }

    @Override // com.google.android.material.progressindicator.f
    public void b(Canvas canvas, Paint paint, float f2, float f3, int i) {
        if (f2 == f3) {
            return;
        }
        float f4 = this.f7547c;
        float f5 = this.f7549e;
        float f6 = ((-f4) / 2.0f) + f5 + ((f4 - (f5 * 2.0f)) * f2);
        float f7 = ((-f4) / 2.0f) + f5 + ((f4 - (f5 * 2.0f)) * f3);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setColor(i);
        float f8 = this.f7548d;
        canvas.drawRect(f6, (-f8) / 2.0f, f7, f8 / 2.0f, paint);
        float f9 = this.f7549e;
        RectF rectF = new RectF(-f9, -f9, f9, f9);
        h(canvas, paint, this.f7548d, this.f7549e, f6, true, rectF);
        h(canvas, paint, this.f7548d, this.f7549e, f7, false, rectF);
    }

    @Override // com.google.android.material.progressindicator.f
    void c(Canvas canvas, Paint paint) {
        int iA = b.d.a.d.r.a.a(((l) this.f7542a).f7536d, this.f7543b.getAlpha());
        float f2 = ((-this.f7547c) / 2.0f) + this.f7549e;
        float f3 = -f2;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setColor(iA);
        float f4 = this.f7548d;
        canvas.drawRect(f2, (-f4) / 2.0f, f3, f4 / 2.0f, paint);
        float f5 = this.f7549e;
        RectF rectF = new RectF(-f5, -f5, f5, f5);
        h(canvas, paint, this.f7548d, this.f7549e, f2, true, rectF);
        h(canvas, paint, this.f7548d, this.f7549e, f3, false, rectF);
    }

    @Override // com.google.android.material.progressindicator.f
    public int d() {
        return ((l) this.f7542a).f7533a;
    }

    @Override // com.google.android.material.progressindicator.f
    public int e() {
        return -1;
    }
}
