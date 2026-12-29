package a.f.b.k;

import java.util.ArrayList;

/* JADX INFO: compiled from: ChainHead.java */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected e f230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected e f231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected e f232c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected e f233d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected e f234e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected e f235f;
    protected e g;
    protected ArrayList<e> h;
    protected int i;
    protected int j;
    protected float k = 0.0f;
    int l;
    int m;
    int n;
    private int o;
    private boolean p;
    protected boolean q;
    protected boolean r;
    protected boolean s;
    private boolean t;

    public c(e eVar, int i, boolean z) {
        this.p = false;
        this.f230a = eVar;
        this.o = i;
        this.p = z;
    }

    private void b() {
        int i = this.o * 2;
        e eVar = this.f230a;
        boolean z = false;
        e eVar2 = eVar;
        boolean z2 = false;
        while (!z2) {
            this.i++;
            e[] eVarArr = eVar.l0;
            int i2 = this.o;
            e eVar3 = null;
            eVarArr[i2] = null;
            eVar.k0[i2] = null;
            if (eVar.Q() != 8) {
                this.l++;
                e.b bVarS = eVar.s(this.o);
                e.b bVar = e.b.MATCH_CONSTRAINT;
                if (bVarS != bVar) {
                    this.m += eVar.C(this.o);
                }
                int iE = this.m + eVar.N[i].e();
                this.m = iE;
                int i3 = i + 1;
                this.m = iE + eVar.N[i3].e();
                int iE2 = this.n + eVar.N[i].e();
                this.n = iE2;
                this.n = iE2 + eVar.N[i3].e();
                if (this.f231b == null) {
                    this.f231b = eVar;
                }
                this.f233d = eVar;
                e.b[] bVarArr = eVar.Q;
                int i4 = this.o;
                if (bVarArr[i4] == bVar) {
                    int[] iArr = eVar.p;
                    if (iArr[i4] == 0 || iArr[i4] == 3 || iArr[i4] == 2) {
                        this.j++;
                        float[] fArr = eVar.j0;
                        float f2 = fArr[i4];
                        if (f2 > 0.0f) {
                            this.k += fArr[i4];
                        }
                        if (c(eVar, i4)) {
                            if (f2 < 0.0f) {
                                this.q = true;
                            } else {
                                this.r = true;
                            }
                            if (this.h == null) {
                                this.h = new ArrayList<>();
                            }
                            this.h.add(eVar);
                        }
                        if (this.f235f == null) {
                            this.f235f = eVar;
                        }
                        e eVar4 = this.g;
                        if (eVar4 != null) {
                            eVar4.k0[this.o] = eVar;
                        }
                        this.g = eVar;
                    }
                    if (this.o == 0) {
                        if (eVar.n == 0 && eVar.q == 0) {
                            int i5 = eVar.r;
                        }
                    } else if (eVar.o == 0 && eVar.t == 0) {
                        int i6 = eVar.u;
                    }
                    int i7 = (eVar.U > 0.0f ? 1 : (eVar.U == 0.0f ? 0 : -1));
                }
            }
            if (eVar2 != eVar) {
                eVar2.l0[this.o] = eVar;
            }
            d dVar = eVar.N[i + 1].f241f;
            if (dVar != null) {
                e eVar5 = dVar.f239d;
                d[] dVarArr = eVar5.N;
                if (dVarArr[i].f241f != null && dVarArr[i].f241f.f239d == eVar) {
                    eVar3 = eVar5;
                }
            }
            if (eVar3 == null) {
                eVar3 = eVar;
                z2 = true;
            }
            eVar2 = eVar;
            eVar = eVar3;
        }
        e eVar6 = this.f231b;
        if (eVar6 != null) {
            this.m -= eVar6.N[i].e();
        }
        e eVar7 = this.f233d;
        if (eVar7 != null) {
            this.m -= eVar7.N[i + 1].e();
        }
        this.f232c = eVar;
        if (this.o == 0 && this.p) {
            this.f234e = eVar;
        } else {
            this.f234e = this.f230a;
        }
        if (this.r && this.q) {
            z = true;
        }
        this.s = z;
    }

    private static boolean c(e eVar, int i) {
        if (eVar.Q() != 8 && eVar.Q[i] == e.b.MATCH_CONSTRAINT) {
            int[] iArr = eVar.p;
            if (iArr[i] == 0 || iArr[i] == 3) {
                return true;
            }
        }
        return false;
    }

    public void a() {
        if (!this.t) {
            b();
        }
        this.t = true;
    }
}
