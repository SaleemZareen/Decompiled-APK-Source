package com.google.firebase.database.s.h0.n;

import android.util.Log;
import com.google.firebase.database.DatabaseException;
import com.google.firebase.database.e;
import com.google.firebase.database.h;
import com.google.firebase.database.k;
import com.google.firebase.database.m;
import com.google.firebase.database.s.h0.l;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: CustomClassMapper.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ConcurrentMap<Class<?>, C0265a<?>> f8823a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: com.google.firebase.database.s.h0.n.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CustomClassMapper.java */
    private static class C0265a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<T> f8824a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Constructor<T> f8825b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f8826c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f8827d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Map<String, String> f8828e = new HashMap();
        private final Map<String, Method> g = new HashMap();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Map<String, Method> f8829f = new HashMap();
        private final Map<String, Field> h = new HashMap();

        public C0265a(Class<T> cls) {
            Constructor<T> declaredConstructor;
            this.f8824a = cls;
            this.f8826c = cls.isAnnotationPresent(m.class);
            this.f8827d = !cls.isAnnotationPresent(h.class);
            try {
                declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
                declaredConstructor.setAccessible(true);
            } catch (NoSuchMethodException unused) {
                declaredConstructor = null;
            }
            this.f8825b = declaredConstructor;
            for (Method method : cls.getMethods()) {
                if (l(method)) {
                    String strH = h(method);
                    b(strH);
                    method.setAccessible(true);
                    if (this.f8829f.containsKey(strH)) {
                        throw new DatabaseException("Found conflicting getters for name: " + method.getName());
                    }
                    this.f8829f.put(strH, method);
                }
            }
            for (Field field : cls.getFields()) {
                if (k(field)) {
                    b(g(field));
                }
            }
            Class<T> superclass = cls;
            do {
                for (Method method2 : superclass.getDeclaredMethods()) {
                    if (m(method2)) {
                        String strH2 = h(method2);
                        String str = this.f8828e.get(strH2.toLowerCase(Locale.US));
                        if (str == null) {
                            continue;
                        } else {
                            if (!str.equals(strH2)) {
                                throw new DatabaseException("Found setter with invalid case-sensitive name: " + method2.getName());
                            }
                            Method method3 = this.g.get(strH2);
                            if (method3 == null) {
                                method2.setAccessible(true);
                                this.g.put(strH2, method2);
                            } else if (!f(method2, method3)) {
                                throw new DatabaseException("Found a conflicting setters with name: " + method2.getName() + " (conflicts with " + method3.getName() + " defined on " + method3.getDeclaringClass().getName() + ")");
                            }
                        }
                    }
                }
                for (Field field2 : superclass.getDeclaredFields()) {
                    String strG = g(field2);
                    if (this.f8828e.containsKey(strG.toLowerCase(Locale.US)) && !this.h.containsKey(strG)) {
                        field2.setAccessible(true);
                        this.h.put(strG, field2);
                    }
                }
                superclass = superclass.getSuperclass();
                if (superclass == null) {
                    break;
                }
            } while (!superclass.equals(Object.class));
            if (this.f8828e.isEmpty()) {
                throw new DatabaseException("No properties to serialize found on class " + cls.getName());
            }
        }

        private void b(String str) {
            Map<String, String> map = this.f8828e;
            Locale locale = Locale.US;
            String strPut = map.put(str.toLowerCase(locale), str);
            if (strPut == null || str.equals(strPut)) {
                return;
            }
            throw new DatabaseException("Found two getters or fields with conflicting case sensitivity for property: " + str.toLowerCase(locale));
        }

        private static String c(AccessibleObject accessibleObject) {
            if (accessibleObject.isAnnotationPresent(k.class)) {
                return ((k) accessibleObject.getAnnotation(k.class)).value();
            }
            return null;
        }

        private static boolean f(Method method, Method method2) {
            l.g(method.getDeclaringClass().isAssignableFrom(method2.getDeclaringClass()), "Expected override from a base class");
            l.g(method.getReturnType().equals(Void.TYPE), "Expected void return type");
            l.g(method2.getReturnType().equals(Void.TYPE), "Expected void return type");
            Class<?>[] parameterTypes = method.getParameterTypes();
            Class<?>[] parameterTypes2 = method2.getParameterTypes();
            l.g(parameterTypes.length == 1, "Expected exactly one parameter");
            l.g(parameterTypes2.length == 1, "Expected exactly one parameter");
            return method.getName().equals(method2.getName()) && parameterTypes[0].equals(parameterTypes2[0]);
        }

        private static String g(Field field) {
            String strC = c(field);
            return strC != null ? strC : field.getName();
        }

        private static String h(Method method) {
            String strC = c(method);
            return strC != null ? strC : j(method.getName());
        }

        private Type i(Type type, Map<TypeVariable<Class<T>>, Type> map) {
            if (!(type instanceof TypeVariable)) {
                return type;
            }
            Type type2 = map.get(type);
            if (type2 != null) {
                return type2;
            }
            throw new IllegalStateException("Could not resolve type " + type);
        }

        private static String j(String str) {
            String[] strArr = {"get", "set", "is"};
            String str2 = null;
            for (int i = 0; i < 3; i++) {
                String str3 = strArr[i];
                if (str.startsWith(str3)) {
                    str2 = str3;
                }
            }
            if (str2 == null) {
                throw new IllegalArgumentException("Unknown Bean prefix for method: " + str);
            }
            char[] charArray = str.substring(str2.length()).toCharArray();
            for (int i2 = 0; i2 < charArray.length && Character.isUpperCase(charArray[i2]); i2++) {
                charArray[i2] = Character.toLowerCase(charArray[i2]);
            }
            return new String(charArray);
        }

        private static boolean k(Field field) {
            return (field.getDeclaringClass().equals(Object.class) || !Modifier.isPublic(field.getModifiers()) || Modifier.isStatic(field.getModifiers()) || Modifier.isTransient(field.getModifiers()) || field.isAnnotationPresent(e.class)) ? false : true;
        }

        private static boolean l(Method method) {
            return ((!method.getName().startsWith("get") && !method.getName().startsWith("is")) || method.getDeclaringClass().equals(Object.class) || !Modifier.isPublic(method.getModifiers()) || Modifier.isStatic(method.getModifiers()) || method.getReturnType().equals(Void.TYPE) || method.getParameterTypes().length != 0 || method.isAnnotationPresent(e.class)) ? false : true;
        }

        private static boolean m(Method method) {
            return method.getName().startsWith("set") && !method.getDeclaringClass().equals(Object.class) && !Modifier.isStatic(method.getModifiers()) && method.getReturnType().equals(Void.TYPE) && method.getParameterTypes().length == 1 && !method.isAnnotationPresent(e.class);
        }

        public T d(Map<String, Object> map) {
            return e(map, Collections.emptyMap());
        }

        public T e(Map<String, Object> map, Map<TypeVariable<Class<T>>, Type> map2) {
            Constructor<T> constructor = this.f8825b;
            if (constructor == null) {
                throw new DatabaseException("Class " + this.f8824a.getName() + " does not define a no-argument constructor. If you are using ProGuard, make sure these constructors are not stripped.");
            }
            try {
                T tNewInstance = constructor.newInstance(new Object[0]);
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (this.g.containsKey(key)) {
                        Method method = this.g.get(key);
                        Type[] genericParameterTypes = method.getGenericParameterTypes();
                        if (genericParameterTypes.length != 1) {
                            throw new IllegalStateException("Setter does not have exactly one parameter");
                        }
                        try {
                            method.invoke(tNewInstance, a.m(entry.getValue(), i(genericParameterTypes[0], map2)));
                        } catch (IllegalAccessException e2) {
                            throw new RuntimeException(e2);
                        } catch (InvocationTargetException e3) {
                            throw new RuntimeException(e3);
                        }
                    } else if (this.h.containsKey(key)) {
                        Field field = this.h.get(key);
                        try {
                            field.set(tNewInstance, a.m(entry.getValue(), i(field.getGenericType(), map2)));
                        } catch (IllegalAccessException e4) {
                            throw new RuntimeException(e4);
                        }
                    } else {
                        String str = "No setter/field for " + key + " found on class " + this.f8824a.getName();
                        if (this.f8828e.containsKey(key.toLowerCase(Locale.US))) {
                            str = str + " (fields/setters are case sensitive!)";
                        }
                        if (this.f8826c) {
                            throw new DatabaseException(str);
                        }
                        if (this.f8827d) {
                            Log.w("ClassMapper", str);
                        }
                    }
                }
                return tNewInstance;
            } catch (IllegalAccessException e5) {
                throw new RuntimeException(e5);
            } catch (InstantiationException e6) {
                throw new RuntimeException(e6);
            } catch (InvocationTargetException e7) {
                throw new RuntimeException(e7);
            }
        }
    }

    private static <T> T b(Object obj, Class<T> cls) {
        C0265a c0265aO = o(cls);
        if (obj instanceof Map) {
            return (T) c0265aO.d(n(obj));
        }
        throw new DatabaseException("Can't convert object of type " + obj.getClass().getName() + " to type " + cls.getName());
    }

    private static Boolean c(Object obj) {
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        throw new DatabaseException("Failed to convert value of type " + obj.getClass().getName() + " to boolean");
    }

    private static Double d(Object obj) {
        if (obj instanceof Integer) {
            return Double.valueOf(((Integer) obj).doubleValue());
        }
        if (!(obj instanceof Long)) {
            if (obj instanceof Double) {
                return (Double) obj;
            }
            throw new DatabaseException("Failed to convert a value of type " + obj.getClass().getName() + " to double");
        }
        Long l = (Long) obj;
        Double dValueOf = Double.valueOf(l.doubleValue());
        if (dValueOf.longValue() == l.longValue()) {
            return dValueOf;
        }
        throw new DatabaseException("Loss of precision while converting number to double: " + obj + ". Did you mean to use a 64-bit long instead?");
    }

    private static Integer e(Object obj) {
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        if (!(obj instanceof Long) && !(obj instanceof Double)) {
            throw new DatabaseException("Failed to convert a value of type " + obj.getClass().getName() + " to int");
        }
        Number number = (Number) obj;
        double dDoubleValue = number.doubleValue();
        if (dDoubleValue >= -2.147483648E9d && dDoubleValue <= 2.147483647E9d) {
            return Integer.valueOf(number.intValue());
        }
        throw new DatabaseException("Numeric value out of 32-bit integer range: " + dDoubleValue + ". Did you mean to use a long or double instead of an int?");
    }

    private static Long f(Object obj) {
        if (obj instanceof Integer) {
            return Long.valueOf(((Integer) obj).longValue());
        }
        if (obj instanceof Long) {
            return (Long) obj;
        }
        if (!(obj instanceof Double)) {
            throw new DatabaseException("Failed to convert a value of type " + obj.getClass().getName() + " to long");
        }
        Double d2 = (Double) obj;
        if (d2.doubleValue() >= -9.223372036854776E18d && d2.doubleValue() <= 9.223372036854776E18d) {
            return Long.valueOf(d2.longValue());
        }
        throw new DatabaseException("Numeric value out of 64-bit long range: " + d2 + ". Did you mean to use a double instead of a long?");
    }

    private static String g(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        throw new DatabaseException("Failed to convert value of type " + obj.getClass().getName() + " to String");
    }

    public static <T> T h(Object obj, Class<T> cls) {
        return (T) i(obj, cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> T i(Object obj, Class<T> cls) {
        if (obj == 0) {
            return null;
        }
        if (cls.isPrimitive() || Number.class.isAssignableFrom(cls) || Boolean.class.isAssignableFrom(cls) || Character.class.isAssignableFrom(cls)) {
            return (T) l(obj, cls);
        }
        if (String.class.isAssignableFrom(cls)) {
            return (T) g(obj);
        }
        if (cls.isArray()) {
            throw new DatabaseException("Converting to Arrays is not supported, please use Listsinstead");
        }
        if (cls.getTypeParameters().length <= 0) {
            if (cls.equals(Object.class)) {
                return obj;
            }
            return cls.isEnum() ? (T) j(obj, cls) : (T) b(obj, cls);
        }
        throw new DatabaseException("Class " + cls.getName() + " has generic type parameters, please use GenericTypeIndicator instead");
    }

    private static <T> T j(Object obj, Class<T> cls) {
        if (!(obj instanceof String)) {
            throw new DatabaseException("Expected a String while deserializing to enum " + cls + " but got a " + obj.getClass());
        }
        String str = (String) obj;
        try {
            return (T) Enum.valueOf(cls, str);
        } catch (IllegalArgumentException unused) {
            throw new DatabaseException("Could not find enum value of " + cls.getName() + " for value \"" + str + "\"");
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.util.ArrayList, java.util.List] */
    private static <T> T k(Object obj, ParameterizedType parameterizedType) {
        Class cls = (Class) parameterizedType.getRawType();
        if (List.class.isAssignableFrom(cls)) {
            Type type = parameterizedType.getActualTypeArguments()[0];
            if (!(obj instanceof List)) {
                throw new DatabaseException("Expected a List while deserializing, but got a " + obj.getClass());
            }
            List list = (List) obj;
            ?? r0 = (T) new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                r0.add(m(it.next(), type));
            }
            return r0;
        }
        if (!Map.class.isAssignableFrom(cls)) {
            if (Collection.class.isAssignableFrom(cls)) {
                throw new DatabaseException("Collections are not supported, please use Lists instead");
            }
            Map<String, Object> mapN = n(obj);
            C0265a c0265aO = o(cls);
            HashMap map = new HashMap();
            TypeVariable<Class<T>>[] typeParameters = c0265aO.f8824a.getTypeParameters();
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            if (actualTypeArguments.length != typeParameters.length) {
                throw new IllegalStateException("Mismatched lengths for type variables and actual types");
            }
            for (int i = 0; i < typeParameters.length; i++) {
                map.put(typeParameters[i], actualTypeArguments[i]);
            }
            return (T) c0265aO.e(mapN, map);
        }
        Type type2 = parameterizedType.getActualTypeArguments()[0];
        Type type3 = parameterizedType.getActualTypeArguments()[1];
        if (!type2.equals(String.class)) {
            throw new DatabaseException("Only Maps with string keys are supported, but found Map with key type " + type2);
        }
        Map<String, Object> mapN2 = n(obj);
        ?? r1 = (T) new HashMap();
        for (Map.Entry<String, Object> entry : mapN2.entrySet()) {
            r1.put(entry.getKey(), m(entry.getValue(), type3));
        }
        return r1;
    }

    private static <T> T l(Object obj, Class<T> cls) {
        if (Integer.class.isAssignableFrom(cls) || Integer.TYPE.isAssignableFrom(cls)) {
            return (T) e(obj);
        }
        if (Boolean.class.isAssignableFrom(cls) || Boolean.TYPE.isAssignableFrom(cls)) {
            return (T) c(obj);
        }
        if (Double.class.isAssignableFrom(cls) || Double.TYPE.isAssignableFrom(cls)) {
            return (T) d(obj);
        }
        if (Long.class.isAssignableFrom(cls) || Long.TYPE.isAssignableFrom(cls)) {
            return (T) f(obj);
        }
        if (Float.class.isAssignableFrom(cls) || Float.TYPE.isAssignableFrom(cls)) {
            return (T) Float.valueOf(d(obj).floatValue());
        }
        throw new DatabaseException(String.format("Deserializing values to %s is not supported", cls.getSimpleName()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> T m(Object obj, Type type) {
        if (obj == null) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            return (T) k(obj, (ParameterizedType) type);
        }
        if (type instanceof Class) {
            return (T) i(obj, (Class) type);
        }
        if (type instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) type;
            if (wildcardType.getLowerBounds().length > 0) {
                throw new DatabaseException("Generic lower-bounded wildcard types are not supported");
            }
            Type[] upperBounds = wildcardType.getUpperBounds();
            l.g(upperBounds.length > 0, "Wildcard type " + type + " is not upper bounded.");
            return (T) m(obj, upperBounds[0]);
        }
        if (!(type instanceof TypeVariable)) {
            if (type instanceof GenericArrayType) {
                throw new DatabaseException("Generic Arrays are not supported, please use Lists instead");
            }
            throw new IllegalStateException("Unknown type encountered: " + type);
        }
        Type[] bounds = ((TypeVariable) type).getBounds();
        l.g(bounds.length > 0, "Wildcard type " + type + " is not upper bounded.");
        return (T) m(obj, bounds[0]);
    }

    private static Map<String, Object> n(Object obj) {
        if (obj instanceof Map) {
            return (Map) obj;
        }
        throw new DatabaseException("Expected a Map while deserializing, but got a " + obj.getClass());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> C0265a<T> o(Class<T> cls) {
        ConcurrentMap<Class<?>, C0265a<?>> concurrentMap = f8823a;
        C0265a<T> c0265a = (C0265a) concurrentMap.get(cls);
        if (c0265a != null) {
            return c0265a;
        }
        C0265a<T> c0265a2 = (C0265a<T>) new C0265a(cls);
        concurrentMap.put((Class<?>) cls, (C0265a<?>) c0265a2);
        return c0265a2;
    }
}
