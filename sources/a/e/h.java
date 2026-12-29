package a.e;

/* JADX INFO: compiled from: SparseArrayCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class h<E> implements Cloneable {
    private static final Object j = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f184f;
    private int[] g;
    private Object[] h;
    private int i;

    public h() {
        this(10);
    }

    private void e() {
        int i = this.i;
        int[] iArr = this.g;
        Object[] objArr = this.h;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != j) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.f184f = false;
        this.i = i2;
    }

    public void a(int i, E e2) {
        int i2 = this.i;
        if (i2 != 0 && i <= this.g[i2 - 1]) {
            m(i, e2);
            return;
        }
        if (this.f184f && i2 >= this.g.length) {
            e();
        }
        int i3 = this.i;
        if (i3 >= this.g.length) {
            int iE = c.e(i3 + 1);
            int[] iArr = new int[iE];
            Object[] objArr = new Object[iE];
            int[] iArr2 = this.g;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr2 = this.h;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.g = iArr;
            this.h = objArr;
        }
        this.g[i3] = i;
        this.h[i3] = e2;
        this.i = i3 + 1;
    }

    public void c() {
        int i = this.i;
        Object[] objArr = this.h;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.i = 0;
        this.f184f = false;
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public h<E> clone() {
        try {
            h<E> hVar = (h) super.clone();
            hVar.g = (int[]) this.g.clone();
            hVar.h = (Object[]) this.h.clone();
            return hVar;
        } catch (CloneNotSupportedException e2) {
            throw new AssertionError(e2);
        }
    }

    public E g(int i) {
        return h(i, null);
    }

    public E h(int i, E e2) {
        int iA = c.a(this.g, this.i, i);
        if (iA >= 0) {
            Object[] objArr = this.h;
            if (objArr[iA] != j) {
                return (E) objArr[iA];
            }
        }
        return e2;
    }

    public int i(int i) {
        if (this.f184f) {
            e();
        }
        return c.a(this.g, this.i, i);
    }

    public int k(E e2) {
        if (this.f184f) {
            e();
        }
        for (int i = 0; i < this.i; i++) {
            if (this.h[i] == e2) {
                return i;
            }
        }
        return -1;
    }

    public int l(int i) {
        if (this.f184f) {
            e();
        }
        return this.g[i];
    }

    public void m(int i, E e2) {
        int iA = c.a(this.g, this.i, i);
        if (iA >= 0) {
            this.h[iA] = e2;
            return;
        }
        int iA2 = iA ^ (-1);
        int i2 = this.i;
        if (iA2 < i2) {
            Object[] objArr = this.h;
            if (objArr[iA2] == j) {
                this.g[iA2] = i;
                objArr[iA2] = e2;
                return;
            }
        }
        if (this.f184f && i2 >= this.g.length) {
            e();
            iA2 = c.a(this.g, this.i, i) ^ (-1);
        }
        int i3 = this.i;
        if (i3 >= this.g.length) {
            int iE = c.e(i3 + 1);
            int[] iArr = new int[iE];
            Object[] objArr2 = new Object[iE];
            int[] iArr2 = this.g;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.h;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.g = iArr;
            this.h = objArr2;
        }
        int i4 = this.i;
        if (i4 - iA2 != 0) {
            int[] iArr3 = this.g;
            int i5 = iA2 + 1;
            System.arraycopy(iArr3, iA2, iArr3, i5, i4 - iA2);
            Object[] objArr4 = this.h;
            System.arraycopy(objArr4, iA2, objArr4, i5, this.i - iA2);
        }
        this.g[iA2] = i;
        this.h[iA2] = e2;
        this.i++;
    }

    public void p(int i) {
        int iA = c.a(this.g, this.i, i);
        if (iA >= 0) {
            Object[] objArr = this.h;
            Object obj = objArr[iA];
            Object obj2 = j;
            if (obj != obj2) {
                objArr[iA] = obj2;
                this.f184f = true;
            }
        }
    }

    public int q() {
        if (this.f184f) {
            e();
        }
        return this.i;
    }

    public E r(int i) {
        if (this.f184f) {
            e();
        }
        return (E) this.h[i];
    }

    public String toString() {
        if (q() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.i * 28);
        sb.append('{');
        for (int i = 0; i < this.i; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(l(i));
            sb.append('=');
            E eR = r(i);
            if (eR != this) {
                sb.append(eR);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public h(int i) {
        this.f184f = false;
        if (i == 0) {
            this.g = c.f165a;
            this.h = c.f167c;
        } else {
            int iE = c.e(i);
            this.g = new int[iE];
            this.h = new Object[iE];
        }
    }
}
