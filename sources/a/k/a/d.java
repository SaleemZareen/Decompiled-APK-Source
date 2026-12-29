package a.k.a;

/* JADX INFO: compiled from: SpringAnimation.java */
/* JADX INFO: loaded from: classes.dex */
public final class d extends b<d> {
    private e s;
    private float t;
    private boolean u;

    public <K> d(K k, c<K> cVar) {
        super(k, cVar);
        this.s = null;
        this.t = Float.MAX_VALUE;
        this.u = false;
    }

    private void o() {
        e eVar = this.s;
        if (eVar == null) {
            throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
        }
        double dA = eVar.a();
        if (dA > this.g) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        if (dA < this.h) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
    }

    @Override // a.k.a.b
    public void j() {
        o();
        this.s.g(e());
        super.j();
    }

    @Override // a.k.a.b
    boolean l(long j) {
        if (this.u) {
            float f2 = this.t;
            if (f2 != Float.MAX_VALUE) {
                this.s.e(f2);
                this.t = Float.MAX_VALUE;
            }
            this.f548b = this.s.a();
            this.f547a = 0.0f;
            this.u = false;
            return true;
        }
        if (this.t != Float.MAX_VALUE) {
            this.s.a();
            long j2 = j / 2;
            b.h hVarH = this.s.h(this.f548b, this.f547a, j2);
            this.s.e(this.t);
            this.t = Float.MAX_VALUE;
            b.h hVarH2 = this.s.h(hVarH.f553a, hVarH.f554b, j2);
            this.f548b = hVarH2.f553a;
            this.f547a = hVarH2.f554b;
        } else {
            b.h hVarH3 = this.s.h(this.f548b, this.f547a, j);
            this.f548b = hVarH3.f553a;
            this.f547a = hVarH3.f554b;
        }
        float fMax = Math.max(this.f548b, this.h);
        this.f548b = fMax;
        float fMin = Math.min(fMax, this.g);
        this.f548b = fMin;
        if (!n(fMin, this.f547a)) {
            return false;
        }
        this.f548b = this.s.a();
        this.f547a = 0.0f;
        return true;
    }

    public void m(float f2) {
        if (f()) {
            this.t = f2;
            return;
        }
        if (this.s == null) {
            this.s = new e(f2);
        }
        this.s.e(f2);
        j();
    }

    boolean n(float f2, float f3) {
        return this.s.c(f2, f3);
    }

    public d p(e eVar) {
        this.s = eVar;
        return this;
    }
}
