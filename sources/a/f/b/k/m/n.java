package a.f.b.k.m;

/* JADX INFO: compiled from: VerticalWidgetRun.java */
/* JADX INFO: loaded from: classes.dex */
public class n extends p {
    public f k;
    g l;

    /* JADX INFO: compiled from: VerticalWidgetRun.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f283a;

        static {
            int[] iArr = new int[p.b.values().length];
            f283a = iArr;
            try {
                iArr[p.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f283a[p.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f283a[p.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public n(a.f.b.k.e eVar) {
        super(eVar);
        f fVar = new f(this);
        this.k = fVar;
        this.l = null;
        this.h.f274e = f.a.TOP;
        this.i.f274e = f.a.BOTTOM;
        fVar.f274e = f.a.BASELINE;
        this.f295f = 1;
    }

    @Override // a.f.b.k.m.p, a.f.b.k.m.d
    public void a(d dVar) {
        float f2;
        float fT;
        float fT2;
        int i;
        int i2 = a.f283a[this.j.ordinal()];
        if (i2 == 1) {
            p(dVar);
        } else if (i2 == 2) {
            o(dVar);
        } else if (i2 == 3) {
            a.f.b.k.e eVar = this.f291b;
            n(dVar, eVar.G, eVar.I, 1);
            return;
        }
        g gVar = this.f294e;
        if (gVar.f272c && !gVar.j && this.f293d == a.f.b.k.e.b.MATCH_CONSTRAINT) {
            a.f.b.k.e eVar2 = this.f291b;
            int i3 = eVar2.o;
            if (i3 == 2) {
                a.f.b.k.e eVarI = eVar2.I();
                if (eVarI != null) {
                    g gVar2 = eVarI.f248e.f294e;
                    if (gVar2.j) {
                        this.f294e.d((int) ((gVar2.g * this.f291b.v) + 0.5f));
                    }
                }
            } else if (i3 == 3 && eVar2.f247d.f294e.j) {
                int iU = eVar2.u();
                if (iU != -1) {
                    if (iU == 0) {
                        a.f.b.k.e eVar3 = this.f291b;
                        fT2 = eVar3.f247d.f294e.g * eVar3.t();
                        i = (int) (fT2 + 0.5f);
                    } else if (iU != 1) {
                        i = 0;
                    } else {
                        a.f.b.k.e eVar4 = this.f291b;
                        f2 = eVar4.f247d.f294e.g;
                        fT = eVar4.t();
                    }
                    this.f294e.d(i);
                } else {
                    a.f.b.k.e eVar5 = this.f291b;
                    f2 = eVar5.f247d.f294e.g;
                    fT = eVar5.t();
                }
                fT2 = f2 / fT;
                i = (int) (fT2 + 0.5f);
                this.f294e.d(i);
            }
        }
        f fVar = this.h;
        if (fVar.f272c) {
            f fVar2 = this.i;
            if (fVar2.f272c) {
                if (fVar.j && fVar2.j && this.f294e.j) {
                    return;
                }
                if (!this.f294e.j && this.f293d == a.f.b.k.e.b.MATCH_CONSTRAINT) {
                    a.f.b.k.e eVar6 = this.f291b;
                    if (eVar6.n == 0 && !eVar6.b0()) {
                        f fVar3 = this.h.l.get(0);
                        f fVar4 = this.i.l.get(0);
                        int i4 = fVar3.g;
                        f fVar5 = this.h;
                        int i5 = i4 + fVar5.f275f;
                        int i6 = fVar4.g + this.i.f275f;
                        fVar5.d(i5);
                        this.i.d(i6);
                        this.f294e.d(i6 - i5);
                        return;
                    }
                }
                if (!this.f294e.j && this.f293d == a.f.b.k.e.b.MATCH_CONSTRAINT && this.f290a == 1 && this.h.l.size() > 0 && this.i.l.size() > 0) {
                    f fVar6 = this.h.l.get(0);
                    int i7 = (this.i.l.get(0).g + this.i.f275f) - (fVar6.g + this.h.f275f);
                    g gVar3 = this.f294e;
                    int i8 = gVar3.m;
                    if (i7 < i8) {
                        gVar3.d(i7);
                    } else {
                        gVar3.d(i8);
                    }
                }
                if (this.f294e.j && this.h.l.size() > 0 && this.i.l.size() > 0) {
                    f fVar7 = this.h.l.get(0);
                    f fVar8 = this.i.l.get(0);
                    int i9 = fVar7.g + this.h.f275f;
                    int i10 = fVar8.g + this.i.f275f;
                    float fM = this.f291b.M();
                    if (fVar7 == fVar8) {
                        i9 = fVar7.g;
                        i10 = fVar8.g;
                        fM = 0.5f;
                    }
                    this.h.d((int) (i9 + 0.5f + (((i10 - i9) - this.f294e.g) * fM)));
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
            this.f294e.d(eVar.v());
        }
        if (!this.f294e.j) {
            this.f293d = this.f291b.O();
            if (this.f291b.U()) {
                this.l = new a.f.b.k.m.a(this);
            }
            a.f.b.k.e.b bVar = this.f293d;
            if (bVar != a.f.b.k.e.b.MATCH_CONSTRAINT) {
                if (bVar == a.f.b.k.e.b.MATCH_PARENT && (eVarI2 = this.f291b.I()) != null && eVarI2.O() == a.f.b.k.e.b.FIXED) {
                    int iV = (eVarI2.v() - this.f291b.G.e()) - this.f291b.I.e();
                    b(this.h, eVarI2.f248e.h, this.f291b.G.e());
                    b(this.i, eVarI2.f248e.i, -this.f291b.I.e());
                    this.f294e.d(iV);
                    return;
                }
                if (this.f293d == a.f.b.k.e.b.FIXED) {
                    this.f294e.d(this.f291b.v());
                }
            }
        } else if (this.f293d == a.f.b.k.e.b.MATCH_PARENT && (eVarI = this.f291b.I()) != null && eVarI.O() == a.f.b.k.e.b.FIXED) {
            b(this.h, eVarI.f248e.h, this.f291b.G.e());
            b(this.i, eVarI.f248e.i, -this.f291b.I.e());
            return;
        }
        g gVar = this.f294e;
        boolean z = gVar.j;
        if (z) {
            a.f.b.k.e eVar2 = this.f291b;
            if (eVar2.f244a) {
                a.f.b.k.d[] dVarArr = eVar2.N;
                if (dVarArr[2].f241f != null && dVarArr[3].f241f != null) {
                    if (eVar2.b0()) {
                        this.h.f275f = this.f291b.N[2].e();
                        this.i.f275f = -this.f291b.N[3].e();
                    } else {
                        f fVarH = h(this.f291b.N[2]);
                        if (fVarH != null) {
                            b(this.h, fVarH, this.f291b.N[2].e());
                        }
                        f fVarH2 = h(this.f291b.N[3]);
                        if (fVarH2 != null) {
                            b(this.i, fVarH2, -this.f291b.N[3].e());
                        }
                        this.h.f271b = true;
                        this.i.f271b = true;
                    }
                    if (this.f291b.U()) {
                        b(this.k, this.h, this.f291b.n());
                        return;
                    }
                    return;
                }
                if (dVarArr[2].f241f != null) {
                    f fVarH3 = h(dVarArr[2]);
                    if (fVarH3 != null) {
                        b(this.h, fVarH3, this.f291b.N[2].e());
                        b(this.i, this.h, this.f294e.g);
                        if (this.f291b.U()) {
                            b(this.k, this.h, this.f291b.n());
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (dVarArr[3].f241f != null) {
                    f fVarH4 = h(dVarArr[3]);
                    if (fVarH4 != null) {
                        b(this.i, fVarH4, -this.f291b.N[3].e());
                        b(this.h, this.i, -this.f294e.g);
                    }
                    if (this.f291b.U()) {
                        b(this.k, this.h, this.f291b.n());
                        return;
                    }
                    return;
                }
                if (dVarArr[4].f241f != null) {
                    f fVarH5 = h(dVarArr[4]);
                    if (fVarH5 != null) {
                        b(this.k, fVarH5, 0);
                        b(this.h, this.k, -this.f291b.n());
                        b(this.i, this.h, this.f294e.g);
                        return;
                    }
                    return;
                }
                if ((eVar2 instanceof a.f.b.k.h) || eVar2.I() == null || this.f291b.m(a.f.b.k.d.b.CENTER).f241f != null) {
                    return;
                }
                b(this.h, this.f291b.I().f248e.h, this.f291b.T());
                b(this.i, this.h, this.f294e.g);
                if (this.f291b.U()) {
                    b(this.k, this.h, this.f291b.n());
                    return;
                }
                return;
            }
        }
        if (z || this.f293d != a.f.b.k.e.b.MATCH_CONSTRAINT) {
            gVar.b(this);
        } else {
            a.f.b.k.e eVar3 = this.f291b;
            int i = eVar3.o;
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
            } else if (i == 3 && !eVar3.b0()) {
                a.f.b.k.e eVar4 = this.f291b;
                if (eVar4.n != 3) {
                    g gVar4 = eVar4.f247d.f294e;
                    this.f294e.l.add(gVar4);
                    gVar4.k.add(this.f294e);
                    g gVar5 = this.f294e;
                    gVar5.f271b = true;
                    gVar5.k.add(this.h);
                    this.f294e.k.add(this.i);
                }
            }
        }
        a.f.b.k.e eVar5 = this.f291b;
        a.f.b.k.d[] dVarArr2 = eVar5.N;
        if (dVarArr2[2].f241f != null && dVarArr2[3].f241f != null) {
            if (eVar5.b0()) {
                this.h.f275f = this.f291b.N[2].e();
                this.i.f275f = -this.f291b.N[3].e();
            } else {
                f fVarH6 = h(this.f291b.N[2]);
                f fVarH7 = h(this.f291b.N[3]);
                fVarH6.b(this);
                fVarH7.b(this);
                this.j = p.b.CENTER;
            }
            if (this.f291b.U()) {
                c(this.k, this.h, 1, this.l);
            }
        } else if (dVarArr2[2].f241f != null) {
            f fVarH8 = h(dVarArr2[2]);
            if (fVarH8 != null) {
                b(this.h, fVarH8, this.f291b.N[2].e());
                c(this.i, this.h, 1, this.f294e);
                if (this.f291b.U()) {
                    c(this.k, this.h, 1, this.l);
                }
                a.f.b.k.e.b bVar2 = this.f293d;
                a.f.b.k.e.b bVar3 = a.f.b.k.e.b.MATCH_CONSTRAINT;
                if (bVar2 == bVar3 && this.f291b.t() > 0.0f) {
                    l lVar = this.f291b.f247d;
                    if (lVar.f293d == bVar3) {
                        lVar.f294e.k.add(this.f294e);
                        this.f294e.l.add(this.f291b.f247d.f294e);
                        this.f294e.f270a = this;
                    }
                }
            }
        } else if (dVarArr2[3].f241f != null) {
            f fVarH9 = h(dVarArr2[3]);
            if (fVarH9 != null) {
                b(this.i, fVarH9, -this.f291b.N[3].e());
                c(this.h, this.i, -1, this.f294e);
                if (this.f291b.U()) {
                    c(this.k, this.h, 1, this.l);
                }
            }
        } else if (dVarArr2[4].f241f != null) {
            f fVarH10 = h(dVarArr2[4]);
            if (fVarH10 != null) {
                b(this.k, fVarH10, 0);
                c(this.h, this.k, -1, this.l);
                c(this.i, this.h, 1, this.f294e);
            }
        } else if (!(eVar5 instanceof a.f.b.k.h) && eVar5.I() != null) {
            b(this.h, this.f291b.I().f248e.h, this.f291b.T());
            c(this.i, this.h, 1, this.f294e);
            if (this.f291b.U()) {
                c(this.k, this.h, 1, this.l);
            }
            a.f.b.k.e.b bVar4 = this.f293d;
            a.f.b.k.e.b bVar5 = a.f.b.k.e.b.MATCH_CONSTRAINT;
            if (bVar4 == bVar5 && this.f291b.t() > 0.0f) {
                l lVar2 = this.f291b.f247d;
                if (lVar2.f293d == bVar5) {
                    lVar2.f294e.k.add(this.f294e);
                    this.f294e.l.add(this.f291b.f247d.f294e);
                    this.f294e.f270a = this;
                }
            }
        }
        if (this.f294e.l.size() == 0) {
            this.f294e.f272c = true;
        }
    }

    @Override // a.f.b.k.m.p
    public void e() {
        f fVar = this.h;
        if (fVar.j) {
            this.f291b.W0(fVar.g);
        }
    }

    @Override // a.f.b.k.m.p
    void f() {
        this.f292c = null;
        this.h.c();
        this.i.c();
        this.k.c();
        this.f294e.c();
        this.g = false;
    }

    @Override // a.f.b.k.m.p
    boolean m() {
        return this.f293d != a.f.b.k.e.b.MATCH_CONSTRAINT || this.f291b.o == 0;
    }

    void q() {
        this.g = false;
        this.h.c();
        this.h.j = false;
        this.i.c();
        this.i.j = false;
        this.k.c();
        this.k.j = false;
        this.f294e.j = false;
    }

    public String toString() {
        return "VerticalRun " + this.f291b.r();
    }
}
