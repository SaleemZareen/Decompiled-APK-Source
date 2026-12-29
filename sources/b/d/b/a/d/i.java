package b.d.b.a.d;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: Data.java */
/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Boolean f2775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f2776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Character f2777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Byte f2778d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Short f2779e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Integer f2780f;
    public static final Float g;
    public static final Long h;
    public static final Double i;
    public static final BigInteger j;
    public static final BigDecimal k;
    public static final k l;
    private static final ConcurrentHashMap<Class<?>, Object> m;

    static {
        Boolean bool = new Boolean(true);
        f2775a = bool;
        String str = new String();
        f2776b = str;
        Character ch = new Character((char) 0);
        f2777c = ch;
        Byte b2 = new Byte((byte) 0);
        f2778d = b2;
        Short sh = new Short((short) 0);
        f2779e = sh;
        Integer num = new Integer(0);
        f2780f = num;
        Float f2 = new Float(0.0f);
        g = f2;
        Long l2 = new Long(0L);
        h = l2;
        Double d2 = new Double(0.0d);
        i = d2;
        BigInteger bigInteger = new BigInteger("0");
        j = bigInteger;
        BigDecimal bigDecimal = new BigDecimal("0");
        k = bigDecimal;
        k kVar = new k(0L);
        l = kVar;
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap = new ConcurrentHashMap<>();
        m = concurrentHashMap;
        concurrentHashMap.put(Boolean.class, bool);
        concurrentHashMap.put(String.class, str);
        concurrentHashMap.put(Character.class, ch);
        concurrentHashMap.put(Byte.class, b2);
        concurrentHashMap.put(Short.class, sh);
        concurrentHashMap.put(Integer.class, num);
        concurrentHashMap.put(Float.class, f2);
        concurrentHashMap.put(Long.class, l2);
        concurrentHashMap.put(Double.class, d2);
        concurrentHashMap.put(BigInteger.class, bigInteger);
        concurrentHashMap.put(BigDecimal.class, bigDecimal);
        concurrentHashMap.put(k.class, kVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T a(T t) {
        T t2;
        if (t == 0 || d(t.getClass())) {
            return t;
        }
        if (t instanceof m) {
            return (T) ((m) t).clone();
        }
        Class<?> cls = t.getClass();
        if (cls.isArray()) {
            t2 = (T) Array.newInstance(cls.getComponentType(), Array.getLength(t));
        } else if (t instanceof a) {
            t2 = (T) ((a) t).clone();
        } else {
            if ("java.util.Arrays$ArrayList".equals(cls.getName())) {
                Object[] array = ((List) t).toArray();
                b(array, array);
                return (T) Arrays.asList(array);
            }
            t2 = (T) e0.m(cls);
        }
        b(t, t2);
        return t2;
    }

    public static void b(Object obj, Object obj2) {
        Class<?> cls = obj.getClass();
        int i2 = 0;
        x.a(cls == obj2.getClass());
        if (cls.isArray()) {
            x.a(Array.getLength(obj) == Array.getLength(obj2));
            Iterator it = e0.l(obj).iterator();
            while (it.hasNext()) {
                Array.set(obj2, i2, a(it.next()));
                i2++;
            }
            return;
        }
        if (Collection.class.isAssignableFrom(cls)) {
            Collection collection = (Collection) obj;
            if (ArrayList.class.isAssignableFrom(cls)) {
                ((ArrayList) obj2).ensureCapacity(collection.size());
            }
            Collection collection2 = (Collection) obj2;
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                collection2.add(a(it2.next()));
            }
            return;
        }
        boolean zIsAssignableFrom = m.class.isAssignableFrom(cls);
        if (zIsAssignableFrom || !Map.class.isAssignableFrom(cls)) {
            h hVarF = zIsAssignableFrom ? ((m) obj).g : h.f(cls);
            Iterator<String> it3 = hVarF.f2774d.iterator();
            while (it3.hasNext()) {
                l lVarB = hVarF.b(it3.next());
                if (!lVarB.h() && (!zIsAssignableFrom || !lVarB.i())) {
                    Object objG = lVarB.g(obj);
                    if (objG != null) {
                        lVarB.m(obj2, a(objG));
                    }
                }
            }
            return;
        }
        if (!a.class.isAssignableFrom(cls)) {
            Map map = (Map) obj2;
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                map.put(entry.getKey(), a(entry.getValue()));
            }
            return;
        }
        a aVar = (a) obj2;
        a aVar2 = (a) obj;
        int size = aVar2.size();
        while (i2 < size) {
            aVar.m(i2, a(aVar2.i(i2)));
            i2++;
        }
    }

    public static boolean c(Object obj) {
        return obj != null && obj == m.get(obj.getClass());
    }

    public static boolean d(Type type) {
        if (type instanceof WildcardType) {
            type = e0.c((WildcardType) type);
        }
        if (!(type instanceof Class)) {
            return false;
        }
        Class cls = (Class) type;
        return cls.isPrimitive() || cls == Character.class || cls == String.class || cls == Integer.class || cls == Long.class || cls == Short.class || cls == Byte.class || cls == Float.class || cls == Double.class || cls == BigInteger.class || cls == BigDecimal.class || cls == k.class || cls == Boolean.class;
    }

    public static boolean e(Object obj) {
        return obj == null || d(obj.getClass());
    }

    public static Map<String, Object> f(Object obj) {
        if (obj == null || c(obj)) {
            return Collections.emptyMap();
        }
        return obj instanceof Map ? (Map) obj : new j(obj, false);
    }

    public static Collection<Object> g(Type type) {
        if (type instanceof WildcardType) {
            type = e0.c((WildcardType) type);
        }
        if (type instanceof ParameterizedType) {
            type = ((ParameterizedType) type).getRawType();
        }
        Class cls = type instanceof Class ? (Class) type : null;
        if (type == null || (type instanceof GenericArrayType) || (cls != null && (cls.isArray() || cls.isAssignableFrom(ArrayList.class)))) {
            return new ArrayList();
        }
        if (cls != null) {
            if (cls.isAssignableFrom(HashSet.class)) {
                return new HashSet();
            }
            return cls.isAssignableFrom(TreeSet.class) ? new TreeSet() : (Collection) e0.m(cls);
        }
        throw new IllegalArgumentException("unable to create new instance of type: " + type);
    }

    public static Map<String, Object> h(Class<?> cls) {
        if (cls == null || cls.isAssignableFrom(a.class)) {
            return a.c();
        }
        return cls.isAssignableFrom(TreeMap.class) ? new TreeMap() : (Map) e0.m(cls);
    }

    public static <T> T i(Class<?> cls) {
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap = m;
        Object objM = (T) concurrentHashMap.get(cls);
        if (objM == null) {
            synchronized (concurrentHashMap) {
                objM = concurrentHashMap.get(cls);
                if (objM == null) {
                    int i2 = 0;
                    if (cls.isArray()) {
                        Class<?> componentType = cls;
                        do {
                            componentType = componentType.getComponentType();
                            i2++;
                        } while (componentType.isArray());
                        objM = (T) Array.newInstance(componentType, new int[i2]);
                    } else if (cls.isEnum()) {
                        l lVarB = h.f(cls).b(null);
                        x.f(lVarB, "enum missing constant with @NullValue annotation: %s", cls);
                        objM = lVarB.a();
                    } else {
                        objM = e0.m(cls);
                    }
                    m.put(cls, objM);
                }
            }
        }
        return (T) objM;
    }

    public static Object j(Type type, String str) {
        Class cls = type instanceof Class ? (Class) type : null;
        if (type == null || cls != null) {
            if (cls == Void.class) {
                return null;
            }
            if (str == null || cls == null || cls.isAssignableFrom(String.class)) {
                return str;
            }
            if (cls == Character.class || cls == Character.TYPE) {
                if (str.length() == 1) {
                    return Character.valueOf(str.charAt(0));
                }
                throw new IllegalArgumentException("expected type Character/char but got " + cls);
            }
            if (cls == Boolean.class || cls == Boolean.TYPE) {
                return Boolean.valueOf(str);
            }
            if (cls == Byte.class || cls == Byte.TYPE) {
                return Byte.valueOf(str);
            }
            if (cls == Short.class || cls == Short.TYPE) {
                return Short.valueOf(str);
            }
            if (cls == Integer.class || cls == Integer.TYPE) {
                return Integer.valueOf(str);
            }
            if (cls == Long.class || cls == Long.TYPE) {
                return Long.valueOf(str);
            }
            if (cls == Float.class || cls == Float.TYPE) {
                return Float.valueOf(str);
            }
            if (cls == Double.class || cls == Double.TYPE) {
                return Double.valueOf(str);
            }
            if (cls == k.class) {
                return k.b(str);
            }
            if (cls == BigInteger.class) {
                return new BigInteger(str);
            }
            if (cls == BigDecimal.class) {
                return new BigDecimal(str);
            }
            if (cls.isEnum()) {
                if (h.f(cls).f2774d.contains(str)) {
                    return h.f(cls).b(str).a();
                }
                throw new IllegalArgumentException(String.format("given enum name %s not part of enumeration", str));
            }
        }
        throw new IllegalArgumentException("expected primitive class, but got: " + type);
    }

    public static Type k(List<Type> list, Type type) {
        if (type instanceof WildcardType) {
            type = e0.c((WildcardType) type);
        }
        while (type instanceof TypeVariable) {
            Type typeN = e0.n(list, (TypeVariable) type);
            if (typeN != null) {
                type = typeN;
            }
            if (type instanceof TypeVariable) {
                type = ((TypeVariable) type).getBounds()[0];
            }
        }
        return type;
    }
}
