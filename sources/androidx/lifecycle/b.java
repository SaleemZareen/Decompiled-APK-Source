package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ClassesInfoCache.java */
/* JADX INFO: loaded from: classes.dex */
class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static b f1731c = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, a> f1732a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, Boolean> f1733b = new HashMap();

    /* JADX INFO: compiled from: ClassesInfoCache.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Map<g.a, List<C0067b>> f1734a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Map<C0067b, g.a> f1735b;

        a(Map<C0067b, g.a> map) {
            this.f1735b = map;
            for (Map.Entry<C0067b, g.a> entry : map.entrySet()) {
                g.a value = entry.getValue();
                List<C0067b> arrayList = this.f1734a.get(value);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.f1734a.put(value, arrayList);
                }
                arrayList.add(entry.getKey());
            }
        }

        private static void b(List<C0067b> list, k kVar, g.a aVar, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    list.get(size).a(kVar, aVar, obj);
                }
            }
        }

        void a(k kVar, g.a aVar, Object obj) {
            b(this.f1734a.get(aVar), kVar, aVar, obj);
            b(this.f1734a.get(g.a.ON_ANY), kVar, aVar, obj);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ClassesInfoCache.java */
    static class C0067b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f1736a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Method f1737b;

        C0067b(int i, Method method) {
            this.f1736a = i;
            this.f1737b = method;
            method.setAccessible(true);
        }

        void a(k kVar, g.a aVar, Object obj) {
            try {
                int i = this.f1736a;
                if (i == 0) {
                    this.f1737b.invoke(obj, new Object[0]);
                } else if (i == 1) {
                    this.f1737b.invoke(obj, kVar);
                } else {
                    if (i != 2) {
                        return;
                    }
                    this.f1737b.invoke(obj, kVar, aVar);
                }
            } catch (IllegalAccessException e2) {
                throw new RuntimeException(e2);
            } catch (InvocationTargetException e3) {
                throw new RuntimeException("Failed to call observer method", e3.getCause());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C0067b.class != obj.getClass()) {
                return false;
            }
            C0067b c0067b = (C0067b) obj;
            return this.f1736a == c0067b.f1736a && this.f1737b.getName().equals(c0067b.f1737b.getName());
        }

        public int hashCode() {
            return (this.f1736a * 31) + this.f1737b.getName().hashCode();
        }
    }

    b() {
    }

    private a a(Class<?> cls, Method[] methodArr) {
        int i;
        a aVarC;
        Class<? super Object> superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        if (superclass != null && (aVarC = c(superclass)) != null) {
            map.putAll(aVarC.f1735b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry<C0067b, g.a> entry : c(cls2).f1735b.entrySet()) {
                e(map, entry.getKey(), entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = b(cls);
        }
        boolean z = false;
        for (Method method : methodArr) {
            r rVar = (r) method.getAnnotation(r.class);
            if (rVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!parameterTypes[0].isAssignableFrom(k.class)) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i = 1;
                }
                g.a aVarValue = rVar.value();
                if (parameterTypes.length > 1) {
                    if (!parameterTypes[1].isAssignableFrom(g.a.class)) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (aVarValue != g.a.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                e(map, new C0067b(i, method), aVarValue, cls);
                z = true;
            }
        }
        a aVar = new a(map);
        this.f1732a.put(cls, aVar);
        this.f1733b.put(cls, Boolean.valueOf(z));
        return aVar;
    }

    private Method[] b(Class<?> cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e2) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e2);
        }
    }

    private void e(Map<C0067b, g.a> map, C0067b c0067b, g.a aVar, Class<?> cls) {
        g.a aVar2 = map.get(c0067b);
        if (aVar2 == null || aVar == aVar2) {
            if (aVar2 == null) {
                map.put(c0067b, aVar);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + c0067b.f1737b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + aVar2 + ", new value " + aVar);
    }

    a c(Class<?> cls) {
        a aVar = this.f1732a.get(cls);
        return aVar != null ? aVar : a(cls, null);
    }

    boolean d(Class<?> cls) {
        Boolean bool = this.f1733b.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] methodArrB = b(cls);
        for (Method method : methodArrB) {
            if (((r) method.getAnnotation(r.class)) != null) {
                a(cls, methodArrB);
                return true;
            }
        }
        this.f1733b.put(cls, Boolean.FALSE);
        return false;
    }
}
