package retrofit2;

import e.c0;
import e.h0;
import e.y;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: ParameterHandler.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class o<T> {

    /* JADX INFO: compiled from: ParameterHandler.java */
    class a extends o<Iterable<T>> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // retrofit2.o
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(retrofit2.q qVar, Iterable<T> iterable) throws IOException {
            if (iterable == null) {
                return;
            }
            Iterator<T> it = iterable.iterator();
            while (it.hasNext()) {
                o.this.a(qVar, it.next());
            }
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    class b extends o<Object> {
        b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // retrofit2.o
        void a(retrofit2.q qVar, Object obj) throws IOException {
            if (obj == null) {
                return;
            }
            int length = Array.getLength(obj);
            for (int i = 0; i < length; i++) {
                o.this.a(qVar, Array.get(obj, i));
            }
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class c<T> extends o<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f12863a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f12864b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final retrofit2.h<T, h0> f12865c;

        c(Method method, int i, retrofit2.h<T, h0> hVar) {
            this.f12863a = method;
            this.f12864b = i;
            this.f12865c = hVar;
        }

        @Override // retrofit2.o
        void a(retrofit2.q qVar, T t) {
            if (t == null) {
                throw x.o(this.f12863a, this.f12864b, "Body parameter value must not be null.", new Object[0]);
            }
            try {
                qVar.l(this.f12865c.a(t));
            } catch (IOException e2) {
                throw x.p(this.f12863a, e2, this.f12864b, "Unable to convert " + t + " to RequestBody", new Object[0]);
            }
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class d<T> extends o<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f12866a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final retrofit2.h<T, String> f12867b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f12868c;

        d(String str, retrofit2.h<T, String> hVar, boolean z) {
            Objects.requireNonNull(str, "name == null");
            this.f12866a = str;
            this.f12867b = hVar;
            this.f12868c = z;
        }

        @Override // retrofit2.o
        void a(retrofit2.q qVar, T t) throws IOException {
            String strA;
            if (t == null || (strA = this.f12867b.a(t)) == null) {
                return;
            }
            qVar.a(this.f12866a, strA, this.f12868c);
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class e<T> extends o<Map<String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f12869a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f12870b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final retrofit2.h<T, String> f12871c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f12872d;

        e(Method method, int i, retrofit2.h<T, String> hVar, boolean z) {
            this.f12869a = method;
            this.f12870b = i;
            this.f12871c = hVar;
            this.f12872d = z;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // retrofit2.o
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(retrofit2.q qVar, Map<String, T> map) throws IOException {
            if (map == null) {
                throw x.o(this.f12869a, this.f12870b, "Field map was null.", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw x.o(this.f12869a, this.f12870b, "Field map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw x.o(this.f12869a, this.f12870b, "Field map contained null value for key '" + key + "'.", new Object[0]);
                }
                String strA = this.f12871c.a(value);
                if (strA == null) {
                    throw x.o(this.f12869a, this.f12870b, "Field map value '" + value + "' converted to null by " + this.f12871c.getClass().getName() + " for key '" + key + "'.", new Object[0]);
                }
                qVar.a(key, strA, this.f12872d);
            }
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class f<T> extends o<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f12873a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final retrofit2.h<T, String> f12874b;

        f(String str, retrofit2.h<T, String> hVar) {
            Objects.requireNonNull(str, "name == null");
            this.f12873a = str;
            this.f12874b = hVar;
        }

        @Override // retrofit2.o
        void a(retrofit2.q qVar, T t) throws IOException {
            String strA;
            if (t == null || (strA = this.f12874b.a(t)) == null) {
                return;
            }
            qVar.b(this.f12873a, strA);
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class g<T> extends o<Map<String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f12875a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f12876b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final retrofit2.h<T, String> f12877c;

        g(Method method, int i, retrofit2.h<T, String> hVar) {
            this.f12875a = method;
            this.f12876b = i;
            this.f12877c = hVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // retrofit2.o
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(retrofit2.q qVar, Map<String, T> map) throws IOException {
            if (map == null) {
                throw x.o(this.f12875a, this.f12876b, "Header map was null.", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw x.o(this.f12875a, this.f12876b, "Header map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw x.o(this.f12875a, this.f12876b, "Header map contained null value for key '" + key + "'.", new Object[0]);
                }
                qVar.b(key, this.f12877c.a(value));
            }
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class h extends o<y> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f12878a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f12879b;

        h(Method method, int i) {
            this.f12878a = method;
            this.f12879b = i;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // retrofit2.o
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(retrofit2.q qVar, y yVar) {
            if (yVar == null) {
                throw x.o(this.f12878a, this.f12879b, "Headers parameter must not be null.", new Object[0]);
            }
            qVar.c(yVar);
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class i<T> extends o<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f12880a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f12881b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final y f12882c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final retrofit2.h<T, h0> f12883d;

        i(Method method, int i, y yVar, retrofit2.h<T, h0> hVar) {
            this.f12880a = method;
            this.f12881b = i;
            this.f12882c = yVar;
            this.f12883d = hVar;
        }

        @Override // retrofit2.o
        void a(retrofit2.q qVar, T t) {
            if (t == null) {
                return;
            }
            try {
                qVar.d(this.f12882c, this.f12883d.a(t));
            } catch (IOException e2) {
                throw x.o(this.f12880a, this.f12881b, "Unable to convert " + t + " to RequestBody", e2);
            }
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class j<T> extends o<Map<String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f12884a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f12885b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final retrofit2.h<T, h0> f12886c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f12887d;

        j(Method method, int i, retrofit2.h<T, h0> hVar, String str) {
            this.f12884a = method;
            this.f12885b = i;
            this.f12886c = hVar;
            this.f12887d = str;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // retrofit2.o
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(retrofit2.q qVar, Map<String, T> map) throws IOException {
            if (map == null) {
                throw x.o(this.f12884a, this.f12885b, "Part map was null.", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw x.o(this.f12884a, this.f12885b, "Part map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw x.o(this.f12884a, this.f12885b, "Part map contained null value for key '" + key + "'.", new Object[0]);
                }
                qVar.d(y.g("Content-Disposition", "form-data; name=\"" + key + "\"", "Content-Transfer-Encoding", this.f12887d), this.f12886c.a(value));
            }
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class k<T> extends o<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f12888a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f12889b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f12890c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final retrofit2.h<T, String> f12891d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f12892e;

        k(Method method, int i, String str, retrofit2.h<T, String> hVar, boolean z) {
            this.f12888a = method;
            this.f12889b = i;
            Objects.requireNonNull(str, "name == null");
            this.f12890c = str;
            this.f12891d = hVar;
            this.f12892e = z;
        }

        @Override // retrofit2.o
        void a(retrofit2.q qVar, T t) throws IOException {
            if (t != null) {
                qVar.f(this.f12890c, this.f12891d.a(t), this.f12892e);
                return;
            }
            throw x.o(this.f12888a, this.f12889b, "Path parameter \"" + this.f12890c + "\" value must not be null.", new Object[0]);
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class l<T> extends o<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f12893a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final retrofit2.h<T, String> f12894b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f12895c;

        l(String str, retrofit2.h<T, String> hVar, boolean z) {
            Objects.requireNonNull(str, "name == null");
            this.f12893a = str;
            this.f12894b = hVar;
            this.f12895c = z;
        }

        @Override // retrofit2.o
        void a(retrofit2.q qVar, T t) throws IOException {
            String strA;
            if (t == null || (strA = this.f12894b.a(t)) == null) {
                return;
            }
            qVar.g(this.f12893a, strA, this.f12895c);
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class m<T> extends o<Map<String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f12896a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f12897b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final retrofit2.h<T, String> f12898c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f12899d;

        m(Method method, int i, retrofit2.h<T, String> hVar, boolean z) {
            this.f12896a = method;
            this.f12897b = i;
            this.f12898c = hVar;
            this.f12899d = z;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // retrofit2.o
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(retrofit2.q qVar, Map<String, T> map) throws IOException {
            if (map == null) {
                throw x.o(this.f12896a, this.f12897b, "Query map was null", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw x.o(this.f12896a, this.f12897b, "Query map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw x.o(this.f12896a, this.f12897b, "Query map contained null value for key '" + key + "'.", new Object[0]);
                }
                String strA = this.f12898c.a(value);
                if (strA == null) {
                    throw x.o(this.f12896a, this.f12897b, "Query map value '" + value + "' converted to null by " + this.f12898c.getClass().getName() + " for key '" + key + "'.", new Object[0]);
                }
                qVar.g(key, strA, this.f12899d);
            }
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class n<T> extends o<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final retrofit2.h<T, String> f12900a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f12901b;

        n(retrofit2.h<T, String> hVar, boolean z) {
            this.f12900a = hVar;
            this.f12901b = z;
        }

        @Override // retrofit2.o
        void a(retrofit2.q qVar, T t) throws IOException {
            if (t == null) {
                return;
            }
            qVar.g(this.f12900a.a(t), null, this.f12901b);
        }
    }

    /* JADX INFO: renamed from: retrofit2.o$o, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class C0364o extends o<c0.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C0364o f12902a = new C0364o();

        private C0364o() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // retrofit2.o
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(retrofit2.q qVar, c0.b bVar) {
            if (bVar != null) {
                qVar.e(bVar);
            }
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class p extends o<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f12903a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f12904b;

        p(Method method, int i) {
            this.f12903a = method;
            this.f12904b = i;
        }

        @Override // retrofit2.o
        void a(retrofit2.q qVar, Object obj) {
            if (obj == null) {
                throw x.o(this.f12903a, this.f12904b, "@Url parameter is null.", new Object[0]);
            }
            qVar.m(obj);
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class q<T> extends o<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Class<T> f12905a;

        q(Class<T> cls) {
            this.f12905a = cls;
        }

        @Override // retrofit2.o
        void a(retrofit2.q qVar, T t) {
            qVar.h(this.f12905a, t);
        }
    }

    o() {
    }

    abstract void a(retrofit2.q qVar, T t) throws IOException;

    final o<Object> b() {
        return new b();
    }

    final o<Iterable<T>> c() {
        return new a();
    }
}
