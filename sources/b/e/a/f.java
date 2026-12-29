package b.e.a;

import android.graphics.PointF;
import android.view.View;

/* JADX INFO: compiled from: Target.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PointF f2828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b.e.a.h.c f2829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b.e.a.g.a f2830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final View f2831d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f2832e;

    /* JADX INFO: compiled from: Target.kt */
    public static final class a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final PointF f2833f = new PointF(0.0f, 0.0f);
        private static final b.e.a.h.a g = new b.e.a.h.a(100.0f, 0, null, 6, null);
        private static final b.e.a.g.b h = new b.e.a.g.b(0, null, 0, 7, null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private PointF f2834a = f2833f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private b.e.a.h.c f2835b = g;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private b.e.a.g.a f2836c = h;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private View f2837d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private b f2838e;

        public final f a() {
            return new f(this.f2834a, this.f2835b, this.f2836c, this.f2837d, this.f2838e);
        }

        public final a b(float f2, float f3) {
            c(new PointF(f2, f3));
            return this;
        }

        public final a c(PointF pointF) {
            kotlin.n.c.f.c(pointF, "anchor");
            this.f2834a = pointF;
            return this;
        }

        public final a d(View view) {
            kotlin.n.c.f.c(view, "view");
            int[] iArr = new int[2];
            view.getLocationInWindow(iArr);
            b(iArr[0] + (view.getWidth() / 2.0f), iArr[1] + (view.getHeight() / 2.0f));
            return this;
        }

        public final a e(b bVar) {
            kotlin.n.c.f.c(bVar, "listener");
            this.f2838e = bVar;
            return this;
        }

        public final a f(View view) {
            kotlin.n.c.f.c(view, "overlay");
            this.f2837d = view;
            return this;
        }

        public final a g(b.e.a.h.c cVar) {
            kotlin.n.c.f.c(cVar, "shape");
            this.f2835b = cVar;
            return this;
        }
    }

    public f(PointF pointF, b.e.a.h.c cVar, b.e.a.g.a aVar, View view, b bVar) {
        kotlin.n.c.f.c(pointF, "anchor");
        kotlin.n.c.f.c(cVar, "shape");
        kotlin.n.c.f.c(aVar, "effect");
        this.f2828a = pointF;
        this.f2829b = cVar;
        this.f2830c = aVar;
        this.f2831d = view;
        this.f2832e = bVar;
    }

    public final PointF a() {
        return this.f2828a;
    }

    public final b.e.a.g.a b() {
        return this.f2830c;
    }

    public final b c() {
        return this.f2832e;
    }

    public final View d() {
        return this.f2831d;
    }

    public final b.e.a.h.c e() {
        return this.f2829b;
    }
}
