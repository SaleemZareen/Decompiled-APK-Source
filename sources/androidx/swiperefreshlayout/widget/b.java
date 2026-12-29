package androidx.swiperefreshlayout.widget;

import a.h.k.h;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: compiled from: CircularProgressDrawable.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends Drawable implements Animatable {
    private static final Interpolator l = new LinearInterpolator();
    private static final Interpolator m = new a.m.a.a.b();
    private static final int[] n = {-16777216};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f2075f;
    private float g;
    private Resources h;
    private Animator i;
    float j;
    boolean k;

    /* JADX INFO: compiled from: CircularProgressDrawable.java */
    class a implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f2076a;

        a(c cVar) {
            this.f2076a = cVar;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            b.this.n(fFloatValue, this.f2076a);
            b.this.b(fFloatValue, this.f2076a, false);
            b.this.invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CircularProgressDrawable.java */
    class C0073b implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f2078a;

        C0073b(c cVar) {
            this.f2078a = cVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            b.this.b(1.0f, this.f2078a, true);
            this.f2078a.A();
            this.f2078a.l();
            b bVar = b.this;
            if (!bVar.k) {
                bVar.j += 1.0f;
                return;
            }
            bVar.k = false;
            animator.cancel();
            animator.setDuration(1332L);
            animator.start();
            this.f2078a.x(false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            b.this.j = 0.0f;
        }
    }

    /* JADX INFO: compiled from: CircularProgressDrawable.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final RectF f2080a = new RectF();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Paint f2081b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Paint f2082c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Paint f2083d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f2084e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f2085f;
        float g;
        float h;
        int[] i;
        int j;
        float k;
        float l;
        float m;
        boolean n;
        Path o;
        float p;
        float q;
        int r;
        int s;
        int t;
        int u;

        c() {
            Paint paint = new Paint();
            this.f2081b = paint;
            Paint paint2 = new Paint();
            this.f2082c = paint2;
            Paint paint3 = new Paint();
            this.f2083d = paint3;
            this.f2084e = 0.0f;
            this.f2085f = 0.0f;
            this.g = 0.0f;
            this.h = 5.0f;
            this.p = 1.0f;
            this.t = 255;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
            paint3.setColor(0);
        }

        void A() {
            this.k = this.f2084e;
            this.l = this.f2085f;
            this.m = this.g;
        }

        void a(Canvas canvas, Rect rect) {
            RectF rectF = this.f2080a;
            float f2 = this.q;
            float fMin = (this.h / 2.0f) + f2;
            if (f2 <= 0.0f) {
                fMin = (Math.min(rect.width(), rect.height()) / 2.0f) - Math.max((this.r * this.p) / 2.0f, this.h / 2.0f);
            }
            rectF.set(rect.centerX() - fMin, rect.centerY() - fMin, rect.centerX() + fMin, rect.centerY() + fMin);
            float f3 = this.f2084e;
            float f4 = this.g;
            float f5 = (f3 + f4) * 360.0f;
            float f6 = ((this.f2085f + f4) * 360.0f) - f5;
            this.f2081b.setColor(this.u);
            this.f2081b.setAlpha(this.t);
            float f7 = this.h / 2.0f;
            rectF.inset(f7, f7);
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, this.f2083d);
            float f8 = -f7;
            rectF.inset(f8, f8);
            canvas.drawArc(rectF, f5, f6, false, this.f2081b);
            b(canvas, f5, f6, rectF);
        }

        void b(Canvas canvas, float f2, float f3, RectF rectF) {
            if (this.n) {
                Path path = this.o;
                if (path == null) {
                    Path path2 = new Path();
                    this.o = path2;
                    path2.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                float fMin = Math.min(rectF.width(), rectF.height()) / 2.0f;
                float f4 = (this.r * this.p) / 2.0f;
                this.o.moveTo(0.0f, 0.0f);
                this.o.lineTo(this.r * this.p, 0.0f);
                Path path3 = this.o;
                float f5 = this.r;
                float f6 = this.p;
                path3.lineTo((f5 * f6) / 2.0f, this.s * f6);
                this.o.offset((fMin + rectF.centerX()) - f4, rectF.centerY() + (this.h / 2.0f));
                this.o.close();
                this.f2082c.setColor(this.u);
                this.f2082c.setAlpha(this.t);
                canvas.save();
                canvas.rotate(f2 + f3, rectF.centerX(), rectF.centerY());
                canvas.drawPath(this.o, this.f2082c);
                canvas.restore();
            }
        }

        int c() {
            return this.t;
        }

        float d() {
            return this.f2085f;
        }

        int e() {
            return this.i[f()];
        }

        int f() {
            return (this.j + 1) % this.i.length;
        }

        float g() {
            return this.f2084e;
        }

        int h() {
            return this.i[this.j];
        }

        float i() {
            return this.l;
        }

        float j() {
            return this.m;
        }

        float k() {
            return this.k;
        }

        void l() {
            t(f());
        }

        void m() {
            this.k = 0.0f;
            this.l = 0.0f;
            this.m = 0.0f;
            y(0.0f);
            v(0.0f);
            w(0.0f);
        }

        void n(int i) {
            this.t = i;
        }

        void o(float f2, float f3) {
            this.r = (int) f2;
            this.s = (int) f3;
        }

        void p(float f2) {
            if (f2 != this.p) {
                this.p = f2;
            }
        }

        void q(float f2) {
            this.q = f2;
        }

        void r(int i) {
            this.u = i;
        }

        void s(ColorFilter colorFilter) {
            this.f2081b.setColorFilter(colorFilter);
        }

        void t(int i) {
            this.j = i;
            this.u = this.i[i];
        }

        void u(int[] iArr) {
            this.i = iArr;
            t(0);
        }

        void v(float f2) {
            this.f2085f = f2;
        }

        void w(float f2) {
            this.g = f2;
        }

        void x(boolean z) {
            if (this.n != z) {
                this.n = z;
            }
        }

        void y(float f2) {
            this.f2084e = f2;
        }

        void z(float f2) {
            this.h = f2;
            this.f2081b.setStrokeWidth(f2);
        }
    }

    public b(Context context) {
        h.c(context);
        this.h = context.getResources();
        c cVar = new c();
        this.f2075f = cVar;
        cVar.u(n);
        k(2.5f);
        m();
    }

    private void a(float f2, c cVar) {
        n(f2, cVar);
        float fFloor = (float) (Math.floor(cVar.j() / 0.8f) + 1.0d);
        cVar.y(cVar.k() + (((cVar.i() - 0.01f) - cVar.k()) * f2));
        cVar.v(cVar.i());
        cVar.w(cVar.j() + ((fFloor - cVar.j()) * f2));
    }

    private int c(float f2, int i, int i2) {
        int i3 = (i >> 24) & 255;
        int i4 = (i >> 16) & 255;
        int i5 = (i >> 8) & 255;
        int i6 = i & 255;
        return ((i3 + ((int) ((((i2 >> 24) & 255) - i3) * f2))) << 24) | ((i4 + ((int) ((((i2 >> 16) & 255) - i4) * f2))) << 16) | ((i5 + ((int) ((((i2 >> 8) & 255) - i5) * f2))) << 8) | (i6 + ((int) (f2 * ((i2 & 255) - i6))));
    }

    private void h(float f2) {
        this.g = f2;
    }

    private void i(float f2, float f3, float f4, float f5) {
        c cVar = this.f2075f;
        float f6 = this.h.getDisplayMetrics().density;
        cVar.z(f3 * f6);
        cVar.q(f2 * f6);
        cVar.t(0);
        cVar.o(f4 * f6, f5 * f6);
    }

    private void m() {
        c cVar = this.f2075f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new a(cVar));
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(l);
        valueAnimatorOfFloat.addListener(new C0073b(cVar));
        this.i = valueAnimatorOfFloat;
    }

    void b(float f2, c cVar, boolean z) {
        float interpolation;
        float interpolation2;
        if (this.k) {
            a(f2, cVar);
            return;
        }
        if (f2 != 1.0f || z) {
            float fJ = cVar.j();
            if (f2 < 0.5f) {
                interpolation = cVar.k();
                interpolation2 = (m.getInterpolation(f2 / 0.5f) * 0.79f) + 0.01f + interpolation;
            } else {
                float fK = cVar.k() + 0.79f;
                interpolation = fK - (((1.0f - m.getInterpolation((f2 - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                interpolation2 = fK;
            }
            float f3 = fJ + (0.20999998f * f2);
            float f4 = (f2 + this.j) * 216.0f;
            cVar.y(interpolation);
            cVar.v(interpolation2);
            cVar.w(f3);
            h(f4);
        }
    }

    public void d(boolean z) {
        this.f2075f.x(z);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.g, bounds.exactCenterX(), bounds.exactCenterY());
        this.f2075f.a(canvas, bounds);
        canvas.restore();
    }

    public void e(float f2) {
        this.f2075f.p(f2);
        invalidateSelf();
    }

    public void f(int... iArr) {
        this.f2075f.u(iArr);
        this.f2075f.t(0);
        invalidateSelf();
    }

    public void g(float f2) {
        this.f2075f.w(f2);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f2075f.c();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.i.isRunning();
    }

    public void j(float f2, float f3) {
        this.f2075f.y(f2);
        this.f2075f.v(f3);
        invalidateSelf();
    }

    public void k(float f2) {
        this.f2075f.z(f2);
        invalidateSelf();
    }

    public void l(int i) {
        if (i == 0) {
            i(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            i(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    void n(float f2, c cVar) {
        if (f2 > 0.75f) {
            cVar.r(c((f2 - 0.75f) / 0.25f, cVar.h(), cVar.e()));
        } else {
            cVar.r(cVar.h());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f2075f.n(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f2075f.s(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.i.cancel();
        this.f2075f.A();
        if (this.f2075f.d() != this.f2075f.g()) {
            this.k = true;
            this.i.setDuration(666L);
            this.i.start();
        } else {
            this.f2075f.t(0);
            this.f2075f.m();
            this.i.setDuration(1332L);
            this.i.start();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.i.cancel();
        h(0.0f);
        this.f2075f.x(false);
        this.f2075f.t(0);
        this.f2075f.m();
        invalidateSelf();
    }
}
