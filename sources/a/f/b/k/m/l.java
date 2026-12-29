package a.f.b.k.m;

/* JADX INFO: compiled from: HorizontalWidgetRun.java */
/* JADX INFO: loaded from: classes.dex */
public class l extends p {
    private static int[] k = new int[2];

    /* JADX INFO: compiled from: HorizontalWidgetRun.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f278a;

        static {
            int[] iArr = new int[p.b.values().length];
            f278a = iArr;
            try {
                iArr[p.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f278a[p.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f278a[p.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public l(a.f.b.k.e eVar) {
        super(eVar);
        this.h.f274e = f.a.LEFT;
        this.i.f274e = f.a.RIGHT;
        this.f295f = 0;
    }

    private void q(int[] iArr, int i, int i2, int i3, int i4, float f2, int i5) {
        int i6 = i2 - i;
        int i7 = i4 - i3;
        if (i5 != -1) {
            if (i5 == 0) {
                iArr[0] = (int) ((i7 * f2) + 0.5f);
                iArr[1] = i7;
                return;
            } else {
                if (i5 != 1) {
                    return;
                }
                iArr[0] = i6;
                iArr[1] = (int) ((i6 * f2) + 0.5f);
                return;
            }
        }
        int i8 = (int) ((i7 * f2) + 0.5f);
        int i9 = (int) ((i6 / f2) + 0.5f);
        if (i8 <= i6 && i7 <= i7) {
            iArr[0] = i8;
            iArr[1] = i7;
        } else {
            if (i6 > i6 || i9 > i7) {
                return;
            }
            iArr[0] = i6;
            iArr[1] = i9;
        }
    }

    /* JADX WARN: Code duplicated, block: B:125:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:127:0x02f1  */
    @Override // a.f.b.k.m.p, a.f.b.k.m.d
    public void a(d dVar) {
        int iG;
        int i;
        int iG2;
        float f2;
        float fT;
        float fT2;
        int i2;
        int i3 = a.f278a[this.j.ordinal()];
        if (i3 == 1) {
            p(dVar);
        } else if (i3 == 2) {
            o(dVar);
        } else if (i3 == 3) {
            a.f.b.k.e eVar = this.f291b;
            n(dVar, eVar.F, eVar.H, 0);
            return;
        }
        if (!this.f294e.j && this.f293d == a.f.b.k.e.b.MATCH_CONSTRAINT) {
            a.f.b.k.e eVar2 = this.f291b;
            int i4 = eVar2.n;
            if (i4 == 2) {
                a.f.b.k.e eVarI = eVar2.I();
                if (eVarI != null) {
                    g gVar = eVarI.f247d.f294e;
                    if (gVar.j) {
                        this.f294e.d((int) ((gVar.g * this.f291b.s) + 0.5f));
                    }
                }
            } else if (i4 == 3) {
                int i5 = eVar2.o;
                if (i5 == 0 || i5 == 3) {
                    n nVar = eVar2.f248e;
                    f fVar = nVar.h;
                    f fVar2 = nVar.i;
                    boolean z = eVar2.F.f241f != null;
                    boolean z2 = eVar2.G.f241f != null;
                    boolean z3 = eVar2.H.f241f != null;
                    boolean z4 = eVar2.I.f241f != null;
                    int iU = eVar2.u();
                    if (z && z2 && z3 && z4) {
                        float fT3 = this.f291b.t();
                        if (fVar.j && fVar2.j) {
                            f fVar3 = this.h;
                            if (fVar3.f272c && this.i.f272c) {
                                q(k, fVar3.l.get(0).g + this.h.f275f, this.i.l.get(0).g - this.i.f275f, fVar.g + fVar.f275f, fVar2.g - fVar2.f275f, fT3, iU);
                                this.f294e.d(k[0]);
                                this.f291b.f248e.f294e.d(k[1]);
                                return;
                            }
                            return;
                        }
                        f fVar4 = this.h;
                        if (fVar4.j) {
                            f fVar5 = this.i;
                            if (fVar5.j) {
                                if (!fVar.f272c || !fVar2.f272c) {
                                    return;
                                }
                                q(k, fVar4.g + fVar4.f275f, fVar5.g - fVar5.f275f, fVar.l.get(0).g + fVar.f275f, fVar2.l.get(0).g - fVar2.f275f, fT3, iU);
                                this.f294e.d(k[0]);
                                this.f291b.f248e.f294e.d(k[1]);
                            }
                        }
                        f fVar6 = this.h;
                        if (!fVar6.f272c || !this.i.f272c || !fVar.f272c || !fVar2.f272c) {
                            return;
                        }
                        q(k, fVar6.l.get(0).g + this.h.f275f, this.i.l.get(0).g - this.i.f275f, fVar.l.get(0).g + fVar.f275f, fVar2.l.get(0).g - fVar2.f275f, fT3, iU);
                        this.f294e.d(k[0]);
                        this.f291b.f248e.f294e.d(k[1]);
                    } else if (z && z3) {
                        if (!this.h.f272c || !this.i.f272c) {
                            return;
                        }
                        float fT4 = this.f291b.t();
                        int i6 = this.h.l.get(0).g + this.h.f275f;
                        int i7 = this.i.l.get(0).g - this.i.f275f;
                        if (iU == -1 || iU == 0) {
                            int iG3 = g(i7 - i6, 0);
                            int i8 = (int) ((iG3 * fT4) + 0.5f);
                            int iG4 = g(i8, 1);
                            if (i8 != iG4) {
                                iG3 = (int) ((iG4 / fT4) + 0.5f);
                            }
                            this.f294e.d(iG3);
                            this.f291b.f248e.f294e.d(iG4);
                        } else if (iU == 1) {
                            int iG5 = g(i7 - i6, 0);
                            int i9 = (int) ((iG5 / fT4) + 0.5f);
                            int iG6 = g(i9, 1);
                            if (i9 != iG6) {
                                iG5 = (int) ((iG6 * fT4) + 0.5f);
                            }
                            this.f294e.d(iG5);
                            this.f291b.f248e.f294e.d(iG6);
                        }
                    } else if (z2 && z4) {
                        if (!fVar.f272c || !fVar2.f272c) {
                            return;
                        }
                        float fT5 = this.f291b.t();
                        int i10 = fVar.l.get(0).g + fVar.f275f;
                        int i11 = fVar2.l.get(0).g - fVar2.f275f;
                        if (iU == -1) {
                            iG = g(i11 - i10, 1);
                            i = (int) ((iG / fT5) + 0.5f);
                            iG2 = g(i, 0);
                            if (i != iG2) {
                                iG = (int) ((iG2 * fT5) + 0.5f);
                            }
                            this.f294e.d(iG2);
                            this.f291b.f248e.f294e.d(iG);
                        } else if (iU == 0) {
                            int iG7 = g(i11 - i10, 1);
                            int i12 = (int) ((iG7 * fT5) + 0.5f);
                            int iG8 = g(i12, 0);
                            if (i12 != iG8) {
                                iG7 = (int) ((iG8 / fT5) + 0.5f);
                            }
                            this.f294e.d(iG8);
                            this.f291b.f248e.f294e.d(iG7);
                        } else if (iU == 1) {
                            iG = g(i11 - i10, 1);
                            i = (int) ((iG / fT5) + 0.5f);
                            iG2 = g(i, 0);
                            if (i != iG2) {
                                iG = (int) ((iG2 * fT5) + 0.5f);
                            }
                            this.f294e.d(iG2);
                            this.f291b.f248e.f294e.d(iG);
                        }
                    }
                } else {
                    int iU2 = eVar2.u();
                    if (iU2 != -1) {
                        if (iU2 == 0) {
                            a.f.b.k.e eVar3 = this.f291b;
                            fT2 = eVar3.f248e.f294e.g / eVar3.t();
                            i2 = (int) (fT2 + 0.5f);
                        } else if (iU2 != 1) {
                            i2 = 0;
                        } else {
                            a.f.b.k.e eVar4 = this.f291b;
                            f2 = eVar4.f248e.f294e.g;
                            fT = eVar4.t();
                        }
                        this.f294e.d(i2);
                    } else {
                        a.f.b.k.e eVar5 = this.f291b;
                        f2 = eVar5.f248e.f294e.g;
                        fT = eVar5.t();
                    }
                    fT2 = f2 * fT;
                    i2 = (int) (fT2 + 0.5f);
                    this.f294e.d(i2);
                }
            }
        }
        f fVar7 = this.h;
        if (fVar7.f272c) {
            f fVar8 = this.i;
            if (fVar8.f272c) {
                if (fVar7.j && fVar8.j && this.f294e.j) {
                    return;
                }
                if (!this.f294e.j && this.f293d == a.f.b.k.e.b.MATCH_CONSTRAINT) {
                    a.f.b.k.e eVar6 = this.f291b;
                    if (eVar6.n == 0 && !eVar6.Z()) {
                        f fVar9 = this.h.l.get(0);
                        f fVar10 = this.i.l.get(0);
                        int i13 = fVar9.g;
                        f fVar11 = this.h;
                        int i14 = i13 + fVar11.f275f;
                        int i15 = fVar10.g + this.i.f275f;
                        fVar11.d(i14);
                        this.i.d(i15);
                        this.f294e.d(i15 - i14);
                        return;
                    }
                }
                if (!this.f294e.j && this.f293d == a.f.b.k.e.b.MATCH_CONSTRAINT && this.f290a == 1 && this.h.l.size() > 0 && this.i.l.size() > 0) {
                    int iMin = Math.min((this.i.l.get(0).g + this.i.f275f) - (this.h.l.get(0).g + this.h.f275f), this.f294e.m);
                    a.f.b.k.e eVar7 = this.f291b;
                    int i16 = eVar7.r;
                    int iMax = Math.max(eVar7.q, iMin);
                    if (i16 > 0) {
                        iMax = Math.min(i16, iMax);
                    }
                    this.f294e.d(iMax);
                }
                if (this.f294e.j) {
                    f fVar12 = this.h.l.get(0);
                    f fVar13 = this.i.l.get(0);
                    int i17 = fVar12.g + this.h.f275f;
                    int i18 = fVar13.g + this.i.f275f;
                    float fW = this.f291b.w();
                    if (fVar12 == fVar13) {
                        i17 = fVar12.g;
                        i18 = fVar13.g;
                        fW = 0.5f;
                    }
                    this.h.d((int) (i17 + 0.5f + (((i18 - i17) - this.f294e.g) * fW)));
                    this.i.d(this.h.g + this.f294e.g);
                }
            }
        }
    }

    @Override // a.f.b.k.m.p
    void d() {
        a.f.b.k.e eVarI;
        a.f.b.k.e eVarI2;
        a.f.b.k.e eVar = this.f291b;
        if (eVar.f244a) {
            this.f294e.d(eVar.R());
        }
        if (this.f294e.j) {
            a.f.b.k.e.b bVar = this.f293d;
            a.f.b.k.e.b bVar2 = a.f.b.k.e.b.MATCH_PARENT;
            if (bVar == bVar2 && (((eVarI = this.f291b.I()) != null && eVarI.y() == a.f.b.k.e.b.FIXED) || eVarI.y() == bVar2)) {
                b(this.h, eVarI.f247d.h, this.f291b.F.e());
                b(this.i, eVarI.f247d.i, -this.f291b.H.e());
                return;
            }
        } else {
            a.f.b.k.e.b bVarY = this.f291b.y();
            this.f293d = bVarY;
            if (bVarY != a.f.b.k.e.b.MATCH_CONSTRAINT) {
                a.f.b.k.e.b bVar3 = a.f.b.k.e.b.MATCH_PARENT;
                if (bVarY == bVar3 && (((eVarI2 = this.f291b.I()) != null && eVarI2.y() == a.f.b.k.e.b.FIXED) || eVarI2.y() == bVar3)) {
                    int iR = (eVarI2.R() - this.f291b.F.e()) - this.f291b.H.e();
                    b(this.h, eVarI2.f247d.h, this.f291b.F.e());
                    b(this.i, eVarI2.f247d.i, -this.f291b.H.e());
                    this.f294e.d(iR);
                    return;
                }
                if (this.f293d == a.f.b.k.e.b.FIXED) {
                    this.f294e.d(this.f291b.R());
                }
            }
        }
        g gVar = this.f294e;
        if (gVar.j) {
            a.f.b.k.e eVar2 = this.f291b;
            if (eVar2.f244a) {
                a.f.b.k.d[] dVarArr = eVar2.N;
                if (dVarArr[0].f241f != null && dVarArr[1].f241f != null) {
                    if (eVar2.Z()) {
                        this.h.f275f = this.f291b.N[0].e();
                        this.i.f275f = -this.f291b.N[1].e();
                        return;
                    }
                    f fVarH = h(this.f291b.N[0]);
                    if (fVarH != null) {
                        b(this.h, fVarH, this.f291b.N[0].e());
                    }
                    f fVarH2 = h(this.f291b.N[1]);
                    if (fVarH2 != null) {
                        b(this.i, fVarH2, -this.f291b.N[1].e());
                    }
                    this.h.f271b = true;
                    this.i.f271b = true;
                    return;
                }
                if (dVarArr[0].f241f != null) {
                    f fVarH3 = h(dVarArr[0]);
                    if (fVarH3 != null) {
                        b(this.h, fVarH3, this.f291b.N[0].e());
                        b(this.i, this.h, this.f294e.g);
                        return;
                    }
                    return;
                }
                if (dVarArr[1].f241f != null) {
                    f fVarH4 = h(dVarArr[1]);
                    if (fVarH4 != null) {
                        b(this.i, fVarH4, -this.f291b.N[1].e());
                        b(this.h, this.i, -this.f294e.g);
                        return;
                    }
                    return;
                }
                if ((eVar2 instanceof a.f.b.k.h) || eVar2.I() == null || this.f291b.m(a.f.b.k.d.b.CENTER).f241f != null) {
                    return;
                }
                b(this.h, this.f291b.I().f247d.h, this.f291b.S());
                b(this.i, this.h, this.f294e.g);
                return;
            }
        }
        if (this.f293d == a.f.b.k.e.b.MATCH_CONSTRAINT) {
            a.f.b.k.e eVar3 = this.f291b;
            int i = eVar3.n;
            if (i == 2) {
                a.f.b.k.e eVarI3 = eVar3.I();
                if (eVarI3 != null) {
                    g gVar2 = eVarI3.f248e.f294e;
                    this.f294e.l.add(gVar2);
                    gVar2.k.add(this.f294e);
                    g gVar3 = this.f294e;
                    gVar3.f271b = true;
                    gVar3.k.add(this.h);
                    this.f294e.k.add(this.i);
                }
            } else if (i == 3) {
                if (eVar3.o == 3) {
                    this.h.f270a = this;
                    this.i.f270a = this;
                    n nVar = eVar3.f248e;
                    nVar.h.f270a = this;
                    nVar.i.f270a = this;
                    gVar.f270a = this;
                    if (eVar3.b0()) {
                        this.f294e.l.add(this.f291b.f248e.f294e);
                        this.f291b.f248e.f294e.k.add(this.f294e);
                        n nVar2 = this.f291b.f248e;
                        nVar2.f294e.f270a = this;
                        this.f294e.l.add(nVar2.h);
                        this.f294e.l.add(this.f291b.f248e.i);
                        this.f291b.f248e.h.k.add(this.f294e);
                        this.f291b.f248e.i.k.add(this.f294e);
                    } else if (this.f291b.Z()) {
                        this.f291b.f248e.f294e.l.add(this.f294e);
                        this.f294e.k.add(this.f291b.f248e.f294e);
                    } else {
                        this.f291b.f248e.f294e.l.add(this.f294e);
                    }
                } else {
                    g gVar4 = eVar3.f248e.f294e;
                    gVar.l.add(gVar4);
                    gVar4.k.add(this.f294e);
                    this.f291b.f248e.h.k.add(this.f294e);
                    this.f291b.f248e.i.k.add(this.f294e);
                    g gVar5 = this.f294e;
                    gVar5.f271b = true;
                    gVar5.k.add(this.h);
                    this.f294e.k.add(this.i);
                    this.h.l.add(this.f294e);
                    this.i.l.add(this.f294e);
                }
            }
        }
        a.f.b.k.e eVar4 = this.f291b;
        a.f.b.k.d[] dVarArr2 = eVar4.N;
        if (dVarArr2[0].f241f != null && dVarArr2[1].f241f != null) {
            if (eVar4.Z()) {
                this.h.f275f = this.f291b.N[0].e();
                this.i.f275f = -this.f291b.N[1].e();
                return;
            }
            f fVarH5 = h(this.f291b.N[0]);
            f fVarH6 = h(this.f291b.N[1]);
            fVarH5.b(this);
            fVarH6.b(this);
            this.j = p.b.CENTER;
            return;
        }
        if (dVarArr2[0].f241f != null) {
            f fVarH7 = h(dVarArr2[0]);
            if (fVarH7 != null) {
                b(this.h, fVarH7, this.f291b.N[0].e());
                c(this.i, this.h, 1, this.f294e);
                return;
            }
            return;
        }
        if (dVarArr2[1].f241f != null) {
            f fVarH8 = h(dVarArr2[1]);
            if (fVarH8 != null) {
                b(this.i, fVarH8, -this.f291b.N[1].e());
                c(this.h, this.i, -1, this.f294e);
                return;
            }
            return;
        }
        if ((eVar4 instanceof a.f.b.k.h) || eVar4.I() == null) {
            return;
        }
        b(this.h, this.f291b.I().f247d.h, this.f291b.S());
        c(this.i, this.h, 1, this.f294e);
    }

    @Override // a.f.b.k.m.p
    public void e() {
        f fVar = this.h;
        if (fVar.j) {
            this.f291b.V0(fVar.g);
        }
    }

    @Override // a.f.b.k.m.p
    void f() {
        this.f292c = null;
        this.h.c();
        this.i.c();
        this.f294e.c();
        this.g = false;
    }

    @Override // a.f.b.k.m.p
    boolean m() {
        return this.f293d != a.f.b.k.e.b.MATCH_CONSTRAINT || this.f291b.n == 0;
    }

    void r() {
        this.g = false;
        this.h.c();
        this.h.j = false;
        this.i.c();
        this.i.j = false;
        this.f294e.j = false;
    }

    public String toString() {
        return "HorizontalRun " + this.f291b.r();
    }
}
