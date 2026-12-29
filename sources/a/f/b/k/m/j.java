package a.f.b.k.m;

/* JADX INFO: compiled from: GuidelineReference.java */
/* JADX INFO: loaded from: classes.dex */
class j extends p {
    public j(a.f.b.k.e eVar) {
        super(eVar);
        eVar.f247d.f();
        eVar.f248e.f();
        this.f295f = ((a.f.b.k.g) eVar).b1();
    }

    private void q(f fVar) {
        this.h.k.add(fVar);
        fVar.l.add(this.h);
    }

    @Override // a.f.b.k.m.p, a.f.b.k.m.d
    public void a(d dVar) {
        f fVar = this.h;
        if (fVar.f272c && !fVar.j) {
            this.h.d((int) ((fVar.l.get(0).g * ((a.f.b.k.g) this.f291b).e1()) + 0.5f));
        }
    }

    @Override // a.f.b.k.m.p
    void d() {
        a.f.b.k.g gVar = (a.f.b.k.g) this.f291b;
        int iC1 = gVar.c1();
        int iD1 = gVar.d1();
        gVar.e1();
        if (gVar.b1() == 1) {
            if (iC1 != -1) {
                this.h.l.add(this.f291b.R.f247d.h);
                this.f291b.R.f247d.h.k.add(this.h);
                this.h.f275f = iC1;
            } else if (iD1 != -1) {
                this.h.l.add(this.f291b.R.f247d.i);
                this.f291b.R.f247d.i.k.add(this.h);
                this.h.f275f = -iD1;
            } else {
                f fVar = this.h;
                fVar.f271b = true;
                fVar.l.add(this.f291b.R.f247d.i);
                this.f291b.R.f247d.i.k.add(this.h);
            }
            q(this.f291b.f247d.h);
            q(this.f291b.f247d.i);
            return;
        }
        if (iC1 != -1) {
            this.h.l.add(this.f291b.R.f248e.h);
            this.f291b.R.f248e.h.k.add(this.h);
            this.h.f275f = iC1;
        } else if (iD1 != -1) {
            this.h.l.add(this.f291b.R.f248e.i);
            this.f291b.R.f248e.i.k.add(this.h);
            this.h.f275f = -iD1;
        } else {
            f fVar2 = this.h;
            fVar2.f271b = true;
            fVar2.l.add(this.f291b.R.f248e.i);
            this.f291b.R.f248e.i.k.add(this.h);
        }
        q(this.f291b.f248e.h);
        q(this.f291b.f248e.i);
    }

    @Override // a.f.b.k.m.p
    public void e() {
        if (((a.f.b.k.g) this.f291b).b1() == 1) {
            this.f291b.V0(this.h.g);
        } else {
            this.f291b.W0(this.h.g);
        }
    }

    @Override // a.f.b.k.m.p
    void f() {
        this.h.c();
    }

    @Override // a.f.b.k.m.p
    boolean m() {
        return false;
    }
}
