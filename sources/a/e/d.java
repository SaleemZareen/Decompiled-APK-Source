package a.e;

/* JADX INFO: compiled from: LongSparseArray.java */
/* JADX INFO: loaded from: classes.dex */
public class d<E> implements Cloneable {
    private static final Object j = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f168f;
    private long[] g;
    private Object[] h;
    private int i;

    public d() {
        this(10);
    }

    private void e() {
        int i = this.i;
        long[] jArr = this.g;
        Object[] objArr = this.h;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != j) {
                if (i3 != i2) {
                    jArr[i2] = jArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.f168f = false;
        this.i = i2;
    }

    public void a(long j2, E e2) {
        int i = this.i;
        if (i != 0 && j2 <= this.g[i - 1]) {
            l(j2, e2);
            return;
        }
        if (this.f168f && i >= this.g.length) {
            e();
        }
        int i2 = this.i;
        if (i2 >= this.g.length) {
            int iF = c.f(i2 + 1);
            long[] jArr = new long[iF];
            Object[] objArr = new Object[iF];
            long[] jArr2 = this.g;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr2 = this.h;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.g = jArr;
            this.h = objArr;
        }
        this.g[i2] = j2;
        this.h[i2] = e2;
        this.i = i2 + 1;
    }

    public void c() {
        int i = this.i;
        Object[] objArr = this.h;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.i = 0;
        this.f168f = false;
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public d<E> clone() {
        try {
            d<E> dVar = (d) super.clone();
            dVar.g = (long[]) this.g.clone();
            dVar.h = (Object[]) this.h.clone();
            return dVar;
        } catch (CloneNotSupportedException e2) {
            throw new AssertionError(e2);
        }
    }

    public E g(long j2) {
        return h(j2, null);
    }

    public E h(long j2, E e2) {
        int iB = c.b(this.g, this.i, j2);
        if (iB >= 0) {
            Object[] objArr = this.h;
            if (objArr[iB] != j) {
                return (E) objArr[iB];
            }
        }
        return e2;
    }

    public int i(long j2) {
        if (this.f168f) {
            e();
        }
        return c.b(this.g, this.i, j2);
    }

    public long k(int i) {
        if (this.f168f) {
            e();
        }
        return this.g[i];
    }

    public void l(long j2, E e2) {
        int iB = c.b(this.g, this.i, j2);
        if (iB >= 0) {
            this.h[iB] = e2;
            return;
        }
        int iB2 = iB ^ (-1);
        int i = this.i;
        if (iB2 < i) {
            Object[] objArr = this.h;
            if (objArr[iB2] == j) {
                this.g[iB2] = j2;
                objArr[iB2] = e2;
                return;
            }
        }
        if (this.f168f && i >= this.g.length) {
            e();
            iB2 = c.b(this.g, this.i, j2) ^ (-1);
        }
        int i2 = this.i;
        if (i2 >= this.g.length) {
            int iF = c.f(i2 + 1);
            long[] jArr = new long[iF];
            Object[] objArr2 = new Object[iF];
            long[] jArr2 = this.g;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.h;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.g = jArr;
            this.h = objArr2;
        }
        int i3 = this.i;
        if (i3 - iB2 != 0) {
            long[] jArr3 = this.g;
            int i4 = iB2 + 1;
            System.arraycopy(jArr3, iB2, jArr3, i4, i3 - iB2);
            Object[] objArr4 = this.h;
            System.arraycopy(objArr4, iB2, objArr4, i4, this.i - iB2);
        }
        this.g[iB2] = j2;
        this.h[iB2] = e2;
        this.i++;
    }

    public void m(long j2) {
        int iB = c.b(this.g, this.i, j2);
        if (iB >= 0) {
            Object[] objArr = this.h;
            Object obj = objArr[iB];
            Object obj2 = j;
            if (obj != obj2) {
                objArr[iB] = obj2;
                this.f168f = true;
            }
        }
    }

    public void p(int i) {
        Object[] objArr = this.h;
        Object obj = objArr[i];
        Object obj2 = j;
        if (obj != obj2) {
            objArr[i] = obj2;
            this.f168f = true;
        }
    }

    public int q() {
        if (this.f168f) {
            e();
        }
        return this.i;
    }

    public E r(int i) {
        if (this.f168f) {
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
            sb.append(k(i));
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

    public d(int i) {
        this.f168f = false;
        if (i == 0) {
            this.g = c.f166b;
            this.h = c.f167c;
        } else {
            int iF = c.f(i);
            this.g = new long[iF];
            this.h = new Object[iF];
        }
    }
}
