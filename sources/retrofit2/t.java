package retrofit2;

import e.d0;
import e.h0;
import e.j0;
import e.z;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: Retrofit.java */
/* JADX INFO: loaded from: classes2.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Method, u<?>> f12932a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final e.j.a f12933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final z f12934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final List<h.a> f12935d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final List<e.a> f12936e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final boolean f12937f;

    /* JADX INFO: compiled from: Retrofit.java */
    class a implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p f12938a = p.f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object[] f12939b = new Object[0];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Class f12940c;

        a(Class cls) {
            this.f12940c = cls;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            if (method.getDeclaringClass() == Object.class) {
                return method.invoke(this, objArr);
            }
            if (objArr == null) {
                objArr = this.f12939b;
            }
            return this.f12938a.h(method) ? this.f12938a.g(method, this.f12940c, obj, objArr) : t.this.c(method).a(objArr);
        }
    }

    t(e.j.a aVar, z zVar, List<h.a> list, List<e.a> list2, Executor executor, boolean z) {
        this.f12933b = aVar;
        this.f12934c = zVar;
        this.f12935d = list;
        this.f12936e = list2;
        this.f12937f = z;
    }

    private void j(Class<?> cls) {
        if (!cls.isInterface()) {
            throw new IllegalArgumentException("API declarations must be interfaces.");
        }
        ArrayDeque arrayDeque = new ArrayDeque(1);
        arrayDeque.add(cls);
        while (!arrayDeque.isEmpty()) {
            Class<?> cls2 = (Class) arrayDeque.removeFirst();
            if (cls2.getTypeParameters().length != 0) {
                StringBuilder sb = new StringBuilder("Type parameters are unsupported on ");
                sb.append(cls2.getName());
                if (cls2 != cls) {
                    sb.append(" which is an interface of ");
                    sb.append(cls.getName());
                }
                throw new IllegalArgumentException(sb.toString());
            }
            Collections.addAll(arrayDeque, cls2.getInterfaces());
        }
        if (this.f12937f) {
            p pVarF = p.f();
            for (Method method : cls.getDeclaredMethods()) {
                if (!pVarF.h(method) && !Modifier.isStatic(method.getModifiers())) {
                    c(method);
                }
            }
        }
    }

    public e<?, ?> a(Type type, Annotation[] annotationArr) {
        return d(null, type, annotationArr);
    }

    public <T> T b(Class<T> cls) {
        j(cls);
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new a(cls));
    }

    u<?> c(Method method) {
        u<?> uVarB;
        u<?> uVar = this.f12932a.get(method);
        if (uVar != null) {
            return uVar;
        }
        synchronized (this.f12932a) {
            uVarB = this.f12932a.get(method);
            if (uVarB == null) {
                uVarB = u.b(this, method);
                this.f12932a.put(method, uVarB);
            }
        }
        return uVarB;
    }

    public e<?, ?> d(e.a aVar, Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "returnType == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int iIndexOf = this.f12936e.indexOf(aVar) + 1;
        int size = this.f12936e.size();
        for (int i = iIndexOf; i < size; i++) {
            e<?, ?> eVarA = this.f12936e.get(i).a(type, annotationArr, this);
            if (eVarA != null) {
                return eVarA;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate call adapter for ");
        sb.append(type);
        sb.append(".\n");
        if (aVar != null) {
            sb.append("  Skipped:");
            for (int i2 = 0; i2 < iIndexOf; i2++) {
                sb.append("\n   * ");
                sb.append(this.f12936e.get(i2).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.f12936e.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.f12936e.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public <T> h<T, h0> e(h.a aVar, Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "parameterAnnotations == null");
        Objects.requireNonNull(annotationArr2, "methodAnnotations == null");
        int iIndexOf = this.f12935d.indexOf(aVar) + 1;
        int size = this.f12935d.size();
        for (int i = iIndexOf; i < size; i++) {
            h<T, h0> hVar = (h<T, h0>) this.f12935d.get(i).c(type, annotationArr, annotationArr2, this);
            if (hVar != null) {
                return hVar;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate RequestBody converter for ");
        sb.append(type);
        sb.append(".\n");
        if (aVar != null) {
            sb.append("  Skipped:");
            for (int i2 = 0; i2 < iIndexOf; i2++) {
                sb.append("\n   * ");
                sb.append(this.f12935d.get(i2).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.f12935d.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.f12935d.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public <T> h<j0, T> f(h.a aVar, Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int iIndexOf = this.f12935d.indexOf(aVar) + 1;
        int size = this.f12935d.size();
        for (int i = iIndexOf; i < size; i++) {
            h<j0, T> hVar = (h<j0, T>) this.f12935d.get(i).d(type, annotationArr, this);
            if (hVar != null) {
                return hVar;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate ResponseBody converter for ");
        sb.append(type);
        sb.append(".\n");
        if (aVar != null) {
            sb.append("  Skipped:");
            for (int i2 = 0; i2 < iIndexOf; i2++) {
                sb.append("\n   * ");
                sb.append(this.f12935d.get(i2).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.f12935d.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.f12935d.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public <T> h<T, h0> g(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        return e(null, type, annotationArr, annotationArr2);
    }

    public <T> h<j0, T> h(Type type, Annotation[] annotationArr) {
        return f(null, type, annotationArr);
    }

    public <T> h<T, String> i(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int size = this.f12935d.size();
        for (int i = 0; i < size; i++) {
            h<T, String> hVar = (h<T, String>) this.f12935d.get(i).e(type, annotationArr, this);
            if (hVar != null) {
                return hVar;
            }
        }
        return c.d.f12826a;
    }

    /* JADX INFO: compiled from: Retrofit.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p f12942a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private e.j.a f12943b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private z f12944c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List<h.a> f12945d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final List<e.a> f12946e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Executor f12947f;
        private boolean g;

        b(p pVar) {
            this.f12945d = new ArrayList();
            this.f12946e = new ArrayList();
            this.f12942a = pVar;
        }

        public b a(e.a aVar) {
            List<e.a> list = this.f12946e;
            Objects.requireNonNull(aVar, "factory == null");
            list.add(aVar);
            return this;
        }

        public b b(h.a aVar) {
            List<h.a> list = this.f12945d;
            Objects.requireNonNull(aVar, "factory == null");
            list.add(aVar);
            return this;
        }

        public b c(String str) {
            Objects.requireNonNull(str, "baseUrl == null");
            d(z.l(str));
            return this;
        }

        public b d(z zVar) {
            Objects.requireNonNull(zVar, "baseUrl == null");
            List<String> listS = zVar.s();
            if (BuildConfig.FLAVOR.equals(listS.get(listS.size() - 1))) {
                this.f12944c = zVar;
                return this;
            }
            throw new IllegalArgumentException("baseUrl must end in /: " + zVar);
        }

        public t e() {
            if (this.f12944c == null) {
                throw new IllegalStateException("Base URL required.");
            }
            e.j.a d0Var = this.f12943b;
            if (d0Var == null) {
                d0Var = new d0();
            }
            e.j.a aVar = d0Var;
            Executor executorB = this.f12947f;
            if (executorB == null) {
                executorB = this.f12942a.b();
            }
            Executor executor = executorB;
            ArrayList arrayList = new ArrayList(this.f12946e);
            arrayList.addAll(this.f12942a.a(executor));
            ArrayList arrayList2 = new ArrayList(this.f12945d.size() + 1 + this.f12942a.d());
            arrayList2.add(new c());
            arrayList2.addAll(this.f12945d);
            arrayList2.addAll(this.f12942a.c());
            return new t(aVar, this.f12944c, Collections.unmodifiableList(arrayList2), Collections.unmodifiableList(arrayList), executor, this.g);
        }

        public b f(e.j.a aVar) {
            Objects.requireNonNull(aVar, "factory == null");
            this.f12943b = aVar;
            return this;
        }

        public b g(d0 d0Var) {
            Objects.requireNonNull(d0Var, "client == null");
            f(d0Var);
            return this;
        }

        public b() {
            this(p.f());
        }
    }
}
