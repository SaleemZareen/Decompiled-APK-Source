package b.e.a.h;

import android.animation.TimeInterpolator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.view.animation.DecelerateInterpolator;
import java.util.concurrent.TimeUnit;
import kotlin.n.c.d;
import kotlin.n.c.f;

/* JADX INFO: compiled from: Circle.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f2844d = TimeUnit.MILLISECONDS.toMillis(500);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final DecelerateInterpolator f2845e = new DecelerateInterpolator(2.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f2846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f2847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TimeInterpolator f2848c;

    public a(float f2, long j, TimeInterpolator timeInterpolator) {
        f.c(timeInterpolator, "interpolator");
        this.f2846a = f2;
        this.f2847b = j;
        this.f2848c = timeInterpolator;
    }

    @Override // b.e.a.h.c
    public TimeInterpolator a() {
        return this.f2848c;
    }

    @Override // b.e.a.h.c
    public long b() {
        return this.f2847b;
    }

    @Override // b.e.a.h.c
    public void c(Canvas canvas, PointF pointF, float f2, Paint paint) {
        f.c(canvas, "canvas");
        f.c(pointF, "point");
        f.c(paint, "paint");
        canvas.drawCircle(pointF.x, pointF.y, f2 * this.f2846a, paint);
    }

    public /* synthetic */ a(float f2, long j, TimeInterpolator timeInterpolator, int i, d dVar) {
        this(f2, (i & 2) != 0 ? f2844d : j, (i & 4) != 0 ? f2845e : timeInterpolator);
    }
}
