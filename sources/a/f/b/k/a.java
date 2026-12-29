package a.f.b.k;

/* JADX INFO: compiled from: Barrier.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends i {
    private int r0 = 0;
    private boolean s0 = true;
    private int t0 = 0;
    boolean u0 = false;

    public boolean c1() {
        int i;
        int i2;
        int i3;
        int i4 = 0;
        boolean z = true;
        while (true) {
            i = this.q0;
            if (i4 >= i) {
                break;
            }
            e eVar = this.p0[i4];
            if ((this.s0 || eVar.h()) && ((((i2 = this.r0) == 0 || i2 == 1) && !eVar.e0()) || (((i3 = this.r0) == 2 || i3 == 3) && !eVar.f0()))) {
                z = false;
            }
            i4++;
        }
        if (!z || i <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z2 = false;
        for (int i5 = 0; i5 < this.q0; i5++) {
            e eVar2 = this.p0[i5];
            if (this.s0 || eVar2.h()) {
                if (!z2) {
                    int i6 = this.r0;
                    if (i6 == 0) {
                        iMax = eVar2.m(d.b.LEFT).d();
                    } else if (i6 == 1) {
                        iMax = eVar2.m(d.b.RIGHT).d();
                    } else if (i6 == 2) {
                        iMax = eVar2.m(d.b.TOP).d();
                    } else if (i6 == 3) {
                        iMax = eVar2.m(d.b.BOTTOM).d();
                    }
                    z2 = true;
                }
                int i7 = this.r0;
                if (i7 == 0) {
                    iMax = Math.min(iMax, eVar2.m(d.b.LEFT).d());
                } else if (i7 == 1) {
                    iMax = Math.max(iMax, eVar2.m(d.b.RIGHT).d());
                } else if (i7 == 2) {
                    iMax = Math.min(iMax, eVar2.m(d.b.TOP).d());
                } else if (i7 == 3) {
                    iMax = Math.max(iMax, eVar2.m(d.b.BOTTOM).d());
                }
            }
        }
        int i8 = iMax + this.t0;
        int i9 = this.r0;
        if (i9 == 0 || i9 == 1) {
            p0(i8, i8);
        } else {
            s0(i8, i8);
        }
        this.u0 = true;
        return true;
    }

    public boolean d1() {
        return this.s0;
    }

    @Override // a.f.b.k.e
    public boolean e0() {
        return this.u0;
    }

    public int e1() {
        return this.r0;
    }

    @Override // a.f.b.k.e
    public boolean f0() {
        return this.u0;
    }

    public int f1() {
        return this.t0;
    }

    @Override // a.f.b.k.e
    public void g(a.f.b.d dVar, boolean z) {
        d[] dVarArr;
        boolean z2;
        int i;
        int i2;
        int i3;
        d[] dVarArr2 = this.N;
        dVarArr2[0] = this.F;
        dVarArr2[2] = this.G;
        dVarArr2[1] = this.H;
        dVarArr2[3] = this.I;
        int i4 = 0;
        while (true) {
            dVarArr = this.N;
            if (i4 >= dVarArr.length) {
                break;
            }
            dVarArr[i4].i = dVar.q(dVarArr[i4]);
            i4++;
        }
        int i5 = this.r0;
        if (i5 < 0 || i5 >= 4) {
            return;
        }
        d dVar2 = dVarArr[i5];
        if (!this.u0) {
            c1();
        }
        if (this.u0) {
            this.u0 = false;
            int i6 = this.r0;
            if (i6 == 0 || i6 == 1) {
                dVar.f(this.F.i, this.W);
                dVar.f(this.H.i, this.W);
                return;
            } else {
                if (i6 == 2 || i6 == 3) {
                    dVar.f(this.G.i, this.X);
                    dVar.f(this.I.i, this.X);
                    return;
                }
                return;
            }
        }
        int i7 = 0;
        while (true) {
            if (i7 >= this.q0) {
                z2 = false;
                break;
            }
            e eVar = this.p0[i7];
            if ((this.s0 || eVar.h()) && ((((i2 = this.r0) == 0 || i2 == 1) && eVar.y() == e.b.MATCH_CONSTRAINT && eVar.F.f241f != null && eVar.H.f241f != null) || (((i3 = this.r0) == 2 || i3 == 3) && eVar.O() == e.b.MATCH_CONSTRAINT && eVar.G.f241f != null && eVar.I.f241f != null))) {
                z2 = true;
                break;
            }
            i7++;
        }
        boolean z3 = this.F.k() || this.H.k();
        boolean z4 = this.G.k() || this.I.k();
        int i8 = !z2 && (((i = this.r0) == 0 && z3) || ((i == 2 && z4) || ((i == 1 && z3) || (i == 3 && z4)))) ? 5 : 4;
        for (int i9 = 0; i9 < this.q0; i9++) {
            e eVar2 = this.p0[i9];
            if (this.s0 || eVar2.h()) {
                a.f.b.i iVarQ = dVar.q(eVar2.N[this.r0]);
                d[] dVarArr3 = eVar2.N;
                int i10 = this.r0;
                dVarArr3[i10].i = iVarQ;
                int i11 = (dVarArr3[i10].f241f == null || dVarArr3[i10].f241f.f239d != this) ? 0 : dVarArr3[i10].g + 0;
                if (i10 == 0 || i10 == 2) {
                    dVar.i(dVar2.i, iVarQ, this.t0 - i11, z2);
                } else {
                    dVar.g(dVar2.i, iVarQ, this.t0 + i11, z2);
                }
                dVar.e(dVar2.i, iVarQ, this.t0 + i11, i8);
            }
        }
        int i12 = this.r0;
        if (i12 == 0) {
            dVar.e(this.H.i, this.F.i, 0, 8);
            dVar.e(this.F.i, this.R.H.i, 0, 4);
            dVar.e(this.F.i, this.R.F.i, 0, 0);
            return;
        }
        if (i12 == 1) {
            dVar.e(this.F.i, this.H.i, 0, 8);
            dVar.e(this.F.i, this.R.F.i, 0, 4);
            dVar.e(this.F.i, this.R.H.i, 0, 0);
        } else if (i12 == 2) {
            dVar.e(this.I.i, this.G.i, 0, 8);
            dVar.e(this.G.i, this.R.I.i, 0, 4);
            dVar.e(this.G.i, this.R.G.i, 0, 0);
        } else if (i12 == 3) {
            dVar.e(this.G.i, this.I.i, 0, 8);
            dVar.e(this.G.i, this.R.G.i, 0, 4);
            dVar.e(this.G.i, this.R.I.i, 0, 0);
        }
    }

    public int g1() {
        int i = this.r0;
        if (i == 0 || i == 1) {
            return 0;
        }
        return (i == 2 || i == 3) ? 1 : -1;
    }

    @Override // a.f.b.k.e
    public boolean h() {
        return true;
    }

    protected void h1() {
        for (int i = 0; i < this.q0; i++) {
            e eVar = this.p0[i];
            int i2 = this.r0;
            if (i2 == 0 || i2 == 1) {
                eVar.C0(0, true);
            } else if (i2 == 2 || i2 == 3) {
                eVar.C0(1, true);
            }
        }
    }

    public void i1(boolean z) {
        this.s0 = z;
    }

    public void j1(int i) {
        this.r0 = i;
    }

    public void k1(int i) {
        this.t0 = i;
    }

    @Override // a.f.b.k.e
    public String toString() {
        String str = "[Barrier] " + r() + " {";
        for (int i = 0; i < this.q0; i++) {
            e eVar = this.p0[i];
            if (i > 0) {
                str = str + ", ";
            }
            str = str + eVar.r();
        }
        return str + "}";
    }
}
