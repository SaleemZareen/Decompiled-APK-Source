package b.d.b.a.c;

import b.d.b.a.d.e0;
import b.d.b.a.d.l;
import b.d.b.a.d.m;
import b.d.b.a.d.x;
import b.d.b.a.d.y;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: JsonParser.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static WeakHashMap<Class<?>, Field> f2726a = new WeakHashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Lock f2727b = new ReentrantLock();

    /* JADX INFO: compiled from: JsonParser.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2728a;

        static {
            int[] iArr = new int[i.values().length];
            f2728a = iArr;
            try {
                iArr[i.START_OBJECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2728a[i.START_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2728a[i.END_ARRAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2728a[i.FIELD_NAME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2728a[i.END_OBJECT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2728a[i.VALUE_TRUE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f2728a[i.VALUE_FALSE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f2728a[i.VALUE_NUMBER_FLOAT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f2728a[i.VALUE_NUMBER_INT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f2728a[i.VALUE_STRING.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f2728a[i.VALUE_NULL.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    private i B() throws IOException {
        i iVarF = f();
        if (iVarF == null) {
            iVarF = o();
        }
        x.b(iVarF != null, "no JSON input found");
        return iVarF;
    }

    private i C() throws IOException {
        i iVarB = B();
        int i = a.f2728a[iVarB.ordinal()];
        boolean z = true;
        if (i != 1) {
            return i != 2 ? iVarB : o();
        }
        i iVarO = o();
        if (iVarO != i.FIELD_NAME && iVarO != i.END_OBJECT) {
            z = false;
        }
        x.b(z, iVarO);
        return iVarO;
    }

    private static Field d(Class<?> cls) {
        Field field = null;
        if (cls == null) {
            return null;
        }
        Lock lock = f2727b;
        lock.lock();
        try {
            if (f2726a.containsKey(cls)) {
                Field field2 = f2726a.get(cls);
                lock.unlock();
                return field2;
            }
            Iterator<l> it = b.d.b.a.d.h.f(cls).c().iterator();
            while (it.hasNext()) {
                Field fieldB = it.next().b();
                g gVar = (g) fieldB.getAnnotation(g.class);
                if (gVar != null) {
                    x.c(field == null, "Class contains more than one field with @JsonPolymorphicTypeMap annotation: %s", cls);
                    x.c(b.d.b.a.d.i.d(fieldB.getType()), "Field which has the @JsonPolymorphicTypeMap, %s, is not a supported type: %s", cls, fieldB.getType());
                    g.a[] aVarArrTypeDefinitions = gVar.typeDefinitions();
                    HashSet hashSetA = y.a();
                    x.b(aVarArrTypeDefinitions.length > 0, "@JsonPolymorphicTypeMap must have at least one @TypeDef");
                    for (g.a aVar : aVarArrTypeDefinitions) {
                        x.c(hashSetA.add(aVar.key()), "Class contains two @TypeDef annotations with identical key: %s", aVar.key());
                    }
                    field = fieldB;
                }
            }
            f2726a.put(cls, field);
            f2727b.unlock();
            return field;
        } catch (Throwable th) {
            f2727b.unlock();
            throw th;
        }
    }

    private void s(ArrayList<Type> arrayList, Object obj, b.d.b.a.c.a aVar) throws IOException {
        if (obj instanceof b) {
            ((b) obj).i(i());
        }
        i iVarC = C();
        Class<?> cls = obj.getClass();
        b.d.b.a.d.h hVarF = b.d.b.a.d.h.f(cls);
        boolean zIsAssignableFrom = m.class.isAssignableFrom(cls);
        if (!zIsAssignableFrom && Map.class.isAssignableFrom(cls)) {
            w(null, (Map) obj, e0.e(cls), arrayList, aVar);
            return;
        }
        while (iVarC == i.FIELD_NAME) {
            String strN = n();
            o();
            if (aVar != null) {
                aVar.d(obj, strN);
                throw null;
            }
            l lVarB = hVarF.b(strN);
            if (lVarB != null) {
                if (lVarB.h() && !lVarB.i()) {
                    throw new IllegalArgumentException("final array/object fields are not supported");
                }
                Field fieldB = lVarB.b();
                int size = arrayList.size();
                arrayList.add(fieldB.getGenericType());
                Object objX = x(fieldB, lVarB.d(), arrayList, obj, aVar, true);
                arrayList.remove(size);
                lVarB.m(obj, objX);
            } else if (zIsAssignableFrom) {
                ((m) obj).e(strN, x(null, null, arrayList, obj, aVar, true));
            } else {
                if (aVar != null) {
                    aVar.a(obj, strN);
                    throw null;
                }
                y();
            }
            iVarC = o();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T> void v(Field field, Collection<T> collection, Type type, ArrayList<Type> arrayList, b.d.b.a.c.a aVar) throws IOException {
        i iVarC = C();
        while (iVarC != i.END_ARRAY) {
            collection.add(x(field, type, arrayList, collection, aVar, true));
            iVarC = o();
        }
    }

    private void w(Field field, Map<String, Object> map, Type type, ArrayList<Type> arrayList, b.d.b.a.c.a aVar) throws IOException {
        i iVarC = C();
        while (iVarC == i.FIELD_NAME) {
            String strN = n();
            o();
            if (aVar != null) {
                aVar.d(map, strN);
                throw null;
            }
            map.put(strN, x(field, type, arrayList, map, aVar, true));
            iVarC = o();
        }
    }

    private final Object x(Field field, Type type, ArrayList<Type> arrayList, Object obj, b.d.b.a.c.a aVar, boolean z) throws IOException {
        Type typeK = b.d.b.a.d.i.k(arrayList, type);
        Type typeRef = null;
        Class<?> clsG = typeK instanceof Class ? (Class) typeK : null;
        if (typeK instanceof ParameterizedType) {
            clsG = e0.g((ParameterizedType) typeK);
        }
        if (clsG == Void.class) {
            y();
            return null;
        }
        i iVarF = f();
        try {
            boolean z2 = false;
            switch (a.f2728a[f().ordinal()]) {
                case 1:
                case 4:
                case 5:
                    x.c(!e0.j(typeK), "expected object or map type but got %s", typeK);
                    Field fieldD = z ? d(clsG) : null;
                    if (clsG != null && aVar != null) {
                        aVar.c(obj, clsG);
                        throw null;
                    }
                    boolean z3 = clsG != null && e0.k(clsG, Map.class);
                    Object bVar = fieldD != null ? new b() : (z3 || clsG == null) ? b.d.b.a.d.i.h(clsG) : e0.m(clsG);
                    int size = arrayList.size();
                    if (typeK != null) {
                        arrayList.add(typeK);
                    }
                    if (z3 && !m.class.isAssignableFrom(clsG)) {
                        Type typeE = Map.class.isAssignableFrom(clsG) ? e0.e(typeK) : null;
                        if (typeE != null) {
                            w(field, (Map) bVar, typeE, arrayList, aVar);
                            return bVar;
                        }
                    }
                    s(arrayList, bVar, aVar);
                    if (typeK != null) {
                        arrayList.remove(size);
                    }
                    if (fieldD == null) {
                        return bVar;
                    }
                    Object obj2 = ((b) bVar).get(fieldD.getName());
                    x.b(obj2 != null, "No value specified for @JsonPolymorphicTypeMap field");
                    String string = obj2.toString();
                    g.a[] aVarArrTypeDefinitions = ((g) fieldD.getAnnotation(g.class)).typeDefinitions();
                    for (g.a aVar2 : aVarArrTypeDefinitions) {
                        if (aVar2.key().equals(string)) {
                            typeRef = aVar2.ref();
                            break;
                        }
                    }
                    Type type2 = typeRef;
                    x.b(type2 != null, "No TypeDef annotation found with key: " + string);
                    c cVarI = i();
                    f fVarD = cVarI.d(cVarI.g(bVar));
                    fVarD.B();
                    return fVarD.x(field, type2, arrayList, null, null, false);
                case 2:
                case 3:
                    boolean zJ = e0.j(typeK);
                    x.c(typeK == null || zJ || (clsG != null && e0.k(clsG, Collection.class)), "expected collection or array type but got %s", typeK);
                    if (aVar != null && field != null) {
                        aVar.b(obj, field);
                        throw null;
                    }
                    Collection<Object> collectionG = b.d.b.a.d.i.g(typeK);
                    if (zJ) {
                        typeRef = e0.b(typeK);
                    } else if (clsG != null && Iterable.class.isAssignableFrom(clsG)) {
                        typeRef = e0.d(typeK);
                    }
                    Type typeK2 = b.d.b.a.d.i.k(arrayList, typeRef);
                    v(field, collectionG, typeK2, arrayList, aVar);
                    return zJ ? e0.o(collectionG, e0.f(arrayList, typeK2)) : collectionG;
                case 6:
                case 7:
                    x.c(typeK == null || clsG == Boolean.TYPE || (clsG != null && clsG.isAssignableFrom(Boolean.class)), "expected type Boolean or boolean but got %s", typeK);
                    return iVarF == i.VALUE_TRUE ? Boolean.TRUE : Boolean.FALSE;
                case 8:
                case 9:
                    x.b(field == null || field.getAnnotation(h.class) == null, "number type formatted as a JSON number cannot use @JsonString annotation");
                    if (clsG != null && !clsG.isAssignableFrom(BigDecimal.class)) {
                        if (clsG == BigInteger.class) {
                            return b();
                        }
                        if (clsG != Double.class && clsG != Double.TYPE) {
                            if (clsG != Long.class && clsG != Long.TYPE) {
                                if (clsG != Float.class && clsG != Float.TYPE) {
                                    if (clsG != Integer.class && clsG != Integer.TYPE) {
                                        if (clsG != Short.class && clsG != Short.TYPE) {
                                            if (clsG != Byte.class && clsG != Byte.TYPE) {
                                                throw new IllegalArgumentException("expected numeric type but got " + typeK);
                                            }
                                            return Byte.valueOf(c());
                                        }
                                        return Short.valueOf(m());
                                    }
                                    return Integer.valueOf(k());
                                }
                                return Float.valueOf(j());
                            }
                            return Long.valueOf(l());
                        }
                        return Double.valueOf(h());
                    }
                    return g();
                case 10:
                    String lowerCase = n().trim().toLowerCase(Locale.US);
                    if ((clsG != Float.TYPE && clsG != Float.class && clsG != Double.TYPE && clsG != Double.class) || (!lowerCase.equals("nan") && !lowerCase.equals("infinity") && !lowerCase.equals("-infinity"))) {
                        if (clsG == null || !Number.class.isAssignableFrom(clsG) || (field != null && field.getAnnotation(h.class) != null)) {
                            z2 = true;
                        }
                        x.b(z2, "number field formatted as a JSON string must use the @JsonString annotation");
                    }
                    return b.d.b.a.d.i.j(typeK, n());
                case 11:
                    x.b(clsG == null || !clsG.isPrimitive(), "primitive number field but found a JSON null");
                    if (clsG != null && (clsG.getModifiers() & 1536) != 0) {
                        if (e0.k(clsG, Collection.class)) {
                            return b.d.b.a.d.i.i(b.d.b.a.d.i.g(typeK).getClass());
                        }
                        if (e0.k(clsG, Map.class)) {
                            return b.d.b.a.d.i.i(b.d.b.a.d.i.h(clsG).getClass());
                        }
                    }
                    return b.d.b.a.d.i.i(e0.f(arrayList, typeK));
                default:
                    throw new IllegalArgumentException("unexpected JSON node type: " + iVarF);
            }
        } catch (IllegalArgumentException e2) {
            StringBuilder sb = new StringBuilder();
            String strE = e();
            if (strE != null) {
                sb.append("key ");
                sb.append(strE);
            }
            if (field != null) {
                if (strE != null) {
                    sb.append(", ");
                }
                sb.append("field ");
                sb.append(field);
            }
            throw new IllegalArgumentException(sb.toString(), e2);
        }
    }

    public final void A(String str) throws IOException {
        z(Collections.singleton(str));
    }

    public abstract void a() throws IOException;

    public abstract BigInteger b() throws IOException;

    public abstract byte c() throws IOException;

    public abstract String e() throws IOException;

    public abstract i f();

    public abstract BigDecimal g() throws IOException;

    public abstract double h() throws IOException;

    public abstract c i();

    public abstract float j() throws IOException;

    public abstract int k() throws IOException;

    public abstract long l() throws IOException;

    public abstract short m() throws IOException;

    public abstract String n() throws IOException;

    public abstract i o() throws IOException;

    public final <T> T p(Class<T> cls, b.d.b.a.c.a aVar) throws IOException {
        return (T) r(cls, false, aVar);
    }

    public Object q(Type type, boolean z) throws IOException {
        return r(type, z, null);
    }

    public Object r(Type type, boolean z, b.d.b.a.c.a aVar) throws IOException {
        try {
            if (!Void.class.equals(type)) {
                B();
            }
            return x(null, type, new ArrayList<>(), null, aVar, true);
        } finally {
            if (z) {
                a();
            }
        }
    }

    public final <T> T t(Class<T> cls) throws IOException {
        return (T) u(cls, null);
    }

    public final <T> T u(Class<T> cls, b.d.b.a.c.a aVar) throws IOException {
        try {
            return (T) p(cls, aVar);
        } finally {
            a();
        }
    }

    public abstract f y() throws IOException;

    public final String z(Set<String> set) throws IOException {
        i iVarC = C();
        while (iVarC == i.FIELD_NAME) {
            String strN = n();
            o();
            if (set.contains(strN)) {
                return strN;
            }
            y();
            iVarC = o();
        }
        return null;
    }
}
