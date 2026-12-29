package com.bumptech.glide.p;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.engine.j;
import com.bumptech.glide.load.k;
import com.bumptech.glide.load.n.c.m;
import com.bumptech.glide.load.n.c.o;
import com.bumptech.glide.p.a;
import java.util.Map;

/* JADX INFO: compiled from: BaseRequestOptions.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<T extends a<T>> implements Cloneable {
    private boolean A;
    private boolean B;
    private boolean C;
    private boolean E;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f3601f;
    private Drawable j;
    private int k;
    private Drawable l;
    private int m;
    private boolean r;
    private Drawable t;
    private int u;
    private boolean y;
    private Resources.Theme z;
    private float g = 1.0f;
    private j h = j.f3259d;
    private com.bumptech.glide.g i = com.bumptech.glide.g.NORMAL;
    private boolean n = true;
    private int o = -1;
    private int p = -1;
    private com.bumptech.glide.load.f q = com.bumptech.glide.q.b.c();
    private boolean s = true;
    private com.bumptech.glide.load.h v = new com.bumptech.glide.load.h();
    private Map<Class<?>, k<?>> w = new com.bumptech.glide.r.b();
    private Class<?> x = Object.class;
    private boolean D = true;

    private boolean O(int i) {
        return P(this.f3601f, i);
    }

    private static boolean P(int i, int i2) {
        return (i & i2) != 0;
    }

    private T b0(com.bumptech.glide.load.n.c.j jVar, k<Bitmap> kVar) {
        return (T) h0(jVar, kVar, false);
    }

    private T h0(com.bumptech.glide.load.n.c.j jVar, k<Bitmap> kVar, boolean z) {
        T t = z ? (T) t0(jVar, kVar) : (T) d0(jVar, kVar);
        t.D = true;
        return t;
    }

    private T i0() {
        return this;
    }

    private T k0() {
        if (this.y) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        i0();
        return this;
    }

    public final com.bumptech.glide.load.f A() {
        return this.q;
    }

    public final float B() {
        return this.g;
    }

    public final Resources.Theme C() {
        return this.z;
    }

    public final Map<Class<?>, k<?>> F() {
        return this.w;
    }

    public final boolean G() {
        return this.E;
    }

    public final boolean H() {
        return this.B;
    }

    public final boolean J() {
        return O(4);
    }

    public final boolean K() {
        return this.n;
    }

    public final boolean L() {
        return O(8);
    }

    boolean N() {
        return this.D;
    }

    public final boolean Q() {
        return O(256);
    }

    public final boolean S() {
        return this.s;
    }

    public final boolean T() {
        return this.r;
    }

    public final boolean U() {
        return O(RecyclerView.l.FLAG_MOVED);
    }

    public final boolean V() {
        return com.bumptech.glide.r.k.r(this.p, this.o);
    }

    public T X() {
        this.y = true;
        i0();
        return this;
    }

    public T Y() {
        return (T) d0(com.bumptech.glide.load.n.c.j.f3475b, new com.bumptech.glide.load.n.c.g());
    }

    public T Z() {
        return (T) b0(com.bumptech.glide.load.n.c.j.f3476c, new com.bumptech.glide.load.n.c.h());
    }

    public T a(a<?> aVar) {
        if (this.A) {
            return (T) clone().a(aVar);
        }
        if (P(aVar.f3601f, 2)) {
            this.g = aVar.g;
        }
        if (P(aVar.f3601f, 262144)) {
            this.B = aVar.B;
        }
        if (P(aVar.f3601f, 1048576)) {
            this.E = aVar.E;
        }
        if (P(aVar.f3601f, 4)) {
            this.h = aVar.h;
        }
        if (P(aVar.f3601f, 8)) {
            this.i = aVar.i;
        }
        if (P(aVar.f3601f, 16)) {
            this.j = aVar.j;
            this.k = 0;
            this.f3601f &= -33;
        }
        if (P(aVar.f3601f, 32)) {
            this.k = aVar.k;
            this.j = null;
            this.f3601f &= -17;
        }
        if (P(aVar.f3601f, 64)) {
            this.l = aVar.l;
            this.m = 0;
            this.f3601f &= -129;
        }
        if (P(aVar.f3601f, 128)) {
            this.m = aVar.m;
            this.l = null;
            this.f3601f &= -65;
        }
        if (P(aVar.f3601f, 256)) {
            this.n = aVar.n;
        }
        if (P(aVar.f3601f, 512)) {
            this.p = aVar.p;
            this.o = aVar.o;
        }
        if (P(aVar.f3601f, 1024)) {
            this.q = aVar.q;
        }
        if (P(aVar.f3601f, RecyclerView.l.FLAG_APPEARED_IN_PRE_LAYOUT)) {
            this.x = aVar.x;
        }
        if (P(aVar.f3601f, 8192)) {
            this.t = aVar.t;
            this.u = 0;
            this.f3601f &= -16385;
        }
        if (P(aVar.f3601f, 16384)) {
            this.u = aVar.u;
            this.t = null;
            this.f3601f &= -8193;
        }
        if (P(aVar.f3601f, 32768)) {
            this.z = aVar.z;
        }
        if (P(aVar.f3601f, 65536)) {
            this.s = aVar.s;
        }
        if (P(aVar.f3601f, 131072)) {
            this.r = aVar.r;
        }
        if (P(aVar.f3601f, RecyclerView.l.FLAG_MOVED)) {
            this.w.putAll(aVar.w);
            this.D = aVar.D;
        }
        if (P(aVar.f3601f, 524288)) {
            this.C = aVar.C;
        }
        if (!this.s) {
            this.w.clear();
            int i = this.f3601f & (-2049);
            this.f3601f = i;
            this.r = false;
            this.f3601f = i & (-131073);
            this.D = true;
        }
        this.f3601f |= aVar.f3601f;
        this.v.d(aVar.v);
        k0();
        return this;
    }

    public T a0() {
        return (T) b0(com.bumptech.glide.load.n.c.j.f3474a, new o());
    }

    public T c() {
        if (this.y && !this.A) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.A = true;
        X();
        return this;
    }

    public T d() {
        return (T) t0(com.bumptech.glide.load.n.c.j.f3475b, new com.bumptech.glide.load.n.c.g());
    }

    final T d0(com.bumptech.glide.load.n.c.j jVar, k<Bitmap> kVar) {
        if (this.A) {
            return (T) clone().d0(jVar, kVar);
        }
        i(jVar);
        return (T) s0(kVar, false);
    }

    @Override // 
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public T clone() {
        try {
            T t = (T) super.clone();
            com.bumptech.glide.load.h hVar = new com.bumptech.glide.load.h();
            t.v = hVar;
            hVar.d(this.v);
            com.bumptech.glide.r.b bVar = new com.bumptech.glide.r.b();
            t.w = bVar;
            bVar.putAll(this.w);
            t.y = false;
            t.A = false;
            return t;
        } catch (CloneNotSupportedException e2) {
            throw new RuntimeException(e2);
        }
    }

    public T e0(int i, int i2) {
        if (this.A) {
            return (T) clone().e0(i, i2);
        }
        this.p = i;
        this.o = i2;
        this.f3601f |= 512;
        k0();
        return this;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(aVar.g, this.g) == 0 && this.k == aVar.k && com.bumptech.glide.r.k.c(this.j, aVar.j) && this.m == aVar.m && com.bumptech.glide.r.k.c(this.l, aVar.l) && this.u == aVar.u && com.bumptech.glide.r.k.c(this.t, aVar.t) && this.n == aVar.n && this.o == aVar.o && this.p == aVar.p && this.r == aVar.r && this.s == aVar.s && this.B == aVar.B && this.C == aVar.C && this.h.equals(aVar.h) && this.i == aVar.i && this.v.equals(aVar.v) && this.w.equals(aVar.w) && this.x.equals(aVar.x) && com.bumptech.glide.r.k.c(this.q, aVar.q) && com.bumptech.glide.r.k.c(this.z, aVar.z);
    }

    public T f0(int i) {
        if (this.A) {
            return (T) clone().f0(i);
        }
        this.m = i;
        int i2 = this.f3601f | 128;
        this.f3601f = i2;
        this.l = null;
        this.f3601f = i2 & (-65);
        k0();
        return this;
    }

    public T g(Class<?> cls) {
        if (this.A) {
            return (T) clone().g(cls);
        }
        com.bumptech.glide.r.j.d(cls);
        this.x = cls;
        this.f3601f |= RecyclerView.l.FLAG_APPEARED_IN_PRE_LAYOUT;
        k0();
        return this;
    }

    public T g0(com.bumptech.glide.g gVar) {
        if (this.A) {
            return (T) clone().g0(gVar);
        }
        com.bumptech.glide.r.j.d(gVar);
        this.i = gVar;
        this.f3601f |= 8;
        k0();
        return this;
    }

    public T h(j jVar) {
        if (this.A) {
            return (T) clone().h(jVar);
        }
        com.bumptech.glide.r.j.d(jVar);
        this.h = jVar;
        this.f3601f |= 4;
        k0();
        return this;
    }

    public int hashCode() {
        return com.bumptech.glide.r.k.m(this.z, com.bumptech.glide.r.k.m(this.q, com.bumptech.glide.r.k.m(this.x, com.bumptech.glide.r.k.m(this.w, com.bumptech.glide.r.k.m(this.v, com.bumptech.glide.r.k.m(this.i, com.bumptech.glide.r.k.m(this.h, com.bumptech.glide.r.k.n(this.C, com.bumptech.glide.r.k.n(this.B, com.bumptech.glide.r.k.n(this.s, com.bumptech.glide.r.k.n(this.r, com.bumptech.glide.r.k.l(this.p, com.bumptech.glide.r.k.l(this.o, com.bumptech.glide.r.k.n(this.n, com.bumptech.glide.r.k.m(this.t, com.bumptech.glide.r.k.l(this.u, com.bumptech.glide.r.k.m(this.l, com.bumptech.glide.r.k.l(this.m, com.bumptech.glide.r.k.m(this.j, com.bumptech.glide.r.k.l(this.k, com.bumptech.glide.r.k.j(this.g)))))))))))))))))))));
    }

    public T i(com.bumptech.glide.load.n.c.j jVar) {
        com.bumptech.glide.load.g gVar = com.bumptech.glide.load.n.c.j.f3479f;
        com.bumptech.glide.r.j.d(jVar);
        return (T) m0(gVar, jVar);
    }

    public final j k() {
        return this.h;
    }

    public final int l() {
        return this.k;
    }

    public final Drawable m() {
        return this.j;
    }

    public <Y> T m0(com.bumptech.glide.load.g<Y> gVar, Y y) {
        if (this.A) {
            return (T) clone().m0(gVar, y);
        }
        com.bumptech.glide.r.j.d(gVar);
        com.bumptech.glide.r.j.d(y);
        this.v.e(gVar, y);
        k0();
        return this;
    }

    public T n0(com.bumptech.glide.load.f fVar) {
        if (this.A) {
            return (T) clone().n0(fVar);
        }
        com.bumptech.glide.r.j.d(fVar);
        this.q = fVar;
        this.f3601f |= 1024;
        k0();
        return this;
    }

    public T o0(float f2) {
        if (this.A) {
            return (T) clone().o0(f2);
        }
        if (f2 < 0.0f || f2 > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.g = f2;
        this.f3601f |= 2;
        k0();
        return this;
    }

    public final Drawable p() {
        return this.t;
    }

    public T p0(boolean z) {
        if (this.A) {
            return (T) clone().p0(true);
        }
        this.n = !z;
        this.f3601f |= 256;
        k0();
        return this;
    }

    public final int q() {
        return this.u;
    }

    public T q0(k<Bitmap> kVar) {
        return (T) s0(kVar, true);
    }

    public final boolean r() {
        return this.C;
    }

    public final com.bumptech.glide.load.h s() {
        return this.v;
    }

    /* JADX WARN: Multi-variable type inference failed */
    T s0(k<Bitmap> kVar, boolean z) {
        if (this.A) {
            return (T) clone().s0(kVar, z);
        }
        m mVar = new m(kVar, z);
        u0(Bitmap.class, kVar, z);
        u0(Drawable.class, mVar, z);
        mVar.c();
        u0(BitmapDrawable.class, mVar, z);
        u0(com.bumptech.glide.load.n.g.c.class, new com.bumptech.glide.load.n.g.f(kVar), z);
        k0();
        return this;
    }

    public final int t() {
        return this.o;
    }

    final T t0(com.bumptech.glide.load.n.c.j jVar, k<Bitmap> kVar) {
        if (this.A) {
            return (T) clone().t0(jVar, kVar);
        }
        i(jVar);
        return (T) q0(kVar);
    }

    public final int u() {
        return this.p;
    }

    <Y> T u0(Class<Y> cls, k<Y> kVar, boolean z) {
        if (this.A) {
            return (T) clone().u0(cls, kVar, z);
        }
        com.bumptech.glide.r.j.d(cls);
        com.bumptech.glide.r.j.d(kVar);
        this.w.put(cls, kVar);
        int i = this.f3601f | RecyclerView.l.FLAG_MOVED;
        this.f3601f = i;
        this.s = true;
        int i2 = i | 65536;
        this.f3601f = i2;
        this.D = false;
        if (z) {
            this.f3601f = i2 | 131072;
            this.r = true;
        }
        k0();
        return this;
    }

    public final Drawable v() {
        return this.l;
    }

    public T v0(boolean z) {
        if (this.A) {
            return (T) clone().v0(z);
        }
        this.E = z;
        this.f3601f |= 1048576;
        k0();
        return this;
    }

    public final int w() {
        return this.m;
    }

    public final com.bumptech.glide.g y() {
        return this.i;
    }

    public final Class<?> z() {
        return this.x;
    }
}
