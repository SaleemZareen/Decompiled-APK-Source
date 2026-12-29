package com.google.common.collect;

import com.google.common.collect.o.i;
import com.google.common.collect.o.n;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: MapMakerInternalMap.java */
/* JADX INFO: loaded from: classes.dex */
class o<K, V, E extends i<K, V, E>, S extends n<K, V, E, S>> extends AbstractMap<K, V> implements ConcurrentMap<K, V>, Serializable {
    static final b0<Object, Object, e> o = new a();
    private static final long serialVersionUID = 5;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final transient int f7855f;
    final transient int g;
    final transient n<K, V, E, S>[] h;
    final int i;
    final com.google.common.base.d<Object> j;
    final transient j<K, V, E, S> k;
    transient Set<K> l;
    transient Collection<V> m;
    transient Set<Map.Entry<K, V>> n;

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static class a implements b0<Object, Object, e> {
        a() {
        }

        @Override // com.google.common.collect.o.b0
        public /* bridge */ /* synthetic */ b0 b(ReferenceQueue<Object> referenceQueue, i iVar) {
            c(referenceQueue, (e) iVar);
            return this;
        }

        public b0<Object, Object, e> c(ReferenceQueue<Object> referenceQueue, e eVar) {
            return this;
        }

        @Override // com.google.common.collect.o.b0
        public void clear() {
        }

        @Override // com.google.common.collect.o.b0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public e a() {
            return null;
        }

        @Override // com.google.common.collect.o.b0
        public Object get() {
            return null;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    interface a0<K, V, E extends i<K, V, E>> extends i<K, V, E> {
        b0<K, V, E> a();
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static abstract class b<K, V> extends com.google.common.collect.d<K, V> implements Serializable {
        private static final long serialVersionUID = 3;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final p f7856f;
        final p g;
        final com.google.common.base.d<Object> h;
        final int i;
        transient ConcurrentMap<K, V> j;

        b(p pVar, p pVar2, com.google.common.base.d<Object> dVar, com.google.common.base.d<Object> dVar2, int i, ConcurrentMap<K, V> concurrentMap) {
            this.f7856f = pVar;
            this.g = pVar2;
            this.h = dVar;
            this.i = i;
            this.j = concurrentMap;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.d
        /* JADX INFO: renamed from: c */
        public ConcurrentMap<K, V> a() {
            return this.j;
        }

        void d(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            while (true) {
                Object object = objectInputStream.readObject();
                if (object == null) {
                    return;
                }
                this.j.put((K) object, (V) objectInputStream.readObject());
            }
        }

        com.google.common.collect.n e(ObjectInputStream objectInputStream) throws IOException {
            int i = objectInputStream.readInt();
            com.google.common.collect.n nVar = new com.google.common.collect.n();
            nVar.g(i);
            nVar.j(this.f7856f);
            nVar.k(this.g);
            nVar.h(this.h);
            nVar.a(this.i);
            return nVar;
        }

        void f(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.writeInt(this.j.size());
            for (Map.Entry<K, V> entry : this.j.entrySet()) {
                objectOutputStream.writeObject(entry.getKey());
                objectOutputStream.writeObject(entry.getValue());
            }
            objectOutputStream.writeObject(null);
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    interface b0<K, V, E extends i<K, V, E>> {
        E a();

        b0<K, V, E> b(ReferenceQueue<V> referenceQueue, E e2);

        void clear();

        V get();
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static abstract class c<K, V, E extends i<K, V, E>> implements i<K, V, E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final K f7857a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f7858b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final E f7859c;

        c(K k, int i, E e2) {
            this.f7857a = k;
            this.f7858b = i;
            this.f7859c = e2;
        }

        @Override // com.google.common.collect.o.i
        public K getKey() {
            return this.f7857a;
        }

        @Override // com.google.common.collect.o.i
        public int y() {
            return this.f7858b;
        }

        @Override // com.google.common.collect.o.i
        public E z() {
            return this.f7859c;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static final class c0<K, V, E extends i<K, V, E>> extends WeakReference<V> implements b0<K, V, E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final E f7860a;

        c0(ReferenceQueue<V> referenceQueue, V v, E e2) {
            super(v, referenceQueue);
            this.f7860a = e2;
        }

        @Override // com.google.common.collect.o.b0
        public E a() {
            return this.f7860a;
        }

        @Override // com.google.common.collect.o.b0
        public b0<K, V, E> b(ReferenceQueue<V> referenceQueue, E e2) {
            return new c0(referenceQueue, get(), e2);
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static abstract class d<K, V, E extends i<K, V, E>> extends WeakReference<K> implements i<K, V, E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f7861a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final E f7862b;

        d(ReferenceQueue<K> referenceQueue, K k, int i, E e2) {
            super(k, referenceQueue);
            this.f7861a = i;
            this.f7862b = e2;
        }

        @Override // com.google.common.collect.o.i
        public K getKey() {
            return get();
        }

        @Override // com.google.common.collect.o.i
        public int y() {
            return this.f7861a;
        }

        @Override // com.google.common.collect.o.i
        public E z() {
            return this.f7862b;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    final class d0 extends com.google.common.collect.b<K, V> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final K f7863f;
        V g;

        d0(K k, V v) {
            this.f7863f = k;
            this.g = v;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.f7863f.equals(entry.getKey()) && this.g.equals(entry.getValue());
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public K getKey() {
            return this.f7863f;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public V getValue() {
            return this.g;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f7863f.hashCode() ^ this.g.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            V v2 = (V) o.this.put(this.f7863f, v);
            this.g = v;
            return v2;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static final class e implements i<Object, Object, e> {
        private e() {
            throw new AssertionError();
        }

        public e b() {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.o.i
        public Object getKey() {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.o.i
        public Object getValue() {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.o.i
        public int y() {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.o.i
        public /* bridge */ /* synthetic */ i z() {
            b();
            throw null;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    final class f extends o<K, V, E, S>.h<Map.Entry<K, V>> {
        f(o oVar) {
            super();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            return g();
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    final class g extends m<Map.Entry<K, V>> {
        g() {
            super(null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            o.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry;
            Object key;
            Object obj2;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && (obj2 = o.this.get(key)) != null && o.this.m().d(entry.getValue(), obj2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return o.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new f(o.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry;
            Object key;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && o.this.remove(key, entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return o.this.size();
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    abstract class h<T> implements Iterator<T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f7865f;
        int g = -1;
        n<K, V, E, S> h;
        AtomicReferenceArray<E> i;
        E j;
        o<K, V, E, S>.d0 k;
        o<K, V, E, S>.d0 l;

        h() {
            this.f7865f = o.this.h.length - 1;
            e();
        }

        final void e() {
            this.k = null;
            if (h() || i()) {
                return;
            }
            while (true) {
                int i = this.f7865f;
                if (i < 0) {
                    return;
                }
                n<K, V, E, S>[] nVarArr = o.this.h;
                this.f7865f = i - 1;
                n<K, V, E, S> nVar = nVarArr[i];
                this.h = nVar;
                if (nVar.g != 0) {
                    AtomicReferenceArray<E> atomicReferenceArray = this.h.j;
                    this.i = atomicReferenceArray;
                    this.g = atomicReferenceArray.length() - 1;
                    if (i()) {
                        return;
                    }
                }
            }
        }

        boolean f(E e2) {
            boolean z;
            try {
                Object key = e2.getKey();
                Object objD = o.this.d(e2);
                if (objD != null) {
                    this.k = new d0(key, objD);
                    z = true;
                } else {
                    z = false;
                }
                return z;
            } finally {
                this.h.r();
            }
        }

        o<K, V, E, S>.d0 g() {
            o<K, V, E, S>.d0 d0Var = this.k;
            if (d0Var == null) {
                throw new NoSuchElementException();
            }
            this.l = d0Var;
            e();
            return this.l;
        }

        boolean h() {
            E e2 = this.j;
            if (e2 == null) {
                return false;
            }
            while (true) {
                this.j = (E) e2.z();
                E e3 = this.j;
                if (e3 == null) {
                    return false;
                }
                if (f(e3)) {
                    return true;
                }
                e2 = this.j;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.k != null;
        }

        boolean i() {
            while (true) {
                int i = this.g;
                if (i < 0) {
                    return false;
                }
                AtomicReferenceArray<E> atomicReferenceArray = this.i;
                this.g = i - 1;
                E e2 = atomicReferenceArray.get(i);
                this.j = e2;
                if (e2 != null && (f(e2) || h())) {
                    return true;
                }
            }
        }

        @Override // java.util.Iterator
        public void remove() {
            com.google.common.collect.c.b(this.l != null);
            o.this.remove(this.l.getKey());
            this.l = null;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    interface i<K, V, E extends i<K, V, E>> {
        K getKey();

        V getValue();

        int y();

        E z();
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    interface j<K, V, E extends i<K, V, E>, S extends n<K, V, E, S>> {
        S a(o<K, V, E, S> oVar, int i, int i2);

        E b(S s, E e2, E e3);

        p c();

        p d();

        E e(S s, K k, int i, E e2);

        void f(S s, E e2, V v);
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    final class k extends o<K, V, E, S>.h<K> {
        k(o oVar) {
            super();
        }

        @Override // java.util.Iterator
        public K next() {
            return g().getKey();
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    final class l extends m<K> {
        l() {
            super(null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            o.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return o.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return o.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new k(o.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return o.this.remove(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return o.this.size();
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    private static abstract class m<E> extends AbstractSet<E> {
        private m() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return o.k(this).toArray();
        }

        /* synthetic */ m(a aVar) {
            this();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public <E> E[] toArray(E[] eArr) {
            return (E[]) o.k(this).toArray(eArr);
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static abstract class n<K, V, E extends i<K, V, E>, S extends n<K, V, E, S>> extends ReentrantLock {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final o<K, V, E, S> f7867f;
        volatile int g;
        int h;
        int i;
        volatile AtomicReferenceArray<E> j;
        final int k;
        final AtomicInteger l = new AtomicInteger();

        n(o<K, V, E, S> oVar, int i, int i2) {
            this.f7867f = oVar;
            this.k = i2;
            m(q(i));
        }

        static <K, V, E extends i<K, V, E>> boolean n(E e2) {
            return e2.getValue() == null;
        }

        boolean A(K k, int i, V v, V v2) {
            lock();
            try {
                s();
                AtomicReferenceArray<E> atomicReferenceArray = this.j;
                int length = (atomicReferenceArray.length() - 1) & i;
                E e2 = atomicReferenceArray.get(length);
                for (i iVarZ = e2; iVarZ != null; iVarZ = iVarZ.z()) {
                    Object key = iVarZ.getKey();
                    if (iVarZ.y() == i && key != null && this.f7867f.j.d(k, key)) {
                        Object value = iVarZ.getValue();
                        if (value != null) {
                            if (!this.f7867f.m().d(v, value)) {
                                return false;
                            }
                            this.h++;
                            E(iVarZ, v2);
                            return true;
                        }
                        if (n(iVarZ)) {
                            this.h++;
                            i iVarY = y(e2, iVarZ);
                            int i2 = this.g - 1;
                            atomicReferenceArray.set(length, (E) iVarY);
                            this.g = i2;
                        }
                        return false;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        void B() {
            C();
        }

        void C() {
            if (tryLock()) {
                try {
                    p();
                    this.l.set(0);
                } finally {
                    unlock();
                }
            }
        }

        abstract S D();

        void E(E e2, V v) {
            this.f7867f.k.f(D(), e2, v);
        }

        void F() {
            if (tryLock()) {
                try {
                    p();
                } finally {
                    unlock();
                }
            }
        }

        void a() {
            if (this.g != 0) {
                lock();
                try {
                    AtomicReferenceArray<E> atomicReferenceArray = this.j;
                    for (int i = 0; i < atomicReferenceArray.length(); i++) {
                        atomicReferenceArray.set(i, null);
                    }
                    o();
                    this.l.set(0);
                    this.h++;
                    this.g = 0;
                } finally {
                    unlock();
                }
            }
        }

        <T> void b(ReferenceQueue<T> referenceQueue) {
            while (referenceQueue.poll() != null) {
            }
        }

        boolean c(Object obj, int i) {
            try {
                boolean z = false;
                if (this.g == 0) {
                    return false;
                }
                i iVarK = k(obj, i);
                if (iVarK != null && iVarK.getValue() != null) {
                    z = true;
                }
                return z;
            } finally {
                r();
            }
        }

        E d(E e2, E e3) {
            return (E) this.f7867f.k.b(D(), e2, e3);
        }

        void e(ReferenceQueue<K> referenceQueue) {
            int i = 0;
            do {
                Reference<? extends K> referencePoll = referenceQueue.poll();
                if (referencePoll == null) {
                    return;
                }
                this.f7867f.g((i) referencePoll);
                i++;
            } while (i != 16);
        }

        void f(ReferenceQueue<V> referenceQueue) {
            int i = 0;
            do {
                Reference<? extends V> referencePoll = referenceQueue.poll();
                if (referencePoll == null) {
                    return;
                }
                this.f7867f.h((b0) referencePoll);
                i++;
            } while (i != 16);
        }

        void g() {
            AtomicReferenceArray<E> atomicReferenceArray = this.j;
            int length = atomicReferenceArray.length();
            if (length >= 1073741824) {
                return;
            }
            int i = this.g;
            AtomicReferenceArray<E> atomicReferenceArrayQ = q(length << 1);
            this.i = (atomicReferenceArrayQ.length() * 3) / 4;
            int length2 = atomicReferenceArrayQ.length() - 1;
            for (int i2 = 0; i2 < length; i2++) {
                E eZ = atomicReferenceArray.get(i2);
                if (eZ != null) {
                    i iVarZ = eZ.z();
                    int iY = eZ.y() & length2;
                    if (iVarZ == null) {
                        atomicReferenceArrayQ.set(iY, eZ);
                    } else {
                        i iVar = eZ;
                        while (iVarZ != null) {
                            int iY2 = iVarZ.y() & length2;
                            if (iY2 != iY) {
                                iVar = iVarZ;
                                iY = iY2;
                            }
                            iVarZ = iVarZ.z();
                        }
                        atomicReferenceArrayQ.set(iY, iVar);
                        while (eZ != iVar) {
                            int iY3 = eZ.y() & length2;
                            i iVarD = d(eZ, (i) atomicReferenceArrayQ.get(iY3));
                            if (iVarD != null) {
                                atomicReferenceArrayQ.set(iY3, iVarD);
                            } else {
                                i--;
                            }
                            eZ = eZ.z();
                        }
                    }
                }
            }
            this.j = atomicReferenceArrayQ;
            this.g = i;
        }

        V h(Object obj, int i) {
            try {
                i iVarK = k(obj, i);
                if (iVarK == null) {
                    return null;
                }
                V v = (V) iVarK.getValue();
                if (v == null) {
                    F();
                }
                return v;
            } finally {
                r();
            }
        }

        E i(Object obj, int i) {
            if (this.g == 0) {
                return null;
            }
            for (E e2 = (E) j(i); e2 != null; e2 = (E) e2.z()) {
                if (e2.y() == i) {
                    Object key = e2.getKey();
                    if (key == null) {
                        F();
                    } else if (this.f7867f.j.d(obj, key)) {
                        return e2;
                    }
                }
            }
            return null;
        }

        E j(int i) {
            AtomicReferenceArray<E> atomicReferenceArray = this.j;
            return atomicReferenceArray.get(i & (atomicReferenceArray.length() - 1));
        }

        E k(Object obj, int i) {
            return (E) i(obj, i);
        }

        V l(E e2) {
            if (e2.getKey() == null) {
                F();
                return null;
            }
            V v = (V) e2.getValue();
            if (v != null) {
                return v;
            }
            F();
            return null;
        }

        void m(AtomicReferenceArray<E> atomicReferenceArray) {
            int length = (atomicReferenceArray.length() * 3) / 4;
            this.i = length;
            if (length == this.k) {
                this.i = length + 1;
            }
            this.j = atomicReferenceArray;
        }

        void o() {
        }

        void p() {
        }

        AtomicReferenceArray<E> q(int i) {
            return new AtomicReferenceArray<>(i);
        }

        void r() {
            if ((this.l.incrementAndGet() & 63) == 0) {
                B();
            }
        }

        void s() {
            C();
        }

        V t(K k, int i, V v, boolean z) {
            lock();
            try {
                s();
                int i2 = this.g + 1;
                if (i2 > this.i) {
                    g();
                    i2 = this.g + 1;
                }
                AtomicReferenceArray<E> atomicReferenceArray = this.j;
                int length = (atomicReferenceArray.length() - 1) & i;
                E e2 = atomicReferenceArray.get(length);
                for (i iVarZ = e2; iVarZ != null; iVarZ = iVarZ.z()) {
                    Object key = iVarZ.getKey();
                    if (iVarZ.y() == i && key != null && this.f7867f.j.d(k, key)) {
                        V v2 = (V) iVarZ.getValue();
                        if (v2 == null) {
                            this.h++;
                            E(iVarZ, v);
                            this.g = this.g;
                            return null;
                        }
                        if (z) {
                            return v2;
                        }
                        this.h++;
                        E(iVarZ, v);
                        return v2;
                    }
                }
                this.h++;
                i iVarE = this.f7867f.k.e(D(), k, i, e2);
                E(iVarE, v);
                atomicReferenceArray.set(length, (E) iVarE);
                this.g = i2;
                return null;
            } finally {
                unlock();
            }
        }

        @CanIgnoreReturnValue
        boolean u(E e2, int i) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.j;
                int length = i & (atomicReferenceArray.length() - 1);
                E e3 = atomicReferenceArray.get(length);
                for (i iVarZ = e3; iVarZ != null; iVarZ = iVarZ.z()) {
                    if (iVarZ == e2) {
                        this.h++;
                        i iVarY = y(e3, iVarZ);
                        int i2 = this.g - 1;
                        atomicReferenceArray.set(length, (E) iVarY);
                        this.g = i2;
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        @CanIgnoreReturnValue
        boolean v(K k, int i, b0<K, V, E> b0Var) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.j;
                int length = (atomicReferenceArray.length() - 1) & i;
                E e2 = atomicReferenceArray.get(length);
                for (i iVarZ = e2; iVarZ != null; iVarZ = iVarZ.z()) {
                    Object key = iVarZ.getKey();
                    if (iVarZ.y() == i && key != null && this.f7867f.j.d(k, key)) {
                        if (((a0) iVarZ).a() != b0Var) {
                            return false;
                        }
                        this.h++;
                        i iVarY = y(e2, iVarZ);
                        int i2 = this.g - 1;
                        atomicReferenceArray.set(length, (E) iVarY);
                        this.g = i2;
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        @CanIgnoreReturnValue
        V w(Object obj, int i) {
            lock();
            try {
                s();
                AtomicReferenceArray<E> atomicReferenceArray = this.j;
                int length = (atomicReferenceArray.length() - 1) & i;
                E e2 = atomicReferenceArray.get(length);
                for (i iVarZ = e2; iVarZ != null; iVarZ = iVarZ.z()) {
                    Object key = iVarZ.getKey();
                    if (iVarZ.y() == i && key != null && this.f7867f.j.d(obj, key)) {
                        V v = (V) iVarZ.getValue();
                        if (v == null && !n(iVarZ)) {
                            return null;
                        }
                        this.h++;
                        i iVarY = y(e2, iVarZ);
                        int i2 = this.g - 1;
                        atomicReferenceArray.set(length, (E) iVarY);
                        this.g = i2;
                        return v;
                    }
                }
                return null;
            } finally {
                unlock();
            }
        }

        boolean x(Object obj, int i, Object obj2) {
            lock();
            try {
                s();
                AtomicReferenceArray<E> atomicReferenceArray = this.j;
                int length = (atomicReferenceArray.length() - 1) & i;
                E e2 = atomicReferenceArray.get(length);
                i iVarZ = e2;
                while (true) {
                    boolean z = false;
                    if (iVarZ == null) {
                        return false;
                    }
                    Object key = iVarZ.getKey();
                    if (iVarZ.y() == i && key != null && this.f7867f.j.d(obj, key)) {
                        if (this.f7867f.m().d(obj2, iVarZ.getValue())) {
                            z = true;
                        } else if (!n(iVarZ)) {
                            return false;
                        }
                        this.h++;
                        i iVarY = y(e2, iVarZ);
                        int i2 = this.g - 1;
                        atomicReferenceArray.set(length, (E) iVarY);
                        this.g = i2;
                        return z;
                    }
                    iVarZ = iVarZ.z();
                }
            } finally {
                unlock();
            }
        }

        E y(E e2, E e3) {
            int i = this.g;
            E e4 = (E) e3.z();
            while (e2 != e3) {
                i iVarD = d(e2, e4);
                if (iVarD != null) {
                    e4 = (E) iVarD;
                } else {
                    i--;
                }
                e2 = (E) e2.z();
            }
            this.g = i;
            return e4;
        }

        V z(K k, int i, V v) {
            lock();
            try {
                s();
                AtomicReferenceArray<E> atomicReferenceArray = this.j;
                int length = (atomicReferenceArray.length() - 1) & i;
                E e2 = atomicReferenceArray.get(length);
                for (i iVarZ = e2; iVarZ != null; iVarZ = iVarZ.z()) {
                    Object key = iVarZ.getKey();
                    if (iVarZ.y() == i && key != null && this.f7867f.j.d(k, key)) {
                        V v2 = (V) iVarZ.getValue();
                        if (v2 != null) {
                            this.h++;
                            E(iVarZ, v);
                            return v2;
                        }
                        if (n(iVarZ)) {
                            this.h++;
                            i iVarY = y(e2, iVarZ);
                            int i2 = this.g - 1;
                            atomicReferenceArray.set(length, (E) iVarY);
                            this.g = i2;
                        }
                        return null;
                    }
                }
                return null;
            } finally {
                unlock();
            }
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.o$o, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    private static final class C0233o<K, V> extends b<K, V> {
        private static final long serialVersionUID = 3;

        C0233o(p pVar, p pVar2, com.google.common.base.d<Object> dVar, com.google.common.base.d<Object> dVar2, int i, ConcurrentMap<K, V> concurrentMap) {
            super(pVar, pVar2, dVar, dVar2, i, concurrentMap);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.j = e(objectInputStream).i();
            d(objectInputStream);
        }

        private Object readResolve() {
            return this.j;
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            f(objectOutputStream);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static abstract class p {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final p f7868f;
        public static final p g;
        private static final /* synthetic */ p[] h;

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        static enum a extends p {
            a(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.collect.o.p
            com.google.common.base.d<Object> a() {
                return com.google.common.base.d.c();
            }
        }

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        static enum b extends p {
            b(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.collect.o.p
            com.google.common.base.d<Object> a() {
                return com.google.common.base.d.f();
            }
        }

        static {
            a aVar = new a("STRONG", 0);
            f7868f = aVar;
            b bVar = new b("WEAK", 1);
            g = bVar;
            h = new p[]{aVar, bVar};
        }

        private p(String str, int i) {
            super(str, i);
        }

        public static p valueOf(String str) {
            return (p) Enum.valueOf(p.class, str);
        }

        public static p[] values() {
            return (p[]) h.clone();
        }

        abstract com.google.common.base.d<Object> a();

        /* synthetic */ p(String str, int i, a aVar) {
            this(str, i);
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static final class q<K, V> extends c<K, V, q<K, V>> implements Object<K, V, q<K, V>> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private volatile V f7869d;

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        static final class a<K, V> implements j<K, V, q<K, V>, r<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private static final a<?, ?> f7870a = new a<>();

            a() {
            }

            static <K, V> a<K, V> h() {
                return (a<K, V>) f7870a;
            }

            @Override // com.google.common.collect.o.j
            public p c() {
                return p.f7868f;
            }

            @Override // com.google.common.collect.o.j
            public p d() {
                return p.f7868f;
            }

            @Override // com.google.common.collect.o.j
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public q<K, V> b(r<K, V> rVar, q<K, V> qVar, q<K, V> qVar2) {
                return qVar.b(qVar2);
            }

            @Override // com.google.common.collect.o.j
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public q<K, V> e(r<K, V> rVar, K k, int i, q<K, V> qVar) {
                return new q<>(k, i, qVar);
            }

            @Override // com.google.common.collect.o.j
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public r<K, V> a(o<K, V, q<K, V>, r<K, V>> oVar, int i, int i2) {
                return new r<>(oVar, i, i2);
            }

            @Override // com.google.common.collect.o.j
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public void f(r<K, V> rVar, q<K, V> qVar, V v) {
                qVar.c(v);
            }
        }

        q(K k, int i, q<K, V> qVar) {
            super(k, i, qVar);
            this.f7869d = null;
        }

        q<K, V> b(q<K, V> qVar) {
            q<K, V> qVar2 = new q<>(this.f7857a, this.f7858b, qVar);
            qVar2.f7869d = this.f7869d;
            return qVar2;
        }

        void c(V v) {
            this.f7869d = v;
        }

        @Override // com.google.common.collect.o.i
        public V getValue() {
            return this.f7869d;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static final class r<K, V> extends n<K, V, q<K, V>, r<K, V>> {
        r(o<K, V, q<K, V>, r<K, V>> oVar, int i, int i2) {
            super(oVar, i, i2);
        }

        @Override // com.google.common.collect.o.n
        /* bridge */ /* synthetic */ n D() {
            G();
            return this;
        }

        r<K, V> G() {
            return this;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static final class s<K, V> extends c<K, V, s<K, V>> implements a0<K, V, s<K, V>> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private volatile b0<K, V, s<K, V>> f7871d;

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        static final class a<K, V> implements j<K, V, s<K, V>, t<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private static final a<?, ?> f7872a = new a<>();

            a() {
            }

            static <K, V> a<K, V> h() {
                return (a<K, V>) f7872a;
            }

            @Override // com.google.common.collect.o.j
            public p c() {
                return p.f7868f;
            }

            @Override // com.google.common.collect.o.j
            public p d() {
                return p.g;
            }

            @Override // com.google.common.collect.o.j
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public s<K, V> b(t<K, V> tVar, s<K, V> sVar, s<K, V> sVar2) {
                if (n.n(sVar)) {
                    return null;
                }
                return sVar.b(((t) tVar).m, sVar2);
            }

            @Override // com.google.common.collect.o.j
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public s<K, V> e(t<K, V> tVar, K k, int i, s<K, V> sVar) {
                return new s<>(k, i, sVar);
            }

            @Override // com.google.common.collect.o.j
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public t<K, V> a(o<K, V, s<K, V>, t<K, V>> oVar, int i, int i2) {
                return new t<>(oVar, i, i2);
            }

            @Override // com.google.common.collect.o.j
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public void f(t<K, V> tVar, s<K, V> sVar, V v) {
                sVar.c(v, ((t) tVar).m);
            }
        }

        s(K k, int i, s<K, V> sVar) {
            super(k, i, sVar);
            this.f7871d = o.l();
        }

        @Override // com.google.common.collect.o.a0
        public b0<K, V, s<K, V>> a() {
            return this.f7871d;
        }

        s<K, V> b(ReferenceQueue<V> referenceQueue, s<K, V> sVar) {
            s<K, V> sVar2 = new s<>(this.f7857a, this.f7858b, sVar);
            sVar2.f7871d = this.f7871d.b(referenceQueue, sVar2);
            return sVar2;
        }

        void c(V v, ReferenceQueue<V> referenceQueue) {
            b0<K, V, s<K, V>> b0Var = this.f7871d;
            this.f7871d = new c0(referenceQueue, v, this);
            b0Var.clear();
        }

        @Override // com.google.common.collect.o.i
        public V getValue() {
            return this.f7871d.get();
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static final class t<K, V> extends n<K, V, s<K, V>, t<K, V>> {
        private final ReferenceQueue<V> m;

        t(o<K, V, s<K, V>, t<K, V>> oVar, int i, int i2) {
            super(oVar, i, i2);
            this.m = new ReferenceQueue<>();
        }

        @Override // com.google.common.collect.o.n
        /* bridge */ /* synthetic */ n D() {
            H();
            return this;
        }

        t<K, V> H() {
            return this;
        }

        @Override // com.google.common.collect.o.n
        void o() {
            b(this.m);
        }

        @Override // com.google.common.collect.o.n
        void p() {
            f(this.m);
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    final class u extends o<K, V, E, S>.h<V> {
        u(o oVar) {
            super();
        }

        @Override // java.util.Iterator
        public V next() {
            return g().getValue();
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    final class v extends AbstractCollection<V> {
        v() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            o.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return o.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return o.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return new u(o.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return o.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return o.k(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public <E> E[] toArray(E[] eArr) {
            return (E[]) o.k(this).toArray(eArr);
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static final class w<K, V> extends d<K, V, w<K, V>> implements Object<K, V, w<K, V>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile V f7874c;

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        static final class a<K, V> implements j<K, V, w<K, V>, x<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private static final a<?, ?> f7875a = new a<>();

            a() {
            }

            static <K, V> a<K, V> h() {
                return (a<K, V>) f7875a;
            }

            @Override // com.google.common.collect.o.j
            public p c() {
                return p.g;
            }

            @Override // com.google.common.collect.o.j
            public p d() {
                return p.f7868f;
            }

            @Override // com.google.common.collect.o.j
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public w<K, V> b(x<K, V> xVar, w<K, V> wVar, w<K, V> wVar2) {
                if (wVar.getKey() == null) {
                    return null;
                }
                return wVar.b(((x) xVar).m, wVar2);
            }

            @Override // com.google.common.collect.o.j
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public w<K, V> e(x<K, V> xVar, K k, int i, w<K, V> wVar) {
                return new w<>(((x) xVar).m, k, i, wVar);
            }

            @Override // com.google.common.collect.o.j
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public x<K, V> a(o<K, V, w<K, V>, x<K, V>> oVar, int i, int i2) {
                return new x<>(oVar, i, i2);
            }

            @Override // com.google.common.collect.o.j
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public void f(x<K, V> xVar, w<K, V> wVar, V v) {
                wVar.c(v);
            }
        }

        w(ReferenceQueue<K> referenceQueue, K k, int i, w<K, V> wVar) {
            super(referenceQueue, k, i, wVar);
            this.f7874c = null;
        }

        w<K, V> b(ReferenceQueue<K> referenceQueue, w<K, V> wVar) {
            w<K, V> wVar2 = new w<>(referenceQueue, getKey(), this.f7861a, wVar);
            wVar2.c(this.f7874c);
            return wVar2;
        }

        void c(V v) {
            this.f7874c = v;
        }

        @Override // com.google.common.collect.o.i
        public V getValue() {
            return this.f7874c;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static final class x<K, V> extends n<K, V, w<K, V>, x<K, V>> {
        private final ReferenceQueue<K> m;

        x(o<K, V, w<K, V>, x<K, V>> oVar, int i, int i2) {
            super(oVar, i, i2);
            this.m = new ReferenceQueue<>();
        }

        @Override // com.google.common.collect.o.n
        /* bridge */ /* synthetic */ n D() {
            H();
            return this;
        }

        x<K, V> H() {
            return this;
        }

        @Override // com.google.common.collect.o.n
        void o() {
            b(this.m);
        }

        @Override // com.google.common.collect.o.n
        void p() {
            e(this.m);
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static final class y<K, V> extends d<K, V, y<K, V>> implements a0<K, V, y<K, V>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile b0<K, V, y<K, V>> f7876c;

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        static final class a<K, V> implements j<K, V, y<K, V>, z<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private static final a<?, ?> f7877a = new a<>();

            a() {
            }

            static <K, V> a<K, V> h() {
                return (a<K, V>) f7877a;
            }

            @Override // com.google.common.collect.o.j
            public p c() {
                return p.g;
            }

            @Override // com.google.common.collect.o.j
            public p d() {
                return p.g;
            }

            @Override // com.google.common.collect.o.j
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public y<K, V> b(z<K, V> zVar, y<K, V> yVar, y<K, V> yVar2) {
                if (yVar.getKey() == null || n.n(yVar)) {
                    return null;
                }
                return yVar.b(((z) zVar).m, ((z) zVar).n, yVar2);
            }

            @Override // com.google.common.collect.o.j
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public y<K, V> e(z<K, V> zVar, K k, int i, y<K, V> yVar) {
                return new y<>(((z) zVar).m, k, i, yVar);
            }

            @Override // com.google.common.collect.o.j
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public z<K, V> a(o<K, V, y<K, V>, z<K, V>> oVar, int i, int i2) {
                return new z<>(oVar, i, i2);
            }

            @Override // com.google.common.collect.o.j
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public void f(z<K, V> zVar, y<K, V> yVar, V v) {
                yVar.c(v, ((z) zVar).n);
            }
        }

        y(ReferenceQueue<K> referenceQueue, K k, int i, y<K, V> yVar) {
            super(referenceQueue, k, i, yVar);
            this.f7876c = o.l();
        }

        @Override // com.google.common.collect.o.a0
        public b0<K, V, y<K, V>> a() {
            return this.f7876c;
        }

        y<K, V> b(ReferenceQueue<K> referenceQueue, ReferenceQueue<V> referenceQueue2, y<K, V> yVar) {
            y<K, V> yVar2 = new y<>(referenceQueue, getKey(), this.f7861a, yVar);
            yVar2.f7876c = this.f7876c.b(referenceQueue2, yVar2);
            return yVar2;
        }

        void c(V v, ReferenceQueue<V> referenceQueue) {
            b0<K, V, y<K, V>> b0Var = this.f7876c;
            this.f7876c = new c0(referenceQueue, v, this);
            b0Var.clear();
        }

        @Override // com.google.common.collect.o.i
        public V getValue() {
            return this.f7876c.get();
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static final class z<K, V> extends n<K, V, y<K, V>, z<K, V>> {
        private final ReferenceQueue<K> m;
        private final ReferenceQueue<V> n;

        z(o<K, V, y<K, V>, z<K, V>> oVar, int i, int i2) {
            super(oVar, i, i2);
            this.m = new ReferenceQueue<>();
            this.n = new ReferenceQueue<>();
        }

        @Override // com.google.common.collect.o.n
        /* bridge */ /* synthetic */ n D() {
            I();
            return this;
        }

        z<K, V> I() {
            return this;
        }

        @Override // com.google.common.collect.o.n
        void o() {
            b(this.m);
        }

        @Override // com.google.common.collect.o.n
        void p() {
            e(this.m);
            f(this.n);
        }
    }

    private o(com.google.common.collect.n nVar, j<K, V, E, S> jVar) {
        this.i = Math.min(nVar.b(), 65536);
        this.j = nVar.d();
        this.k = jVar;
        int iMin = Math.min(nVar.c(), 1073741824);
        int i2 = 0;
        int i3 = 1;
        int i4 = 1;
        int i5 = 0;
        while (i4 < this.i) {
            i5++;
            i4 <<= 1;
        }
        this.g = 32 - i5;
        this.f7855f = i4 - 1;
        this.h = f(i4);
        int i6 = iMin / i4;
        while (i3 < (i4 * i6 < iMin ? i6 + 1 : i6)) {
            i3 <<= 1;
        }
        while (true) {
            n<K, V, E, S>[] nVarArr = this.h;
            if (i2 >= nVarArr.length) {
                return;
            }
            nVarArr[i2] = c(i3, -1);
            i2++;
        }
    }

    static <K, V> o<K, V, ? extends i<K, V, ?>, ?> b(com.google.common.collect.n nVar) {
        p pVarE = nVar.e();
        p pVar = p.f7868f;
        if (pVarE == pVar && nVar.f() == pVar) {
            return new o<>(nVar, q.a.h());
        }
        if (nVar.e() == pVar && nVar.f() == p.g) {
            return new o<>(nVar, s.a.h());
        }
        p pVarE2 = nVar.e();
        p pVar2 = p.g;
        if (pVarE2 == pVar2 && nVar.f() == pVar) {
            return new o<>(nVar, w.a.h());
        }
        if (nVar.e() == pVar2 && nVar.f() == pVar2) {
            return new o<>(nVar, y.a.h());
        }
        throw new AssertionError();
    }

    static int i(int i2) {
        int i3 = i2 + ((i2 << 15) ^ (-12931));
        int i4 = i3 ^ (i3 >>> 10);
        int i5 = i4 + (i4 << 3);
        int i6 = i5 ^ (i5 >>> 6);
        int i7 = i6 + (i6 << 2) + (i6 << 14);
        return i7 ^ (i7 >>> 16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> ArrayList<E> k(Collection<E> collection) {
        ArrayList<E> arrayList = new ArrayList<>(collection.size());
        com.google.common.collect.l.a(arrayList, collection.iterator());
        return arrayList;
    }

    static <K, V, E extends i<K, V, E>> b0<K, V, E> l() {
        return (b0<K, V, E>) o;
    }

    n<K, V, E, S> c(int i2, int i3) {
        return this.k.a(this, i2, i3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        for (n<K, V, E, S> nVar : this.h) {
            nVar.a();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (obj == null) {
            return false;
        }
        int iE = e(obj);
        return j(iE).c(obj, iE);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        if (obj == null) {
            return false;
        }
        n<K, V, E, S>[] nVarArr = this.h;
        long j2 = -1;
        int i2 = 0;
        while (i2 < 3) {
            long j3 = 0;
            for (n<K, V, E, S> nVar : nVarArr) {
                int i3 = nVar.g;
                AtomicReferenceArray<E> atomicReferenceArray = nVar.j;
                for (int i4 = 0; i4 < atomicReferenceArray.length(); i4++) {
                    for (E eZ = atomicReferenceArray.get(i4); eZ != null; eZ = eZ.z()) {
                        V vL = nVar.l(eZ);
                        if (vL != null && m().d(obj, vL)) {
                            return true;
                        }
                    }
                }
                j3 += (long) nVar.h;
            }
            if (j3 == j2) {
                return false;
            }
            i2++;
            j2 = j3;
        }
        return false;
    }

    V d(E e2) {
        V v2;
        if (e2.getKey() == null || (v2 = (V) e2.getValue()) == null) {
            return null;
        }
        return v2;
    }

    int e(Object obj) {
        return i(this.j.e(obj));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.n;
        if (set != null) {
            return set;
        }
        g gVar = new g();
        this.n = gVar;
        return gVar;
    }

    final n<K, V, E, S>[] f(int i2) {
        return new n[i2];
    }

    void g(E e2) {
        int iY = e2.y();
        j(iY).u(e2, iY);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        if (obj == null) {
            return null;
        }
        int iE = e(obj);
        return j(iE).h(obj, iE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    void h(b0<K, V, E> b0Var) {
        i iVarA = b0Var.a();
        int iY = iVarA.y();
        j(iY).v(iVarA.getKey(), iY, b0Var);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        n<K, V, E, S>[] nVarArr = this.h;
        long j2 = 0;
        for (int i2 = 0; i2 < nVarArr.length; i2++) {
            if (nVarArr[i2].g != 0) {
                return false;
            }
            j2 += (long) nVarArr[i2].h;
        }
        if (j2 == 0) {
            return true;
        }
        for (int i3 = 0; i3 < nVarArr.length; i3++) {
            if (nVarArr[i3].g != 0) {
                return false;
            }
            j2 -= (long) nVarArr[i3].h;
        }
        return j2 == 0;
    }

    n<K, V, E, S> j(int i2) {
        return this.h[(i2 >>> this.g) & this.f7855f];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.l;
        if (set != null) {
            return set;
        }
        l lVar = new l();
        this.l = lVar;
        return lVar;
    }

    com.google.common.base.d<Object> m() {
        return this.k.d().a();
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CanIgnoreReturnValue
    public V put(K k2, V v2) {
        com.google.common.base.k.i(k2);
        com.google.common.base.k.i(v2);
        int iE = e(k2);
        return j(iE).t(k2, iE, v2, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @CanIgnoreReturnValue
    public V putIfAbsent(K k2, V v2) {
        com.google.common.base.k.i(k2);
        com.google.common.base.k.i(v2);
        int iE = e(k2);
        return j(iE).t(k2, iE, v2, true);
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CanIgnoreReturnValue
    public V remove(Object obj) {
        if (obj == null) {
            return null;
        }
        int iE = e(obj);
        return j(iE).w(obj, iE);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @CanIgnoreReturnValue
    public boolean replace(K k2, V v2, V v3) {
        com.google.common.base.k.i(k2);
        com.google.common.base.k.i(v3);
        if (v2 == null) {
            return false;
        }
        int iE = e(k2);
        return j(iE).A(k2, iE, v2, v3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        long j2 = 0;
        for (n<K, V, E, S> nVar : this.h) {
            j2 += (long) nVar.g;
        }
        return b.d.c.a.a.a(j2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.m;
        if (collection != null) {
            return collection;
        }
        v vVar = new v();
        this.m = vVar;
        return vVar;
    }

    Object writeReplace() {
        return new C0233o(this.k.c(), this.k.d(), this.j, this.k.d().a(), this.i, this);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @CanIgnoreReturnValue
    public boolean remove(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return false;
        }
        int iE = e(obj);
        return j(iE).x(obj, iE, obj2);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @CanIgnoreReturnValue
    public V replace(K k2, V v2) {
        com.google.common.base.k.i(k2);
        com.google.common.base.k.i(v2);
        int iE = e(k2);
        return j(iE).z(k2, iE, v2);
    }
}
