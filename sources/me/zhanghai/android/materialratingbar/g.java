package me.zhanghai.android.materialratingbar;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: TileDrawable.java */
/* JADX INFO: loaded from: classes2.dex */
class g extends a {
    private Drawable l;
    private int m = -1;

    public g(Drawable drawable) {
        this.l = drawable;
    }

    @Override // me.zhanghai.android.materialratingbar.a
    protected void b(Canvas canvas, int i, int i2) {
        this.l.setAlpha(this.f12258f);
        ColorFilter colorFilterA = a();
        if (colorFilterA != null) {
            this.l.setColorFilter(colorFilterA);
        }
        int intrinsicHeight = this.l.getIntrinsicHeight();
        float f2 = i2 / intrinsicHeight;
        canvas.scale(f2, f2);
        float f3 = i / f2;
        int i3 = this.m;
        if (i3 < 0) {
            int intrinsicWidth = this.l.getIntrinsicWidth();
            int i4 = 0;
            while (i4 < f3) {
                int i5 = i4 + intrinsicWidth;
                this.l.setBounds(i4, 0, i5, intrinsicHeight);
                this.l.draw(canvas);
                i4 = i5;
            }
            return;
        }
        float f4 = f3 / i3;
        for (int i6 = 0; i6 < this.m; i6++) {
            float f5 = (i6 + 0.5f) * f4;
            float intrinsicWidth2 = this.l.getIntrinsicWidth() / 2.0f;
            this.l.setBounds(Math.round(f5 - intrinsicWidth2), 0, Math.round(f5 + intrinsicWidth2), intrinsicHeight);
            this.l.draw(canvas);
        }
    }

    public Drawable d() {
        return this.l;
    }

    public void e(int i) {
        this.m = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.l = this.l.mutate();
        return this;
    }
}
