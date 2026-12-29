package b.d.b.a.d;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: FieldInfo.java */
/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map<Field, l> f2786d = new WeakHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f2787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Field f2788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f2789c;

    l(Field field, String str) {
        this.f2788b = field;
        this.f2789c = str == null ? null : str.intern();
        this.f2787a = i.d(f());
    }

    public static Object c(Field field, Object obj) {
        try {
            return field.get(obj);
        } catch (IllegalAccessException e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public static l j(Enum<?> r5) {
        try {
            l lVarK = k(r5.getClass().getField(r5.name()));
            x.c(lVarK != null, "enum constant missing @Value or @NullValue annotation: %s", r5);
            return lVarK;
        } catch (NoSuchFieldException e2) {
            throw new RuntimeException(e2);
        }
    }

    public static l k(Field field) {
        String strValue = null;
        if (field == null) {
            return null;
        }
        Map<Field, l> map = f2786d;
        synchronized (map) {
            l lVar = map.get(field);
            boolean zIsEnumConstant = field.isEnumConstant();
            if (lVar == null && (zIsEnumConstant || !Modifier.isStatic(field.getModifiers()))) {
                if (zIsEnumConstant) {
                    f0 f0Var = (f0) field.getAnnotation(f0.class);
                    if (f0Var != null) {
                        strValue = f0Var.value();
                    } else if (((u) field.getAnnotation(u.class)) == null) {
                        return null;
                    }
                } else {
                    p pVar = (p) field.getAnnotation(p.class);
                    if (pVar == null) {
                        return null;
                    }
                    strValue = pVar.value();
                    field.setAccessible(true);
                }
                if ("##default".equals(strValue)) {
                    strValue = field.getName();
                }
                lVar = new l(field, strValue);
                map.put(field, lVar);
            }
            return lVar;
        }
    }

    public static void l(Field field, Object obj, Object obj2) {
        if (!Modifier.isFinal(field.getModifiers())) {
            try {
                field.set(obj, obj2);
                return;
            } catch (IllegalAccessException e2) {
                throw new IllegalArgumentException(e2);
            } catch (SecurityException e3) {
                throw new IllegalArgumentException(e3);
            }
        }
        Object objC = c(field, obj);
        if (obj2 == null) {
            if (objC == null) {
                return;
            }
        } else if (obj2.equals(objC)) {
            return;
        }
        throw new IllegalArgumentException("expected final value <" + objC + "> but was <" + obj2 + "> on " + field.getName() + " field in " + obj.getClass().getName());
    }

    public <T extends Enum<T>> T a() {
        return (T) Enum.valueOf(this.f2788b.getDeclaringClass(), this.f2788b.getName());
    }

    public Field b() {
        return this.f2788b;
    }

    public Type d() {
        return this.f2788b.getGenericType();
    }

    public String e() {
        return this.f2789c;
    }

    public Class<?> f() {
        return this.f2788b.getType();
    }

    public Object g(Object obj) {
        return c(this.f2788b, obj);
    }

    public boolean h() {
        return Modifier.isFinal(this.f2788b.getModifiers());
    }

    public boolean i() {
        return this.f2787a;
    }

    public void m(Object obj, Object obj2) {
        l(this.f2788b, obj, obj2);
    }
}
