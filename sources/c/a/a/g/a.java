package c.a.a.g;

import c.a.a.e.g.j;
import c.a.a.e.g.k;

/* JADX INFO: compiled from: Schedulers.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final c.a.a.b.h f2934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final c.a.a.b.h f2935b;

    /* JADX INFO: renamed from: c.a.a.g.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Schedulers.java */
    static final class C0106a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c.a.a.b.h f2936a = new c.a.a.e.g.b();
    }

    /* JADX INFO: compiled from: Schedulers.java */
    static final class b implements c.a.a.d.e<c.a.a.b.h> {
        b() {
        }

        @Override // c.a.a.d.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c.a.a.b.h get() {
            return C0106a.f2936a;
        }
    }

    /* JADX INFO: compiled from: Schedulers.java */
    static final class c implements c.a.a.d.e<c.a.a.b.h> {
        c() {
        }

        @Override // c.a.a.d.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c.a.a.b.h get() {
            return d.f2937a;
        }
    }

    /* JADX INFO: compiled from: Schedulers.java */
    static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c.a.a.b.h f2937a = new c.a.a.e.g.c();
    }

    /* JADX INFO: compiled from: Schedulers.java */
    static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c.a.a.b.h f2938a = new c.a.a.e.g.d();
    }

    /* JADX INFO: compiled from: Schedulers.java */
    static final class f implements c.a.a.d.e<c.a.a.b.h> {
        f() {
        }

        @Override // c.a.a.d.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c.a.a.b.h get() {
            return e.f2938a;
        }
    }

    /* JADX INFO: compiled from: Schedulers.java */
    static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c.a.a.b.h f2939a = new j();
    }

    /* JADX INFO: compiled from: Schedulers.java */
    static final class h implements c.a.a.d.e<c.a.a.b.h> {
        h() {
        }

        @Override // c.a.a.d.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c.a.a.b.h get() {
            return g.f2939a;
        }
    }

    static {
        c.a.a.f.a.h(new h());
        c.a.a.f.a.e(new b());
        f2934a = c.a.a.f.a.f(new c());
        k.d();
        f2935b = c.a.a.f.a.g(new f());
    }

    public static c.a.a.b.h a() {
        return c.a.a.f.a.p(f2934a);
    }

    public static c.a.a.b.h b() {
        return c.a.a.f.a.q(f2935b);
    }
}
