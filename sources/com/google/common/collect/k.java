package com.google.common.collect;

import com.google.errorprone.annotations.concurrent.LazyInit;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: ImmutableSet.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class k<E> extends i<E> implements Set<E> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @LazyInit
    private transient j<E> f7844f;

    /* JADX INFO: compiled from: ImmutableSet.java */
    static abstract class a<E> extends k<E> {

        /* JADX INFO: renamed from: com.google.common.collect.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ImmutableSet.java */
        class C0232a extends h<E> {
            C0232a() {
            }

            @Override // java.util.List
            public E get(int i) {
                return (E) a.this.get(i);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.collect.h
            /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
            public a<E> w() {
                return a.this;
            }
        }

        a() {
        }

        @Override // com.google.common.collect.k, com.google.common.collect.i, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        /* JADX INFO: renamed from: d */
        public x<E> iterator() {
            return b().iterator();
        }

        abstract E get(int i);

        @Override // com.google.common.collect.k
        j<E> l() {
            return new C0232a();
        }
    }

    /* JADX INFO: compiled from: ImmutableSet.java */
    private static class b implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final Object[] f7846f;

        b(Object[] objArr) {
            this.f7846f = objArr;
        }

        Object readResolve() {
            return k.j(this.f7846f);
        }
    }

    k() {
    }

    static int e(int i) {
        if (i >= 751619276) {
            com.google.common.base.k.e(i < 1073741824, "collection too large");
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(i - 1) << 1;
        while (true) {
            double d2 = iHighestOneBit;
            Double.isNaN(d2);
            if (d2 * 0.7d >= i) {
                return iHighestOneBit;
            }
            iHighestOneBit <<= 1;
        }
    }

    private static <E> k<E> f(int i, Object... objArr) {
        if (i == 0) {
            return o();
        }
        if (i == 1) {
            return q(objArr[0]);
        }
        int iE = e(i);
        Object[] objArr2 = new Object[iE];
        int i2 = iE - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object obj = objArr[i5];
            p.b(obj, i5);
            int iHashCode = obj.hashCode();
            int iA = g.a(iHashCode);
            while (true) {
                int i6 = iA & i2;
                Object obj2 = objArr2[i6];
                if (obj2 == null) {
                    objArr[i3] = obj;
                    objArr2[i6] = obj;
                    i4 += iHashCode;
                    i3++;
                    break;
                }
                if (obj2.equals(obj)) {
                    break;
                }
                iA++;
            }
        }
        Arrays.fill(objArr, i3, i, (Object) null);
        if (i3 == 1) {
            return new w(objArr[0], i4);
        }
        if (iE != e(i3)) {
            return f(i3, objArr);
        }
        if (i3 < objArr.length) {
            objArr = p.a(objArr, i3);
        }
        return new t(objArr, i4, objArr2, i2);
    }

    public static <E> k<E> j(E[] eArr) {
        int length = eArr.length;
        if (length != 0) {
            return length != 1 ? f(eArr.length, (Object[]) eArr.clone()) : q(eArr[0]);
        }
        return o();
    }

    public static <E> k<E> o() {
        return t.k;
    }

    public static <E> k<E> q(E e2) {
        return new w(e2);
    }

    public static <E> k<E> r(E e2, E e3, E e4) {
        return f(3, e2, e3, e4);
    }

    @Override // com.google.common.collect.i
    public j<E> b() {
        j<E> jVar = this.f7844f;
        if (jVar != null) {
            return jVar;
        }
        j<E> jVarL = l();
        this.f7844f = jVarL;
        return jVarL;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof k) && n() && ((k) obj).n() && hashCode() != obj.hashCode()) {
            return false;
        }
        return u.a(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return u.b(this);
    }

    @Override // com.google.common.collect.i, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }

    j<E> l() {
        return new r(this, toArray());
    }

    boolean n() {
        return false;
    }

    @Override // com.google.common.collect.i
    Object writeReplace() {
        return new b(toArray());
    }
}
