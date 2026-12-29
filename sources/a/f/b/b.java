package a.f.b;

import java.util.ArrayList;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: ArrayRow.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements d.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f194c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f196e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    i f192a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f193b = 0.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ArrayList<i> f195d = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f197f = false;

    /* JADX INFO: compiled from: ArrayRow.java */
    public interface a {
        float a(int i);

        void b(i iVar, float f2, boolean z);

        float c(i iVar);

        void clear();

        boolean d(i iVar);

        int e();

        float f(b bVar, boolean z);

        void g(i iVar, float f2);

        float h(i iVar, boolean z);

        i i(int i);

        void j(float f2);

        void k();
    }

    public b() {
    }

    private boolean u(i iVar, d dVar) {
        return iVar.m <= 1;
    }

    private i w(boolean[] zArr, i iVar) {
        i.a aVar;
        int iE = this.f196e.e();
        i iVar2 = null;
        float f2 = 0.0f;
        for (int i = 0; i < iE; i++) {
            float fA = this.f196e.a(i);
            if (fA < 0.0f) {
                i iVarI = this.f196e.i(i);
                if ((zArr == null || !zArr[iVarI.f219c]) && iVarI != iVar && (((aVar = iVarI.j) == i.a.SLACK || aVar == i.a.ERROR) && fA < f2)) {
                    f2 = fA;
                    iVar2 = iVarI;
                }
            }
        }
        return iVar2;
    }

    public void A(d dVar, i iVar, boolean z) {
        if (iVar.g) {
            this.f193b += iVar.f222f * this.f196e.c(iVar);
            this.f196e.h(iVar, z);
            if (z) {
                iVar.c(this);
            }
            if (d.t && iVar != null && this.f196e.e() == 0) {
                this.f197f = true;
                dVar.f202a = true;
            }
        }
    }

    public void B(d dVar, b bVar, boolean z) {
        this.f193b += bVar.f193b * this.f196e.f(bVar, z);
        if (z) {
            bVar.f192a.c(this);
        }
        if (d.t && this.f192a != null && this.f196e.e() == 0) {
            this.f197f = true;
            dVar.f202a = true;
        }
    }

    public void C(d dVar, i iVar, boolean z) {
        if (iVar.n) {
            float fC = this.f196e.c(iVar);
            this.f193b += iVar.p * fC;
            this.f196e.h(iVar, z);
            if (z) {
                iVar.c(this);
            }
            this.f196e.b(dVar.n.f201d[iVar.o], fC, z);
            if (d.t && iVar != null && this.f196e.e() == 0) {
                this.f197f = true;
                dVar.f202a = true;
            }
        }
    }

    public void D(d dVar) {
        if (dVar.g.length == 0) {
            return;
        }
        boolean z = false;
        while (!z) {
            int iE = this.f196e.e();
            for (int i = 0; i < iE; i++) {
                i iVarI = this.f196e.i(i);
                if (iVarI.f220d != -1 || iVarI.g || iVarI.n) {
                    this.f195d.add(iVarI);
                }
            }
            int size = this.f195d.size();
            if (size > 0) {
                for (int i2 = 0; i2 < size; i2++) {
                    i iVar = this.f195d.get(i2);
                    if (iVar.g) {
                        A(dVar, iVar, true);
                    } else if (iVar.n) {
                        C(dVar, iVar, true);
                    } else {
                        B(dVar, dVar.g[iVar.f220d], true);
                    }
                }
                this.f195d.clear();
            } else {
                z = true;
            }
        }
        if (d.t && this.f192a != null && this.f196e.e() == 0) {
            this.f197f = true;
            dVar.f202a = true;
        }
    }

    @Override // a.f.b.d.a
    public void a(d.a aVar) {
        if (aVar instanceof b) {
            b bVar = (b) aVar;
            this.f192a = null;
            this.f196e.clear();
            for (int i = 0; i < bVar.f196e.e(); i++) {
                this.f196e.b(bVar.f196e.i(i), bVar.f196e.a(i), true);
            }
        }
    }

    @Override // a.f.b.d.a
    public void b(i iVar) {
        int i = iVar.f221e;
        float f2 = 1.0f;
        if (i != 1) {
            if (i == 2) {
                f2 = 1000.0f;
            } else if (i == 3) {
                f2 = 1000000.0f;
            } else if (i == 4) {
                f2 = 1.0E9f;
            } else if (i == 5) {
                f2 = 1.0E12f;
            }
        }
        this.f196e.g(iVar, f2);
    }

    @Override // a.f.b.d.a
    public i c(d dVar, boolean[] zArr) {
        return w(zArr, null);
    }

    @Override // a.f.b.d.a
    public void clear() {
        this.f196e.clear();
        this.f192a = null;
        this.f193b = 0.0f;
    }

    public b d(d dVar, int i) {
        this.f196e.g(dVar.o(i, "ep"), 1.0f);
        this.f196e.g(dVar.o(i, "em"), -1.0f);
        return this;
    }

    b e(i iVar, int i) {
        this.f196e.g(iVar, i);
        return this;
    }

    boolean f(d dVar) {
        boolean z;
        i iVarG = g(dVar);
        if (iVarG == null) {
            z = true;
        } else {
            x(iVarG);
            z = false;
        }
        if (this.f196e.e() == 0) {
            this.f197f = true;
        }
        return z;
    }

    i g(d dVar) {
        int iE = this.f196e.e();
        i iVar = null;
        i iVar2 = null;
        boolean z = false;
        boolean z2 = false;
        float f2 = 0.0f;
        float f3 = 0.0f;
        for (int i = 0; i < iE; i++) {
            float fA = this.f196e.a(i);
            i iVarI = this.f196e.i(i);
            if (iVarI.j == i.a.UNRESTRICTED) {
                if (iVar == null || f2 > fA) {
                    boolean zU = u(iVarI, dVar);
                    z = zU;
                    f2 = fA;
                    iVar = iVarI;
                } else if (!z && u(iVarI, dVar)) {
                    f2 = fA;
                    iVar = iVarI;
                    z = true;
                }
            } else if (iVar == null && fA < 0.0f) {
                if (iVar2 == null || f3 > fA) {
                    boolean zU2 = u(iVarI, dVar);
                    z2 = zU2;
                    f3 = fA;
                    iVar2 = iVarI;
                } else if (!z2 && u(iVarI, dVar)) {
                    f3 = fA;
                    iVar2 = iVarI;
                    z2 = true;
                }
            }
        }
        return iVar != null ? iVar : iVar2;
    }

    @Override // a.f.b.d.a
    public i getKey() {
        return this.f192a;
    }

    b h(i iVar, i iVar2, int i, float f2, i iVar3, i iVar4, int i2) {
        if (iVar2 == iVar3) {
            this.f196e.g(iVar, 1.0f);
            this.f196e.g(iVar4, 1.0f);
            this.f196e.g(iVar2, -2.0f);
            return this;
        }
        if (f2 == 0.5f) {
            this.f196e.g(iVar, 1.0f);
            this.f196e.g(iVar2, -1.0f);
            this.f196e.g(iVar3, -1.0f);
            this.f196e.g(iVar4, 1.0f);
            if (i > 0 || i2 > 0) {
                this.f193b = (-i) + i2;
            }
        } else if (f2 <= 0.0f) {
            this.f196e.g(iVar, -1.0f);
            this.f196e.g(iVar2, 1.0f);
            this.f193b = i;
        } else if (f2 >= 1.0f) {
            this.f196e.g(iVar4, -1.0f);
            this.f196e.g(iVar3, 1.0f);
            this.f193b = -i2;
        } else {
            float f3 = 1.0f - f2;
            this.f196e.g(iVar, f3 * 1.0f);
            this.f196e.g(iVar2, f3 * (-1.0f));
            this.f196e.g(iVar3, (-1.0f) * f2);
            this.f196e.g(iVar4, 1.0f * f2);
            if (i > 0 || i2 > 0) {
                this.f193b = ((-i) * f3) + (i2 * f2);
            }
        }
        return this;
    }

    b i(i iVar, int i) {
        this.f192a = iVar;
        float f2 = i;
        iVar.f222f = f2;
        this.f193b = f2;
        this.f197f = true;
        return this;
    }

    @Override // a.f.b.d.a
    public boolean isEmpty() {
        return this.f192a == null && this.f193b == 0.0f && this.f196e.e() == 0;
    }

    b j(i iVar, i iVar2, float f2) {
        this.f196e.g(iVar, -1.0f);
        this.f196e.g(iVar2, f2);
        return this;
    }

    public b k(i iVar, i iVar2, i iVar3, i iVar4, float f2) {
        this.f196e.g(iVar, -1.0f);
        this.f196e.g(iVar2, 1.0f);
        this.f196e.g(iVar3, f2);
        this.f196e.g(iVar4, -f2);
        return this;
    }

    public b l(float f2, float f3, float f4, i iVar, i iVar2, i iVar3, i iVar4) {
        this.f193b = 0.0f;
        if (f3 == 0.0f || f2 == f4) {
            this.f196e.g(iVar, 1.0f);
            this.f196e.g(iVar2, -1.0f);
            this.f196e.g(iVar4, 1.0f);
            this.f196e.g(iVar3, -1.0f);
        } else if (f2 == 0.0f) {
            this.f196e.g(iVar, 1.0f);
            this.f196e.g(iVar2, -1.0f);
        } else if (f4 == 0.0f) {
            this.f196e.g(iVar3, 1.0f);
            this.f196e.g(iVar4, -1.0f);
        } else {
            float f5 = (f2 / f3) / (f4 / f3);
            this.f196e.g(iVar, 1.0f);
            this.f196e.g(iVar2, -1.0f);
            this.f196e.g(iVar4, f5);
            this.f196e.g(iVar3, -f5);
        }
        return this;
    }

    public b m(i iVar, int i) {
        if (i < 0) {
            this.f193b = i * (-1);
            this.f196e.g(iVar, 1.0f);
        } else {
            this.f193b = i;
            this.f196e.g(iVar, -1.0f);
        }
        return this;
    }

    public b n(i iVar, i iVar2, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f193b = i;
        }
        if (z) {
            this.f196e.g(iVar, 1.0f);
            this.f196e.g(iVar2, -1.0f);
        } else {
            this.f196e.g(iVar, -1.0f);
            this.f196e.g(iVar2, 1.0f);
        }
        return this;
    }

    public b o(i iVar, i iVar2, i iVar3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f193b = i;
        }
        if (z) {
            this.f196e.g(iVar, 1.0f);
            this.f196e.g(iVar2, -1.0f);
            this.f196e.g(iVar3, -1.0f);
        } else {
            this.f196e.g(iVar, -1.0f);
            this.f196e.g(iVar2, 1.0f);
            this.f196e.g(iVar3, 1.0f);
        }
        return this;
    }

    public b p(i iVar, i iVar2, i iVar3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f193b = i;
        }
        if (z) {
            this.f196e.g(iVar, 1.0f);
            this.f196e.g(iVar2, -1.0f);
            this.f196e.g(iVar3, 1.0f);
        } else {
            this.f196e.g(iVar, -1.0f);
            this.f196e.g(iVar2, 1.0f);
            this.f196e.g(iVar3, -1.0f);
        }
        return this;
    }

    public b q(i iVar, i iVar2, i iVar3, i iVar4, float f2) {
        this.f196e.g(iVar3, 0.5f);
        this.f196e.g(iVar4, 0.5f);
        this.f196e.g(iVar, -0.5f);
        this.f196e.g(iVar2, -0.5f);
        this.f193b = -f2;
        return this;
    }

    void r() {
        float f2 = this.f193b;
        if (f2 < 0.0f) {
            this.f193b = f2 * (-1.0f);
            this.f196e.k();
        }
    }

    boolean s() {
        i iVar = this.f192a;
        return iVar != null && (iVar.j == i.a.UNRESTRICTED || this.f193b >= 0.0f);
    }

    boolean t(i iVar) {
        return this.f196e.d(iVar);
    }

    public String toString() {
        return z();
    }

    public i v(i iVar) {
        return w(null, iVar);
    }

    void x(i iVar) {
        i iVar2 = this.f192a;
        if (iVar2 != null) {
            this.f196e.g(iVar2, -1.0f);
            this.f192a.f220d = -1;
            this.f192a = null;
        }
        float fH = this.f196e.h(iVar, true) * (-1.0f);
        this.f192a = iVar;
        if (fH == 1.0f) {
            return;
        }
        this.f193b /= fH;
        this.f196e.j(fH);
    }

    public void y() {
        this.f192a = null;
        this.f196e.clear();
        this.f193b = 0.0f;
        this.f197f = false;
    }

    String z() {
        boolean z;
        String str = (this.f192a == null ? BuildConfig.FLAVOR + "0" : BuildConfig.FLAVOR + this.f192a) + " = ";
        if (this.f193b != 0.0f) {
            str = str + this.f193b;
            z = true;
        } else {
            z = false;
        }
        int iE = this.f196e.e();
        for (int i = 0; i < iE; i++) {
            i iVarI = this.f196e.i(i);
            if (iVarI != null) {
                float fA = this.f196e.a(i);
                if (fA != 0.0f) {
                    String string = iVarI.toString();
                    if (z) {
                        if (fA > 0.0f) {
                            str = str + " + ";
                        } else {
                            str = str + " - ";
                            fA *= -1.0f;
                        }
                    } else if (fA < 0.0f) {
                        str = str + "- ";
                        fA *= -1.0f;
                    }
                    str = fA == 1.0f ? str + string : str + fA + " " + string;
                    z = true;
                }
            }
        }
        if (z) {
            return str;
        }
        return str + "0.0";
    }

    public b(c cVar) {
        this.f196e = new a.f.b.a(this, cVar);
    }
}
