package com.google.api.client.http;

import b.d.b.a.d.e0;
import java.io.IOException;
import java.io.Writer;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: HttpHeaders.java */
/* JADX INFO: loaded from: classes.dex */
public class m extends b.d.b.a.d.m {

    @b.d.b.a.d.p("Accept-Encoding")
    private List<String> h;

    @b.d.b.a.d.p("Authorization")
    private List<String> i;

    @b.d.b.a.d.p("Content-Encoding")
    private List<String> j;

    @b.d.b.a.d.p("Content-Length")
    private List<Long> k;

    @b.d.b.a.d.p("Content-Range")
    private List<String> l;

    @b.d.b.a.d.p("Content-Type")
    private List<String> m;

    @b.d.b.a.d.p("If-Modified-Since")
    private List<String> n;

    @b.d.b.a.d.p("If-Match")
    private List<String> o;

    @b.d.b.a.d.p("If-None-Match")
    private List<String> p;

    @b.d.b.a.d.p("If-Unmodified-Since")
    private List<String> q;

    @b.d.b.a.d.p("If-Range")
    private List<String> r;

    @b.d.b.a.d.p("Location")
    private List<String> s;

    @b.d.b.a.d.p("Range")
    private List<String> t;

    @b.d.b.a.d.p("User-Agent")
    private List<String> u;

    /* JADX INFO: compiled from: HttpHeaders.java */
    private static class a extends y {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final m f7766e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final b f7767f;

        a(m mVar, b bVar) {
            this.f7766e = mVar;
            this.f7767f = bVar;
        }

        @Override // com.google.api.client.http.y
        public void a(String str, String str2) {
            this.f7766e.t(str, str2, this.f7767f);
        }

        @Override // com.google.api.client.http.y
        public z b() throws IOException {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: compiled from: HttpHeaders.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final b.d.b.a.d.b f7768a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final StringBuilder f7769b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final b.d.b.a.d.h f7770c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final List<Type> f7771d;

        public b(m mVar, StringBuilder sb) {
            Class<?> cls = mVar.getClass();
            this.f7771d = Arrays.asList(cls);
            this.f7770c = b.d.b.a.d.h.g(cls, true);
            this.f7769b = sb;
            this.f7768a = new b.d.b.a.d.b(mVar);
        }

        void a() {
            this.f7768a.b();
        }
    }

    public m() {
        super(EnumSet.of(b.d.b.a.d.m.c.IGNORE_CASE));
        new ArrayList(Collections.singleton("gzip"));
    }

    private static String S(Object obj) {
        return obj instanceof Enum ? b.d.b.a.d.l.j((Enum) obj).e() : obj.toString();
    }

    private static void g(Logger logger, StringBuilder sb, StringBuilder sb2, y yVar, String str, Object obj, Writer writer) throws IOException {
        if (obj == null || b.d.b.a.d.i.c(obj)) {
            return;
        }
        String strS = S(obj);
        String str2 = (("Authorization".equalsIgnoreCase(str) || "Cookie".equalsIgnoreCase(str)) && (logger == null || !logger.isLoggable(Level.ALL))) ? "<Not Logged>" : strS;
        if (sb != null) {
            sb.append(str);
            sb.append(": ");
            sb.append(str2);
            sb.append(b.d.b.a.d.b0.f2752a);
        }
        if (sb2 != null) {
            sb2.append(" -H '");
            sb2.append(str);
            sb2.append(": ");
            sb2.append(str2);
            sb2.append("'");
        }
        if (yVar != null) {
            yVar.a(str, strS);
        }
        if (writer != null) {
            writer.write(str);
            writer.write(": ");
            writer.write(strS);
            writer.write("\r\n");
        }
    }

    private <T> List<T> l(T t) {
        if (t == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(t);
        return arrayList;
    }

    private <T> T p(List<T> list) {
        if (list == null) {
            return null;
        }
        return list.get(0);
    }

    private static Object u(Type type, List<Type> list, String str) {
        return b.d.b.a.d.i.j(b.d.b.a.d.i.k(list, type), str);
    }

    static void v(m mVar, StringBuilder sb, StringBuilder sb2, Logger logger, y yVar) throws IOException {
        w(mVar, sb, sb2, logger, yVar, null);
    }

    static void w(m mVar, StringBuilder sb, StringBuilder sb2, Logger logger, y yVar, Writer writer) throws IOException {
        HashSet hashSet = new HashSet();
        for (Map.Entry<String, Object> entry : mVar.entrySet()) {
            String key = entry.getKey();
            b.d.b.a.d.x.c(hashSet.add(key), "multiple headers of the same name (headers are case insensitive): %s", key);
            Object value = entry.getValue();
            if (value != null) {
                b.d.b.a.d.l lVarB = mVar.c().b(key);
                if (lVarB != null) {
                    key = lVarB.e();
                }
                String str = key;
                Class<?> cls = value.getClass();
                if ((value instanceof Iterable) || cls.isArray()) {
                    Iterator it = e0.l(value).iterator();
                    while (it.hasNext()) {
                        g(logger, sb, sb2, yVar, str, it.next(), writer);
                    }
                } else {
                    g(logger, sb, sb2, yVar, str, value, writer);
                }
            }
        }
        if (writer != null) {
            writer.flush();
        }
    }

    public static void y(m mVar, StringBuilder sb, Logger logger, Writer writer) throws IOException {
        w(mVar, sb, null, logger, null, writer);
    }

    public m A(String str) {
        this.h = l(str);
        return this;
    }

    public m B(String str) {
        C(l(str));
        return this;
    }

    public m C(List<String> list) {
        this.i = list;
        return this;
    }

    public m F(String str) {
        this.j = l(str);
        return this;
    }

    public m G(Long l) {
        this.k = l(l);
        return this;
    }

    public m H(String str) {
        this.l = l(str);
        return this;
    }

    public m J(String str) {
        this.m = l(str);
        return this;
    }

    public m K(String str) {
        this.o = l(str);
        return this;
    }

    public m L(String str) {
        this.n = l(str);
        return this;
    }

    public m N(String str) {
        this.p = l(str);
        return this;
    }

    public m O(String str) {
        this.r = l(str);
        return this;
    }

    public m P(String str) {
        this.q = l(str);
        return this;
    }

    public m Q(String str) {
        this.u = l(str);
        return this;
    }

    @Override // b.d.b.a.d.m, java.util.AbstractMap
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public m clone() {
        return (m) super.clone();
    }

    public final void i(m mVar) {
        try {
            b bVar = new b(this, null);
            v(mVar, null, null, null, new a(this, bVar));
            bVar.a();
        } catch (IOException e2) {
            b.d.b.a.d.d0.a(e2);
            throw null;
        }
    }

    public final void k(z zVar, StringBuilder sb) throws IOException {
        clear();
        b bVar = new b(this, sb);
        int iE = zVar.e();
        for (int i = 0; i < iE; i++) {
            t(zVar.f(i), zVar.g(i), bVar);
        }
        bVar.a();
    }

    public final String m() {
        return (String) p(this.m);
    }

    public final String q() {
        return (String) p(this.s);
    }

    public final String r() {
        return (String) p(this.t);
    }

    public final String s() {
        return (String) p(this.u);
    }

    void t(String str, String str2, b bVar) {
        List<Type> list = bVar.f7771d;
        b.d.b.a.d.h hVar = bVar.f7770c;
        b.d.b.a.d.b bVar2 = bVar.f7768a;
        StringBuilder sb = bVar.f7769b;
        if (sb != null) {
            sb.append(str + ": " + str2);
            sb.append(b.d.b.a.d.b0.f2752a);
        }
        b.d.b.a.d.l lVarB = hVar.b(str);
        if (lVarB == null) {
            ArrayList arrayList = (ArrayList) get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                e(str, arrayList);
            }
            arrayList.add(str2);
            return;
        }
        Type typeK = b.d.b.a.d.i.k(list, lVarB.d());
        if (e0.j(typeK)) {
            Class<?> clsF = e0.f(list, e0.b(typeK));
            bVar2.a(lVarB.b(), clsF, u(clsF, list, str2));
        } else {
            if (!e0.k(e0.f(list, typeK), Iterable.class)) {
                lVarB.m(this, u(typeK, list, str2));
                return;
            }
            Collection<Object> collectionG = (Collection) lVarB.g(this);
            if (collectionG == null) {
                collectionG = b.d.b.a.d.i.g(typeK);
                lVarB.m(this, collectionG);
            }
            collectionG.add(u(typeK == Object.class ? null : e0.d(typeK), list, str2));
        }
    }

    @Override // b.d.b.a.d.m
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public m e(String str, Object obj) {
        super.e(str, obj);
        return this;
    }
}
