package e;

import java.io.Closeable;

/* JADX INFO: compiled from: Response.java */
/* JADX INFO: loaded from: classes2.dex */
public final class i0 implements Closeable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final g0 f11438f;
    final e0 g;
    final int h;
    final String i;
    final x j;
    final y k;
    final j0 l;
    final i0 m;
    final i0 n;
    final i0 o;
    final long p;
    final long q;
    final okhttp3.internal.connection.d r;
    private volatile i s;

    i0(a aVar) {
        this.f11438f = aVar.f11439a;
        this.g = aVar.f11440b;
        this.h = aVar.f11441c;
        this.i = aVar.f11442d;
        this.j = aVar.f11443e;
        this.k = aVar.f11444f.e();
        this.l = aVar.g;
        this.m = aVar.h;
        this.n = aVar.i;
        this.o = aVar.j;
        this.p = aVar.k;
        this.q = aVar.l;
        this.r = aVar.m;
    }

    public j0 a() {
        return this.l;
    }

    public i b() {
        i iVar = this.s;
        if (iVar != null) {
            return iVar;
        }
        i iVarK = i.k(this.k);
        this.s = iVarK;
        return iVarK;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        j0 j0Var = this.l;
        if (j0Var == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed");
        }
        j0Var.close();
    }

    public int d() {
        return this.h;
    }

    public x f() {
        return this.j;
    }

    public String g(String str) {
        return h(str, null);
    }

    public String h(String str, String str2) {
        String strC = this.k.c(str);
        return strC != null ? strC : str2;
    }

    public y i() {
        return this.k;
    }

    public boolean j() {
        int i = this.h;
        return i >= 200 && i < 300;
    }

    public String k() {
        return this.i;
    }

    public a m() {
        return new a(this);
    }

    public i0 n() {
        return this.o;
    }

    public long o() {
        return this.q;
    }

    public g0 p() {
        return this.f11438f;
    }

    public long s() {
        return this.p;
    }

    public String toString() {
        return "Response{protocol=" + this.g + ", code=" + this.h + ", message=" + this.i + ", url=" + this.f11438f.i() + '}';
    }

    /* JADX INFO: compiled from: Response.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        g0 f11439a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        e0 f11440b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f11441c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        String f11442d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        x f11443e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        y.a f11444f;
        j0 g;
        i0 h;
        i0 i;
        i0 j;
        long k;
        long l;
        okhttp3.internal.connection.d m;

        public a() {
            this.f11441c = -1;
            this.f11444f = new y.a();
        }

        private void e(i0 i0Var) {
            if (i0Var.l != null) {
                throw new IllegalArgumentException("priorResponse.body != null");
            }
        }

        private void f(String str, i0 i0Var) {
            if (i0Var.l != null) {
                throw new IllegalArgumentException(str + ".body != null");
            }
            if (i0Var.m != null) {
                throw new IllegalArgumentException(str + ".networkResponse != null");
            }
            if (i0Var.n != null) {
                throw new IllegalArgumentException(str + ".cacheResponse != null");
            }
            if (i0Var.o == null) {
                return;
            }
            throw new IllegalArgumentException(str + ".priorResponse != null");
        }

        public a a(String str, String str2) {
            this.f11444f.a(str, str2);
            return this;
        }

        public a b(j0 j0Var) {
            this.g = j0Var;
            return this;
        }

        public i0 c() {
            if (this.f11439a == null) {
                throw new IllegalStateException("request == null");
            }
            if (this.f11440b == null) {
                throw new IllegalStateException("protocol == null");
            }
            if (this.f11441c >= 0) {
                if (this.f11442d != null) {
                    return new i0(this);
                }
                throw new IllegalStateException("message == null");
            }
            throw new IllegalStateException("code < 0: " + this.f11441c);
        }

        public a d(i0 i0Var) {
            if (i0Var != null) {
                f("cacheResponse", i0Var);
            }
            this.i = i0Var;
            return this;
        }

        public a g(int i) {
            this.f11441c = i;
            return this;
        }

        public a h(x xVar) {
            this.f11443e = xVar;
            return this;
        }

        public a i(String str, String str2) {
            this.f11444f.g(str, str2);
            return this;
        }

        public a j(y yVar) {
            this.f11444f = yVar.f();
            return this;
        }

        void k(okhttp3.internal.connection.d dVar) {
            this.m = dVar;
        }

        public a l(String str) {
            this.f11442d = str;
            return this;
        }

        public a m(i0 i0Var) {
            if (i0Var != null) {
                f("networkResponse", i0Var);
            }
            this.h = i0Var;
            return this;
        }

        public a n(i0 i0Var) {
            if (i0Var != null) {
                e(i0Var);
            }
            this.j = i0Var;
            return this;
        }

        public a o(e0 e0Var) {
            this.f11440b = e0Var;
            return this;
        }

        public a p(long j) {
            this.l = j;
            return this;
        }

        public a q(g0 g0Var) {
            this.f11439a = g0Var;
            return this;
        }

        public a r(long j) {
            this.k = j;
            return this;
        }

        a(i0 i0Var) {
            this.f11441c = -1;
            this.f11439a = i0Var.f11438f;
            this.f11440b = i0Var.g;
            this.f11441c = i0Var.h;
            this.f11442d = i0Var.i;
            this.f11443e = i0Var.j;
            this.f11444f = i0Var.k.f();
            this.g = i0Var.l;
            this.h = i0Var.m;
            this.i = i0Var.n;
            this.j = i0Var.o;
            this.k = i0Var.p;
            this.l = i0Var.q;
            this.m = i0Var.r;
        }
    }
}
