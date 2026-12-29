package a.e;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: ArraySet.java */
/* JADX INFO: loaded from: classes.dex */
public final class b<E> implements Collection<E>, Set<E> {
    private static final int[] j = new int[0];
    private static final Object[] k = new Object[0];
    private static Object[] l;
    private static int m;
    private static Object[] n;
    private static int o;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int[] f163f;
    Object[] g;
    int h;
    private f<E, E> i;

    /* JADX INFO: compiled from: ArraySet.java */
    class a extends f<E, E> {
        a() {
        }

        @Override // a.e.f
        protected void a() {
            b.this.clear();
        }

        @Override // a.e.f
        protected Object b(int i, int i2) {
            return b.this.g[i];
        }

        @Override // a.e.f
        protected Map<E, E> c() {
            throw new UnsupportedOperationException("not a map");
        }

        @Override // a.e.f
        protected int d() {
            return b.this.h;
        }

        @Override // a.e.f
        protected int e(Object obj) {
            return b.this.indexOf(obj);
        }

        @Override // a.e.f
        protected int f(Object obj) {
            return b.this.indexOf(obj);
        }

        @Override // a.e.f
        protected void g(E e2, E e3) {
            b.this.add(e2);
        }

        @Override // a.e.f
        protected void h(int i) {
            b.this.l(i);
        }

        @Override // a.e.f
        protected E i(int i, E e2) {
            throw new UnsupportedOperationException("not a map");
        }
    }

    public b() {
        this(0);
    }

    private void b(int i) {
        if (i == 8) {
            synchronized (b.class) {
                Object[] objArr = n;
                if (objArr != null) {
                    this.g = objArr;
                    n = (Object[]) objArr[0];
                    this.f163f = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    o--;
                    return;
                }
            }
        } else if (i == 4) {
            synchronized (b.class) {
                Object[] objArr2 = l;
                if (objArr2 != null) {
                    this.g = objArr2;
                    l = (Object[]) objArr2[0];
                    this.f163f = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    m--;
                    return;
                }
            }
        }
        this.f163f = new int[i];
        this.g = new Object[i];
    }

    private static void d(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (b.class) {
                if (o < 10) {
                    objArr[0] = n;
                    objArr[1] = iArr;
                    for (int i2 = i - 1; i2 >= 2; i2--) {
                        objArr[i2] = null;
                    }
                    n = objArr;
                    o++;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (b.class) {
                if (m < 10) {
                    objArr[0] = l;
                    objArr[1] = iArr;
                    for (int i3 = i - 1; i3 >= 2; i3--) {
                        objArr[i3] = null;
                    }
                    l = objArr;
                    m++;
                }
            }
        }
    }

    private f<E, E> e() {
        if (this.i == null) {
            this.i = new a();
        }
        return this.i;
    }

    private int f(Object obj, int i) {
        int i2 = this.h;
        if (i2 == 0) {
            return -1;
        }
        int iA = c.a(this.f163f, i2, i);
        if (iA < 0 || obj.equals(this.g[iA])) {
            return iA;
        }
        int i3 = iA + 1;
        while (i3 < i2 && this.f163f[i3] == i) {
            if (obj.equals(this.g[i3])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iA - 1; i4 >= 0 && this.f163f[i4] == i; i4--) {
            if (obj.equals(this.g[i4])) {
                return i4;
            }
        }
        return i3 ^ (-1);
    }

    private int j() {
        int i = this.h;
        if (i == 0) {
            return -1;
        }
        int iA = c.a(this.f163f, i, 0);
        if (iA < 0 || this.g[iA] == null) {
            return iA;
        }
        int i2 = iA + 1;
        while (i2 < i && this.f163f[i2] == 0) {
            if (this.g[i2] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = iA - 1; i3 >= 0 && this.f163f[i3] == 0; i3--) {
            if (this.g[i3] == null) {
                return i3;
            }
        }
        return i2 ^ (-1);
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(E e2) {
        int i;
        int iF;
        if (e2 == null) {
            iF = j();
            i = 0;
        } else {
            int iHashCode = e2.hashCode();
            i = iHashCode;
            iF = f(e2, iHashCode);
        }
        if (iF >= 0) {
            return false;
        }
        int i2 = iF ^ (-1);
        int i3 = this.h;
        int[] iArr = this.f163f;
        if (i3 >= iArr.length) {
            int i4 = 4;
            if (i3 >= 8) {
                i4 = (i3 >> 1) + i3;
            } else if (i3 >= 4) {
                i4 = 8;
            }
            Object[] objArr = this.g;
            b(i4);
            int[] iArr2 = this.f163f;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.g, 0, objArr.length);
            }
            d(iArr, objArr, this.h);
        }
        int i5 = this.h;
        if (i2 < i5) {
            int[] iArr3 = this.f163f;
            int i6 = i2 + 1;
            System.arraycopy(iArr3, i2, iArr3, i6, i5 - i2);
            Object[] objArr2 = this.g;
            System.arraycopy(objArr2, i2, objArr2, i6, this.h - i2);
        }
        this.f163f[i2] = i;
        this.g[i2] = e2;
        this.h++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends E> collection) {
        c(this.h + collection.size());
        Iterator<? extends E> it = collection.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    public void c(int i) {
        int[] iArr = this.f163f;
        if (iArr.length < i) {
            Object[] objArr = this.g;
            b(i);
            int i2 = this.h;
            if (i2 > 0) {
                System.arraycopy(iArr, 0, this.f163f, 0, i2);
                System.arraycopy(objArr, 0, this.g, 0, this.h);
            }
            d(iArr, objArr, this.h);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int i = this.h;
        if (i != 0) {
            d(this.f163f, this.g, i);
            this.f163f = j;
            this.g = k;
            this.h = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (size() != set.size()) {
                return false;
            }
            for (int i = 0; i < this.h; i++) {
                try {
                    if (!set.contains(n(i))) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArr = this.f163f;
        int i = this.h;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3];
        }
        return i2;
    }

    public int indexOf(Object obj) {
        return obj == null ? j() : f(obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.h <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return e().m().iterator();
    }

    public E l(int i) {
        Object[] objArr = this.g;
        E e2 = (E) objArr[i];
        int i2 = this.h;
        if (i2 <= 1) {
            d(this.f163f, objArr, i2);
            this.f163f = j;
            this.g = k;
            this.h = 0;
        } else {
            int[] iArr = this.f163f;
            if (iArr.length <= 8 || i2 >= iArr.length / 3) {
                int i3 = i2 - 1;
                this.h = i3;
                if (i < i3) {
                    int i4 = i + 1;
                    System.arraycopy(iArr, i4, iArr, i, i3 - i);
                    Object[] objArr2 = this.g;
                    System.arraycopy(objArr2, i4, objArr2, i, this.h - i);
                }
                this.g[this.h] = null;
            } else {
                b(i2 > 8 ? i2 + (i2 >> 1) : 8);
                this.h--;
                if (i > 0) {
                    System.arraycopy(iArr, 0, this.f163f, 0, i);
                    System.arraycopy(objArr, 0, this.g, 0, i);
                }
                int i5 = this.h;
                if (i < i5) {
                    int i6 = i + 1;
                    System.arraycopy(iArr, i6, this.f163f, i, i5 - i);
                    System.arraycopy(objArr, i6, this.g, i, this.h - i);
                }
            }
        }
        return e2;
    }

    public E n(int i) {
        return (E) this.g[i];
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        l(iIndexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection<?> collection) {
        boolean z = false;
        for (int i = this.h - 1; i >= 0; i--) {
            if (!collection.contains(this.g[i])) {
                l(i);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.h;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray() {
        int i = this.h;
        Object[] objArr = new Object[i];
        System.arraycopy(this.g, 0, objArr, 0, i);
        return objArr;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.h * 14);
        sb.append('{');
        for (int i = 0; i < this.h; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            E eN = n(i);
            if (eN != this) {
                sb.append(eN);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public b(int i) {
        if (i == 0) {
            this.f163f = j;
            this.g = k;
        } else {
            b(i);
        }
        this.h = 0;
    }

    @Override // java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        if (tArr.length < this.h) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.h));
        }
        System.arraycopy(this.g, 0, tArr, 0, this.h);
        int length = tArr.length;
        int i = this.h;
        if (length > i) {
            tArr[i] = null;
        }
        return tArr;
    }
}
