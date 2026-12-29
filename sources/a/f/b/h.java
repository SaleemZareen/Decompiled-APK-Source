package a.f.b;

import java.util.Arrays;
import java.util.Comparator;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: PriorityGoalRow.java */
/* JADX INFO: loaded from: classes.dex */
public class h extends a.f.b.b {
    private int g;
    private i[] h;
    private i[] i;
    private int j;
    b k;

    /* JADX INFO: compiled from: PriorityGoalRow.java */
    class a implements Comparator<i> {
        a(h hVar) {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(i iVar, i iVar2) {
            return iVar.f219c - iVar2.f219c;
        }
    }

    /* JADX INFO: compiled from: PriorityGoalRow.java */
    class b implements Comparable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        i f216f;

        public b(h hVar) {
        }

        public boolean a(i iVar, float f2) {
            boolean z = true;
            if (!this.f216f.f217a) {
                for (int i = 0; i < 9; i++) {
                    float f3 = iVar.i[i];
                    if (f3 != 0.0f) {
                        float f4 = f3 * f2;
                        if (Math.abs(f4) < 1.0E-4f) {
                            f4 = 0.0f;
                        }
                        this.f216f.i[i] = f4;
                    } else {
                        this.f216f.i[i] = 0.0f;
                    }
                }
                return true;
            }
            for (int i2 = 0; i2 < 9; i2++) {
                float[] fArr = this.f216f.i;
                fArr[i2] = fArr[i2] + (iVar.i[i2] * f2);
                if (Math.abs(fArr[i2]) < 1.0E-4f) {
                    this.f216f.i[i2] = 0.0f;
                } else {
                    z = false;
                }
            }
            if (z) {
                h.this.G(this.f216f);
            }
            return false;
        }

        @Override // java.lang.Comparable
        public int compareTo(Object obj) {
            return this.f216f.f219c - ((i) obj).f219c;
        }

        public void g(i iVar) {
            this.f216f = iVar;
        }

        public final boolean h() {
            for (int i = 8; i >= 0; i--) {
                float f2 = this.f216f.i[i];
                if (f2 > 0.0f) {
                    return false;
                }
                if (f2 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        public final boolean i(i iVar) {
            for (int i = 8; i >= 0; i--) {
                float f2 = iVar.i[i];
                float f3 = this.f216f.i[i];
                if (f3 != f2) {
                    if (f3 < f2) {
                        return true;
                    }
                }
            }
            return false;
        }

        public void k() {
            Arrays.fill(this.f216f.i, 0.0f);
        }

        public String toString() {
            String str = "[ ";
            if (this.f216f != null) {
                for (int i = 0; i < 9; i++) {
                    str = str + this.f216f.i[i] + " ";
                }
            }
            return str + "] " + this.f216f;
        }
    }

    public h(c cVar) {
        super(cVar);
        this.g = 128;
        this.h = new i[128];
        this.i = new i[128];
        this.j = 0;
        this.k = new b(this);
    }

    private final void F(i iVar) {
        int i;
        int i2 = this.j + 1;
        i[] iVarArr = this.h;
        if (i2 > iVarArr.length) {
            i[] iVarArr2 = (i[]) Arrays.copyOf(iVarArr, iVarArr.length * 2);
            this.h = iVarArr2;
            this.i = (i[]) Arrays.copyOf(iVarArr2, iVarArr2.length * 2);
        }
        i[] iVarArr3 = this.h;
        int i3 = this.j;
        iVarArr3[i3] = iVar;
        int i4 = i3 + 1;
        this.j = i4;
        if (i4 > 1 && iVarArr3[i4 - 1].f219c > iVar.f219c) {
            int i5 = 0;
            while (true) {
                i = this.j;
                if (i5 >= i) {
                    break;
                }
                this.i[i5] = this.h[i5];
                i5++;
            }
            Arrays.sort(this.i, 0, i, new a(this));
            for (int i6 = 0; i6 < this.j; i6++) {
                this.h[i6] = this.i[i6];
            }
        }
        iVar.f217a = true;
        iVar.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(i iVar) {
        int i = 0;
        while (i < this.j) {
            if (this.h[i] == iVar) {
                while (true) {
                    int i2 = this.j;
                    if (i >= i2 - 1) {
                        this.j = i2 - 1;
                        iVar.f217a = false;
                        return;
                    } else {
                        i[] iVarArr = this.h;
                        int i3 = i + 1;
                        iVarArr[i] = iVarArr[i3];
                        i = i3;
                    }
                }
            } else {
                i++;
            }
        }
    }

    @Override // a.f.b.b
    public void B(d dVar, a.f.b.b bVar, boolean z) {
        i iVar = bVar.f192a;
        if (iVar == null) {
            return;
        }
        a.f.b.b.a aVar = bVar.f196e;
        int iE = aVar.e();
        for (int i = 0; i < iE; i++) {
            i iVarI = aVar.i(i);
            float fA = aVar.a(i);
            this.k.g(iVarI);
            if (this.k.a(iVar, fA)) {
                F(iVarI);
            }
            this.f193b += bVar.f193b * fA;
        }
        G(iVar);
    }

    @Override // a.f.b.b, a.f.b.d.a
    public void b(i iVar) {
        this.k.g(iVar);
        this.k.k();
        iVar.i[iVar.f221e] = 1.0f;
        F(iVar);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
    @Override // a.f.b.b, a.f.b.d.a
    public i c(d dVar, boolean[] zArr) {
        int i = -1;
        for (int i2 = 0; i2 < this.j; i2++) {
            i iVar = this.h[i2];
            if (!zArr[iVar.f219c]) {
                this.k.g(iVar);
                if (i == -1) {
                    if (this.k.h()) {
                        i = i2;
                    }
                } else if (this.k.i(this.h[i])) {
                    i = i2;
                }
            }
        }
        if (i == -1) {
            return null;
        }
        return this.h[i];
    }

    @Override // a.f.b.b, a.f.b.d.a
    public void clear() {
        this.j = 0;
        this.f193b = 0.0f;
    }

    @Override // a.f.b.b, a.f.b.d.a
    public boolean isEmpty() {
        return this.j == 0;
    }

    @Override // a.f.b.b
    public String toString() {
        String str = BuildConfig.FLAVOR + " goal -> (" + this.f193b + ") : ";
        for (int i = 0; i < this.j; i++) {
            this.k.g(this.h[i]);
            str = str + this.k + " ";
        }
        return str;
    }
}
