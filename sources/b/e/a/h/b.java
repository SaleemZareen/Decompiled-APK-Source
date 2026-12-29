package b.e.a.h;

import android.animation.TimeInterpolator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.animation.DecelerateInterpolator;
import java.util.concurrent.TimeUnit;
import kotlin.n.c.f;

/* JADX INFO: compiled from: RoundedRectangle.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f2849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f2850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f2851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f2852d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final TimeInterpolator f2853e;

    static {
        TimeUnit.MILLISECONDS.toMillis(500L);
        new DecelerateInterpolator(2.0f);
    }

    public b(float f2, float f3, float f4, long j, TimeInterpolator timeInterpolator) {
        f.c(timeInterpolator, "interpolator");
        this.f2849a = f2;
        this.f2850b = f3;
        this.f2851c = f4;
        this.f2852d = j;
        this.f2853e = timeInterpolator;
    }

    @Override // b.e.a.h.c
    public TimeInterpolator a() {
        return this.f2853e;
    }

    @Override // b.e.a.h.c
    public long b() {
        return this.f2852d;
    }

    @Override // b.e.a.h.c
    public void c(Canvas canvas, PointF pointF, float f2, Paint paint) {
        f.c(canvas, "canvas");
        f.c(pointF, "point");
        f.c(paint, "paint");
        float f3 = 2;
        float f4 = (this.f2850b / f3) * f2;
        float f5 = (this.f2849a / f3) * f2;
        float f6 = pointF.x;
        float f7 = pointF.y;
        RectF rectF = new RectF(f6 - f4, f7 - f5, f6 + f4, f7 + f5);
        float f8 = this.f2851c;
        canvas.drawRoundRect(rectF, f8, f8, paint);
    }
}
