package a.f.b.k.m;

/* JADX INFO: compiled from: WidgetRun.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class p implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    a.f.b.k.e f291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    m f292c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected a.f.b.k.e.b f293d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    g f294e = new g(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f295f = 0;
    boolean g = false;
    public f h = new f(this);
    public f i = new f(this);
    protected b j = b.NONE;

    /* JADX INFO: compiled from: WidgetRun.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f296a;

        static {
            int[] iArr = new int[a.f.b.k.d.b.values().length];
            f296a = iArr;
            try {
                iArr[a.f.b.k.d.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f296a[a.f.b.k.d.b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f296a[a.f.b.k.d.b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f296a[a.f.b.k.d.b.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f296a[a.f.b.k.d.b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: compiled from: WidgetRun.java */
    enum b {
        NONE,
        START,
        END,
        CENTER
    }

    public p(a.f.b.k.e eVar) {
        this.f291b = eVar;
    }

    private void l(int i, int i2) {
        int i3 = this.f290a;
        if (i3 == 0) {
            this.f294e.d(g(i2, i));
            return;
        }
        if (i3 == 1) {
            this.f294e.d(Math.min(g(this.f294e.m, i), i2));
            return;
        }
        if (i3 == 2) {
            a.f.b.k.e eVarI = this.f291b.I();
            if (eVarI != null) {
                g gVar = (i == 0 ? eVarI.f247d : eVarI.f248e).f294e;
                if (gVar.j) {
                    a.f.b.k.e eVar = this.f291b;
                    this.f294e.d(g((int) ((gVar.g * (i == 0 ? eVar.s : eVar.v)) + 0.5f), i));
                    return;
                }
                return;
            }
            return;
        }
        if (i3 != 3) {
            return;
        }
        a.f.b.k.e eVar2 = this.f291b;
        p pVar = eVar2.f247d;
        a.f.b.k.e.b bVar = pVar.f293d;
        a.f.b.k.e.b bVar2 = a.f.b.k.e.b.MATCH_CONSTRAINT;
        if (bVar == bVar2 && pVar.f290a == 3) {
            n nVar = eVar2.f248e;
            if (nVar.f293d == bVar2 && nVar.f290a == 3) {
                return;
            }
        }
        if (i == 0) {
            pVar = eVar2.f248e;
        }
        if (pVar.f294e.j) {
            float fT = eVar2.t();
            this.f294e.d(i == 1 ? (int) ((pVar.f294e.g / fT) + 0.5f) : (int) ((fT * pVar.f294e.g) + 0.5f));
        }
    }

    @Override // a.f.b.k.m.d
    public void a(d dVar) {
    }

    protected final void b(f fVar, f fVar2, int i) {
        fVar.l.add(fVar2);
        fVar.f275f = i;
        fVar2.k.add(fVar);
    }

    protected final void c(f fVar, f fVar2, int i, g gVar) {
        fVar.l.add(fVar2);
        fVar.l.add(this.f294e);
        fVar.h = i;
        fVar.i = gVar;
        fVar2.k.add(fVar);
        gVar.k.add(fVar);
    }

    abstract void d();

    abstract void e();

    abstract void f();

    protected final int g(int i, int i2) {
        int iMax;
        if (i2 == 0) {
            a.f.b.k.e eVar = this.f291b;
            int i3 = eVar.r;
            iMax = Math.max(eVar.q, i);
            if (i3 > 0) {
                iMax = Math.min(i3, i);
            }
            if (iMax == i) {
                return i;
            }
        } else {
            a.f.b.k.e eVar2 = this.f291b;
            int i4 = eVar2.u;
            iMax = Math.max(eVar2.t, i);
            if (i4 > 0) {
                iMax = Math.min(i4, i);
            }
            if (iMax == i) {
                return i;
            }
        }
        return iMax;
    }

    protected final f h(a.f.b.k.d dVar) {
        a.f.b.k.d dVar2 = dVar.f241f;
        if (dVar2 == null) {
            return null;
        }
        a.f.b.k.e eVar = dVar2.f239d;
        int i = a.f296a[dVar2.f240e.ordinal()];
        if (i == 1) {
            return eVar.f247d.h;
        }
        if (i == 2) {
            return eVar.f247d.i;
        }
        if (i == 3) {
            return eVar.f248e.h;
        }
        if (i == 4) {
            return eVar.f248e.k;
        }
        if (i != 5) {
            return null;
        }
        return eVar.f248e.i;
    }

    protected final f i(a.f.b.k.d dVar, int i) {
        a.f.b.k.d dVar2 = dVar.f241f;
        if (dVar2 == null) {
            return null;
        }
        a.f.b.k.e eVar = dVar2.f239d;
        p pVar = i == 0 ? eVar.f247d : eVar.f248e;
        int i2 = a.f296a[dVar2.f240e.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 5) {
                        return null;
                    }
                }
            }
            return pVar.i;
        }
        return pVar.h;
    }

    public long j() {
        g gVar = this.f294e;
        if (gVar.j) {
            return gVar.g;
        }
        return 0L;
    }

    public boolean k() {
        return this.g;
    }

    abstract boolean m();

    protected void n(d dVar, a.f.b.k.d dVar2, a.f.b.k.d dVar3, int i) {
        f fVarH = h(dVar2);
        f fVarH2 = h(dVar3);
        if (fVarH.j && fVarH2.j) {
            int iE = fVarH.g + dVar2.e();
            int iE2 = fVarH2.g - dVar3.e();
            int i2 = iE2 - iE;
            if (!this.f294e.j && this.f293d == a.f.b.k.e.b.MATCH_CONSTRAINT) {
                l(i, i2);
            }
            g gVar = this.f294e;
            if (gVar.j) {
                if (gVar.g == i2) {
                    this.h.d(iE);
                    this.i.d(iE2);
                    return;
                }
                a.f.b.k.e eVar = this.f291b;
                float fW = i == 0 ? eVar.w() : eVar.M();
                if (fVarH == fVarH2) {
                    iE = fVarH.g;
                    iE2 = fVarH2.g;
                    fW = 0.5f;
                }
                this.h.d((int) (iE + 0.5f + (((iE2 - iE) - this.f294e.g) * fW)));
                this.i.d(this.h.g + this.f294e.g);
            }
        }
    }

    protected void o(d dVar) {
    }

    protected void p(d dVar) {
    }
}
