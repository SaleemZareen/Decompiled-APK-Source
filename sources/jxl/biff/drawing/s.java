package jxl.biff.drawing;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: EscherContainer.java */
/* JADX INFO: loaded from: classes2.dex */
class s extends t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f11737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList f11738c;

    static {
        jxl.common.b.a(s.class);
    }

    public s(u uVar) {
        super(uVar);
        this.f11737b = false;
        this.f11738c = new ArrayList();
    }

    private void o() {
        t gVar;
        int iF = f() + 8;
        int iMin = Math.min(f() + e(), g());
        while (iF < iMin) {
            u uVar = new u(c(), iF);
            v vVarG = uVar.g();
            if (vVarG == v.i) {
                gVar = new l(uVar);
            } else if (vVarG == v.k) {
                gVar = new j(uVar);
            } else if (vVarG == v.f11749e) {
                gVar = new a(uVar);
            } else if (vVarG == v.g) {
                gVar = new i0(uVar);
            } else if (vVarG == v.h) {
                gVar = new g0(uVar);
            } else if (vVarG == v.l) {
                gVar = new h0(uVar);
            } else if (vVarG == v.m) {
                gVar = new f0(uVar);
            } else if (vVarG == v.o) {
                gVar = new e(uVar);
            } else if (vVarG == v.p) {
                gVar = new f(uVar);
            } else if (vVarG == v.j) {
                gVar = new b(uVar);
            } else if (vVarG == v.n) {
                gVar = new b0(uVar);
            } else if (vVarG == v.r) {
                gVar = new j0(uVar);
            } else {
                gVar = vVarG == v.q ? new g(uVar) : new r(uVar);
            }
            this.f11738c.add(gVar);
            iF += gVar.e();
        }
        this.f11737b = true;
    }

    @Override // jxl.biff.drawing.t
    byte[] b() {
        if (!this.f11737b) {
            o();
        }
        byte[] bArr = new byte[0];
        Iterator it = this.f11738c.iterator();
        while (it.hasNext()) {
            byte[] bArrB = ((t) it.next()).b();
            if (bArrB != null) {
                byte[] bArr2 = new byte[bArr.length + bArrB.length];
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                System.arraycopy(bArrB, 0, bArr2, bArr.length, bArrB.length);
                bArr = bArr2;
            }
        }
        return j(bArr);
    }

    public void m(t tVar) {
        this.f11738c.add(tVar);
    }

    public t[] n() {
        if (!this.f11737b) {
            o();
        }
        ArrayList arrayList = this.f11738c;
        return (t[]) arrayList.toArray(new t[arrayList.size()]);
    }

    protected s(v vVar) {
        super(vVar);
        i(true);
        this.f11738c = new ArrayList();
    }
}
