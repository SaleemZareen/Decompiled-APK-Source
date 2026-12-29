package b.d.a.d.b0;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;

/* JADX INFO: compiled from: ShapeAppearanceModel.java */
/* JADX INFO: loaded from: classes.dex */
public class k {
    public static final b.d.a.d.b0.c m = new i(0.5f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    d f2527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    d f2528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    d f2529c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    d f2530d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    b.d.a.d.b0.c f2531e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    b.d.a.d.b0.c f2532f;
    b.d.a.d.b0.c g;
    b.d.a.d.b0.c h;
    f i;
    f j;
    f k;
    f l;

    /* JADX INFO: compiled from: ShapeAppearanceModel.java */
    public interface c {
        b.d.a.d.b0.c a(b.d.a.d.b0.c cVar);
    }

    public static b a() {
        return new b();
    }

    public static b b(Context context, int i, int i2) {
        return c(context, i, i2, 0);
    }

    private static b c(Context context, int i, int i2, int i3) {
        return d(context, i, i2, new b.d.a.d.b0.a(i3));
    }

    private static b d(Context context, int i, int i2, b.d.a.d.b0.c cVar) {
        if (i2 != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i);
            i = i2;
            context = contextThemeWrapper;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, b.d.a.d.l.K3);
        try {
            int i3 = typedArrayObtainStyledAttributes.getInt(b.d.a.d.l.L3, 0);
            int i4 = typedArrayObtainStyledAttributes.getInt(b.d.a.d.l.O3, i3);
            int i5 = typedArrayObtainStyledAttributes.getInt(b.d.a.d.l.P3, i3);
            int i6 = typedArrayObtainStyledAttributes.getInt(b.d.a.d.l.N3, i3);
            int i7 = typedArrayObtainStyledAttributes.getInt(b.d.a.d.l.M3, i3);
            b.d.a.d.b0.c cVarM = m(typedArrayObtainStyledAttributes, b.d.a.d.l.Q3, cVar);
            b.d.a.d.b0.c cVarM2 = m(typedArrayObtainStyledAttributes, b.d.a.d.l.T3, cVarM);
            b.d.a.d.b0.c cVarM3 = m(typedArrayObtainStyledAttributes, b.d.a.d.l.U3, cVarM);
            b.d.a.d.b0.c cVarM4 = m(typedArrayObtainStyledAttributes, b.d.a.d.l.S3, cVarM);
            b.d.a.d.b0.c cVarM5 = m(typedArrayObtainStyledAttributes, b.d.a.d.l.R3, cVarM);
            b bVar = new b();
            bVar.y(i4, cVarM2);
            bVar.C(i5, cVarM3);
            bVar.u(i6, cVarM4);
            bVar.q(i7, cVarM5);
            return bVar;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static b e(Context context, AttributeSet attributeSet, int i, int i2) {
        return f(context, attributeSet, i, i2, 0);
    }

    public static b f(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        return g(context, attributeSet, i, i2, new b.d.a.d.b0.a(i3));
    }

    public static b g(Context context, AttributeSet attributeSet, int i, int i2, b.d.a.d.b0.c cVar) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.d.a.d.l.V2, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(b.d.a.d.l.W2, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(b.d.a.d.l.X2, 0);
        typedArrayObtainStyledAttributes.recycle();
        return d(context, resourceId, resourceId2, cVar);
    }

    private static b.d.a.d.b0.c m(TypedArray typedArray, int i, b.d.a.d.b0.c cVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        if (typedValuePeekValue == null) {
            return cVar;
        }
        int i2 = typedValuePeekValue.type;
        if (i2 == 5) {
            return new b.d.a.d.b0.a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
        }
        return i2 == 6 ? new i(typedValuePeekValue.getFraction(1.0f, 1.0f)) : cVar;
    }

    public f h() {
        return this.k;
    }

    public d i() {
        return this.f2530d;
    }

    public b.d.a.d.b0.c j() {
        return this.h;
    }

    public d k() {
        return this.f2529c;
    }

    public b.d.a.d.b0.c l() {
        return this.g;
    }

    public f n() {
        return this.l;
    }

    public f o() {
        return this.j;
    }

    public f p() {
        return this.i;
    }

    public d q() {
        return this.f2527a;
    }

    public b.d.a.d.b0.c r() {
        return this.f2531e;
    }

    public d s() {
        return this.f2528b;
    }

    public b.d.a.d.b0.c t() {
        return this.f2532f;
    }

    public boolean u(RectF rectF) {
        boolean z = this.l.getClass().equals(f.class) && this.j.getClass().equals(f.class) && this.i.getClass().equals(f.class) && this.k.getClass().equals(f.class);
        float fA = this.f2531e.a(rectF);
        return z && ((this.f2532f.a(rectF) > fA ? 1 : (this.f2532f.a(rectF) == fA ? 0 : -1)) == 0 && (this.h.a(rectF) > fA ? 1 : (this.h.a(rectF) == fA ? 0 : -1)) == 0 && (this.g.a(rectF) > fA ? 1 : (this.g.a(rectF) == fA ? 0 : -1)) == 0) && ((this.f2528b instanceof j) && (this.f2527a instanceof j) && (this.f2529c instanceof j) && (this.f2530d instanceof j));
    }

    public b v() {
        return new b(this);
    }

    public k w(float f2) {
        b bVarV = v();
        bVarV.o(f2);
        return bVarV.m();
    }

    public k x(b.d.a.d.b0.c cVar) {
        b bVarV = v();
        bVarV.p(cVar);
        return bVarV.m();
    }

    public k y(c cVar) {
        b bVarV = v();
        bVarV.B(cVar.a(r()));
        bVarV.F(cVar.a(t()));
        bVarV.t(cVar.a(j()));
        bVarV.x(cVar.a(l()));
        return bVarV.m();
    }

    private k(b bVar) {
        this.f2527a = bVar.f2533a;
        this.f2528b = bVar.f2534b;
        this.f2529c = bVar.f2535c;
        this.f2530d = bVar.f2536d;
        this.f2531e = bVar.f2537e;
        this.f2532f = bVar.f2538f;
        this.g = bVar.g;
        this.h = bVar.h;
        this.i = bVar.i;
        this.j = bVar.j;
        this.k = bVar.k;
        this.l = bVar.l;
    }

    /* JADX INFO: compiled from: ShapeAppearanceModel.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private d f2533a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private d f2534b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private d f2535c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private d f2536d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private b.d.a.d.b0.c f2537e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private b.d.a.d.b0.c f2538f;
        private b.d.a.d.b0.c g;
        private b.d.a.d.b0.c h;
        private f i;
        private f j;
        private f k;
        private f l;

        public b() {
            this.f2533a = h.b();
            this.f2534b = h.b();
            this.f2535c = h.b();
            this.f2536d = h.b();
            this.f2537e = new b.d.a.d.b0.a(0.0f);
            this.f2538f = new b.d.a.d.b0.a(0.0f);
            this.g = new b.d.a.d.b0.a(0.0f);
            this.h = new b.d.a.d.b0.a(0.0f);
            this.i = h.c();
            this.j = h.c();
            this.k = h.c();
            this.l = h.c();
        }

        private static float n(d dVar) {
            if (dVar instanceof j) {
                return ((j) dVar).f2526a;
            }
            if (dVar instanceof e) {
                return ((e) dVar).f2515a;
            }
            return -1.0f;
        }

        public b A(float f2) {
            this.f2537e = new b.d.a.d.b0.a(f2);
            return this;
        }

        public b B(b.d.a.d.b0.c cVar) {
            this.f2537e = cVar;
            return this;
        }

        public b C(int i, b.d.a.d.b0.c cVar) {
            D(h.a(i));
            F(cVar);
            return this;
        }

        public b D(d dVar) {
            this.f2534b = dVar;
            float fN = n(dVar);
            if (fN != -1.0f) {
                E(fN);
            }
            return this;
        }

        public b E(float f2) {
            this.f2538f = new b.d.a.d.b0.a(f2);
            return this;
        }

        public b F(b.d.a.d.b0.c cVar) {
            this.f2538f = cVar;
            return this;
        }

        public k m() {
            return new k(this);
        }

        public b o(float f2) {
            A(f2);
            E(f2);
            w(f2);
            s(f2);
            return this;
        }

        public b p(b.d.a.d.b0.c cVar) {
            B(cVar);
            F(cVar);
            x(cVar);
            t(cVar);
            return this;
        }

        public b q(int i, b.d.a.d.b0.c cVar) {
            r(h.a(i));
            t(cVar);
            return this;
        }

        public b r(d dVar) {
            this.f2536d = dVar;
            float fN = n(dVar);
            if (fN != -1.0f) {
                s(fN);
            }
            return this;
        }

        public b s(float f2) {
            this.h = new b.d.a.d.b0.a(f2);
            return this;
        }

        public b t(b.d.a.d.b0.c cVar) {
            this.h = cVar;
            return this;
        }

        public b u(int i, b.d.a.d.b0.c cVar) {
            v(h.a(i));
            x(cVar);
            return this;
        }

        public b v(d dVar) {
            this.f2535c = dVar;
            float fN = n(dVar);
            if (fN != -1.0f) {
                w(fN);
            }
            return this;
        }

        public b w(float f2) {
            this.g = new b.d.a.d.b0.a(f2);
            return this;
        }

        public b x(b.d.a.d.b0.c cVar) {
            this.g = cVar;
            return this;
        }

        public b y(int i, b.d.a.d.b0.c cVar) {
            z(h.a(i));
            B(cVar);
            return this;
        }

        public b z(d dVar) {
            this.f2533a = dVar;
            float fN = n(dVar);
            if (fN != -1.0f) {
                A(fN);
            }
            return this;
        }

        public b(k kVar) {
            this.f2533a = h.b();
            this.f2534b = h.b();
            this.f2535c = h.b();
            this.f2536d = h.b();
            this.f2537e = new b.d.a.d.b0.a(0.0f);
            this.f2538f = new b.d.a.d.b0.a(0.0f);
            this.g = new b.d.a.d.b0.a(0.0f);
            this.h = new b.d.a.d.b0.a(0.0f);
            this.i = h.c();
            this.j = h.c();
            this.k = h.c();
            this.l = h.c();
            this.f2533a = kVar.f2527a;
            this.f2534b = kVar.f2528b;
            this.f2535c = kVar.f2529c;
            this.f2536d = kVar.f2530d;
            this.f2537e = kVar.f2531e;
            this.f2538f = kVar.f2532f;
            this.g = kVar.g;
            this.h = kVar.h;
            this.i = kVar.i;
            this.j = kVar.j;
            this.k = kVar.k;
            this.l = kVar.l;
        }
    }

    public k() {
        this.f2527a = h.b();
        this.f2528b = h.b();
        this.f2529c = h.b();
        this.f2530d = h.b();
        this.f2531e = new b.d.a.d.b0.a(0.0f);
        this.f2532f = new b.d.a.d.b0.a(0.0f);
        this.g = new b.d.a.d.b0.a(0.0f);
        this.h = new b.d.a.d.b0.a(0.0f);
        this.i = h.c();
        this.j = h.c();
        this.k = h.c();
        this.l = h.c();
    }
}
