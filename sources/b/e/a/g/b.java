package b.e.a.g;

import android.animation.TimeInterpolator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.view.animation.LinearInterpolator;
import java.util.concurrent.TimeUnit;
import kotlin.n.c.d;
import kotlin.n.c.f;

/* JADX INFO: compiled from: EmptyEffect.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f2839d = TimeUnit.MILLISECONDS.toMillis(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final LinearInterpolator f2840e = new LinearInterpolator();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f2841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TimeInterpolator f2842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f2843c;

    public b(long j, TimeInterpolator timeInterpolator, int i) {
        f.c(timeInterpolator, "interpolator");
        this.f2841a = j;
        this.f2842b = timeInterpolator;
        this.f2843c = i;
    }

    @Override // b.e.a.g.a
    public TimeInterpolator a() {
        return this.f2842b;
    }

    @Override // b.e.a.g.a
    public long b() {
        return this.f2841a;
    }

    @Override // b.e.a.g.a
    public void c(Canvas canvas, PointF pointF, float f2, Paint paint) {
        f.c(canvas, "canvas");
        f.c(pointF, "point");
        f.c(paint, "paint");
    }

    @Override // b.e.a.g.a
    public int d() {
        return this.f2843c;
    }

    public /* synthetic */ b(long j, TimeInterpolator timeInterpolator, int i, int i2, d dVar) {
        this((i2 & 1) != 0 ? f2839d : j, (i2 & 2) != 0 ? f2840e : timeInterpolator, (i2 & 4) != 0 ? 2 : i);
    }
}
