package b.d.a.d.b0;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Build;

/* JADX INFO: compiled from: ShapeAppearancePathProvider.java */
/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m[] f2539a = new m[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Matrix[] f2540b = new Matrix[4];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matrix[] f2541c = new Matrix[4];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PointF f2542d = new PointF();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Path f2543e = new Path();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Path f2544f = new Path();
    private final m g = new m();
    private final float[] h = new float[2];
    private final float[] i = new float[2];
    private final Path j = new Path();
    private final Path k = new Path();
    private boolean l = true;

    /* JADX INFO: compiled from: ShapeAppearancePathProvider.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final l f2545a = new l();
    }

    /* JADX INFO: compiled from: ShapeAppearancePathProvider.java */
    public interface b {
        void a(m mVar, Matrix matrix, int i);

        void b(m mVar, Matrix matrix, int i);
    }

    /* JADX INFO: compiled from: ShapeAppearancePathProvider.java */
    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final k f2546a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Path f2547b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final RectF f2548c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final b f2549d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f2550e;

        c(k kVar, float f2, RectF rectF, b bVar, Path path) {
            this.f2549d = bVar;
            this.f2546a = kVar;
            this.f2550e = f2;
            this.f2548c = rectF;
            this.f2547b = path;
        }
    }

    public l() {
        for (int i = 0; i < 4; i++) {
            this.f2539a[i] = new m();
            this.f2540b[i] = new Matrix();
            this.f2541c[i] = new Matrix();
        }
    }

    private float a(int i) {
        return (i + 1) * 90;
    }

    private void b(c cVar, int i) {
        this.h[0] = this.f2539a[i].k();
        this.h[1] = this.f2539a[i].l();
        this.f2540b[i].mapPoints(this.h);
        if (i == 0) {
            Path path = cVar.f2547b;
            float[] fArr = this.h;
            path.moveTo(fArr[0], fArr[1]);
        } else {
            Path path2 = cVar.f2547b;
            float[] fArr2 = this.h;
            path2.lineTo(fArr2[0], fArr2[1]);
        }
        this.f2539a[i].d(this.f2540b[i], cVar.f2547b);
        b bVar = cVar.f2549d;
        if (bVar != null) {
            bVar.b(this.f2539a[i], this.f2540b[i], i);
        }
    }

    private void c(c cVar, int i) {
        int i2 = (i + 1) % 4;
        this.h[0] = this.f2539a[i].i();
        this.h[1] = this.f2539a[i].j();
        this.f2540b[i].mapPoints(this.h);
        this.i[0] = this.f2539a[i2].k();
        this.i[1] = this.f2539a[i2].l();
        this.f2540b[i2].mapPoints(this.i);
        float[] fArr = this.h;
        float f2 = fArr[0];
        float[] fArr2 = this.i;
        float fMax = Math.max(((float) Math.hypot(f2 - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
        float fI = i(cVar.f2548c, i);
        this.g.n(0.0f, 0.0f);
        f fVarJ = j(i, cVar.f2546a);
        fVarJ.c(fMax, fI, cVar.f2550e, this.g);
        this.j.reset();
        this.g.d(this.f2541c[i], this.j);
        if (this.l && Build.VERSION.SDK_INT >= 19 && (fVarJ.a() || l(this.j, i) || l(this.j, i2))) {
            Path path = this.j;
            path.op(path, this.f2544f, Path.Op.DIFFERENCE);
            this.h[0] = this.g.k();
            this.h[1] = this.g.l();
            this.f2541c[i].mapPoints(this.h);
            Path path2 = this.f2543e;
            float[] fArr3 = this.h;
            path2.moveTo(fArr3[0], fArr3[1]);
            this.g.d(this.f2541c[i], this.f2543e);
        } else {
            this.g.d(this.f2541c[i], cVar.f2547b);
        }
        b bVar = cVar.f2549d;
        if (bVar != null) {
            bVar.a(this.g, this.f2541c[i], i);
        }
    }

    private void f(int i, RectF rectF, PointF pointF) {
        if (i == 1) {
            pointF.set(rectF.right, rectF.bottom);
            return;
        }
        if (i == 2) {
            pointF.set(rectF.left, rectF.bottom);
        } else if (i != 3) {
            pointF.set(rectF.right, rectF.top);
        } else {
            pointF.set(rectF.left, rectF.top);
        }
    }

    private b.d.a.d.b0.c g(int i, k kVar) {
        if (i == 1) {
            return kVar.l();
        }
        if (i != 2) {
            return i != 3 ? kVar.t() : kVar.r();
        }
        return kVar.j();
    }

    private d h(int i, k kVar) {
        if (i == 1) {
            return kVar.k();
        }
        if (i != 2) {
            return i != 3 ? kVar.s() : kVar.q();
        }
        return kVar.i();
    }

    private float i(RectF rectF, int i) {
        float[] fArr = this.h;
        m[] mVarArr = this.f2539a;
        fArr[0] = mVarArr[i].f2553c;
        fArr[1] = mVarArr[i].f2554d;
        this.f2540b[i].mapPoints(fArr);
        return (i == 1 || i == 3) ? Math.abs(rectF.centerX() - this.h[0]) : Math.abs(rectF.centerY() - this.h[1]);
    }

    private f j(int i, k kVar) {
        if (i == 1) {
            return kVar.h();
        }
        if (i != 2) {
            return i != 3 ? kVar.o() : kVar.p();
        }
        return kVar.n();
    }

    public static l k() {
        return a.f2545a;
    }

    private boolean l(Path path, int i) {
        this.k.reset();
        this.f2539a[i].d(this.f2540b[i], this.k);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.k.computeBounds(rectF, true);
        path.op(this.k, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (rectF.isEmpty()) {
            return rectF.width() > 1.0f && rectF.height() > 1.0f;
        }
        return true;
    }

    private void m(c cVar, int i) {
        h(i, cVar.f2546a).b(this.f2539a[i], 90.0f, cVar.f2550e, cVar.f2548c, g(i, cVar.f2546a));
        float fA = a(i);
        this.f2540b[i].reset();
        f(i, cVar.f2548c, this.f2542d);
        Matrix matrix = this.f2540b[i];
        PointF pointF = this.f2542d;
        matrix.setTranslate(pointF.x, pointF.y);
        this.f2540b[i].preRotate(fA);
    }

    private void n(int i) {
        this.h[0] = this.f2539a[i].i();
        this.h[1] = this.f2539a[i].j();
        this.f2540b[i].mapPoints(this.h);
        float fA = a(i);
        this.f2541c[i].reset();
        Matrix matrix = this.f2541c[i];
        float[] fArr = this.h;
        matrix.setTranslate(fArr[0], fArr[1]);
        this.f2541c[i].preRotate(fA);
    }

    public void d(k kVar, float f2, RectF rectF, Path path) {
        e(kVar, f2, rectF, null, path);
    }

    public void e(k kVar, float f2, RectF rectF, b bVar, Path path) {
        path.rewind();
        this.f2543e.rewind();
        this.f2544f.rewind();
        this.f2544f.addRect(rectF, Path.Direction.CW);
        c cVar = new c(kVar, f2, rectF, bVar, path);
        for (int i = 0; i < 4; i++) {
            m(cVar, i);
            n(i);
        }
        for (int i2 = 0; i2 < 4; i2++) {
            b(cVar, i2);
            c(cVar, i2);
        }
        path.close();
        this.f2543e.close();
        if (Build.VERSION.SDK_INT < 19 || this.f2543e.isEmpty()) {
            return;
        }
        path.op(this.f2543e, Path.Op.UNION);
    }
}
