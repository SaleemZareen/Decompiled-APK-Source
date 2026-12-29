package a.f.b.k.m;

import java.util.Iterator;

/* JADX INFO: compiled from: HelperReferences.java */
/* JADX INFO: loaded from: classes.dex */
class k extends p {
    public k(a.f.b.k.e eVar) {
        super(eVar);
    }

    private void q(f fVar) {
        this.h.k.add(fVar);
        fVar.l.add(this.h);
    }

    @Override // a.f.b.k.m.p, a.f.b.k.m.d
    public void a(d dVar) {
        a.f.b.k.a aVar = (a.f.b.k.a) this.f291b;
        int iE1 = aVar.e1();
        Iterator<f> it = this.h.l.iterator();
        int i = 0;
        int i2 = -1;
        while (it.hasNext()) {
            int i3 = it.next().g;
            if (i2 == -1 || i3 < i2) {
                i2 = i3;
            }
            if (i < i3) {
                i = i3;
            }
        }
        if (iE1 == 0 || iE1 == 2) {
            this.h.d(i2 + aVar.f1());
        } else {
            this.h.d(i + aVar.f1());
        }
    }

    @Override // a.f.b.k.m.p
    void d() {
        a.f.b.k.e eVar = this.f291b;
        if (eVar instanceof a.f.b.k.a) {
            this.h.f271b = true;
            a.f.b.k.a aVar = (a.f.b.k.a) eVar;
            int iE1 = aVar.e1();
            boolean zD1 = aVar.d1();
            int i = 0;
            if (iE1 == 0) {
                this.h.f274e = f.a.LEFT;
                while (i < aVar.q0) {
                    a.f.b.k.e eVar2 = aVar.p0[i];
                    if (zD1 || eVar2.Q() != 8) {
                        f fVar = eVar2.f247d.h;
                        fVar.k.add(this.h);
                        this.h.l.add(fVar);
                    }
                    i++;
                }
                q(this.f291b.f247d.h);
                q(this.f291b.f247d.i);
                return;
            }
            if (iE1 == 1) {
                this.h.f274e = f.a.RIGHT;
                while (i < aVar.q0) {
                    a.f.b.k.e eVar3 = aVar.p0[i];
                    if (zD1 || eVar3.Q() != 8) {
                        f fVar2 = eVar3.f247d.i;
                        fVar2.k.add(this.h);
                        this.h.l.add(fVar2);
                    }
                    i++;
                }
                q(this.f291b.f247d.h);
                q(this.f291b.f247d.i);
                return;
            }
            if (iE1 == 2) {
                this.h.f274e = f.a.TOP;
                while (i < aVar.q0) {
                    a.f.b.k.e eVar4 = aVar.p0[i];
                    if (zD1 || eVar4.Q() != 8) {
                        f fVar3 = eVar4.f248e.h;
                        fVar3.k.add(this.h);
                        this.h.l.add(fVar3);
                    }
                    i++;
                }
                q(this.f291b.f248e.h);
                q(this.f291b.f248e.i);
                return;
            }
            if (iE1 != 3) {
                return;
            }
            this.h.f274e = f.a.BOTTOM;
            while (i < aVar.q0) {
                a.f.b.k.e eVar5 = aVar.p0[i];
                if (zD1 || eVar5.Q() != 8) {
                    f fVar4 = eVar5.f248e.i;
                    fVar4.k.add(this.h);
                    this.h.l.add(fVar4);
                }
                i++;
            }
            q(this.f291b.f248e.h);
            q(this.f291b.f248e.i);
        }
    }

    @Override // a.f.b.k.m.p
    public void e() {
        a.f.b.k.e eVar = this.f291b;
        if (eVar instanceof a.f.b.k.a) {
            int iE1 = ((a.f.b.k.a) eVar).e1();
            if (iE1 == 0 || iE1 == 1) {
                this.f291b.V0(this.h.g);
            } else {
                this.f291b.W0(this.h.g);
            }
        }
    }

    @Override // a.f.b.k.m.p
    void f() {
        this.f292c = null;
        this.h.c();
    }

    @Override // a.f.b.k.m.p
    boolean m() {
        return false;
    }
}
