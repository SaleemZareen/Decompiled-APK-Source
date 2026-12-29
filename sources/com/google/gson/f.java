package com.google.gson;

import com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: compiled from: Gson.java */
/* JADX INFO: loaded from: classes.dex */
public final class f {
    private static final com.google.gson.w.a<?> m = com.google.gson.w.a.a(Object.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ThreadLocal<Map<com.google.gson.w.a<?>, C0286f<?>>> f9606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<com.google.gson.w.a<?>, s<?>> f9607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.gson.v.c f9608c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.gson.v.n.d f9609d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final List<t> f9610e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final boolean f9611f;
    final boolean g;
    final boolean h;
    final boolean i;
    final boolean j;
    final List<t> k;
    final List<t> l;

    /* JADX INFO: compiled from: Gson.java */
    class a extends s<Number> {
        a(f fVar) {
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Double b(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.M() != com.google.gson.stream.b.NULL) {
                return Double.valueOf(aVar.u());
            }
            aVar.E();
            return null;
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(com.google.gson.stream.c cVar, Number number) throws IOException {
            if (number == null) {
                cVar.p();
            } else {
                f.d(number.doubleValue());
                cVar.P(number);
            }
        }
    }

    /* JADX INFO: compiled from: Gson.java */
    class b extends s<Number> {
        b(f fVar) {
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Float b(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.M() != com.google.gson.stream.b.NULL) {
                return Float.valueOf((float) aVar.u());
            }
            aVar.E();
            return null;
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(com.google.gson.stream.c cVar, Number number) throws IOException {
            if (number == null) {
                cVar.p();
            } else {
                f.d(number.floatValue());
                cVar.P(number);
            }
        }
    }

    /* JADX INFO: compiled from: Gson.java */
    static class c extends s<Number> {
        c() {
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.M() != com.google.gson.stream.b.NULL) {
                return Long.valueOf(aVar.x());
            }
            aVar.E();
            return null;
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(com.google.gson.stream.c cVar, Number number) throws IOException {
            if (number == null) {
                cVar.p();
            } else {
                cVar.Q(number.toString());
            }
        }
    }

    /* JADX INFO: compiled from: Gson.java */
    static class d extends s<AtomicLong> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s f9612a;

        d(s sVar) {
            this.f9612a = sVar;
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicLong b(com.google.gson.stream.a aVar) throws IOException {
            return new AtomicLong(((Number) this.f9612a.b(aVar)).longValue());
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(com.google.gson.stream.c cVar, AtomicLong atomicLong) throws IOException {
            this.f9612a.d(cVar, Long.valueOf(atomicLong.get()));
        }
    }

    /* JADX INFO: compiled from: Gson.java */
    static class e extends s<AtomicLongArray> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s f9613a;

        e(s sVar) {
            this.f9613a = sVar;
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicLongArray b(com.google.gson.stream.a aVar) throws IOException {
            ArrayList arrayList = new ArrayList();
            aVar.a();
            while (aVar.m()) {
                arrayList.add(Long.valueOf(((Number) this.f9613a.b(aVar)).longValue()));
            }
            aVar.h();
            int size = arrayList.size();
            AtomicLongArray atomicLongArray = new AtomicLongArray(size);
            for (int i = 0; i < size; i++) {
                atomicLongArray.set(i, ((Long) arrayList.get(i)).longValue());
            }
            return atomicLongArray;
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(com.google.gson.stream.c cVar, AtomicLongArray atomicLongArray) throws IOException {
            cVar.d();
            int length = atomicLongArray.length();
            for (int i = 0; i < length; i++) {
                this.f9613a.d(cVar, Long.valueOf(atomicLongArray.get(i)));
            }
            cVar.h();
        }
    }

    /* JADX INFO: renamed from: com.google.gson.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Gson.java */
    static class C0286f<T> extends s<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private s<T> f9614a;

        C0286f() {
        }

        @Override // com.google.gson.s
        public T b(com.google.gson.stream.a aVar) throws IOException {
            s<T> sVar = this.f9614a;
            if (sVar != null) {
                return sVar.b(aVar);
            }
            throw new IllegalStateException();
        }

        @Override // com.google.gson.s
        public void d(com.google.gson.stream.c cVar, T t) throws IOException {
            s<T> sVar = this.f9614a;
            if (sVar == null) {
                throw new IllegalStateException();
            }
            sVar.d(cVar, t);
        }

        public void e(s<T> sVar) {
            if (this.f9614a != null) {
                throw new AssertionError();
            }
            this.f9614a = sVar;
        }
    }

    public f() {
        this(com.google.gson.v.d.l, com.google.gson.d.f9605f, Collections.emptyMap(), false, false, false, true, false, false, false, r.f9626f, null, 2, 2, Collections.emptyList(), Collections.emptyList(), Collections.emptyList());
    }

    private static void a(Object obj, com.google.gson.stream.a aVar) {
        if (obj != null) {
            try {
                if (aVar.M() == com.google.gson.stream.b.END_DOCUMENT) {
                } else {
                    throw new JsonIOException("JSON document was not fully consumed.");
                }
            } catch (MalformedJsonException e2) {
                throw new JsonSyntaxException(e2);
            } catch (IOException e3) {
                throw new JsonIOException(e3);
            }
        }
    }

    private static s<AtomicLong> b(s<Number> sVar) {
        return new d(sVar).a();
    }

    private static s<AtomicLongArray> c(s<Number> sVar) {
        return new e(sVar).a();
    }

    static void d(double d2) {
        if (Double.isNaN(d2) || Double.isInfinite(d2)) {
            throw new IllegalArgumentException(d2 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    private s<Number> e(boolean z) {
        return z ? com.google.gson.v.n.n.v : new a(this);
    }

    private s<Number> f(boolean z) {
        return z ? com.google.gson.v.n.n.u : new b(this);
    }

    private static s<Number> n(r rVar) {
        return rVar == r.f9626f ? com.google.gson.v.n.n.t : new c();
    }

    public <T> T g(com.google.gson.stream.a aVar, Type type) throws JsonSyntaxException, JsonIOException {
        boolean zN = aVar.n();
        boolean z = true;
        aVar.S(true);
        try {
            try {
                try {
                    aVar.M();
                    z = false;
                    T tB = k(com.google.gson.w.a.b(type)).b(aVar);
                    aVar.S(zN);
                    return tB;
                } catch (IOException e2) {
                    throw new JsonSyntaxException(e2);
                } catch (IllegalStateException e3) {
                    throw new JsonSyntaxException(e3);
                }
            } catch (EOFException e4) {
                if (!z) {
                    throw new JsonSyntaxException(e4);
                }
                aVar.S(zN);
                return null;
            } catch (AssertionError e5) {
                throw new AssertionError("AssertionError (GSON 2.8.5): " + e5.getMessage(), e5);
            }
        } catch (Throwable th) {
            aVar.S(zN);
            throw th;
        }
    }

    public <T> T h(Reader reader, Type type) throws JsonSyntaxException, JsonIOException {
        com.google.gson.stream.a aVarO = o(reader);
        T t = (T) g(aVarO, type);
        a(t, aVarO);
        return t;
    }

    public <T> T i(String str, Class<T> cls) throws JsonSyntaxException {
        return (T) com.google.gson.v.k.c(cls).cast(j(str, cls));
    }

    public <T> T j(String str, Type type) throws JsonSyntaxException {
        if (str == null) {
            return null;
        }
        return (T) h(new StringReader(str), type);
    }

    public <T> s<T> k(com.google.gson.w.a<T> aVar) {
        s<T> sVar = (s) this.f9607b.get(aVar == null ? m : aVar);
        if (sVar != null) {
            return sVar;
        }
        Map<com.google.gson.w.a<?>, C0286f<?>> map = this.f9606a.get();
        boolean z = false;
        if (map == null) {
            map = new HashMap<>();
            this.f9606a.set(map);
            z = true;
        }
        C0286f<?> c0286f = map.get(aVar);
        if (c0286f != null) {
            return c0286f;
        }
        try {
            C0286f<?> c0286f2 = new C0286f<>();
            map.put(aVar, c0286f2);
            Iterator<t> it = this.f9610e.iterator();
            while (it.hasNext()) {
                s<T> sVarA = it.next().a(this, aVar);
                if (sVarA != null) {
                    c0286f2.e(sVarA);
                    this.f9607b.put(aVar, sVarA);
                    map.remove(aVar);
                    if (z) {
                        this.f9606a.remove();
                    }
                    return sVarA;
                }
            }
            throw new IllegalArgumentException("GSON (2.8.5) cannot handle " + aVar);
        } catch (Throwable th) {
            map.remove(aVar);
            if (z) {
                this.f9606a.remove();
            }
            throw th;
        }
    }

    public <T> s<T> l(Class<T> cls) {
        return k(com.google.gson.w.a.a(cls));
    }

    public <T> s<T> m(t tVar, com.google.gson.w.a<T> aVar) {
        if (!this.f9610e.contains(tVar)) {
            tVar = this.f9609d;
        }
        boolean z = false;
        for (t tVar2 : this.f9610e) {
            if (z) {
                s<T> sVarA = tVar2.a(this, aVar);
                if (sVarA != null) {
                    return sVarA;
                }
            } else if (tVar2 == tVar) {
                z = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + aVar);
    }

    public com.google.gson.stream.a o(Reader reader) {
        com.google.gson.stream.a aVar = new com.google.gson.stream.a(reader);
        aVar.S(this.j);
        return aVar;
    }

    public com.google.gson.stream.c p(Writer writer) throws IOException {
        if (this.g) {
            writer.write(")]}'\n");
        }
        com.google.gson.stream.c cVar = new com.google.gson.stream.c(writer);
        if (this.i) {
            cVar.D("  ");
        }
        cVar.F(this.f9611f);
        return cVar;
    }

    public String q(l lVar) {
        StringWriter stringWriter = new StringWriter();
        u(lVar, stringWriter);
        return stringWriter.toString();
    }

    public String r(Object obj) {
        return obj == null ? q(m.f9622a) : s(obj, obj.getClass());
    }

    public String s(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        w(obj, type, stringWriter);
        return stringWriter.toString();
    }

    public void t(l lVar, com.google.gson.stream.c cVar) throws JsonIOException {
        boolean zM = cVar.m();
        cVar.E(true);
        boolean zK = cVar.k();
        cVar.y(this.h);
        boolean zJ = cVar.j();
        cVar.F(this.f9611f);
        try {
            try {
                com.google.gson.v.l.b(lVar, cVar);
                cVar.E(zM);
                cVar.y(zK);
                cVar.F(zJ);
            } catch (IOException e2) {
                throw new JsonIOException(e2);
            } catch (AssertionError e3) {
                throw new AssertionError("AssertionError (GSON 2.8.5): " + e3.getMessage(), e3);
            }
        } catch (Throwable th) {
            cVar.E(zM);
            cVar.y(zK);
            cVar.F(zJ);
            throw th;
        }
    }

    public String toString() {
        return "{serializeNulls:" + this.f9611f + ",factories:" + this.f9610e + ",instanceCreators:" + this.f9608c + "}";
    }

    public void u(l lVar, Appendable appendable) throws JsonIOException {
        try {
            t(lVar, p(com.google.gson.v.l.c(appendable)));
        } catch (IOException e2) {
            throw new JsonIOException(e2);
        }
    }

    public void v(Object obj, Type type, com.google.gson.stream.c cVar) throws JsonIOException {
        s sVarK = k(com.google.gson.w.a.b(type));
        boolean zM = cVar.m();
        cVar.E(true);
        boolean zK = cVar.k();
        cVar.y(this.h);
        boolean zJ = cVar.j();
        cVar.F(this.f9611f);
        try {
            try {
                sVarK.d(cVar, obj);
                cVar.E(zM);
                cVar.y(zK);
                cVar.F(zJ);
            } catch (IOException e2) {
                throw new JsonIOException(e2);
            } catch (AssertionError e3) {
                throw new AssertionError("AssertionError (GSON 2.8.5): " + e3.getMessage(), e3);
            }
        } catch (Throwable th) {
            cVar.E(zM);
            cVar.y(zK);
            cVar.F(zJ);
            throw th;
        }
    }

    public void w(Object obj, Type type, Appendable appendable) throws JsonIOException {
        try {
            v(obj, type, p(com.google.gson.v.l.c(appendable)));
        } catch (IOException e2) {
            throw new JsonIOException(e2);
        }
    }

    f(com.google.gson.v.d dVar, com.google.gson.e eVar, Map<Type, h<?>> map, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, r rVar, String str, int i, int i2, List<t> list, List<t> list2, List<t> list3) {
        this.f9606a = new ThreadLocal<>();
        this.f9607b = new ConcurrentHashMap();
        com.google.gson.v.c cVar = new com.google.gson.v.c(map);
        this.f9608c = cVar;
        this.f9611f = z;
        this.g = z3;
        this.h = z4;
        this.i = z5;
        this.j = z6;
        this.k = list;
        this.l = list2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(com.google.gson.v.n.n.Y);
        arrayList.add(com.google.gson.v.n.h.f9683b);
        arrayList.add(dVar);
        arrayList.addAll(list3);
        arrayList.add(com.google.gson.v.n.n.D);
        arrayList.add(com.google.gson.v.n.n.m);
        arrayList.add(com.google.gson.v.n.n.g);
        arrayList.add(com.google.gson.v.n.n.i);
        arrayList.add(com.google.gson.v.n.n.k);
        s<Number> sVarN = n(rVar);
        arrayList.add(com.google.gson.v.n.n.b(Long.TYPE, Long.class, sVarN));
        arrayList.add(com.google.gson.v.n.n.b(Double.TYPE, Double.class, e(z7)));
        arrayList.add(com.google.gson.v.n.n.b(Float.TYPE, Float.class, f(z7)));
        arrayList.add(com.google.gson.v.n.n.x);
        arrayList.add(com.google.gson.v.n.n.o);
        arrayList.add(com.google.gson.v.n.n.q);
        arrayList.add(com.google.gson.v.n.n.a(AtomicLong.class, b(sVarN)));
        arrayList.add(com.google.gson.v.n.n.a(AtomicLongArray.class, c(sVarN)));
        arrayList.add(com.google.gson.v.n.n.s);
        arrayList.add(com.google.gson.v.n.n.z);
        arrayList.add(com.google.gson.v.n.n.F);
        arrayList.add(com.google.gson.v.n.n.H);
        arrayList.add(com.google.gson.v.n.n.a(BigDecimal.class, com.google.gson.v.n.n.B));
        arrayList.add(com.google.gson.v.n.n.a(BigInteger.class, com.google.gson.v.n.n.C));
        arrayList.add(com.google.gson.v.n.n.J);
        arrayList.add(com.google.gson.v.n.n.L);
        arrayList.add(com.google.gson.v.n.n.P);
        arrayList.add(com.google.gson.v.n.n.R);
        arrayList.add(com.google.gson.v.n.n.W);
        arrayList.add(com.google.gson.v.n.n.N);
        arrayList.add(com.google.gson.v.n.n.f9711d);
        arrayList.add(com.google.gson.v.n.c.f9675b);
        arrayList.add(com.google.gson.v.n.n.U);
        arrayList.add(com.google.gson.v.n.k.f9697b);
        arrayList.add(com.google.gson.v.n.j.f9695b);
        arrayList.add(com.google.gson.v.n.n.S);
        arrayList.add(com.google.gson.v.n.a.f9669c);
        arrayList.add(com.google.gson.v.n.n.f9709b);
        arrayList.add(new com.google.gson.v.n.b(cVar));
        arrayList.add(new com.google.gson.v.n.g(cVar, z2));
        com.google.gson.v.n.d dVar2 = new com.google.gson.v.n.d(cVar);
        this.f9609d = dVar2;
        arrayList.add(dVar2);
        arrayList.add(com.google.gson.v.n.n.Z);
        arrayList.add(new com.google.gson.v.n.i(cVar, eVar, dVar, dVar2));
        this.f9610e = Collections.unmodifiableList(arrayList);
    }
}
