package a.f.b;

import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: LinearSystem.java */
/* JADX INFO: loaded from: classes.dex */
public class d {
    public static boolean r = false;
    public static boolean s = true;
    public static boolean t = true;
    public static boolean u = true;
    public static boolean v = false;
    private static int w = 1000;
    public static e x;
    public static long y;
    public static long z;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f205d;
    a.f.b.b[] g;
    final c n;
    private a q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f202a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f203b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HashMap<String, i> f204c = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f206e = 32;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f207f = 32;
    public boolean h = false;
    public boolean i = false;
    private boolean[] j = new boolean[32];
    int k = 1;
    int l = 0;
    private int m = 32;
    private i[] o = new i[w];
    private int p = 0;

    /* JADX INFO: compiled from: LinearSystem.java */
    interface a {
        void a(a aVar);

        void b(i iVar);

        i c(d dVar, boolean[] zArr);

        void clear();

        i getKey();

        boolean isEmpty();
    }

    /* JADX INFO: compiled from: LinearSystem.java */
    class b extends a.f.b.b {
        public b(d dVar, c cVar) {
            this.f196e = new j(this, cVar);
        }
    }

    public d() {
        this.g = null;
        this.g = new a.f.b.b[32];
        C();
        c cVar = new c();
        this.n = cVar;
        this.f205d = new h(cVar);
        if (v) {
            this.q = new b(this, cVar);
        } else {
            this.q = new a.f.b.b(cVar);
        }
    }

    private final int B(a aVar, boolean z2) {
        e eVar = x;
        if (eVar != null) {
            eVar.h++;
        }
        for (int i = 0; i < this.k; i++) {
            this.j[i] = false;
        }
        boolean z3 = false;
        int i2 = 0;
        while (!z3) {
            e eVar2 = x;
            if (eVar2 != null) {
                eVar2.i++;
            }
            i2++;
            if (i2 >= this.k * 2) {
                return i2;
            }
            if (aVar.getKey() != null) {
                this.j[aVar.getKey().f219c] = true;
            }
            i iVarC = aVar.c(this, this.j);
            if (iVarC != null) {
                boolean[] zArr = this.j;
                int i3 = iVarC.f219c;
                if (zArr[i3]) {
                    return i2;
                }
                zArr[i3] = true;
            }
            if (iVarC != null) {
                float f2 = Float.MAX_VALUE;
                int i4 = -1;
                for (int i5 = 0; i5 < this.l; i5++) {
                    a.f.b.b bVar = this.g[i5];
                    if (bVar.f192a.j != i.a.UNRESTRICTED && !bVar.f197f && bVar.t(iVarC)) {
                        float fC = bVar.f196e.c(iVarC);
                        if (fC < 0.0f) {
                            float f3 = (-bVar.f193b) / fC;
                            if (f3 < f2) {
                                i4 = i5;
                                f2 = f3;
                            }
                        }
                    }
                }
                if (i4 > -1) {
                    a.f.b.b bVar2 = this.g[i4];
                    bVar2.f192a.f220d = -1;
                    e eVar3 = x;
                    if (eVar3 != null) {
                        eVar3.j++;
                    }
                    bVar2.x(iVarC);
                    i iVar = bVar2.f192a;
                    iVar.f220d = i4;
                    iVar.g(this, bVar2);
                }
            } else {
                z3 = true;
            }
        }
        return i2;
    }

    private void C() {
        int i = 0;
        if (v) {
            while (i < this.l) {
                a.f.b.b bVar = this.g[i];
                if (bVar != null) {
                    this.n.f198a.a(bVar);
                }
                this.g[i] = null;
                i++;
            }
            return;
        }
        while (i < this.l) {
            a.f.b.b bVar2 = this.g[i];
            if (bVar2 != null) {
                this.n.f199b.a(bVar2);
            }
            this.g[i] = null;
            i++;
        }
    }

    private i a(i.a aVar, String str) {
        i iVarB = this.n.f200c.b();
        if (iVarB == null) {
            iVarB = new i(aVar, str);
            iVarB.f(aVar, str);
        } else {
            iVarB.d();
            iVarB.f(aVar, str);
        }
        int i = this.p;
        int i2 = w;
        if (i >= i2) {
            int i3 = i2 * 2;
            w = i3;
            this.o = (i[]) Arrays.copyOf(this.o, i3);
        }
        i[] iVarArr = this.o;
        int i4 = this.p;
        this.p = i4 + 1;
        iVarArr[i4] = iVarB;
        return iVarB;
    }

    private final void l(a.f.b.b bVar) {
        int i;
        if (t && bVar.f197f) {
            bVar.f192a.e(this, bVar.f193b);
        } else {
            a.f.b.b[] bVarArr = this.g;
            int i2 = this.l;
            bVarArr[i2] = bVar;
            i iVar = bVar.f192a;
            iVar.f220d = i2;
            this.l = i2 + 1;
            iVar.g(this, bVar);
        }
        if (t && this.f202a) {
            int i3 = 0;
            while (i3 < this.l) {
                if (this.g[i3] == null) {
                    System.out.println("WTF");
                }
                a.f.b.b[] bVarArr2 = this.g;
                if (bVarArr2[i3] != null && bVarArr2[i3].f197f) {
                    a.f.b.b bVar2 = bVarArr2[i3];
                    bVar2.f192a.e(this, bVar2.f193b);
                    if (v) {
                        this.n.f198a.a(bVar2);
                    } else {
                        this.n.f199b.a(bVar2);
                    }
                    this.g[i3] = null;
                    int i4 = i3 + 1;
                    int i5 = i4;
                    while (true) {
                        i = this.l;
                        if (i4 >= i) {
                            break;
                        }
                        a.f.b.b[] bVarArr3 = this.g;
                        int i6 = i4 - 1;
                        bVarArr3[i6] = bVarArr3[i4];
                        if (bVarArr3[i6].f192a.f220d == i4) {
                            bVarArr3[i6].f192a.f220d = i6;
                        }
                        i5 = i4;
                        i4++;
                    }
                    if (i5 < i) {
                        this.g[i5] = null;
                    }
                    this.l = i - 1;
                    i3--;
                }
                i3++;
            }
            this.f202a = false;
        }
    }

    private void n() {
        for (int i = 0; i < this.l; i++) {
            a.f.b.b bVar = this.g[i];
            bVar.f192a.f222f = bVar.f193b;
        }
    }

    public static a.f.b.b s(d dVar, i iVar, i iVar2, float f2) {
        a.f.b.b bVarR = dVar.r();
        bVarR.j(iVar, iVar2, f2);
        return bVarR;
    }

    private int u(a aVar) throws Exception {
        boolean z2;
        int i = 0;
        while (true) {
            if (i >= this.l) {
                z2 = false;
                break;
            }
            a.f.b.b[] bVarArr = this.g;
            if (bVarArr[i].f192a.j != i.a.UNRESTRICTED && bVarArr[i].f193b < 0.0f) {
                z2 = true;
                break;
            }
            i++;
        }
        if (!z2) {
            return 0;
        }
        boolean z3 = false;
        int i2 = 0;
        while (!z3) {
            e eVar = x;
            if (eVar != null) {
                eVar.k++;
            }
            i2++;
            float f2 = Float.MAX_VALUE;
            int i3 = -1;
            int i4 = -1;
            int i5 = 0;
            for (int i6 = 0; i6 < this.l; i6++) {
                a.f.b.b bVar = this.g[i6];
                if (bVar.f192a.j != i.a.UNRESTRICTED && !bVar.f197f && bVar.f193b < 0.0f) {
                    int i7 = 9;
                    if (u) {
                        int iE = bVar.f196e.e();
                        int i8 = 0;
                        while (i8 < iE) {
                            i iVarI = bVar.f196e.i(i8);
                            float fC = bVar.f196e.c(iVarI);
                            if (fC > 0.0f) {
                                int i9 = 0;
                                while (i9 < i7) {
                                    float f3 = iVarI.h[i9] / fC;
                                    if ((f3 < f2 && i9 == i5) || i9 > i5) {
                                        i4 = iVarI.f219c;
                                        i5 = i9;
                                        i3 = i6;
                                        f2 = f3;
                                    }
                                    i9++;
                                    i7 = 9;
                                }
                            }
                            i8++;
                            i7 = 9;
                        }
                    } else {
                        for (int i10 = 1; i10 < this.k; i10++) {
                            i iVar = this.n.f201d[i10];
                            float fC2 = bVar.f196e.c(iVar);
                            if (fC2 > 0.0f) {
                                for (int i11 = 0; i11 < 9; i11++) {
                                    float f4 = iVar.h[i11] / fC2;
                                    if ((f4 < f2 && i11 == i5) || i11 > i5) {
                                        i4 = i10;
                                        i5 = i11;
                                        i3 = i6;
                                        f2 = f4;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (i3 != -1) {
                a.f.b.b bVar2 = this.g[i3];
                bVar2.f192a.f220d = -1;
                e eVar2 = x;
                if (eVar2 != null) {
                    eVar2.j++;
                }
                bVar2.x(this.n.f201d[i4]);
                i iVar2 = bVar2.f192a;
                iVar2.f220d = i3;
                iVar2.g(this, bVar2);
            } else {
                z3 = true;
            }
            if (i2 > this.k / 2) {
                z3 = true;
            }
        }
        return i2;
    }

    public static e w() {
        return x;
    }

    private void y() {
        int i = this.f206e * 2;
        this.f206e = i;
        this.g = (a.f.b.b[]) Arrays.copyOf(this.g, i);
        c cVar = this.n;
        cVar.f201d = (i[]) Arrays.copyOf(cVar.f201d, this.f206e);
        int i2 = this.f206e;
        this.j = new boolean[i2];
        this.f207f = i2;
        this.m = i2;
        e eVar = x;
        if (eVar != null) {
            eVar.f211d++;
            eVar.o = Math.max(eVar.o, i2);
            e eVar2 = x;
            eVar2.x = eVar2.o;
        }
    }

    void A(a aVar) throws Exception {
        e eVar = x;
        if (eVar != null) {
            eVar.t++;
            eVar.u = Math.max(eVar.u, this.k);
            e eVar2 = x;
            eVar2.v = Math.max(eVar2.v, this.l);
        }
        u(aVar);
        B(aVar, false);
        n();
    }

    public void D() {
        c cVar;
        int i = 0;
        while (true) {
            cVar = this.n;
            i[] iVarArr = cVar.f201d;
            if (i >= iVarArr.length) {
                break;
            }
            i iVar = iVarArr[i];
            if (iVar != null) {
                iVar.d();
            }
            i++;
        }
        cVar.f200c.c(this.o, this.p);
        this.p = 0;
        Arrays.fill(this.n.f201d, (Object) null);
        HashMap<String, i> map = this.f204c;
        if (map != null) {
            map.clear();
        }
        this.f203b = 0;
        this.f205d.clear();
        this.k = 1;
        for (int i2 = 0; i2 < this.l; i2++) {
            a.f.b.b[] bVarArr = this.g;
            if (bVarArr[i2] != null) {
                bVarArr[i2].f194c = false;
            }
        }
        C();
        this.l = 0;
        if (v) {
            this.q = new b(this, this.n);
        } else {
            this.q = new a.f.b.b(this.n);
        }
    }

    public void b(a.f.b.k.e eVar, a.f.b.k.e eVar2, float f2, int i) {
        a.f.b.k.d.b bVar = a.f.b.k.d.b.LEFT;
        i iVarQ = q(eVar.m(bVar));
        a.f.b.k.d.b bVar2 = a.f.b.k.d.b.TOP;
        i iVarQ2 = q(eVar.m(bVar2));
        a.f.b.k.d.b bVar3 = a.f.b.k.d.b.RIGHT;
        i iVarQ3 = q(eVar.m(bVar3));
        a.f.b.k.d.b bVar4 = a.f.b.k.d.b.BOTTOM;
        i iVarQ4 = q(eVar.m(bVar4));
        i iVarQ5 = q(eVar2.m(bVar));
        i iVarQ6 = q(eVar2.m(bVar2));
        i iVarQ7 = q(eVar2.m(bVar3));
        i iVarQ8 = q(eVar2.m(bVar4));
        a.f.b.b bVarR = r();
        double d2 = f2;
        double dSin = Math.sin(d2);
        double d3 = i;
        Double.isNaN(d3);
        bVarR.q(iVarQ2, iVarQ4, iVarQ6, iVarQ8, (float) (dSin * d3));
        d(bVarR);
        a.f.b.b bVarR2 = r();
        double dCos = Math.cos(d2);
        Double.isNaN(d3);
        bVarR2.q(iVarQ, iVarQ3, iVarQ5, iVarQ7, (float) (dCos * d3));
        d(bVarR2);
    }

    public void c(i iVar, i iVar2, int i, float f2, i iVar3, i iVar4, int i2, int i3) {
        a.f.b.b bVarR = r();
        bVarR.h(iVar, iVar2, i, f2, iVar3, iVar4, i2);
        if (i3 != 8) {
            bVarR.d(this, i3);
        }
        d(bVarR);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0098  */
    public void d(a.f.b.b bVar) {
        i iVarV;
        if (bVar == null) {
            return;
        }
        e eVar = x;
        if (eVar != null) {
            eVar.f213f++;
            if (bVar.f197f) {
                eVar.g++;
            }
        }
        boolean z2 = true;
        if (this.l + 1 >= this.m || this.k + 1 >= this.f207f) {
            y();
        }
        boolean z3 = false;
        if (!bVar.f197f) {
            bVar.D(this);
            if (bVar.isEmpty()) {
                return;
            }
            bVar.r();
            if (bVar.f(this)) {
                i iVarP = p();
                bVar.f192a = iVarP;
                int i = this.l;
                l(bVar);
                if (this.l == i + 1) {
                    this.q.a(bVar);
                    B(this.q, true);
                    if (iVarP.f220d == -1) {
                        if (bVar.f192a == iVarP && (iVarV = bVar.v(iVarP)) != null) {
                            e eVar2 = x;
                            if (eVar2 != null) {
                                eVar2.j++;
                            }
                            bVar.x(iVarV);
                        }
                        if (!bVar.f197f) {
                            bVar.f192a.g(this, bVar);
                        }
                        if (v) {
                            this.n.f198a.a(bVar);
                        } else {
                            this.n.f199b.a(bVar);
                        }
                        this.l--;
                    }
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            if (!bVar.s()) {
                return;
            } else {
                z3 = z2;
            }
        }
        if (z3) {
            return;
        }
        l(bVar);
    }

    public a.f.b.b e(i iVar, i iVar2, int i, int i2) {
        if (s && i2 == 8 && iVar2.g && iVar.f220d == -1) {
            iVar.e(this, iVar2.f222f + i);
            return null;
        }
        a.f.b.b bVarR = r();
        bVarR.n(iVar, iVar2, i);
        if (i2 != 8) {
            bVarR.d(this, i2);
        }
        d(bVarR);
        return bVarR;
    }

    public void f(i iVar, int i) {
        if (s && iVar.f220d == -1) {
            float f2 = i;
            iVar.e(this, f2);
            for (int i2 = 0; i2 < this.f203b + 1; i2++) {
                i iVar2 = this.n.f201d[i2];
                if (iVar2 != null && iVar2.n && iVar2.o == iVar.f219c) {
                    iVar2.e(this, iVar2.p + f2);
                }
            }
            return;
        }
        int i3 = iVar.f220d;
        if (i3 == -1) {
            a.f.b.b bVarR = r();
            bVarR.i(iVar, i);
            d(bVarR);
            return;
        }
        a.f.b.b bVar = this.g[i3];
        if (bVar.f197f) {
            bVar.f193b = i;
            return;
        }
        if (bVar.f196e.e() == 0) {
            bVar.f197f = true;
            bVar.f193b = i;
        } else {
            a.f.b.b bVarR2 = r();
            bVarR2.m(iVar, i);
            d(bVarR2);
        }
    }

    public void g(i iVar, i iVar2, int i, boolean z2) {
        a.f.b.b bVarR = r();
        i iVarT = t();
        iVarT.f221e = 0;
        bVarR.o(iVar, iVar2, iVarT, i);
        d(bVarR);
    }

    public void h(i iVar, i iVar2, int i, int i2) {
        a.f.b.b bVarR = r();
        i iVarT = t();
        iVarT.f221e = 0;
        bVarR.o(iVar, iVar2, iVarT, i);
        if (i2 != 8) {
            m(bVarR, (int) (bVarR.f196e.c(iVarT) * (-1.0f)), i2);
        }
        d(bVarR);
    }

    public void i(i iVar, i iVar2, int i, boolean z2) {
        a.f.b.b bVarR = r();
        i iVarT = t();
        iVarT.f221e = 0;
        bVarR.p(iVar, iVar2, iVarT, i);
        d(bVarR);
    }

    public void j(i iVar, i iVar2, int i, int i2) {
        a.f.b.b bVarR = r();
        i iVarT = t();
        iVarT.f221e = 0;
        bVarR.p(iVar, iVar2, iVarT, i);
        if (i2 != 8) {
            m(bVarR, (int) (bVarR.f196e.c(iVarT) * (-1.0f)), i2);
        }
        d(bVarR);
    }

    public void k(i iVar, i iVar2, i iVar3, i iVar4, float f2, int i) {
        a.f.b.b bVarR = r();
        bVarR.k(iVar, iVar2, iVar3, iVar4, f2);
        if (i != 8) {
            bVarR.d(this, i);
        }
        d(bVarR);
    }

    void m(a.f.b.b bVar, int i, int i2) {
        bVar.e(o(i2, null), i);
    }

    public i o(int i, String str) {
        e eVar = x;
        if (eVar != null) {
            eVar.l++;
        }
        if (this.k + 1 >= this.f207f) {
            y();
        }
        i iVarA = a(i.a.ERROR, str);
        int i2 = this.f203b + 1;
        this.f203b = i2;
        this.k++;
        iVarA.f219c = i2;
        iVarA.f221e = i;
        this.n.f201d[i2] = iVarA;
        this.f205d.b(iVarA);
        return iVarA;
    }

    public i p() {
        e eVar = x;
        if (eVar != null) {
            eVar.n++;
        }
        if (this.k + 1 >= this.f207f) {
            y();
        }
        i iVarA = a(i.a.SLACK, null);
        int i = this.f203b + 1;
        this.f203b = i;
        this.k++;
        iVarA.f219c = i;
        this.n.f201d[i] = iVarA;
        return iVarA;
    }

    public i q(Object obj) {
        i iVarH = null;
        if (obj == null) {
            return null;
        }
        if (this.k + 1 >= this.f207f) {
            y();
        }
        if (obj instanceof a.f.b.k.d) {
            a.f.b.k.d dVar = (a.f.b.k.d) obj;
            iVarH = dVar.h();
            if (iVarH == null) {
                dVar.r(this.n);
                iVarH = dVar.h();
            }
            int i = iVarH.f219c;
            if (i == -1 || i > this.f203b || this.n.f201d[i] == null) {
                if (i != -1) {
                    iVarH.d();
                }
                int i2 = this.f203b + 1;
                this.f203b = i2;
                this.k++;
                iVarH.f219c = i2;
                iVarH.j = i.a.UNRESTRICTED;
                this.n.f201d[i2] = iVarH;
            }
        }
        return iVarH;
    }

    public a.f.b.b r() {
        a.f.b.b bVarB;
        if (v) {
            bVarB = this.n.f198a.b();
            if (bVarB == null) {
                bVarB = new b(this, this.n);
                z++;
            } else {
                bVarB.y();
            }
        } else {
            bVarB = this.n.f199b.b();
            if (bVarB == null) {
                bVarB = new a.f.b.b(this.n);
                y++;
            } else {
                bVarB.y();
            }
        }
        i.b();
        return bVarB;
    }

    public i t() {
        e eVar = x;
        if (eVar != null) {
            eVar.m++;
        }
        if (this.k + 1 >= this.f207f) {
            y();
        }
        i iVarA = a(i.a.SLACK, null);
        int i = this.f203b + 1;
        this.f203b = i;
        this.k++;
        iVarA.f219c = i;
        this.n.f201d[i] = iVarA;
        return iVarA;
    }

    public c v() {
        return this.n;
    }

    public int x(Object obj) {
        i iVarH = ((a.f.b.k.d) obj).h();
        if (iVarH != null) {
            return (int) (iVarH.f222f + 0.5f);
        }
        return 0;
    }

    public void z() throws Exception {
        e eVar = x;
        if (eVar != null) {
            eVar.f212e++;
        }
        if (this.f205d.isEmpty()) {
            n();
            return;
        }
        if (!this.h && !this.i) {
            A(this.f205d);
            return;
        }
        e eVar2 = x;
        if (eVar2 != null) {
            eVar2.q++;
        }
        boolean z2 = false;
        int i = 0;
        while (true) {
            if (i >= this.l) {
                z2 = true;
                break;
            } else if (!this.g[i].f197f) {
                break;
            } else {
                i++;
            }
        }
        if (!z2) {
            A(this.f205d);
            return;
        }
        e eVar3 = x;
        if (eVar3 != null) {
            eVar3.p++;
        }
        n();
    }
}
