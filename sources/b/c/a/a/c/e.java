package b.c.a.a.c;

import android.graphics.DashPathEffect;
import android.graphics.Paint;
import b.c.a.a.i.j;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Legend.java */
/* JADX INFO: loaded from: classes.dex */
public class e extends b.c.a.a.c.b {
    private b.c.a.a.c.f[] h;
    private b.c.a.a.c.f[] g = new b.c.a.a.c.f[0];
    private boolean i = false;
    private d j = d.LEFT;
    private g k = g.BOTTOM;
    private EnumC0079e l = EnumC0079e.HORIZONTAL;
    private boolean m = false;
    private b n = b.LEFT_TO_RIGHT;
    private c o = c.SQUARE;
    private float p = 8.0f;
    private float q = 3.0f;
    private DashPathEffect r = null;
    private float s = 6.0f;
    private float t = 0.0f;
    private float u = 5.0f;
    private float v = 3.0f;
    private float w = 0.95f;
    public float x = 0.0f;
    public float y = 0.0f;
    public float z = 0.0f;
    private boolean A = false;
    private List<b.c.a.a.i.b> B = new ArrayList(16);
    private List<Boolean> C = new ArrayList(16);
    private List<b.c.a.a.i.b> D = new ArrayList(16);

    /* JADX INFO: compiled from: Legend.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2182a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f2183b;

        static {
            int[] iArr = new int[EnumC0079e.values().length];
            f2183b = iArr;
            try {
                iArr[EnumC0079e.VERTICAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2183b[EnumC0079e.HORIZONTAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[f.values().length];
            f2182a = iArr2;
            try {
                iArr2[f.LEFT_OF_CHART.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2182a[f.LEFT_OF_CHART_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2182a[f.LEFT_OF_CHART_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2182a[f.RIGHT_OF_CHART.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f2182a[f.RIGHT_OF_CHART_INSIDE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f2182a[f.RIGHT_OF_CHART_CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f2182a[f.ABOVE_CHART_LEFT.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f2182a[f.ABOVE_CHART_CENTER.ordinal()] = 8;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f2182a[f.ABOVE_CHART_RIGHT.ordinal()] = 9;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f2182a[f.BELOW_CHART_LEFT.ordinal()] = 10;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f2182a[f.BELOW_CHART_CENTER.ordinal()] = 11;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f2182a[f.BELOW_CHART_RIGHT.ordinal()] = 12;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f2182a[f.PIECHART_CENTER.ordinal()] = 13;
            } catch (NoSuchFieldError unused15) {
            }
        }
    }

    /* JADX INFO: compiled from: Legend.java */
    public enum b {
        LEFT_TO_RIGHT,
        RIGHT_TO_LEFT
    }

    /* JADX INFO: compiled from: Legend.java */
    public enum c {
        NONE,
        EMPTY,
        DEFAULT,
        SQUARE,
        CIRCLE,
        LINE
    }

    /* JADX INFO: compiled from: Legend.java */
    public enum d {
        LEFT,
        CENTER,
        RIGHT
    }

    /* JADX INFO: renamed from: b.c.a.a.c.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Legend.java */
    public enum EnumC0079e {
        HORIZONTAL,
        VERTICAL
    }

    /* JADX INFO: compiled from: Legend.java */
    @Deprecated
    public enum f {
        RIGHT_OF_CHART,
        RIGHT_OF_CHART_CENTER,
        RIGHT_OF_CHART_INSIDE,
        LEFT_OF_CHART,
        LEFT_OF_CHART_CENTER,
        LEFT_OF_CHART_INSIDE,
        BELOW_CHART_LEFT,
        BELOW_CHART_RIGHT,
        BELOW_CHART_CENTER,
        ABOVE_CHART_LEFT,
        ABOVE_CHART_RIGHT,
        ABOVE_CHART_CENTER,
        PIECHART_CENTER
    }

    /* JADX INFO: compiled from: Legend.java */
    public enum g {
        TOP,
        CENTER,
        BOTTOM
    }

    public e() {
        this.f2180e = b.c.a.a.i.i.e(10.0f);
        this.f2177b = b.c.a.a.i.i.e(5.0f);
        this.f2178c = b.c.a.a.i.i.e(3.0f);
    }

    public g A() {
        return this.k;
    }

    public float B() {
        return this.s;
    }

    public float C() {
        return this.t;
    }

    public boolean D() {
        return this.m;
    }

    public boolean E() {
        return this.i;
    }

    public void F(boolean z) {
        this.m = z;
    }

    public void G(List<b.c.a.a.c.f> list) {
        this.g = (b.c.a.a.c.f[]) list.toArray(new b.c.a.a.c.f[list.size()]);
    }

    public void H(c cVar) {
        this.o = cVar;
    }

    public void I(float f2) {
        this.p = f2;
    }

    public void J(d dVar) {
        this.j = dVar;
    }

    public void K(EnumC0079e enumC0079e) {
        this.l = enumC0079e;
    }

    public void L(g gVar) {
        this.k = gVar;
    }

    public void M(float f2) {
        this.s = f2;
    }

    public void i(Paint paint, j jVar) {
        float f2;
        float f3;
        float f4;
        float fE = b.c.a.a.i.i.e(this.p);
        float fE2 = b.c.a.a.i.i.e(this.v);
        float fE3 = b.c.a.a.i.i.e(this.u);
        float fE4 = b.c.a.a.i.i.e(this.s);
        float fE5 = b.c.a.a.i.i.e(this.t);
        boolean z = this.A;
        b.c.a.a.c.f[] fVarArr = this.g;
        int length = fVarArr.length;
        x(paint);
        this.z = w(paint);
        int i = a.f2183b[this.l.ordinal()];
        if (i == 1) {
            float fK = b.c.a.a.i.i.k(paint);
            float fMax = 0.0f;
            float f5 = 0.0f;
            float fD = 0.0f;
            boolean z2 = false;
            for (int i2 = 0; i2 < length; i2++) {
                b.c.a.a.c.f fVar = fVarArr[i2];
                boolean z3 = fVar.f2191b != c.NONE;
                float fE6 = Float.isNaN(fVar.f2192c) ? fE : b.c.a.a.i.i.e(fVar.f2192c);
                String str = fVar.f2190a;
                if (!z2) {
                    fD = 0.0f;
                }
                if (z3) {
                    if (z2) {
                        fD += fE2;
                    }
                    fD += fE6;
                }
                if (str != null) {
                    if (z3 && !z2) {
                        fD += fE3;
                    } else if (z2) {
                        fMax = Math.max(fMax, fD);
                        f5 += fK + fE5;
                        fD = 0.0f;
                        z2 = false;
                    }
                    fD += b.c.a.a.i.i.d(paint, str);
                    if (i2 < length - 1) {
                        f5 += fK + fE5;
                    }
                } else {
                    fD += fE6;
                    if (i2 < length - 1) {
                        fD += fE2;
                    }
                    z2 = true;
                }
                fMax = Math.max(fMax, fD);
            }
            this.x = fMax;
            this.y = f5;
        } else if (i == 2) {
            float fK2 = b.c.a.a.i.i.k(paint);
            float fM = b.c.a.a.i.i.m(paint) + fE5;
            float fK3 = jVar.k() * this.w;
            this.C.clear();
            this.B.clear();
            this.D.clear();
            int i3 = 0;
            float fMax2 = 0.0f;
            int i4 = -1;
            float f6 = 0.0f;
            float f7 = 0.0f;
            while (i3 < length) {
                b.c.a.a.c.f fVar2 = fVarArr[i3];
                float f8 = fE;
                float f9 = fE4;
                boolean z4 = fVar2.f2191b != c.NONE;
                float fE7 = Float.isNaN(fVar2.f2192c) ? f8 : b.c.a.a.i.i.e(fVar2.f2192c);
                String str2 = fVar2.f2190a;
                b.c.a.a.c.f[] fVarArr2 = fVarArr;
                float f10 = fM;
                this.C.add(Boolean.FALSE);
                float f11 = i4 == -1 ? 0.0f : f6 + fE2;
                if (str2 != null) {
                    f2 = fE2;
                    this.B.add(b.c.a.a.i.i.b(paint, str2));
                    f3 = f11 + (z4 ? fE3 + fE7 : 0.0f) + this.B.get(i3).f2244c;
                } else {
                    f2 = fE2;
                    float f12 = fE7;
                    this.B.add(b.c.a.a.i.b.b(0.0f, 0.0f));
                    f3 = f11 + (z4 ? f12 : 0.0f);
                    if (i4 == -1) {
                        i4 = i3;
                    }
                }
                if (str2 != null || i3 == length - 1) {
                    float f13 = f7;
                    float f14 = f13 == 0.0f ? 0.0f : f9;
                    if (!z || f13 == 0.0f || fK3 - f13 >= f14 + f3) {
                        f4 = f13 + f14 + f3;
                    } else {
                        this.D.add(b.c.a.a.i.b.b(f13, fK2));
                        float fMax3 = Math.max(fMax2, f13);
                        this.C.set(i4 > -1 ? i4 : i3, Boolean.TRUE);
                        fMax2 = fMax3;
                        f4 = f3;
                    }
                    if (i3 == length - 1) {
                        this.D.add(b.c.a.a.i.b.b(f4, fK2));
                        fMax2 = Math.max(fMax2, f4);
                    }
                    f7 = f4;
                }
                if (str2 != null) {
                    i4 = -1;
                }
                i3++;
                fE2 = f2;
                fE = f8;
                fE4 = f9;
                fM = f10;
                f6 = f3;
                fVarArr = fVarArr2;
            }
            float f15 = fM;
            this.x = fMax2;
            this.y = (fK2 * this.D.size()) + (f15 * (this.D.size() == 0 ? 0 : this.D.size() - 1));
        }
        this.y += this.f2178c;
        this.x += this.f2177b;
    }

    public List<Boolean> j() {
        return this.C;
    }

    public List<b.c.a.a.i.b> k() {
        return this.B;
    }

    public List<b.c.a.a.i.b> l() {
        return this.D;
    }

    public b m() {
        return this.n;
    }

    public b.c.a.a.c.f[] n() {
        return this.g;
    }

    public b.c.a.a.c.f[] o() {
        return this.h;
    }

    public c p() {
        return this.o;
    }

    public DashPathEffect q() {
        return this.r;
    }

    public float r() {
        return this.q;
    }

    public float s() {
        return this.p;
    }

    public float t() {
        return this.u;
    }

    public d u() {
        return this.j;
    }

    public float v() {
        return this.w;
    }

    public float w(Paint paint) {
        float f2 = 0.0f;
        for (b.c.a.a.c.f fVar : this.g) {
            String str = fVar.f2190a;
            if (str != null) {
                float fA = b.c.a.a.i.i.a(paint, str);
                if (fA > f2) {
                    f2 = fA;
                }
            }
        }
        return f2;
    }

    public float x(Paint paint) {
        float fE = b.c.a.a.i.i.e(this.u);
        float f2 = 0.0f;
        float f3 = 0.0f;
        for (b.c.a.a.c.f fVar : this.g) {
            float fE2 = b.c.a.a.i.i.e(Float.isNaN(fVar.f2192c) ? this.p : fVar.f2192c);
            if (fE2 > f3) {
                f3 = fE2;
            }
            String str = fVar.f2190a;
            if (str != null) {
                float fD = b.c.a.a.i.i.d(paint, str);
                if (fD > f2) {
                    f2 = fD;
                }
            }
        }
        return f2 + f3 + fE;
    }

    public EnumC0079e y() {
        return this.l;
    }

    public float z() {
        return this.v;
    }
}
