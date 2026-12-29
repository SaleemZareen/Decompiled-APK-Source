package retrofit2;

import e.b0;
import e.c0;
import e.g0;
import e.y;
import e.z;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.URI;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: RequestFactory.java */
/* JADX INFO: loaded from: classes2.dex */
final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Method f12918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z f12919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final String f12920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f12921d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final y f12922e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b0 f12923f;
    private final boolean g;
    private final boolean h;
    private final boolean i;
    private final o<?>[] j;
    final boolean k;

    /* JADX INFO: compiled from: RequestFactory.java */
    static final class a {
        private static final Pattern x = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");
        private static final Pattern y = Pattern.compile("[a-zA-Z][a-zA-Z0-9_-]*");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final t f12924a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Method f12925b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Annotation[] f12926c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Annotation[][] f12927d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final Type[] f12928e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f12929f;
        boolean g;
        boolean h;
        boolean i;
        boolean j;
        boolean k;
        boolean l;
        boolean m;
        String n;
        boolean o;
        boolean p;
        boolean q;
        String r;
        y s;
        b0 t;
        Set<String> u;
        o<?>[] v;
        boolean w;

        a(t tVar, Method method) {
            this.f12924a = tVar;
            this.f12925b = method;
            this.f12926c = method.getAnnotations();
            this.f12928e = method.getGenericParameterTypes();
            this.f12927d = method.getParameterAnnotations();
        }

        private static Class<?> a(Class<?> cls) {
            if (Boolean.TYPE == cls) {
                return Boolean.class;
            }
            if (Byte.TYPE == cls) {
                return Byte.class;
            }
            if (Character.TYPE == cls) {
                return Character.class;
            }
            if (Double.TYPE == cls) {
                return Double.class;
            }
            if (Float.TYPE == cls) {
                return Float.class;
            }
            if (Integer.TYPE == cls) {
                return Integer.class;
            }
            if (Long.TYPE == cls) {
                return Long.class;
            }
            return Short.TYPE == cls ? Short.class : cls;
        }

        private y c(String[] strArr) {
            y.a aVar = new y.a();
            for (String str : strArr) {
                int iIndexOf = str.indexOf(58);
                if (iIndexOf == -1 || iIndexOf == 0 || iIndexOf == str.length() - 1) {
                    throw x.m(this.f12925b, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str);
                }
                String strSubstring = str.substring(0, iIndexOf);
                String strTrim = str.substring(iIndexOf + 1).trim();
                if ("Content-Type".equalsIgnoreCase(strSubstring)) {
                    try {
                        this.t = b0.b(strTrim);
                    } catch (IllegalArgumentException e2) {
                        throw x.n(this.f12925b, e2, "Malformed content type: %s", strTrim);
                    }
                } else {
                    aVar.a(strSubstring, strTrim);
                }
            }
            return aVar.e();
        }

        private void d(String str, String str2, boolean z) {
            String str3 = this.n;
            if (str3 != null) {
                throw x.m(this.f12925b, "Only one HTTP method is allowed. Found: %s and %s.", str3, str);
            }
            this.n = str;
            this.o = z;
            if (str2.isEmpty()) {
                return;
            }
            int iIndexOf = str2.indexOf(63);
            if (iIndexOf != -1 && iIndexOf < str2.length() - 1) {
                String strSubstring = str2.substring(iIndexOf + 1);
                if (x.matcher(strSubstring).find()) {
                    throw x.m(this.f12925b, "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", strSubstring);
                }
            }
            this.r = str2;
            this.u = h(str2);
        }

        private void e(Annotation annotation) {
            if (annotation instanceof retrofit2.z.b) {
                d("DELETE", ((retrofit2.z.b) annotation).value(), false);
                return;
            }
            if (annotation instanceof retrofit2.z.f) {
                d("GET", ((retrofit2.z.f) annotation).value(), false);
                return;
            }
            if (annotation instanceof retrofit2.z.g) {
                d("HEAD", ((retrofit2.z.g) annotation).value(), false);
                return;
            }
            if (annotation instanceof retrofit2.z.n) {
                d("PATCH", ((retrofit2.z.n) annotation).value(), true);
                return;
            }
            if (annotation instanceof retrofit2.z.o) {
                d("POST", ((retrofit2.z.o) annotation).value(), true);
                return;
            }
            if (annotation instanceof retrofit2.z.p) {
                d("PUT", ((retrofit2.z.p) annotation).value(), true);
                return;
            }
            if (annotation instanceof retrofit2.z.m) {
                d("OPTIONS", ((retrofit2.z.m) annotation).value(), false);
                return;
            }
            if (annotation instanceof retrofit2.z.h) {
                retrofit2.z.h hVar = (retrofit2.z.h) annotation;
                d(hVar.method(), hVar.path(), hVar.hasBody());
                return;
            }
            if (annotation instanceof retrofit2.z.k) {
                String[] strArrValue = ((retrofit2.z.k) annotation).value();
                if (strArrValue.length == 0) {
                    throw x.m(this.f12925b, "@Headers annotation is empty.", new Object[0]);
                }
                this.s = c(strArrValue);
                return;
            }
            if (annotation instanceof retrofit2.z.l) {
                if (this.p) {
                    throw x.m(this.f12925b, "Only one encoding annotation is allowed.", new Object[0]);
                }
                this.q = true;
            } else if (annotation instanceof retrofit2.z.e) {
                if (this.q) {
                    throw x.m(this.f12925b, "Only one encoding annotation is allowed.", new Object[0]);
                }
                this.p = true;
            }
        }

        private o<?> f(int i, Type type, Annotation[] annotationArr, boolean z) {
            o<?> oVar;
            if (annotationArr != null) {
                oVar = null;
                for (Annotation annotation : annotationArr) {
                    o<?> oVarG = g(i, type, annotationArr, annotation);
                    if (oVarG != null) {
                        if (oVar != null) {
                            throw x.o(this.f12925b, i, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                        }
                        oVar = oVarG;
                    }
                }
            } else {
                oVar = null;
            }
            if (oVar != null) {
                return oVar;
            }
            if (z) {
                try {
                    if (x.h(type) == kotlin.m.a.class) {
                        this.w = true;
                        return null;
                    }
                } catch (NoClassDefFoundError unused) {
                }
            }
            throw x.o(this.f12925b, i, "No Retrofit annotation found.", new Object[0]);
        }

        private o<?> g(int i, Type type, Annotation[] annotationArr, Annotation annotation) {
            if (annotation instanceof retrofit2.z.y) {
                j(i, type);
                if (this.m) {
                    throw x.o(this.f12925b, i, "Multiple @Url method annotations found.", new Object[0]);
                }
                if (this.i) {
                    throw x.o(this.f12925b, i, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.j) {
                    throw x.o(this.f12925b, i, "A @Url parameter must not come after a @Query.", new Object[0]);
                }
                if (this.k) {
                    throw x.o(this.f12925b, i, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                }
                if (this.l) {
                    throw x.o(this.f12925b, i, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                }
                if (this.r != null) {
                    throw x.o(this.f12925b, i, "@Url cannot be used with @%s URL", this.n);
                }
                this.m = true;
                if (type == z.class || type == String.class || type == URI.class || ((type instanceof Class) && "android.net.Uri".equals(((Class) type).getName()))) {
                    return new o.p(this.f12925b, i);
                }
                throw x.o(this.f12925b, i, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
            }
            if (annotation instanceof retrofit2.z.s) {
                j(i, type);
                if (this.j) {
                    throw x.o(this.f12925b, i, "A @Path parameter must not come after a @Query.", new Object[0]);
                }
                if (this.k) {
                    throw x.o(this.f12925b, i, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                }
                if (this.l) {
                    throw x.o(this.f12925b, i, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                }
                if (this.m) {
                    throw x.o(this.f12925b, i, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.r == null) {
                    throw x.o(this.f12925b, i, "@Path can only be used with relative url on @%s", this.n);
                }
                this.i = true;
                retrofit2.z.s sVar = (retrofit2.z.s) annotation;
                String strValue = sVar.value();
                i(i, strValue);
                return new o.k(this.f12925b, i, strValue, this.f12924a.i(type, annotationArr), sVar.encoded());
            }
            if (annotation instanceof retrofit2.z.t) {
                j(i, type);
                retrofit2.z.t tVar = (retrofit2.z.t) annotation;
                String strValue2 = tVar.value();
                boolean zEncoded = tVar.encoded();
                Class<?> clsH = x.h(type);
                this.j = true;
                if (!Iterable.class.isAssignableFrom(clsH)) {
                    return clsH.isArray() ? new o.l(strValue2, this.f12924a.i(a(clsH.getComponentType()), annotationArr), zEncoded).b() : new o.l(strValue2, this.f12924a.i(type, annotationArr), zEncoded);
                }
                if (type instanceof ParameterizedType) {
                    return new o.l(strValue2, this.f12924a.i(x.g(0, (ParameterizedType) type), annotationArr), zEncoded).c();
                }
                throw x.o(this.f12925b, i, clsH.getSimpleName() + " must include generic type (e.g., " + clsH.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof retrofit2.z.v) {
                j(i, type);
                boolean zEncoded2 = ((retrofit2.z.v) annotation).encoded();
                Class<?> clsH2 = x.h(type);
                this.k = true;
                if (!Iterable.class.isAssignableFrom(clsH2)) {
                    return clsH2.isArray() ? new o.n(this.f12924a.i(a(clsH2.getComponentType()), annotationArr), zEncoded2).b() : new o.n(this.f12924a.i(type, annotationArr), zEncoded2);
                }
                if (type instanceof ParameterizedType) {
                    return new o.n(this.f12924a.i(x.g(0, (ParameterizedType) type), annotationArr), zEncoded2).c();
                }
                throw x.o(this.f12925b, i, clsH2.getSimpleName() + " must include generic type (e.g., " + clsH2.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof retrofit2.z.u) {
                j(i, type);
                Class<?> clsH3 = x.h(type);
                this.l = true;
                if (!Map.class.isAssignableFrom(clsH3)) {
                    throw x.o(this.f12925b, i, "@QueryMap parameter type must be Map.", new Object[0]);
                }
                Type typeI = x.i(type, clsH3, Map.class);
                if (!(typeI instanceof ParameterizedType)) {
                    throw x.o(this.f12925b, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType = (ParameterizedType) typeI;
                Type typeG = x.g(0, parameterizedType);
                if (String.class == typeG) {
                    return new o.m(this.f12925b, i, this.f12924a.i(x.g(1, parameterizedType), annotationArr), ((retrofit2.z.u) annotation).encoded());
                }
                throw x.o(this.f12925b, i, "@QueryMap keys must be of type String: " + typeG, new Object[0]);
            }
            if (annotation instanceof retrofit2.z.i) {
                j(i, type);
                String strValue3 = ((retrofit2.z.i) annotation).value();
                Class<?> clsH4 = x.h(type);
                if (!Iterable.class.isAssignableFrom(clsH4)) {
                    return clsH4.isArray() ? new o.f(strValue3, this.f12924a.i(a(clsH4.getComponentType()), annotationArr)).b() : new o.f(strValue3, this.f12924a.i(type, annotationArr));
                }
                if (type instanceof ParameterizedType) {
                    return new o.f(strValue3, this.f12924a.i(x.g(0, (ParameterizedType) type), annotationArr)).c();
                }
                throw x.o(this.f12925b, i, clsH4.getSimpleName() + " must include generic type (e.g., " + clsH4.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof retrofit2.z.j) {
                if (type == y.class) {
                    return new o.h(this.f12925b, i);
                }
                j(i, type);
                Class<?> clsH5 = x.h(type);
                if (!Map.class.isAssignableFrom(clsH5)) {
                    throw x.o(this.f12925b, i, "@HeaderMap parameter type must be Map.", new Object[0]);
                }
                Type typeI2 = x.i(type, clsH5, Map.class);
                if (!(typeI2 instanceof ParameterizedType)) {
                    throw x.o(this.f12925b, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType2 = (ParameterizedType) typeI2;
                Type typeG2 = x.g(0, parameterizedType2);
                if (String.class == typeG2) {
                    return new o.g(this.f12925b, i, this.f12924a.i(x.g(1, parameterizedType2), annotationArr));
                }
                throw x.o(this.f12925b, i, "@HeaderMap keys must be of type String: " + typeG2, new Object[0]);
            }
            if (annotation instanceof retrofit2.z.c) {
                j(i, type);
                if (!this.p) {
                    throw x.o(this.f12925b, i, "@Field parameters can only be used with form encoding.", new Object[0]);
                }
                retrofit2.z.c cVar = (retrofit2.z.c) annotation;
                String strValue4 = cVar.value();
                boolean zEncoded3 = cVar.encoded();
                this.f12929f = true;
                Class<?> clsH6 = x.h(type);
                if (!Iterable.class.isAssignableFrom(clsH6)) {
                    return clsH6.isArray() ? new o.d(strValue4, this.f12924a.i(a(clsH6.getComponentType()), annotationArr), zEncoded3).b() : new o.d(strValue4, this.f12924a.i(type, annotationArr), zEncoded3);
                }
                if (type instanceof ParameterizedType) {
                    return new o.d(strValue4, this.f12924a.i(x.g(0, (ParameterizedType) type), annotationArr), zEncoded3).c();
                }
                throw x.o(this.f12925b, i, clsH6.getSimpleName() + " must include generic type (e.g., " + clsH6.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof retrofit2.z.d) {
                j(i, type);
                if (!this.p) {
                    throw x.o(this.f12925b, i, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
                }
                Class<?> clsH7 = x.h(type);
                if (!Map.class.isAssignableFrom(clsH7)) {
                    throw x.o(this.f12925b, i, "@FieldMap parameter type must be Map.", new Object[0]);
                }
                Type typeI3 = x.i(type, clsH7, Map.class);
                if (!(typeI3 instanceof ParameterizedType)) {
                    throw x.o(this.f12925b, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType3 = (ParameterizedType) typeI3;
                Type typeG3 = x.g(0, parameterizedType3);
                if (String.class == typeG3) {
                    h hVarI = this.f12924a.i(x.g(1, parameterizedType3), annotationArr);
                    this.f12929f = true;
                    return new o.e(this.f12925b, i, hVarI, ((retrofit2.z.d) annotation).encoded());
                }
                throw x.o(this.f12925b, i, "@FieldMap keys must be of type String: " + typeG3, new Object[0]);
            }
            if (annotation instanceof retrofit2.z.q) {
                j(i, type);
                if (!this.q) {
                    throw x.o(this.f12925b, i, "@Part parameters can only be used with multipart encoding.", new Object[0]);
                }
                retrofit2.z.q qVar = (retrofit2.z.q) annotation;
                this.g = true;
                String strValue5 = qVar.value();
                Class<?> clsH8 = x.h(type);
                if (strValue5.isEmpty()) {
                    if (!Iterable.class.isAssignableFrom(clsH8)) {
                        if (clsH8.isArray()) {
                            if (c0.b.class.isAssignableFrom(clsH8.getComponentType())) {
                                return o.C0364o.f12902a.b();
                            }
                            throw x.o(this.f12925b, i, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                        }
                        if (c0.b.class.isAssignableFrom(clsH8)) {
                            return o.C0364o.f12902a;
                        }
                        throw x.o(this.f12925b, i, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                    }
                    if (type instanceof ParameterizedType) {
                        if (c0.b.class.isAssignableFrom(x.h(x.g(0, (ParameterizedType) type)))) {
                            return o.C0364o.f12902a.c();
                        }
                        throw x.o(this.f12925b, i, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                    }
                    throw x.o(this.f12925b, i, clsH8.getSimpleName() + " must include generic type (e.g., " + clsH8.getSimpleName() + "<String>)", new Object[0]);
                }
                y yVarG = y.g("Content-Disposition", "form-data; name=\"" + strValue5 + "\"", "Content-Transfer-Encoding", qVar.encoding());
                if (!Iterable.class.isAssignableFrom(clsH8)) {
                    if (!clsH8.isArray()) {
                        if (c0.b.class.isAssignableFrom(clsH8)) {
                            throw x.o(this.f12925b, i, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                        }
                        return new o.i(this.f12925b, i, yVarG, this.f12924a.g(type, annotationArr, this.f12926c));
                    }
                    Class<?> clsA = a(clsH8.getComponentType());
                    if (c0.b.class.isAssignableFrom(clsA)) {
                        throw x.o(this.f12925b, i, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                    }
                    return new o.i(this.f12925b, i, yVarG, this.f12924a.g(clsA, annotationArr, this.f12926c)).b();
                }
                if (type instanceof ParameterizedType) {
                    Type typeG4 = x.g(0, (ParameterizedType) type);
                    if (c0.b.class.isAssignableFrom(x.h(typeG4))) {
                        throw x.o(this.f12925b, i, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                    }
                    return new o.i(this.f12925b, i, yVarG, this.f12924a.g(typeG4, annotationArr, this.f12926c)).c();
                }
                throw x.o(this.f12925b, i, clsH8.getSimpleName() + " must include generic type (e.g., " + clsH8.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof retrofit2.z.r) {
                j(i, type);
                if (!this.q) {
                    throw x.o(this.f12925b, i, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
                }
                this.g = true;
                Class<?> clsH9 = x.h(type);
                if (!Map.class.isAssignableFrom(clsH9)) {
                    throw x.o(this.f12925b, i, "@PartMap parameter type must be Map.", new Object[0]);
                }
                Type typeI4 = x.i(type, clsH9, Map.class);
                if (!(typeI4 instanceof ParameterizedType)) {
                    throw x.o(this.f12925b, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType4 = (ParameterizedType) typeI4;
                Type typeG5 = x.g(0, parameterizedType4);
                if (String.class == typeG5) {
                    Type typeG6 = x.g(1, parameterizedType4);
                    if (c0.b.class.isAssignableFrom(x.h(typeG6))) {
                        throw x.o(this.f12925b, i, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                    }
                    return new o.j(this.f12925b, i, this.f12924a.g(typeG6, annotationArr, this.f12926c), ((retrofit2.z.r) annotation).encoding());
                }
                throw x.o(this.f12925b, i, "@PartMap keys must be of type String: " + typeG5, new Object[0]);
            }
            if (annotation instanceof retrofit2.z.a) {
                j(i, type);
                if (this.p || this.q) {
                    throw x.o(this.f12925b, i, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
                }
                if (this.h) {
                    throw x.o(this.f12925b, i, "Multiple @Body method annotations found.", new Object[0]);
                }
                try {
                    h hVarG = this.f12924a.g(type, annotationArr, this.f12926c);
                    this.h = true;
                    return new o.c(this.f12925b, i, hVarG);
                } catch (RuntimeException e2) {
                    throw x.p(this.f12925b, e2, i, "Unable to create @Body converter for %s", type);
                }
            }
            if (!(annotation instanceof retrofit2.z.x)) {
                return null;
            }
            j(i, type);
            Class<?> clsH10 = x.h(type);
            for (int i2 = i - 1; i2 >= 0; i2--) {
                o<?> oVar = this.v[i2];
                if ((oVar instanceof o.q) && ((o.q) oVar).f12905a.equals(clsH10)) {
                    throw x.o(this.f12925b, i, "@Tag type " + clsH10.getName() + " is duplicate of parameter #" + (i2 + 1) + " and would always overwrite its value.", new Object[0]);
                }
            }
            return new o.q(clsH10);
        }

        static Set<String> h(String str) {
            Matcher matcher = x.matcher(str);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            while (matcher.find()) {
                linkedHashSet.add(matcher.group(1));
            }
            return linkedHashSet;
        }

        private void i(int i, String str) {
            if (!y.matcher(str).matches()) {
                throw x.o(this.f12925b, i, "@Path parameter name must match %s. Found: %s", x.pattern(), str);
            }
            if (!this.u.contains(str)) {
                throw x.o(this.f12925b, i, "URL \"%s\" does not contain \"{%s}\".", this.r, str);
            }
        }

        private void j(int i, Type type) {
            if (x.j(type)) {
                throw x.o(this.f12925b, i, "Parameter type must not include a type variable or wildcard: %s", type);
            }
        }

        r b() {
            for (Annotation annotation : this.f12926c) {
                e(annotation);
            }
            if (this.n == null) {
                throw x.m(this.f12925b, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
            }
            if (!this.o) {
                if (this.q) {
                    throw x.m(this.f12925b, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                }
                if (this.p) {
                    throw x.m(this.f12925b, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                }
            }
            int length = this.f12927d.length;
            this.v = new o[length];
            int i = length - 1;
            int i2 = 0;
            while (true) {
                boolean z = true;
                if (i2 >= length) {
                    break;
                }
                o<?>[] oVarArr = this.v;
                Type type = this.f12928e[i2];
                Annotation[] annotationArr = this.f12927d[i2];
                if (i2 != i) {
                    z = false;
                }
                oVarArr[i2] = f(i2, type, annotationArr, z);
                i2++;
            }
            if (this.r == null && !this.m) {
                throw x.m(this.f12925b, "Missing either @%s URL or @Url parameter.", this.n);
            }
            boolean z2 = this.p;
            if (!z2 && !this.q && !this.o && this.h) {
                throw x.m(this.f12925b, "Non-body HTTP method cannot contain @Body.", new Object[0]);
            }
            if (z2 && !this.f12929f) {
                throw x.m(this.f12925b, "Form-encoded method must contain at least one @Field.", new Object[0]);
            }
            if (!this.q || this.g) {
                return new r(this);
            }
            throw x.m(this.f12925b, "Multipart method must contain at least one @Part.", new Object[0]);
        }
    }

    r(a aVar) {
        this.f12918a = aVar.f12925b;
        this.f12919b = aVar.f12924a.f12934c;
        this.f12920c = aVar.n;
        this.f12921d = aVar.r;
        this.f12922e = aVar.s;
        this.f12923f = aVar.t;
        this.g = aVar.o;
        this.h = aVar.p;
        this.i = aVar.q;
        this.j = aVar.v;
        this.k = aVar.w;
    }

    static r b(t tVar, Method method) {
        return new a(tVar, method).b();
    }

    g0 a(Object[] objArr) throws IOException {
        o<?>[] oVarArr = this.j;
        int length = objArr.length;
        if (length != oVarArr.length) {
            throw new IllegalArgumentException("Argument count (" + length + ") doesn't match expected count (" + oVarArr.length + ")");
        }
        q qVar = new q(this.f12920c, this.f12919b, this.f12921d, this.f12922e, this.f12923f, this.g, this.h, this.i);
        if (this.k) {
            length--;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            arrayList.add(objArr[i]);
            oVarArr[i].a(qVar, objArr[i]);
        }
        g0.a aVarK = qVar.k();
        aVarK.f(k.class, new k(this.f12918a, arrayList));
        return aVarK.a();
    }
}
