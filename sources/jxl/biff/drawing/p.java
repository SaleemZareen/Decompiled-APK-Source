package jxl.biff.drawing;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: DrawingGroup.java */
/* JADX INFO: loaded from: classes2.dex */
public class p implements w {
    private static jxl.common.b n = jxl.common.b.a(p.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f11730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private s f11731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f11732c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f11733d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList f11734e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f11735f;
    private int g;
    private int h;
    private boolean i;
    private c0 j;
    private HashMap k;
    private int l;
    private int m;

    public p(c0 c0Var) {
        this.j = c0Var;
        this.f11733d = c0Var == c0.f11675b;
        this.f11734e = new ArrayList();
        this.k = new HashMap();
        this.i = false;
        this.l = 1;
        this.m = 1024;
    }

    private a b() {
        if (this.f11732c == null) {
            if (!this.f11733d) {
                e();
            }
            t[] tVarArrN = this.f11731b.n();
            if (tVarArrN.length > 1 && tVarArrN[1].h() == v.f11749e) {
                this.f11732c = (a) tVarArrN[1];
            }
        }
        return this.f11732c;
    }

    private void e() {
        u uVar = new u(this, 0);
        jxl.common.a.a(uVar.h());
        s sVar = new s(uVar);
        this.f11731b = sVar;
        jxl.common.a.a(sVar.e() == this.f11730a.length);
        jxl.common.a.a(this.f11731b.h() == v.f11748d);
        this.f11733d = true;
    }

    public void a(q qVar) {
        if (this.j == c0.f11674a) {
            this.j = c0.f11676c;
            a aVarB = b();
            this.h = (((l) this.f11731b.n()[0]).n(1).f11720a - this.f11735f) - 1;
            int iP = aVarB != null ? aVarB.p() : 0;
            this.f11735f = iP;
            if (aVarB != null) {
                jxl.common.a.a(iP == aVarB.p());
            }
        }
        if (!(qVar instanceof n)) {
            this.l++;
            this.m++;
            qVar.d(this);
            qVar.f(this.l, this.f11735f + 1, this.m);
            if (this.f11734e.size() > this.l) {
                n.e("drawings length " + this.f11734e.size() + " exceeds the max object id " + this.l);
                return;
            }
            return;
        }
        n nVar = (n) qVar;
        n nVar2 = (n) this.k.get(qVar.i());
        if (nVar2 != null) {
            nVar2.r(nVar2.o() + 1);
            nVar.d(this);
            nVar.f(nVar2.m(), nVar2.j(), nVar2.p());
            return;
        }
        this.l++;
        this.m++;
        this.f11734e.add(nVar);
        nVar.d(this);
        nVar.f(this.l, this.f11735f + 1, this.m);
        this.f11735f++;
        this.k.put(nVar.i(), nVar);
    }

    byte[] c(int i) {
        int iP = b().p();
        this.f11735f = iP;
        jxl.common.a.a(i <= iP);
        c0 c0Var = this.j;
        jxl.common.a.a(c0Var == c0.f11674a || c0Var == c0.f11676c);
        return ((b) b().n()[i - 1]).m();
    }

    public boolean d() {
        return this.i;
    }

    public void f(jxl.write.biff.d0 d0Var) throws IOException {
        c0 c0Var = this.j;
        int i = 0;
        if (c0Var == c0.f11675b) {
            m mVar = new m();
            int i2 = this.f11735f;
            l lVar = new l(this.g + i2 + 1, i2);
            lVar.m(1, 0);
            lVar.m(this.f11735f + 1, 0);
            mVar.m(lVar);
            a aVar = new a();
            for (Object obj : this.f11734e) {
                if (obj instanceof n) {
                    aVar.m(new b((n) obj));
                    i++;
                }
            }
            if (i > 0) {
                aVar.q(i);
                mVar.m(aVar);
            }
            mVar.m(new b0());
            mVar.m(new j0());
            this.f11730a = mVar.b();
        } else if (c0Var == c0.f11676c) {
            m mVar2 = new m();
            int i3 = this.f11735f;
            l lVar2 = new l(this.g + i3 + 1, i3);
            lVar2.m(1, 0);
            lVar2.m(this.h + this.f11735f + 1, 0);
            mVar2.m(lVar2);
            a aVar2 = new a();
            aVar2.q(this.f11735f);
            a aVarB = b();
            if (aVarB != null) {
                for (t tVar : aVarB.n()) {
                    aVar2.m((b) tVar);
                }
            }
            for (q qVar : this.f11734e) {
                if (qVar instanceof n) {
                    n nVar = (n) qVar;
                    if (nVar.h() == c0.f11675b) {
                        aVar2.m(new b(nVar));
                    }
                }
            }
            mVar2.m(aVar2);
            b0 b0Var = new b0();
            b0Var.m(191, false, false, 524296);
            b0Var.m(385, false, false, 134217737);
            b0Var.m(448, false, false, 134217792);
            mVar2.m(b0Var);
            mVar2.m(new j0());
            this.f11730a = mVar2.b();
        }
        d0Var.e(new x(this.f11730a));
    }

    @Override // jxl.biff.drawing.w
    public byte[] getData() {
        return this.f11730a;
    }
}
