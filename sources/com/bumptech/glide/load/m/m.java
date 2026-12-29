package com.bumptech.glide.load.m;

import java.util.Queue;

/* JADX INFO: compiled from: ModelCache.java */
/* JADX INFO: loaded from: classes.dex */
public class m<A, B> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.r.g<b<A>, B> f3404a;

    /* JADX INFO: compiled from: ModelCache.java */
    class a extends com.bumptech.glide.r.g<b<A>, B> {
        a(m mVar, long j) {
            super(j);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.bumptech.glide.r.g
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public void j(b<A> bVar, B b2) {
            bVar.c();
        }
    }

    /* JADX INFO: compiled from: ModelCache.java */
    static final class b<A> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Queue<b<?>> f3405d = com.bumptech.glide.r.k.e(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f3406a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f3407b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private A f3408c;

        private b() {
        }

        static <A> b<A> a(A a2, int i, int i2) {
            b<A> bVar;
            Queue<b<?>> queue = f3405d;
            synchronized (queue) {
                bVar = (b) queue.poll();
            }
            if (bVar == null) {
                bVar = new b<>();
            }
            bVar.b(a2, i, i2);
            return bVar;
        }

        private void b(A a2, int i, int i2) {
            this.f3408c = a2;
            this.f3407b = i;
            this.f3406a = i2;
        }

        public void c() {
            Queue<b<?>> queue = f3405d;
            synchronized (queue) {
                queue.offer(this);
            }
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f3407b == bVar.f3407b && this.f3406a == bVar.f3406a && this.f3408c.equals(bVar.f3408c);
        }

        public int hashCode() {
            return (((this.f3406a * 31) + this.f3407b) * 31) + this.f3408c.hashCode();
        }
    }

    public m(long j) {
        this.f3404a = new a(this, j);
    }

    public B a(A a2, int i, int i2) {
        b<A> bVarA = b.a(a2, i, i2);
        B bG = this.f3404a.g(bVarA);
        bVarA.c();
        return bG;
    }

    public void b(A a2, int i, int i2, B b2) {
        this.f3404a.k(b.a(a2, i, i2), b2);
    }
}
