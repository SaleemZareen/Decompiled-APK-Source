package b.d.a.d.b0;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ShapePath.java */
/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public float f2551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public float f2552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public float f2553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    public float f2554d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Deprecated
    public float f2555e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Deprecated
    public float f2556f;
    private final List<f> g = new ArrayList();
    private final List<g> h = new ArrayList();
    private boolean i;

    /* JADX INFO: compiled from: ShapePath.java */
    class a extends g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f2557b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Matrix f2558c;

        a(m mVar, List list, Matrix matrix) {
            this.f2557b = list;
            this.f2558c = matrix;
        }

        @Override // b.d.a.d.b0.m.g
        public void a(Matrix matrix, b.d.a.d.a0.a aVar, int i, Canvas canvas) {
            Iterator it = this.f2557b.iterator();
            while (it.hasNext()) {
                ((g) it.next()).a(this.f2558c, aVar, i, canvas);
            }
        }
    }

    /* JADX INFO: compiled from: ShapePath.java */
    static class b extends g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d f2559b;

        public b(d dVar) {
            this.f2559b = dVar;
        }

        @Override // b.d.a.d.b0.m.g
        public void a(Matrix matrix, b.d.a.d.a0.a aVar, int i, Canvas canvas) {
            aVar.a(canvas, matrix, new RectF(this.f2559b.k(), this.f2559b.o(), this.f2559b.l(), this.f2559b.j()), i, this.f2559b.m(), this.f2559b.n());
        }
    }

    /* JADX INFO: compiled from: ShapePath.java */
    static class c extends g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final e f2560b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f2561c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f2562d;

        public c(e eVar, float f2, float f3) {
            this.f2560b = eVar;
            this.f2561c = f2;
            this.f2562d = f3;
        }

        @Override // b.d.a.d.b0.m.g
        public void a(Matrix matrix, b.d.a.d.a0.a aVar, int i, Canvas canvas) {
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(this.f2560b.f2569c - this.f2562d, this.f2560b.f2568b - this.f2561c), 0.0f);
            Matrix matrix2 = new Matrix(matrix);
            matrix2.preTranslate(this.f2561c, this.f2562d);
            matrix2.preRotate(c());
            aVar.b(canvas, matrix2, rectF, i);
        }

        float c() {
            return (float) Math.toDegrees(Math.atan((this.f2560b.f2569c - this.f2562d) / (this.f2560b.f2568b - this.f2561c)));
        }
    }

    /* JADX INFO: compiled from: ShapePath.java */
    public static class d extends f {
        private static final RectF h = new RectF();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Deprecated
        public float f2563b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Deprecated
        public float f2564c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Deprecated
        public float f2565d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Deprecated
        public float f2566e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Deprecated
        public float f2567f;

        @Deprecated
        public float g;

        public d(float f2, float f3, float f4, float f5) {
            q(f2);
            u(f3);
            r(f4);
            p(f5);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float j() {
            return this.f2566e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float k() {
            return this.f2563b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float l() {
            return this.f2565d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float m() {
            return this.f2567f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float n() {
            return this.g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float o() {
            return this.f2564c;
        }

        private void p(float f2) {
            this.f2566e = f2;
        }

        private void q(float f2) {
            this.f2563b = f2;
        }

        private void r(float f2) {
            this.f2565d = f2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s(float f2) {
            this.f2567f = f2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void t(float f2) {
            this.g = f2;
        }

        private void u(float f2) {
            this.f2564c = f2;
        }

        @Override // b.d.a.d.b0.m.f
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f2570a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = h;
            rectF.set(k(), o(), l(), j());
            path.arcTo(rectF, m(), n(), false);
            path.transform(matrix);
        }
    }

    /* JADX INFO: compiled from: ShapePath.java */
    public static class e extends f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f2568b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f2569c;

        @Override // b.d.a.d.b0.m.f
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f2570a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f2568b, this.f2569c);
            path.transform(matrix);
        }
    }

    /* JADX INFO: compiled from: ShapePath.java */
    public static abstract class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final Matrix f2570a = new Matrix();

        public abstract void a(Matrix matrix, Path path);
    }

    /* JADX INFO: compiled from: ShapePath.java */
    static abstract class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Matrix f2571a = new Matrix();

        g() {
        }

        public abstract void a(Matrix matrix, b.d.a.d.a0.a aVar, int i, Canvas canvas);

        public final void b(b.d.a.d.a0.a aVar, int i, Canvas canvas) {
            a(f2571a, aVar, i, canvas);
        }
    }

    public m() {
        n(0.0f, 0.0f);
    }

    private void b(float f2) {
        if (g() == f2) {
            return;
        }
        float fG = ((f2 - g()) + 360.0f) % 360.0f;
        if (fG > 180.0f) {
            return;
        }
        d dVar = new d(i(), j(), i(), j());
        dVar.s(g());
        dVar.t(fG);
        this.h.add(new b(dVar));
        p(f2);
    }

    private void c(g gVar, float f2, float f3) {
        b(f2);
        this.h.add(gVar);
        p(f3);
    }

    private float g() {
        return this.f2555e;
    }

    private float h() {
        return this.f2556f;
    }

    private void p(float f2) {
        this.f2555e = f2;
    }

    private void q(float f2) {
        this.f2556f = f2;
    }

    private void r(float f2) {
        this.f2553c = f2;
    }

    private void s(float f2) {
        this.f2554d = f2;
    }

    private void t(float f2) {
        this.f2551a = f2;
    }

    private void u(float f2) {
        this.f2552b = f2;
    }

    public void a(float f2, float f3, float f4, float f5, float f6, float f7) {
        d dVar = new d(f2, f3, f4, f5);
        dVar.s(f6);
        dVar.t(f7);
        this.g.add(dVar);
        b bVar = new b(dVar);
        float f8 = f6 + f7;
        boolean z = f7 < 0.0f;
        if (z) {
            f6 = (f6 + 180.0f) % 360.0f;
        }
        c(bVar, f6, z ? (180.0f + f8) % 360.0f : f8);
        double d2 = f8;
        r(((f2 + f4) * 0.5f) + (((f4 - f2) / 2.0f) * ((float) Math.cos(Math.toRadians(d2)))));
        s(((f3 + f5) * 0.5f) + (((f5 - f3) / 2.0f) * ((float) Math.sin(Math.toRadians(d2)))));
    }

    public void d(Matrix matrix, Path path) {
        int size = this.g.size();
        for (int i = 0; i < size; i++) {
            this.g.get(i).a(matrix, path);
        }
    }

    boolean e() {
        return this.i;
    }

    g f(Matrix matrix) {
        b(h());
        return new a(this, new ArrayList(this.h), new Matrix(matrix));
    }

    float i() {
        return this.f2553c;
    }

    float j() {
        return this.f2554d;
    }

    float k() {
        return this.f2551a;
    }

    float l() {
        return this.f2552b;
    }

    public void m(float f2, float f3) {
        e eVar = new e();
        eVar.f2568b = f2;
        eVar.f2569c = f3;
        this.g.add(eVar);
        c cVar = new c(eVar, i(), j());
        c(cVar, cVar.c() + 270.0f, cVar.c() + 270.0f);
        r(f2);
        s(f3);
    }

    public void n(float f2, float f3) {
        o(f2, f3, 270.0f, 0.0f);
    }

    public void o(float f2, float f3, float f4, float f5) {
        t(f2);
        u(f3);
        r(f2);
        s(f3);
        p(f4);
        q((f4 + f5) % 360.0f);
        this.g.clear();
        this.h.clear();
        this.i = false;
    }
}
