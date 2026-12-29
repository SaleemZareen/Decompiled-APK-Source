package e;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: Request.java */
/* JADX INFO: loaded from: classes2.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final z f11408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f11409b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final y f11410c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final h0 f11411d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Map<Class<?>, Object> f11412e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile i f11413f;

    g0(a aVar) {
        this.f11408a = aVar.f11414a;
        this.f11409b = aVar.f11415b;
        this.f11410c = aVar.f11416c.e();
        this.f11411d = aVar.f11417d;
        this.f11412e = e.m0.e.u(aVar.f11418e);
    }

    public h0 a() {
        return this.f11411d;
    }

    public i b() {
        i iVar = this.f11413f;
        if (iVar != null) {
            return iVar;
        }
        i iVarK = i.k(this.f11410c);
        this.f11413f = iVarK;
        return iVarK;
    }

    public String c(String str) {
        return this.f11410c.c(str);
    }

    public y d() {
        return this.f11410c;
    }

    public boolean e() {
        return this.f11408a.n();
    }

    public String f() {
        return this.f11409b;
    }

    public a g() {
        return new a(this);
    }

    public <T> T h(Class<? extends T> cls) {
        return cls.cast(this.f11412e.get(cls));
    }

    public z i() {
        return this.f11408a;
    }

    public String toString() {
        return "Request{method=" + this.f11409b + ", url=" + this.f11408a + ", tags=" + this.f11412e + '}';
    }

    /* JADX INFO: compiled from: Request.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        z f11414a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f11415b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        y.a f11416c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        h0 f11417d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Map<Class<?>, Object> f11418e;

        public a() {
            this.f11418e = Collections.emptyMap();
            this.f11415b = "GET";
            this.f11416c = new y.a();
        }

        public g0 a() {
            if (this.f11414a != null) {
                return new g0(this);
            }
            throw new IllegalStateException("url == null");
        }

        public a b(String str, String str2) {
            this.f11416c.g(str, str2);
            return this;
        }

        public a c(y yVar) {
            this.f11416c = yVar.f();
            return this;
        }

        public a d(String str, h0 h0Var) {
            Objects.requireNonNull(str, "method == null");
            if (str.length() == 0) {
                throw new IllegalArgumentException("method.length() == 0");
            }
            if (h0Var != null && !e.m0.h.f.b(str)) {
                throw new IllegalArgumentException("method " + str + " must not have a request body.");
            }
            if (h0Var != null || !e.m0.h.f.e(str)) {
                this.f11415b = str;
                this.f11417d = h0Var;
                return this;
            }
            throw new IllegalArgumentException("method " + str + " must have a request body.");
        }

        public a e(String str) {
            this.f11416c.f(str);
            return this;
        }

        public <T> a f(Class<? super T> cls, T t) {
            Objects.requireNonNull(cls, "type == null");
            if (t == null) {
                this.f11418e.remove(cls);
            } else {
                if (this.f11418e.isEmpty()) {
                    this.f11418e = new LinkedHashMap();
                }
                this.f11418e.put(cls, cls.cast(t));
            }
            return this;
        }

        public a g(z zVar) {
            Objects.requireNonNull(zVar, "url == null");
            this.f11414a = zVar;
            return this;
        }

        a(g0 g0Var) {
            Map<Class<?>, Object> linkedHashMap;
            this.f11418e = Collections.emptyMap();
            this.f11414a = g0Var.f11408a;
            this.f11415b = g0Var.f11409b;
            this.f11417d = g0Var.f11411d;
            if (g0Var.f11412e.isEmpty()) {
                linkedHashMap = Collections.emptyMap();
            } else {
                linkedHashMap = new LinkedHashMap<>(g0Var.f11412e);
            }
            this.f11418e = linkedHashMap;
            this.f11416c = g0Var.f11410c.f();
        }
    }
}
