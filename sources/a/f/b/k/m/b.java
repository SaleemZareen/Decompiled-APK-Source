package a.f.b.k.m;

import java.util.ArrayList;

/* JADX INFO: compiled from: BasicMeasure.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<a.f.b.k.e> f255a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f256b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a.f.b.k.f f257c;

    /* JADX INFO: compiled from: BasicMeasure.java */
    public static class a {
        public static int k = 0;
        public static int l = 1;
        public static int m = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public a.f.b.k.e.b f258a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public a.f.b.k.e.b f259b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f260c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f261d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f262e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f263f;
        public int g;
        public boolean h;
        public boolean i;
        public int j;
    }

    /* JADX INFO: renamed from: a.f.b.k.m.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BasicMeasure.java */
    public interface InterfaceC0006b {
        void a(a.f.b.k.e eVar, a aVar);

        void b();
    }

    public b(a.f.b.k.f fVar) {
        this.f257c = fVar;
    }

    private boolean a(InterfaceC0006b interfaceC0006b, a.f.b.k.e eVar, int i) {
        this.f256b.f258a = eVar.y();
        this.f256b.f259b = eVar.O();
        this.f256b.f260c = eVar.R();
        this.f256b.f261d = eVar.v();
        a aVar = this.f256b;
        aVar.i = false;
        aVar.j = i;
        a.f.b.k.e.b bVar = aVar.f258a;
        a.f.b.k.e.b bVar2 = a.f.b.k.e.b.MATCH_CONSTRAINT;
        boolean z = bVar == bVar2;
        boolean z2 = aVar.f259b == bVar2;
        boolean z3 = z && eVar.U > 0.0f;
        boolean z4 = z2 && eVar.U > 0.0f;
        if (z3 && eVar.p[0] == 4) {
            aVar.f258a = a.f.b.k.e.b.FIXED;
        }
        if (z4 && eVar.p[1] == 4) {
            aVar.f259b = a.f.b.k.e.b.FIXED;
        }
        interfaceC0006b.a(eVar, aVar);
        eVar.U0(this.f256b.f262e);
        eVar.v0(this.f256b.f263f);
        eVar.u0(this.f256b.h);
        eVar.k0(this.f256b.g);
        a aVar2 = this.f256b;
        aVar2.j = a.k;
        return aVar2.i;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0098 A[PHI: r10
      0x0098: PHI (r10v2 boolean) = (r10v1 boolean), (r10v1 boolean), (r10v1 boolean), (r10v4 boolean), (r10v4 boolean) binds: [B:32:0x0062, B:34:0x0068, B:36:0x006c, B:54:0x0095, B:52:0x008e] A[DONT_GENERATE, DONT_INLINE]] */
    private void b(a.f.b.k.f fVar) {
        boolean z;
        l lVar;
        n nVar;
        int size = fVar.p0.size();
        boolean zB1 = fVar.B1(64);
        InterfaceC0006b interfaceC0006bR1 = fVar.r1();
        for (int i = 0; i < size; i++) {
            a.f.b.k.e eVar = fVar.p0.get(i);
            if (!(eVar instanceof a.f.b.k.g) && !(eVar instanceof a.f.b.k.a) && !eVar.c0() && (!zB1 || (lVar = eVar.f247d) == null || (nVar = eVar.f248e) == null || !lVar.f294e.j || !nVar.f294e.j)) {
                a.f.b.k.e.b bVarS = eVar.s(0);
                a.f.b.k.e.b bVarS2 = eVar.s(1);
                a.f.b.k.e.b bVar = a.f.b.k.e.b.MATCH_CONSTRAINT;
                boolean z2 = bVarS == bVar && eVar.n != 1 && bVarS2 == bVar && eVar.o != 1;
                if (!z2 && fVar.B1(1) && !(eVar instanceof a.f.b.k.k)) {
                    if (bVarS == bVar && eVar.n == 0 && bVarS2 != bVar && !eVar.Z()) {
                        z2 = true;
                    }
                    if (bVarS2 == bVar && eVar.o == 0 && bVarS != bVar && !eVar.Z()) {
                        z2 = true;
                    }
                    z = (!(bVarS == bVar || bVarS2 == bVar) || eVar.U <= 0.0f) ? z2 : true;
                }
                if (!z) {
                    a(interfaceC0006bR1, eVar, a.k);
                    a.f.b.e eVar2 = fVar.u0;
                    if (eVar2 != null) {
                        eVar2.f208a++;
                    }
                }
            }
        }
        interfaceC0006bR1.b();
    }

    private void c(a.f.b.k.f fVar, String str, int i, int i2) {
        int iG = fVar.G();
        int iF = fVar.F();
        fVar.K0(0);
        fVar.J0(0);
        fVar.U0(i);
        fVar.v0(i2);
        fVar.K0(iG);
        fVar.J0(iF);
        this.f257c.b1();
    }

    public long d(a.f.b.k.f fVar, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        boolean zQ1;
        int i10;
        int i11;
        boolean z;
        boolean z2;
        boolean z3;
        int i12;
        InterfaceC0006b interfaceC0006b;
        boolean z4;
        a.f.b.e eVar;
        InterfaceC0006b interfaceC0006bR1 = fVar.r1();
        int size = fVar.p0.size();
        int iR = fVar.R();
        int iV = fVar.v();
        boolean zB = a.f.b.k.j.b(i, 128);
        boolean z5 = zB || a.f.b.k.j.b(i, 64);
        if (z5) {
            for (int i13 = 0; i13 < size; i13++) {
                a.f.b.k.e eVar2 = fVar.p0.get(i13);
                a.f.b.k.e.b bVarY = eVar2.y();
                a.f.b.k.e.b bVar = a.f.b.k.e.b.MATCH_CONSTRAINT;
                boolean z6 = (bVarY == bVar) && (eVar2.O() == bVar) && eVar2.t() > 0.0f;
                if ((eVar2.Z() && z6) || ((eVar2.b0() && z6) || (eVar2 instanceof a.f.b.k.k) || eVar2.Z() || eVar2.b0())) {
                    z5 = false;
                    break;
                }
            }
        }
        if (z5 && (eVar = a.f.b.d.x) != null) {
            eVar.f210c++;
        }
        boolean z7 = z5 & ((i4 == 1073741824 && i6 == 1073741824) || zB);
        if (z7) {
            int iMin = Math.min(fVar.E(), i5);
            int iMin2 = Math.min(fVar.D(), i7);
            if (i4 == 1073741824 && fVar.R() != iMin) {
                fVar.U0(iMin);
                fVar.u1();
            }
            if (i6 == 1073741824 && fVar.v() != iMin2) {
                fVar.v0(iMin2);
                fVar.u1();
            }
            if (i4 == 1073741824 && i6 == 1073741824) {
                zQ1 = fVar.o1(zB);
                i10 = 2;
            } else {
                boolean zP1 = fVar.p1(zB);
                if (i4 == 1073741824) {
                    zP1 &= fVar.q1(zB, 0);
                    i10 = 1;
                } else {
                    i10 = 0;
                }
                if (i6 == 1073741824) {
                    zQ1 = fVar.q1(zB, 1) & zP1;
                    i10++;
                } else {
                    zQ1 = zP1;
                }
            }
            if (zQ1) {
                fVar.Y0(i4 == 1073741824, i6 == 1073741824);
            }
        } else {
            zQ1 = false;
            i10 = 0;
        }
        if (zQ1 && i10 == 2) {
            return 0L;
        }
        int iS1 = fVar.s1();
        if (size > 0) {
            b(fVar);
        }
        e(fVar);
        int size2 = this.f255a.size();
        if (size > 0) {
            c(fVar, "First pass", iR, iV);
        }
        if (size2 > 0) {
            a.f.b.k.e.b bVarY2 = fVar.y();
            a.f.b.k.e.b bVar2 = a.f.b.k.e.b.WRAP_CONTENT;
            boolean z8 = bVarY2 == bVar2;
            boolean z9 = fVar.O() == bVar2;
            int iMax = Math.max(fVar.R(), this.f257c.G());
            int iMax2 = Math.max(fVar.v(), this.f257c.F());
            int i14 = 0;
            boolean zD1 = false;
            while (i14 < size2) {
                a.f.b.k.e eVar3 = this.f255a.get(i14);
                if (eVar3 instanceof a.f.b.k.k) {
                    int iR2 = eVar3.R();
                    int iV2 = eVar3.v();
                    boolean zA = a(interfaceC0006bR1, eVar3, a.l) | zD1;
                    a.f.b.e eVar4 = fVar.u0;
                    if (eVar4 != null) {
                        eVar4.f209b++;
                    }
                    int iR3 = eVar3.R();
                    int iV3 = eVar3.v();
                    if (iR3 != iR2) {
                        eVar3.U0(iR3);
                        if (z8 && eVar3.K() > iMax) {
                            iMax = Math.max(iMax, eVar3.K() + eVar3.m(a.f.b.k.d.b.RIGHT).e());
                        }
                        z4 = true;
                    }
                    if (iV3 != iV2) {
                        z4 = zA;
                        eVar3.v0(iV3);
                        if (z9 && eVar3.p() > iMax2) {
                            iMax2 = Math.max(iMax2, eVar3.p() + eVar3.m(a.f.b.k.d.b.BOTTOM).e());
                        }
                        z4 = true;
                    }
                    z4 = zA;
                    zD1 = z4 | ((a.f.b.k.k) eVar3).d1();
                }
                i14++;
                iS1 = iS1;
                iR = iR;
                iV = iV;
            }
            int i15 = iS1;
            int i16 = iR;
            int i17 = iV;
            int i18 = 0;
            int i19 = 2;
            while (i18 < i19) {
                int i20 = 0;
                while (i20 < size2) {
                    a.f.b.k.e eVar5 = this.f255a.get(i20);
                    if (((eVar5 instanceof a.f.b.k.h) && !(eVar5 instanceof a.f.b.k.k)) || (eVar5 instanceof a.f.b.k.g) || eVar5.Q() == 8 || ((z7 && eVar5.f247d.f294e.j && eVar5.f248e.f294e.j) || (eVar5 instanceof a.f.b.k.k))) {
                        z3 = z7;
                        i12 = size2;
                        interfaceC0006b = interfaceC0006bR1;
                    } else {
                        int iR4 = eVar5.R();
                        int iV4 = eVar5.v();
                        int iN = eVar5.n();
                        int i21 = a.l;
                        z3 = z7;
                        if (i18 == 1) {
                            i21 = a.m;
                        }
                        boolean zA2 = a(interfaceC0006bR1, eVar5, i21) | zD1;
                        a.f.b.e eVar6 = fVar.u0;
                        i12 = size2;
                        interfaceC0006b = interfaceC0006bR1;
                        if (eVar6 != null) {
                            eVar6.f209b++;
                        }
                        int iR5 = eVar5.R();
                        int iV5 = eVar5.v();
                        if (iR5 != iR4) {
                            eVar5.U0(iR5);
                            if (z8 && eVar5.K() > iMax) {
                                iMax = Math.max(iMax, eVar5.K() + eVar5.m(a.f.b.k.d.b.RIGHT).e());
                            }
                            zA2 = true;
                        }
                        if (iV5 != iV4) {
                            eVar5.v0(iV5);
                            if (z9 && eVar5.p() > iMax2) {
                                iMax2 = Math.max(iMax2, eVar5.p() + eVar5.m(a.f.b.k.d.b.BOTTOM).e());
                            }
                            zA2 = true;
                        }
                        zD1 = (!eVar5.U() || iN == eVar5.n()) ? zA2 : true;
                    }
                    i20++;
                    size2 = i12;
                    interfaceC0006bR1 = interfaceC0006b;
                    z7 = z3;
                }
                boolean z10 = z7;
                int i22 = size2;
                InterfaceC0006b interfaceC0006b2 = interfaceC0006bR1;
                if (!zD1) {
                    break;
                }
                c(fVar, "intermediate pass", i16, i17);
                i18++;
                interfaceC0006bR1 = interfaceC0006b2;
                z7 = z10;
                i19 = 2;
                zD1 = false;
                size2 = i22;
            }
            if (zD1) {
                c(fVar, "2nd pass", i16, i17);
                if (fVar.R() < iMax) {
                    fVar.U0(iMax);
                    z = true;
                } else {
                    z = false;
                }
                if (fVar.v() < iMax2) {
                    fVar.v0(iMax2);
                    z2 = true;
                } else {
                    z2 = z;
                }
                if (z2) {
                    c(fVar, "3rd pass", i16, i17);
                }
            }
            i11 = i15;
        } else {
            i11 = iS1;
        }
        fVar.E1(i11);
        return 0L;
    }

    public void e(a.f.b.k.f fVar) {
        this.f255a.clear();
        int size = fVar.p0.size();
        for (int i = 0; i < size; i++) {
            a.f.b.k.e eVar = fVar.p0.get(i);
            a.f.b.k.e.b bVarY = eVar.y();
            a.f.b.k.e.b bVar = a.f.b.k.e.b.MATCH_CONSTRAINT;
            if (bVarY == bVar || eVar.O() == bVar) {
                this.f255a.add(eVar);
            }
        }
        fVar.u1();
    }
}
