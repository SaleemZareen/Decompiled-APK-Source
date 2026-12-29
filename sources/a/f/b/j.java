package a.f.b;

import java.util.Arrays;

/* JADX INFO: compiled from: SolverVariableValues.java */
/* JADX INFO: loaded from: classes.dex */
public class j implements b.a {
    private static float m = 0.001f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f224a = 16;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f225b = 16;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int[] f226c = new int[16];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int[] f227d = new int[16];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int[] f228e = new int[16];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    float[] f229f = new float[16];
    int[] g = new int[16];
    int[] h = new int[16];
    int i = 0;
    int j = -1;
    private final b k;
    protected final c l;

    j(b bVar, c cVar) {
        this.k = bVar;
        this.l = cVar;
        clear();
    }

    private void l(i iVar, int i) {
        int[] iArr;
        int i2 = iVar.f219c % this.f225b;
        int[] iArr2 = this.f226c;
        int i3 = iArr2[i2];
        if (i3 == -1) {
            iArr2[i2] = i;
        } else {
            while (true) {
                iArr = this.f227d;
                if (iArr[i3] == -1) {
                    break;
                } else {
                    i3 = iArr[i3];
                }
            }
            iArr[i3] = i;
        }
        this.f227d[i] = -1;
    }

    private void m(int i, i iVar, float f2) {
        this.f228e[i] = iVar.f219c;
        this.f229f[i] = f2;
        this.g[i] = -1;
        this.h[i] = -1;
        iVar.a(this.k);
        iVar.m++;
        this.i++;
    }

    private int n() {
        for (int i = 0; i < this.f224a; i++) {
            if (this.f228e[i] == -1) {
                return i;
            }
        }
        return -1;
    }

    private void o() {
        int i = this.f224a * 2;
        this.f228e = Arrays.copyOf(this.f228e, i);
        this.f229f = Arrays.copyOf(this.f229f, i);
        this.g = Arrays.copyOf(this.g, i);
        this.h = Arrays.copyOf(this.h, i);
        this.f227d = Arrays.copyOf(this.f227d, i);
        for (int i2 = this.f224a; i2 < i; i2++) {
            this.f228e[i2] = -1;
            this.f227d[i2] = -1;
        }
        this.f224a = i;
    }

    private void q(int i, i iVar, float f2) {
        int iN = n();
        m(iN, iVar, f2);
        if (i != -1) {
            this.g[iN] = i;
            int[] iArr = this.h;
            iArr[iN] = iArr[i];
            iArr[i] = iN;
        } else {
            this.g[iN] = -1;
            if (this.i > 0) {
                this.h[iN] = this.j;
                this.j = iN;
            } else {
                this.h[iN] = -1;
            }
        }
        int[] iArr2 = this.h;
        if (iArr2[iN] != -1) {
            this.g[iArr2[iN]] = iN;
        }
        l(iVar, iN);
    }

    private void r(i iVar) {
        int[] iArr;
        int i = iVar.f219c;
        int i2 = i % this.f225b;
        int[] iArr2 = this.f226c;
        int i3 = iArr2[i2];
        if (i3 == -1) {
            return;
        }
        if (this.f228e[i3] == i) {
            int[] iArr3 = this.f227d;
            iArr2[i2] = iArr3[i3];
            iArr3[i3] = -1;
            return;
        }
        while (true) {
            iArr = this.f227d;
            if (iArr[i3] == -1 || this.f228e[iArr[i3]] == i) {
                break;
            } else {
                i3 = iArr[i3];
            }
        }
        int i4 = iArr[i3];
        if (i4 == -1 || this.f228e[i4] != i) {
            return;
        }
        iArr[i3] = iArr[i4];
        iArr[i4] = -1;
    }

    @Override // a.f.b.b.a
    public float a(int i) {
        int i2 = this.i;
        int i3 = this.j;
        for (int i4 = 0; i4 < i2; i4++) {
            if (i4 == i) {
                return this.f229f[i3];
            }
            i3 = this.h[i3];
            if (i3 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // a.f.b.b.a
    public void b(i iVar, float f2, boolean z) {
        float f3 = m;
        if (f2 <= (-f3) || f2 >= f3) {
            int iP = p(iVar);
            if (iP == -1) {
                g(iVar, f2);
                return;
            }
            float[] fArr = this.f229f;
            fArr[iP] = fArr[iP] + f2;
            float f4 = fArr[iP];
            float f5 = m;
            if (f4 <= (-f5) || fArr[iP] >= f5) {
                return;
            }
            fArr[iP] = 0.0f;
            h(iVar, z);
        }
    }

    @Override // a.f.b.b.a
    public float c(i iVar) {
        int iP = p(iVar);
        if (iP != -1) {
            return this.f229f[iP];
        }
        return 0.0f;
    }

    @Override // a.f.b.b.a
    public void clear() {
        int i = this.i;
        for (int i2 = 0; i2 < i; i2++) {
            i iVarI = i(i2);
            if (iVarI != null) {
                iVarI.c(this.k);
            }
        }
        for (int i3 = 0; i3 < this.f224a; i3++) {
            this.f228e[i3] = -1;
            this.f227d[i3] = -1;
        }
        for (int i4 = 0; i4 < this.f225b; i4++) {
            this.f226c[i4] = -1;
        }
        this.i = 0;
        this.j = -1;
    }

    @Override // a.f.b.b.a
    public boolean d(i iVar) {
        return p(iVar) != -1;
    }

    @Override // a.f.b.b.a
    public int e() {
        return this.i;
    }

    @Override // a.f.b.b.a
    public float f(b bVar, boolean z) {
        float fC = c(bVar.f192a);
        h(bVar.f192a, z);
        j jVar = (j) bVar.f196e;
        int iE = jVar.e();
        int i = jVar.j;
        int i2 = 0;
        int i3 = 0;
        while (i2 < iE) {
            int[] iArr = jVar.f228e;
            if (iArr[i3] != -1) {
                b(this.l.f201d[iArr[i3]], jVar.f229f[i3] * fC, z);
                i2++;
            }
            i3++;
        }
        return fC;
    }

    @Override // a.f.b.b.a
    public void g(i iVar, float f2) {
        float f3 = m;
        if (f2 > (-f3) && f2 < f3) {
            h(iVar, true);
            return;
        }
        if (this.i == 0) {
            m(0, iVar, f2);
            l(iVar, 0);
            this.j = 0;
            return;
        }
        int iP = p(iVar);
        if (iP != -1) {
            this.f229f[iP] = f2;
            return;
        }
        if (this.i + 1 >= this.f224a) {
            o();
        }
        int i = this.i;
        int i2 = this.j;
        int i3 = -1;
        for (int i4 = 0; i4 < i; i4++) {
            int[] iArr = this.f228e;
            int i5 = iArr[i2];
            int i6 = iVar.f219c;
            if (i5 == i6) {
                this.f229f[i2] = f2;
                return;
            }
            if (iArr[i2] < i6) {
                i3 = i2;
            }
            i2 = this.h[i2];
            if (i2 == -1) {
                break;
            }
        }
        q(i3, iVar, f2);
    }

    @Override // a.f.b.b.a
    public float h(i iVar, boolean z) {
        int iP = p(iVar);
        if (iP == -1) {
            return 0.0f;
        }
        r(iVar);
        float f2 = this.f229f[iP];
        if (this.j == iP) {
            this.j = this.h[iP];
        }
        this.f228e[iP] = -1;
        int[] iArr = this.g;
        if (iArr[iP] != -1) {
            int[] iArr2 = this.h;
            iArr2[iArr[iP]] = iArr2[iP];
        }
        int[] iArr3 = this.h;
        if (iArr3[iP] != -1) {
            iArr[iArr3[iP]] = iArr[iP];
        }
        this.i--;
        iVar.m--;
        if (z) {
            iVar.c(this.k);
        }
        return f2;
    }

    @Override // a.f.b.b.a
    public i i(int i) {
        int i2 = this.i;
        if (i2 == 0) {
            return null;
        }
        int i3 = this.j;
        for (int i4 = 0; i4 < i2; i4++) {
            if (i4 == i && i3 != -1) {
                return this.l.f201d[this.f228e[i3]];
            }
            i3 = this.h[i3];
            if (i3 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // a.f.b.b.a
    public void j(float f2) {
        int i = this.i;
        int i2 = this.j;
        for (int i3 = 0; i3 < i; i3++) {
            float[] fArr = this.f229f;
            fArr[i2] = fArr[i2] / f2;
            i2 = this.h[i2];
            if (i2 == -1) {
                return;
            }
        }
    }

    @Override // a.f.b.b.a
    public void k() {
        int i = this.i;
        int i2 = this.j;
        for (int i3 = 0; i3 < i; i3++) {
            float[] fArr = this.f229f;
            fArr[i2] = fArr[i2] * (-1.0f);
            i2 = this.h[i2];
            if (i2 == -1) {
                return;
            }
        }
    }

    public int p(i iVar) {
        int[] iArr;
        if (this.i != 0 && iVar != null) {
            int i = iVar.f219c;
            int i2 = this.f226c[i % this.f225b];
            if (i2 == -1) {
                return -1;
            }
            if (this.f228e[i2] == i) {
                return i2;
            }
            while (true) {
                iArr = this.f227d;
                if (iArr[i2] == -1 || this.f228e[iArr[i2]] == i) {
                    break;
                }
                i2 = iArr[i2];
            }
            if (iArr[i2] != -1 && this.f228e[iArr[i2]] == i) {
                return iArr[i2];
            }
        }
        return -1;
    }

    public String toString() {
        String str = hashCode() + " { ";
        int i = this.i;
        for (int i2 = 0; i2 < i; i2++) {
            i iVarI = i(i2);
            if (iVarI != null) {
                String str2 = str + iVarI + " = " + a(i2) + " ";
                int iP = p(iVarI);
                String str3 = str2 + "[p: ";
                String str4 = (this.g[iP] != -1 ? str3 + this.l.f201d[this.f228e[this.g[iP]]] : str3 + "none") + ", n: ";
                str = (this.h[iP] != -1 ? str4 + this.l.f201d[this.f228e[this.h[iP]]] : str4 + "none") + "]";
            }
        }
        return str + " }";
    }
}
