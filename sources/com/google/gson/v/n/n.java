package com.google.gson.v.n;

import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* JADX INFO: compiled from: TypeAdapters.java */
/* JADX INFO: loaded from: classes.dex */
public final class n {
    public static final com.google.gson.s<String> A;
    public static final com.google.gson.s<BigDecimal> B;
    public static final com.google.gson.s<BigInteger> C;
    public static final com.google.gson.t D;
    public static final com.google.gson.s<StringBuilder> E;
    public static final com.google.gson.t F;
    public static final com.google.gson.s<StringBuffer> G;
    public static final com.google.gson.t H;
    public static final com.google.gson.s<URL> I;
    public static final com.google.gson.t J;
    public static final com.google.gson.s<URI> K;
    public static final com.google.gson.t L;
    public static final com.google.gson.s<InetAddress> M;
    public static final com.google.gson.t N;
    public static final com.google.gson.s<UUID> O;
    public static final com.google.gson.t P;
    public static final com.google.gson.s<Currency> Q;
    public static final com.google.gson.t R;
    public static final com.google.gson.t S;
    public static final com.google.gson.s<Calendar> T;
    public static final com.google.gson.t U;
    public static final com.google.gson.s<Locale> V;
    public static final com.google.gson.t W;
    public static final com.google.gson.s<com.google.gson.l> X;
    public static final com.google.gson.t Y;
    public static final com.google.gson.t Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.gson.s<Class> f9708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.gson.t f9709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.gson.s<BitSet> f9710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.google.gson.t f9711d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.google.gson.s<Boolean> f9712e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.google.gson.s<Boolean> f9713f;
    public static final com.google.gson.t g;
    public static final com.google.gson.s<Number> h;
    public static final com.google.gson.t i;
    public static final com.google.gson.s<Number> j;
    public static final com.google.gson.t k;
    public static final com.google.gson.s<Number> l;
    public static final com.google.gson.t m;
    public static final com.google.gson.s<AtomicInteger> n;
    public static final com.google.gson.t o;
    public static final com.google.gson.s<AtomicBoolean> p;
    public static final com.google.gson.t q;
    public static final com.google.gson.s<AtomicIntegerArray> r;
    public static final com.google.gson.t s;
    public static final com.google.gson.s<Number> t;
    public static final com.google.gson.s<Number> u;
    public static final com.google.gson.s<Number> v;
    public static final com.google.gson.s<Number> w;
    public static final com.google.gson.t x;
    public static final com.google.gson.s<Character> y;
    public static final com.google.gson.t z;

    /* JADX INFO: compiled from: TypeAdapters.java */
    static class a extends com.google.gson.s<AtomicIntegerArray> {
        a() {
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicIntegerArray b(com.google.gson.stream.a aVar) throws IOException {
            ArrayList arrayList = new ArrayList();
            aVar.a();
            while (aVar.m()) {
                try {
                    arrayList.add(Integer.valueOf(aVar.v()));
                } catch (NumberFormatException e2) {
                    throw new JsonSyntaxException(e2);
                }
            }
            aVar.h();
            int size = arrayList.size();
            AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
            for (int i = 0; i < size; i++) {
                atomicIntegerArray.set(i, ((Integer) arrayList.get(i)).intValue());
            }
            return atomicIntegerArray;
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(com.google.gson.stream.c cVar, AtomicIntegerArray atomicIntegerArray) throws IOException {
            cVar.d();
            int length = atomicIntegerArray.length();
            for (int i = 0; i < length; i++) {
                cVar.M(atomicIntegerArray.get(i));
            }
            cVar.h();
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    static class a0 implements com.google.gson.t {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Class f9714f;
        final /* synthetic */ com.google.gson.s g;

        /* JADX INFO: Add missing generic type declarations: [T1] */
        /* JADX INFO: compiled from: TypeAdapters.java */
        class a<T1> extends com.google.gson.s<T1> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Class f9715a;

            a(Class cls) {
                this.f9715a = cls;
            }

            @Override // com.google.gson.s
            public T1 b(com.google.gson.stream.a aVar) throws IOException {
                T1 t1 = (T1) a0.this.g.b(aVar);
                if (t1 == null || this.f9715a.isInstance(t1)) {
                    return t1;
                }
                throw new JsonSyntaxException("Expected a " + this.f9715a.getName() + " but was " + t1.getClass().getName());
            }

            @Override // com.google.gson.s
            public void d(com.google.gson.stream.c cVar, T1 t1) throws IOException {
                a0.this.g.d(cVar, t1);
            }
        }

        a0(Class cls, com.google.gson.s sVar) {
            this.f9714f = cls;
            this.g = sVar;
        }

        @Override // com.google.gson.t
        public <T2> com.google.gson.s<T2> a(com.google.gson.f fVar, com.google.gson.w.a<T2> aVar) {
            Class<? super T2> clsC = aVar.c();
            if (this.f9714f.isAssignableFrom(clsC)) {
                return new a(clsC);
            }
            return null;
        }

        public String toString() {
            return "Factory[typeHierarchy=" + this.f9714f.getName() + ",adapter=" + this.g + "]";
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    static class b extends com.google.gson.s<Number> {
        b() {
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.M() == com.google.gson.stream.b.NULL) {
                aVar.E();
                return null;
            }
            try {
                return Long.valueOf(aVar.x());
            } catch (NumberFormatException e2) {
                throw new JsonSyntaxException(e2);
            }
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(com.google.gson.stream.c cVar, Number number) throws IOException {
            cVar.P(number);
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    static /* synthetic */ class b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9717a;

        static {
            int[] iArr = new int[com.google.gson.stream.b.values().length];
            f9717a = iArr;
            try {
                iArr[com.google.gson.stream.b.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9717a[com.google.gson.stream.b.BOOLEAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9717a[com.google.gson.stream.b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9717a[com.google.gson.stream.b.NULL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9717a[com.google.gson.stream.b.BEGIN_ARRAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9717a[com.google.gson.stream.b.BEGIN_OBJECT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f9717a[com.google.gson.stream.b.END_DOCUMENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f9717a[com.google.gson.stream.b.NAME.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f9717a[com.google.gson.stream.b.END_OBJECT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f9717a[com.google.gson.stream.b.END_ARRAY.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    static class c extends com.google.gson.s<Number> {
        c() {
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.M() != com.google.gson.stream.b.NULL) {
                return Float.valueOf((float) aVar.u());
            }
            aVar.E();
            return null;
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(com.google.gson.stream.c cVar, Number number) throws IOException {
            cVar.P(number);
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    static class c0 extends com.google.gson.s<Boolean> {
        c0() {
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Boolean b(com.google.gson.stream.a aVar) throws IOException {
            com.google.gson.stream.b bVarM = aVar.M();
            if (bVarM != com.google.gson.stream.b.NULL) {
                return bVarM == com.google.gson.stream.b.STRING ? Boolean.valueOf(Boolean.parseBoolean(aVar.I())) : Boolean.valueOf(aVar.s());
            }
            aVar.E();
            return null;
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(com.google.gson.stream.c cVar, Boolean bool) throws IOException {
            cVar.N(bool);
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    static class d extends com.google.gson.s<Number> {
        d() {
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.M() != com.google.gson.stream.b.NULL) {
                return Double.valueOf(aVar.u());
            }
            aVar.E();
            return null;
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(com.google.gson.stream.c cVar, Number number) throws IOException {
            cVar.P(number);
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    static class d0 extends com.google.gson.s<Boolean> {
        d0() {
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Boolean b(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.M() != com.google.gson.stream.b.NULL) {
                return Boolean.valueOf(aVar.I());
            }
            aVar.E();
            return null;
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(com.google.gson.stream.c cVar, Boolean bool) throws IOException {
            cVar.Q(bool == null ? "null" : bool.toString());
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    static class e extends com.google.gson.s<Number> {
        e() {
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(com.google.gson.stream.a aVar) throws IOException {
            com.google.gson.stream.b bVarM = aVar.M();
            int i = b0.f9717a[bVarM.ordinal()];
            if (i == 1 || i == 3) {
                return new com.google.gson.v.g(aVar.I());
            }
            if (i == 4) {
                aVar.E();
                return null;
            }
            throw new JsonSyntaxException("Expecting number, got: " + bVarM);
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(com.google.gson.stream.c cVar, Number number) throws IOException {
            cVar.P(number);
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    static class e0 extends com.google.gson.s<Number> {
        e0() {
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.M() == com.google.gson.stream.b.NULL) {
                aVar.E();
                return null;
            }
            try {
                return Byte.valueOf((byte) aVar.v());
            } catch (NumberFormatException e2) {
                throw new JsonSyntaxException(e2);
            }
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(com.google.gson.stream.c cVar, Number number) throws IOException {
            cVar.P(number);
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    static class f extends com.google.gson.s<Character> {
        f() {
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Character b(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.M() == com.google.gson.stream.b.NULL) {
                aVar.E();
                return null;
            }
            String strI = aVar.I();
            if (strI.length() == 1) {
                return Character.valueOf(strI.charAt(0));
            }
            throw new JsonSyntaxException("Expecting character, got: " + strI);
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(com.google.gson.stream.c cVar, Character ch) throws IOException {
            cVar.Q(ch == null ? null : String.valueOf(ch));
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    static class f0 extends com.google.gson.s<Number> {
        f0() {
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.M() == com.google.gson.stream.b.NULL) {
                aVar.E();
                return null;
            }
            try {
                return Short.valueOf((short) aVar.v());
            } catch (NumberFormatException e2) {
                throw new JsonSyntaxException(e2);
            }
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(com.google.gson.stream.c cVar, Number number) throws IOException {
            cVar.P(number);
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    static class g extends com.google.gson.s<String> {
        g() {
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public String b(com.google.gson.stream.a aVar) throws IOException {
            com.google.gson.stream.b bVarM = aVar.M();
            if (bVarM != com.google.gson.stream.b.NULL) {
                return bVarM == com.google.gson.stream.b.BOOLEAN ? Boolean.toString(aVar.s()) : aVar.I();
            }
            aVar.E();
            return null;
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(com.google.gson.stream.c cVar, String str) throws IOException {
            cVar.Q(str);
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    static class g0 extends com.google.gson.s<Number> {
        g0() {
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.M() == com.google.gson.stream.b.NULL) {
                aVar.E();
                return null;
            }
            try {
                return Integer.valueOf(aVar.v());
            } catch (NumberFormatException e2) {
                throw new JsonSyntaxException(e2);
            }
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(com.google.gson.stream.c cVar, Number number) throws IOException {
            cVar.P(number);
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    static class h extends com.google.gson.s<BigDecimal> {
        h() {
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public BigDecimal b(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.M() == com.google.gson.stream.b.NULL) {
                aVar.E();
                return null;
            }
            try {
                return new BigDecimal(aVar.I());
            } catch (NumberFormatException e2) {
                throw new JsonSyntaxException(e2);
            }
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(com.google.gson.stream.c cVar, BigDecimal bigDecimal) throws IOException {
            cVar.P(bigDecimal);
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    static class h0 extends com.google.gson.s<AtomicInteger> {
        h0() {
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicInteger b(com.google.gson.stream.a aVar) throws IOException {
            try {
                return new AtomicInteger(aVar.v());
            } catch (NumberFormatException e2) {
                throw new JsonSyntaxException(e2);
            }
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(com.google.gson.stream.c cVar, AtomicInteger atomicInteger) throws IOException {
            cVar.M(atomicInteger.get());
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    static class i extends com.google.gson.s<BigInteger> {
        i() {
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public BigInteger b(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.M() == com.google.gson.stream.b.NULL) {
                aVar.E();
                return null;
            }
            try {
                return new BigInteger(aVar.I());
            } catch (NumberFormatException e2) {
                throw new JsonSyntaxException(e2);
            }
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(com.google.gson.stream.c cVar, BigInteger bigInteger) throws IOException {
            cVar.P(bigInteger);
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    static class i0 extends com.google.gson.s<AtomicBoolean> {
        i0() {
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicBoolean b(com.google.gson.stream.a aVar) throws IOException {
            return new AtomicBoolean(aVar.s());
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(com.google.gson.stream.c cVar, AtomicBoolean atomicBoolean) throws IOException {
            cVar.R(atomicBoolean.get());
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    static class j extends com.google.gson.s<StringBuilder> {
        j() {
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public StringBuilder b(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.M() != com.google.gson.stream.b.NULL) {
                return new StringBuilder(aVar.I());
            }
            aVar.E();
            return null;
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(com.google.gson.stream.c cVar, StringBuilder sb) throws IOException {
            cVar.Q(sb == null ? null : sb.toString());
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    private static final class j0<T extends Enum<T>> extends com.google.gson.s<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<String, T> f9718a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map<T, String> f9719b = new HashMap();

        public j0(Class<T> cls) {
            try {
                for (T t : cls.getEnumConstants()) {
                    String strName = t.name();
                    com.google.gson.u.c cVar = (com.google.gson.u.c) cls.getField(strName).getAnnotation(com.google.gson.u.c.class);
                    if (cVar != null) {
                        strName = cVar.value();
                        for (String str : cVar.alternate()) {
                            this.f9718a.put(str, t);
                        }
                    }
                    this.f9718a.put(strName, t);
                    this.f9719b.put(t, strName);
                }
            } catch (NoSuchFieldException e2) {
                throw new AssertionError(e2);
            }
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public T b(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.M() != com.google.gson.stream.b.NULL) {
                return this.f9718a.get(aVar.I());
            }
            aVar.E();
            return null;
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(com.google.gson.stream.c cVar, T t) throws IOException {
            cVar.Q(t == null ? null : this.f9719b.get(t));
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    static class k extends com.google.gson.s<Class> {
        k() {
        }

        @Override // com.google.gson.s
        public /* bridge */ /* synthetic */ Class b(com.google.gson.stream.a aVar) throws IOException {
            e(aVar);
            throw null;
        }

        @Override // com.google.gson.s
        public /* bridge */ /* synthetic */ void d(com.google.gson.stream.c cVar, Class cls) throws IOException {
            f(cVar, cls);
            throw null;
        }

        public Class e(com.google.gson.stream.a aVar) throws IOException {
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
        }

        public void f(com.google.gson.stream.c cVar, Class cls) throws IOException {
            throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + cls.getName() + ". Forgot to register a type adapter?");
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    static class l extends com.google.gson.s<StringBuffer> {
        l() {
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public StringBuffer b(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.M() != com.google.gson.stream.b.NULL) {
                return new StringBuffer(aVar.I());
            }
            aVar.E();
            return null;
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(com.google.gson.stream.c cVar, StringBuffer stringBuffer) throws IOException {
            cVar.Q(stringBuffer == null ? null : stringBuffer.toString());
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    static class m extends com.google.gson.s<URL> {
        m() {
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public URL b(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.M() == com.google.gson.stream.b.NULL) {
                aVar.E();
                return null;
            }
            String strI = aVar.I();
            if ("null".equals(strI)) {
                return null;
            }
            return new URL(strI);
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(com.google.gson.stream.c cVar, URL url) throws IOException {
            cVar.Q(url == null ? null : url.toExternalForm());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.v.n.n$n, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TypeAdapters.java */
    static class C0292n extends com.google.gson.s<URI> {
        C0292n() {
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public URI b(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.M() == com.google.gson.stream.b.NULL) {
                aVar.E();
                return null;
            }
            try {
                String strI = aVar.I();
                if ("null".equals(strI)) {
                    return null;
                }
                return new URI(strI);
            } catch (URISyntaxException e2) {
                throw new JsonIOException(e2);
            }
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(com.google.gson.stream.c cVar, URI uri) throws IOException {
            cVar.Q(uri == null ? null : uri.toASCIIString());
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    static class o extends com.google.gson.s<InetAddress> {
        o() {
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public InetAddress b(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.M() != com.google.gson.stream.b.NULL) {
                return InetAddress.getByName(aVar.I());
            }
            aVar.E();
            return null;
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(com.google.gson.stream.c cVar, InetAddress inetAddress) throws IOException {
            cVar.Q(inetAddress == null ? null : inetAddress.getHostAddress());
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    static class p extends com.google.gson.s<UUID> {
        p() {
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public UUID b(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.M() != com.google.gson.stream.b.NULL) {
                return UUID.fromString(aVar.I());
            }
            aVar.E();
            return null;
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(com.google.gson.stream.c cVar, UUID uuid) throws IOException {
            cVar.Q(uuid == null ? null : uuid.toString());
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    static class q extends com.google.gson.s<Currency> {
        q() {
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Currency b(com.google.gson.stream.a aVar) throws IOException {
            return Currency.getInstance(aVar.I());
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(com.google.gson.stream.c cVar, Currency currency) throws IOException {
            cVar.Q(currency.getCurrencyCode());
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    static class r implements com.google.gson.t {

        /* JADX INFO: compiled from: TypeAdapters.java */
        class a extends com.google.gson.s<Timestamp> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ com.google.gson.s f9720a;

            a(r rVar, com.google.gson.s sVar) {
                this.f9720a = sVar;
            }

            @Override // com.google.gson.s
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public Timestamp b(com.google.gson.stream.a aVar) throws IOException {
                Date date = (Date) this.f9720a.b(aVar);
                if (date != null) {
                    return new Timestamp(date.getTime());
                }
                return null;
            }

            @Override // com.google.gson.s
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public void d(com.google.gson.stream.c cVar, Timestamp timestamp) throws IOException {
                this.f9720a.d(cVar, timestamp);
            }
        }

        r() {
        }

        @Override // com.google.gson.t
        public <T> com.google.gson.s<T> a(com.google.gson.f fVar, com.google.gson.w.a<T> aVar) {
            if (aVar.c() != Timestamp.class) {
                return null;
            }
            return new a(this, fVar.l(Date.class));
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    static class s extends com.google.gson.s<Calendar> {
        s() {
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Calendar b(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.M() == com.google.gson.stream.b.NULL) {
                aVar.E();
                return null;
            }
            aVar.b();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (aVar.M() != com.google.gson.stream.b.END_OBJECT) {
                String strY = aVar.y();
                int iV = aVar.v();
                if ("year".equals(strY)) {
                    i = iV;
                } else if ("month".equals(strY)) {
                    i2 = iV;
                } else if ("dayOfMonth".equals(strY)) {
                    i3 = iV;
                } else if ("hourOfDay".equals(strY)) {
                    i4 = iV;
                } else if ("minute".equals(strY)) {
                    i5 = iV;
                } else if ("second".equals(strY)) {
                    i6 = iV;
                }
            }
            aVar.i();
            return new GregorianCalendar(i, i2, i3, i4, i5, i6);
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(com.google.gson.stream.c cVar, Calendar calendar) throws IOException {
            if (calendar == null) {
                cVar.p();
                return;
            }
            cVar.f();
            cVar.n("year");
            cVar.M(calendar.get(1));
            cVar.n("month");
            cVar.M(calendar.get(2));
            cVar.n("dayOfMonth");
            cVar.M(calendar.get(5));
            cVar.n("hourOfDay");
            cVar.M(calendar.get(11));
            cVar.n("minute");
            cVar.M(calendar.get(12));
            cVar.n("second");
            cVar.M(calendar.get(13));
            cVar.i();
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    static class t extends com.google.gson.s<Locale> {
        t() {
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Locale b(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.M() == com.google.gson.stream.b.NULL) {
                aVar.E();
                return null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(aVar.I(), "_");
            String strNextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            if (strNextToken2 == null && strNextToken3 == null) {
                return new Locale(strNextToken);
            }
            return strNextToken3 == null ? new Locale(strNextToken, strNextToken2) : new Locale(strNextToken, strNextToken2, strNextToken3);
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(com.google.gson.stream.c cVar, Locale locale) throws IOException {
            cVar.Q(locale == null ? null : locale.toString());
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    static class u extends com.google.gson.s<com.google.gson.l> {
        u() {
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public com.google.gson.l b(com.google.gson.stream.a aVar) throws IOException {
            switch (b0.f9717a[aVar.M().ordinal()]) {
                case 1:
                    return new com.google.gson.o(new com.google.gson.v.g(aVar.I()));
                case 2:
                    return new com.google.gson.o(Boolean.valueOf(aVar.s()));
                case 3:
                    return new com.google.gson.o(aVar.I());
                case 4:
                    aVar.E();
                    return com.google.gson.m.f9622a;
                case 5:
                    com.google.gson.i iVar = new com.google.gson.i();
                    aVar.a();
                    while (aVar.m()) {
                        iVar.n(b(aVar));
                    }
                    aVar.h();
                    return iVar;
                case 6:
                    com.google.gson.n nVar = new com.google.gson.n();
                    aVar.b();
                    while (aVar.m()) {
                        nVar.n(aVar.y(), b(aVar));
                    }
                    aVar.i();
                    return nVar;
                default:
                    throw new IllegalArgumentException();
            }
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(com.google.gson.stream.c cVar, com.google.gson.l lVar) throws IOException {
            if (lVar == null || lVar.f()) {
                cVar.p();
                return;
            }
            if (lVar.l()) {
                com.google.gson.o oVarD = lVar.d();
                if (oVarD.B()) {
                    cVar.P(oVarD.w());
                    return;
                } else if (oVarD.z()) {
                    cVar.R(oVarD.n());
                    return;
                } else {
                    cVar.Q(oVarD.x());
                    return;
                }
            }
            if (lVar.e()) {
                cVar.d();
                Iterator<com.google.gson.l> it = lVar.b().iterator();
                while (it.hasNext()) {
                    d(cVar, it.next());
                }
                cVar.h();
                return;
            }
            if (!lVar.j()) {
                throw new IllegalArgumentException("Couldn't write " + lVar.getClass());
            }
            cVar.f();
            for (Map.Entry<String, com.google.gson.l> entry : lVar.c().o()) {
                cVar.n(entry.getKey());
                d(cVar, entry.getValue());
            }
            cVar.i();
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    static class v extends com.google.gson.s<BitSet> {
        v() {
        }

        /* JADX WARN: Code duplicated, block: B:15:0x002e  */
        @Override // com.google.gson.s
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public BitSet b(com.google.gson.stream.a aVar) throws IOException {
            BitSet bitSet = new BitSet();
            aVar.a();
            com.google.gson.stream.b bVarM = aVar.M();
            int i = 0;
            while (bVarM != com.google.gson.stream.b.END_ARRAY) {
                int i2 = b0.f9717a[bVarM.ordinal()];
                boolean zS = true;
                if (i2 != 1) {
                    if (i2 == 2) {
                        zS = aVar.s();
                    } else {
                        if (i2 != 3) {
                            throw new JsonSyntaxException("Invalid bitset value type: " + bVarM);
                        }
                        String strI = aVar.I();
                        try {
                            if (Integer.parseInt(strI) == 0) {
                                zS = false;
                            }
                        } catch (NumberFormatException unused) {
                            throw new JsonSyntaxException("Error: Expecting: bitset number value (1, 0), Found: " + strI);
                        }
                    }
                } else if (aVar.v() == 0) {
                    zS = false;
                }
                if (zS) {
                    bitSet.set(i);
                }
                i++;
                bVarM = aVar.M();
            }
            aVar.h();
            return bitSet;
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(com.google.gson.stream.c cVar, BitSet bitSet) throws IOException {
            cVar.d();
            int length = bitSet.length();
            for (int i = 0; i < length; i++) {
                cVar.M(bitSet.get(i) ? 1L : 0L);
            }
            cVar.h();
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    static class w implements com.google.gson.t {
        w() {
        }

        @Override // com.google.gson.t
        public <T> com.google.gson.s<T> a(com.google.gson.f fVar, com.google.gson.w.a<T> aVar) {
            Class<? super T> clsC = aVar.c();
            if (!Enum.class.isAssignableFrom(clsC) || clsC == Enum.class) {
                return null;
            }
            if (!clsC.isEnum()) {
                clsC = clsC.getSuperclass();
            }
            return new j0(clsC);
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    static class x implements com.google.gson.t {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Class f9721f;
        final /* synthetic */ com.google.gson.s g;

        x(Class cls, com.google.gson.s sVar) {
            this.f9721f = cls;
            this.g = sVar;
        }

        @Override // com.google.gson.t
        public <T> com.google.gson.s<T> a(com.google.gson.f fVar, com.google.gson.w.a<T> aVar) {
            if (aVar.c() == this.f9721f) {
                return this.g;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f9721f.getName() + ",adapter=" + this.g + "]";
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    static class y implements com.google.gson.t {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Class f9722f;
        final /* synthetic */ Class g;
        final /* synthetic */ com.google.gson.s h;

        y(Class cls, Class cls2, com.google.gson.s sVar) {
            this.f9722f = cls;
            this.g = cls2;
            this.h = sVar;
        }

        @Override // com.google.gson.t
        public <T> com.google.gson.s<T> a(com.google.gson.f fVar, com.google.gson.w.a<T> aVar) {
            Class<? super T> clsC = aVar.c();
            if (clsC == this.f9722f || clsC == this.g) {
                return this.h;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.g.getName() + "+" + this.f9722f.getName() + ",adapter=" + this.h + "]";
        }
    }

    /* JADX INFO: compiled from: TypeAdapters.java */
    static class z implements com.google.gson.t {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Class f9723f;
        final /* synthetic */ Class g;
        final /* synthetic */ com.google.gson.s h;

        z(Class cls, Class cls2, com.google.gson.s sVar) {
            this.f9723f = cls;
            this.g = cls2;
            this.h = sVar;
        }

        @Override // com.google.gson.t
        public <T> com.google.gson.s<T> a(com.google.gson.f fVar, com.google.gson.w.a<T> aVar) {
            Class<? super T> clsC = aVar.c();
            if (clsC == this.f9723f || clsC == this.g) {
                return this.h;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f9723f.getName() + "+" + this.g.getName() + ",adapter=" + this.h + "]";
        }
    }

    static {
        com.google.gson.s<Class> sVarA = new k().a();
        f9708a = sVarA;
        f9709b = a(Class.class, sVarA);
        com.google.gson.s<BitSet> sVarA2 = new v().a();
        f9710c = sVarA2;
        f9711d = a(BitSet.class, sVarA2);
        c0 c0Var = new c0();
        f9712e = c0Var;
        f9713f = new d0();
        g = b(Boolean.TYPE, Boolean.class, c0Var);
        e0 e0Var = new e0();
        h = e0Var;
        i = b(Byte.TYPE, Byte.class, e0Var);
        f0 f0Var = new f0();
        j = f0Var;
        k = b(Short.TYPE, Short.class, f0Var);
        g0 g0Var = new g0();
        l = g0Var;
        m = b(Integer.TYPE, Integer.class, g0Var);
        com.google.gson.s<AtomicInteger> sVarA3 = new h0().a();
        n = sVarA3;
        o = a(AtomicInteger.class, sVarA3);
        com.google.gson.s<AtomicBoolean> sVarA4 = new i0().a();
        p = sVarA4;
        q = a(AtomicBoolean.class, sVarA4);
        com.google.gson.s<AtomicIntegerArray> sVarA5 = new a().a();
        r = sVarA5;
        s = a(AtomicIntegerArray.class, sVarA5);
        t = new b();
        u = new c();
        v = new d();
        e eVar = new e();
        w = eVar;
        x = a(Number.class, eVar);
        f fVar = new f();
        y = fVar;
        z = b(Character.TYPE, Character.class, fVar);
        g gVar = new g();
        A = gVar;
        B = new h();
        C = new i();
        D = a(String.class, gVar);
        j jVar = new j();
        E = jVar;
        F = a(StringBuilder.class, jVar);
        l lVar = new l();
        G = lVar;
        H = a(StringBuffer.class, lVar);
        m mVar = new m();
        I = mVar;
        J = a(URL.class, mVar);
        C0292n c0292n = new C0292n();
        K = c0292n;
        L = a(URI.class, c0292n);
        o oVar = new o();
        M = oVar;
        N = d(InetAddress.class, oVar);
        p pVar = new p();
        O = pVar;
        P = a(UUID.class, pVar);
        com.google.gson.s<Currency> sVarA6 = new q().a();
        Q = sVarA6;
        R = a(Currency.class, sVarA6);
        S = new r();
        s sVar = new s();
        T = sVar;
        U = c(Calendar.class, GregorianCalendar.class, sVar);
        t tVar = new t();
        V = tVar;
        W = a(Locale.class, tVar);
        u uVar = new u();
        X = uVar;
        Y = d(com.google.gson.l.class, uVar);
        Z = new w();
    }

    public static <TT> com.google.gson.t a(Class<TT> cls, com.google.gson.s<TT> sVar) {
        return new x(cls, sVar);
    }

    public static <TT> com.google.gson.t b(Class<TT> cls, Class<TT> cls2, com.google.gson.s<? super TT> sVar) {
        return new y(cls, cls2, sVar);
    }

    public static <TT> com.google.gson.t c(Class<TT> cls, Class<? extends TT> cls2, com.google.gson.s<? super TT> sVar) {
        return new z(cls, cls2, sVar);
    }

    public static <T1> com.google.gson.t d(Class<T1> cls, com.google.gson.s<T1> sVar) {
        return new a0(cls, sVar);
    }
}
