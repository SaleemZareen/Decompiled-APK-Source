package a.a.l.a;

import a.a.i;
import a.a.j;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: DrawerArrowDrawable.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends Drawable {
    private static final float m = (float) Math.toRadians(45.0d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f77a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f78b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f79c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f80d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f81e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f82f;
    private final Path g;
    private final int h;
    private boolean i;
    private float j;
    private float k;
    private int l;

    public d(Context context) {
        Paint paint = new Paint();
        this.f77a = paint;
        this.g = new Path();
        this.i = false;
        this.l = 2;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.MITER);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, j.Q0, a.a.a.A, i.f44b);
        c(typedArrayObtainStyledAttributes.getColor(j.U0, 0));
        b(typedArrayObtainStyledAttributes.getDimension(j.Y0, 0.0f));
        f(typedArrayObtainStyledAttributes.getBoolean(j.X0, true));
        d(Math.round(typedArrayObtainStyledAttributes.getDimension(j.W0, 0.0f)));
        this.h = typedArrayObtainStyledAttributes.getDimensionPixelSize(j.V0, 0);
        this.f79c = Math.round(typedArrayObtainStyledAttributes.getDimension(j.T0, 0.0f));
        this.f78b = Math.round(typedArrayObtainStyledAttributes.getDimension(j.R0, 0.0f));
        this.f80d = typedArrayObtainStyledAttributes.getDimension(j.S0, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    private static float a(float f2, float f3, float f4) {
        return f2 + ((f3 - f2) * f4);
    }

    public void b(float f2) {
        if (this.f77a.getStrokeWidth() != f2) {
            this.f77a.setStrokeWidth(f2);
            double d2 = f2 / 2.0f;
            double dCos = Math.cos(m);
            Double.isNaN(d2);
            this.k = (float) (d2 * dCos);
            invalidateSelf();
        }
    }

    public void c(int i) {
        if (i != this.f77a.getColor()) {
            this.f77a.setColor(i);
            invalidateSelf();
        }
    }

    public void d(float f2) {
        if (f2 != this.f81e) {
            this.f81e = f2;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int i = this.l;
        boolean z = false;
        if (i != 0 && (i == 1 || (i == 3 ? androidx.core.graphics.drawable.a.f(this) == 0 : androidx.core.graphics.drawable.a.f(this) == 1))) {
            z = true;
        }
        float f2 = this.f78b;
        float fA = a(this.f79c, (float) Math.sqrt(f2 * f2 * 2.0f), this.j);
        float fA2 = a(this.f79c, this.f80d, this.j);
        float fRound = Math.round(a(0.0f, this.k, this.j));
        float fA3 = a(0.0f, m, this.j);
        float fA4 = a(z ? 0.0f : -180.0f, z ? 180.0f : 0.0f, this.j);
        double d2 = fA;
        double d3 = fA3;
        double dCos = Math.cos(d3);
        Double.isNaN(d2);
        boolean z2 = z;
        float fRound2 = Math.round(dCos * d2);
        double dSin = Math.sin(d3);
        Double.isNaN(d2);
        float fRound3 = Math.round(d2 * dSin);
        this.g.rewind();
        float fA5 = a(this.f81e + this.f77a.getStrokeWidth(), -this.k, this.j);
        float f3 = (-fA2) / 2.0f;
        this.g.moveTo(f3 + fRound, 0.0f);
        this.g.rLineTo(fA2 - (fRound * 2.0f), 0.0f);
        this.g.moveTo(f3, fA5);
        this.g.rLineTo(fRound2, fRound3);
        this.g.moveTo(f3, -fA5);
        this.g.rLineTo(fRound2, -fRound3);
        this.g.close();
        canvas.save();
        float strokeWidth = this.f77a.getStrokeWidth();
        float fHeight = bounds.height() - (3.0f * strokeWidth);
        float f4 = this.f81e;
        canvas.translate(bounds.centerX(), ((((int) (fHeight - (2.0f * f4))) / 4) * 2) + (strokeWidth * 1.5f) + f4);
        if (this.f82f) {
            canvas.rotate(fA4 * (this.i ^ z2 ? -1 : 1));
        } else if (z2) {
            canvas.rotate(180.0f);
        }
        canvas.drawPath(this.g, this.f77a);
        canvas.restore();
    }

    public void e(float f2) {
        if (this.j != f2) {
            this.j = f2;
            invalidateSelf();
        }
    }

    public void f(boolean z) {
        if (this.f82f != z) {
            this.f82f = z;
            invalidateSelf();
        }
    }

    public void g(boolean z) {
        if (this.i != z) {
            this.i = z;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (i != this.f77a.getAlpha()) {
            this.f77a.setAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f77a.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
