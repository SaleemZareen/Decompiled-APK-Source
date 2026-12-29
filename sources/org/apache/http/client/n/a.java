package org.apache.http.client.n;

import java.net.InetAddress;
import java.util.Collection;
import org.apache.http.l;

/* JADX INFO: compiled from: RequestConfig.java */
/* JADX INFO: loaded from: classes2.dex */
public class a implements Cloneable {
    public static final a v = new C0358a().a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f12474f;
    private final l g;
    private final InetAddress h;
    private final boolean i;
    private final String j;
    private final boolean k;
    private final boolean l;
    private final boolean m;
    private final int n;
    private final boolean o;
    private final Collection<String> p;
    private final Collection<String> q;
    private final int r;
    private final int s;
    private final int t;
    private final boolean u;

    /* JADX INFO: renamed from: org.apache.http.client.n.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RequestConfig.java */
    public static class C0358a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f12475a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private l f12476b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private InetAddress f12477c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f12479e;
        private boolean h;
        private Collection<String> k;
        private Collection<String> l;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f12478d = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f12480f = true;
        private int i = 50;
        private boolean g = true;
        private boolean j = true;
        private int m = -1;
        private int n = -1;
        private int o = -1;
        private boolean p = true;

        C0358a() {
        }

        public a a() {
            return new a(this.f12475a, this.f12476b, this.f12477c, this.f12478d, this.f12479e, this.f12480f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p);
        }

        public C0358a b(boolean z) {
            this.j = z;
            return this;
        }

        public C0358a c(boolean z) {
            this.h = z;
            return this;
        }

        public C0358a d(int i) {
            this.n = i;
            return this;
        }

        public C0358a e(int i) {
            this.m = i;
            return this;
        }

        public C0358a f(boolean z) {
            this.p = z;
            return this;
        }

        public C0358a g(String str) {
            this.f12479e = str;
            return this;
        }

        @Deprecated
        public C0358a h(boolean z) {
            this.p = z;
            return this;
        }

        public C0358a i(boolean z) {
            this.f12475a = z;
            return this;
        }

        public C0358a j(InetAddress inetAddress) {
            this.f12477c = inetAddress;
            return this;
        }

        public C0358a k(int i) {
            this.i = i;
            return this;
        }

        public C0358a l(l lVar) {
            this.f12476b = lVar;
            return this;
        }

        public C0358a m(Collection<String> collection) {
            this.l = collection;
            return this;
        }

        public C0358a n(boolean z) {
            this.f12480f = z;
            return this;
        }

        public C0358a o(boolean z) {
            this.g = z;
            return this;
        }

        public C0358a p(int i) {
            this.o = i;
            return this;
        }

        @Deprecated
        public C0358a q(boolean z) {
            this.f12478d = z;
            return this;
        }

        public C0358a r(Collection<String> collection) {
            this.k = collection;
            return this;
        }
    }

    protected a() {
        this(false, null, null, false, null, false, false, false, 0, false, null, null, 0, 0, 0, true);
    }

    public static C0358a c(a aVar) {
        C0358a c0358a = new C0358a();
        c0358a.i(aVar.u());
        c0358a.l(aVar.k());
        c0358a.j(aVar.h());
        c0358a.q(aVar.y());
        c0358a.g(aVar.g());
        c0358a.n(aVar.v());
        c0358a.o(aVar.w());
        c0358a.c(aVar.r());
        c0358a.k(aVar.i());
        c0358a.b(aVar.q());
        c0358a.r(aVar.p());
        c0358a.m(aVar.l());
        c0358a.e(aVar.e());
        c0358a.d(aVar.d());
        c0358a.p(aVar.m());
        c0358a.h(aVar.t());
        c0358a.f(aVar.s());
        return c0358a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a clone() throws CloneNotSupportedException {
        return (a) super.clone();
    }

    public int d() {
        return this.s;
    }

    public int e() {
        return this.r;
    }

    public String g() {
        return this.j;
    }

    public InetAddress h() {
        return this.h;
    }

    public int i() {
        return this.n;
    }

    public l k() {
        return this.g;
    }

    public Collection<String> l() {
        return this.q;
    }

    public int m() {
        return this.t;
    }

    public Collection<String> p() {
        return this.p;
    }

    public boolean q() {
        return this.o;
    }

    public boolean r() {
        return this.m;
    }

    public boolean s() {
        return this.u;
    }

    @Deprecated
    public boolean t() {
        return this.u;
    }

    public String toString() {
        return "[expectContinueEnabled=" + this.f12474f + ", proxy=" + this.g + ", localAddress=" + this.h + ", cookieSpec=" + this.j + ", redirectsEnabled=" + this.k + ", relativeRedirectsAllowed=" + this.l + ", maxRedirects=" + this.n + ", circularRedirectsAllowed=" + this.m + ", authenticationEnabled=" + this.o + ", targetPreferredAuthSchemes=" + this.p + ", proxyPreferredAuthSchemes=" + this.q + ", connectionRequestTimeout=" + this.r + ", connectTimeout=" + this.s + ", socketTimeout=" + this.t + ", contentCompressionEnabled=" + this.u + "]";
    }

    public boolean u() {
        return this.f12474f;
    }

    public boolean v() {
        return this.k;
    }

    public boolean w() {
        return this.l;
    }

    @Deprecated
    public boolean y() {
        return this.i;
    }

    a(boolean z, l lVar, InetAddress inetAddress, boolean z2, String str, boolean z3, boolean z4, boolean z5, int i, boolean z6, Collection<String> collection, Collection<String> collection2, int i2, int i3, int i4, boolean z7) {
        this.f12474f = z;
        this.g = lVar;
        this.h = inetAddress;
        this.i = z2;
        this.j = str;
        this.k = z3;
        this.l = z4;
        this.m = z5;
        this.n = i;
        this.o = z6;
        this.p = collection;
        this.q = collection2;
        this.r = i2;
        this.s = i3;
        this.t = i4;
        this.u = z7;
    }
}
