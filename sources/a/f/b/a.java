package a.f.b;

import java.util.Arrays;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: ArrayLinkedVariables.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements b.a {
    private static float l = 0.001f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final c f188c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f186a = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f189d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private i f190e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int[] f191f = new int[8];
    private int[] g = new int[8];
    private float[] h = new float[8];
    private int i = -1;
    private int j = -1;
    private boolean k = false;

    a(b bVar, c cVar) {
        this.f187b = bVar;
        this.f188c = cVar;
    }

    @Override // a.f.b.b.a
    public float a(int i) {
        int i2 = this.i;
        for (int i3 = 0; i2 != -1 && i3 < this.f186a; i3++) {
            if (i3 == i) {
                return this.h[i2];
            }
            i2 = this.g[i2];
        }
        return 0.0f;
    }

    @Override // a.f.b.b.a
    public void b(i iVar, float f2, boolean z) {
        float f3 = l;
        if (f2 <= (-f3) || f2 >= f3) {
            int i = this.i;
            if (i == -1) {
                this.i = 0;
                this.h[0] = f2;
                this.f191f[0] = iVar.f219c;
                this.g[0] = -1;
                iVar.m++;
                iVar.a(this.f187b);
                this.f186a++;
                if (this.k) {
                    return;
                }
                int i2 = this.j + 1;
                this.j = i2;
                int[] iArr = this.f191f;
                if (i2 >= iArr.length) {
                    this.k = true;
                    this.j = iArr.length - 1;
                    return;
                }
                return;
            }
            int i3 = -1;
            for (int i4 = 0; i != -1 && i4 < this.f186a; i4++) {
                int[] iArr2 = this.f191f;
                int i5 = iArr2[i];
                int i6 = iVar.f219c;
                if (i5 == i6) {
                    float[] fArr = this.h;
                    float f4 = fArr[i] + f2;
                    float f5 = l;
                    if (f4 > (-f5) && f4 < f5) {
                        f4 = 0.0f;
                    }
                    fArr[i] = f4;
                    if (f4 == 0.0f) {
                        if (i == this.i) {
                            this.i = this.g[i];
                        } else {
                            int[] iArr3 = this.g;
                            iArr3[i3] = iArr3[i];
                        }
                        if (z) {
                            iVar.c(this.f187b);
                        }
                        if (this.k) {
                            this.j = i;
                        }
                        iVar.m--;
                        this.f186a--;
                        return;
                    }
                    return;
                }
                if (iArr2[i] < i6) {
                    i3 = i;
                }
                i = this.g[i];
            }
            int length = this.j;
            int i7 = length + 1;
            if (this.k) {
                int[] iArr4 = this.f191f;
                if (iArr4[length] != -1) {
                    length = iArr4.length;
                }
            } else {
                length = i7;
            }
            int[] iArr5 = this.f191f;
            if (length >= iArr5.length && this.f186a < iArr5.length) {
                int i8 = 0;
                while (true) {
                    int[] iArr6 = this.f191f;
                    if (i8 >= iArr6.length) {
                        break;
                    }
                    if (iArr6[i8] == -1) {
                        length = i8;
                        break;
                    }
                    i8++;
                }
            }
            int[] iArr7 = this.f191f;
            if (length >= iArr7.length) {
                length = iArr7.length;
                int i9 = this.f189d * 2;
                this.f189d = i9;
                this.k = false;
                this.j = length - 1;
                this.h = Arrays.copyOf(this.h, i9);
                this.f191f = Arrays.copyOf(this.f191f, this.f189d);
                this.g = Arrays.copyOf(this.g, this.f189d);
            }
            this.f191f[length] = iVar.f219c;
            this.h[length] = f2;
            if (i3 != -1) {
                int[] iArr8 = this.g;
                iArr8[length] = iArr8[i3];
                iArr8[i3] = length;
            } else {
                this.g[length] = this.i;
                this.i = length;
            }
            iVar.m++;
            iVar.a(this.f187b);
            this.f186a++;
            if (!this.k) {
                this.j++;
            }
            int i10 = this.j;
            int[] iArr9 = this.f191f;
            if (i10 >= iArr9.length) {
                this.k = true;
                this.j = iArr9.length - 1;
            }
        }
    }

    @Override // a.f.b.b.a
    public final float c(i iVar) {
        int i = this.i;
        for (int i2 = 0; i != -1 && i2 < this.f186a; i2++) {
            if (this.f191f[i] == iVar.f219c) {
                return this.h[i];
            }
            i = this.g[i];
        }
        return 0.0f;
    }

    @Override // a.f.b.b.a
    public final void clear() {
        int i = this.i;
        for (int i2 = 0; i != -1 && i2 < this.f186a; i2++) {
            i iVar = this.f188c.f201d[this.f191f[i]];
            if (iVar != null) {
                iVar.c(this.f187b);
            }
            i = this.g[i];
        }
        this.i = -1;
        this.j = -1;
        this.k = false;
        this.f186a = 0;
    }

    @Override // a.f.b.b.a
    public boolean d(i iVar) {
        int i = this.i;
        if (i == -1) {
            return false;
        }
        for (int i2 = 0; i != -1 && i2 < this.f186a; i2++) {
            if (this.f191f[i] == iVar.f219c) {
                return true;
            }
            i = this.g[i];
        }
        return false;
    }

    @Override // a.f.b.b.a
    public int e() {
        return this.f186a;
    }

    @Override // a.f.b.b.a
    public float f(b bVar, boolean z) {
        float fC = c(bVar.f192a);
        h(bVar.f192a, z);
        b.a aVar = bVar.f196e;
        int iE = aVar.e();
        for (int i = 0; i < iE; i++) {
            i iVarI = aVar.i(i);
            b(iVarI, aVar.c(iVarI) * fC, z);
        }
        return fC;
    }

    @Override // a.f.b.b.a
    public final void g(i iVar, float f2) {
        if (f2 == 0.0f) {
            h(iVar, true);
            return;
        }
        int i = this.i;
        if (i == -1) {
            this.i = 0;
            this.h[0] = f2;
            this.f191f[0] = iVar.f219c;
            this.g[0] = -1;
            iVar.m++;
            iVar.a(this.f187b);
            this.f186a++;
            if (this.k) {
                return;
            }
            int i2 = this.j + 1;
            this.j = i2;
            int[] iArr = this.f191f;
            if (i2 >= iArr.length) {
                this.k = true;
                this.j = iArr.length - 1;
                return;
            }
            return;
        }
        int i3 = -1;
        for (int i4 = 0; i != -1 && i4 < this.f186a; i4++) {
            int[] iArr2 = this.f191f;
            int i5 = iArr2[i];
            int i6 = iVar.f219c;
            if (i5 == i6) {
                this.h[i] = f2;
                return;
            }
            if (iArr2[i] < i6) {
                i3 = i;
            }
            i = this.g[i];
        }
        int length = this.j;
        int i7 = length + 1;
        if (this.k) {
            int[] iArr3 = this.f191f;
            if (iArr3[length] != -1) {
                length = iArr3.length;
            }
        } else {
            length = i7;
        }
        int[] iArr4 = this.f191f;
        if (length >= iArr4.length && this.f186a < iArr4.length) {
            int i8 = 0;
            while (true) {
                int[] iArr5 = this.f191f;
                if (i8 >= iArr5.length) {
                    break;
                }
                if (iArr5[i8] == -1) {
                    length = i8;
                    break;
                }
                i8++;
            }
        }
        int[] iArr6 = this.f191f;
        if (length >= iArr6.length) {
            length = iArr6.length;
            int i9 = this.f189d * 2;
            this.f189d = i9;
            this.k = false;
            this.j = length - 1;
            this.h = Arrays.copyOf(this.h, i9);
            this.f191f = Arrays.copyOf(this.f191f, this.f189d);
            this.g = Arrays.copyOf(this.g, this.f189d);
        }
        this.f191f[length] = iVar.f219c;
        this.h[length] = f2;
        if (i3 != -1) {
            int[] iArr7 = this.g;
            iArr7[length] = iArr7[i3];
            iArr7[i3] = length;
        } else {
            this.g[length] = this.i;
            this.i = length;
        }
        iVar.m++;
        iVar.a(this.f187b);
        int i10 = this.f186a + 1;
        this.f186a = i10;
        if (!this.k) {
            this.j++;
        }
        int[] iArr8 = this.f191f;
        if (i10 >= iArr8.length) {
            this.k = true;
        }
        if (this.j >= iArr8.length) {
            this.k = true;
            this.j = iArr8.length - 1;
        }
    }

    @Override // a.f.b.b.a
    public final float h(i iVar, boolean z) {
        if (this.f190e == iVar) {
            this.f190e = null;
        }
        int i = this.i;
        if (i == -1) {
            return 0.0f;
        }
        int i2 = 0;
        int i3 = -1;
        while (i != -1 && i2 < this.f186a) {
            if (this.f191f[i] == iVar.f219c) {
                if (i == this.i) {
                    this.i = this.g[i];
                } else {
                    int[] iArr = this.g;
                    iArr[i3] = iArr[i];
                }
                if (z) {
                    iVar.c(this.f187b);
                }
                iVar.m--;
                this.f186a--;
                this.f191f[i] = -1;
                if (this.k) {
                    this.j = i;
                }
                return this.h[i];
            }
            i2++;
            i3 = i;
            i = this.g[i];
        }
        return 0.0f;
    }

    @Override // a.f.b.b.a
    public i i(int i) {
        int i2 = this.i;
        for (int i3 = 0; i2 != -1 && i3 < this.f186a; i3++) {
            if (i3 == i) {
                return this.f188c.f201d[this.f191f[i2]];
            }
            i2 = this.g[i2];
        }
        return null;
    }

    @Override // a.f.b.b.a
    public void j(float f2) {
        int i = this.i;
        for (int i2 = 0; i != -1 && i2 < this.f186a; i2++) {
            float[] fArr = this.h;
            fArr[i] = fArr[i] / f2;
            i = this.g[i];
        }
    }

    @Override // a.f.b.b.a
    public void k() {
        int i = this.i;
        for (int i2 = 0; i != -1 && i2 < this.f186a; i2++) {
            float[] fArr = this.h;
            fArr[i] = fArr[i] * (-1.0f);
            i = this.g[i];
        }
    }

    public String toString() {
        int i = this.i;
        String str = BuildConfig.FLAVOR;
        for (int i2 = 0; i != -1 && i2 < this.f186a; i2++) {
            str = ((str + " -> ") + this.h[i] + " : ") + this.f188c.f201d[this.f191f[i]];
            i = this.g[i];
        }
        return str;
    }
}
