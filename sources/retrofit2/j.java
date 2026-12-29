package retrofit2;

import e.i0;
import e.j0;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: HttpServiceMethod.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class j<ResponseT, ReturnT> extends u<ReturnT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f12840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e.j.a f12841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h<j0, ResponseT> f12842c;

    /* JADX INFO: compiled from: HttpServiceMethod.java */
    static final class a<ResponseT, ReturnT> extends j<ResponseT, ReturnT> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final e<ResponseT, ReturnT> f12843d;

        a(r rVar, e.j.a aVar, h<j0, ResponseT> hVar, e<ResponseT, ReturnT> eVar) {
            super(rVar, aVar, hVar);
            this.f12843d = eVar;
        }

        @Override // retrofit2.j
        protected ReturnT c(d<ResponseT> dVar, Object[] objArr) {
            return this.f12843d.b(dVar);
        }
    }

    /* JADX INFO: compiled from: HttpServiceMethod.java */
    static final class b<ResponseT> extends j<ResponseT, Object> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final e<ResponseT, d<ResponseT>> f12844d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f12845e;

        b(r rVar, e.j.a aVar, h<j0, ResponseT> hVar, e<ResponseT, d<ResponseT>> eVar, boolean z) {
            super(rVar, aVar, hVar);
            this.f12844d = eVar;
            this.f12845e = z;
        }

        @Override // retrofit2.j
        protected Object c(d<ResponseT> dVar, Object[] objArr) {
            d<ResponseT> dVarB = this.f12844d.b(dVar);
            kotlin.m.a aVar = (kotlin.m.a) objArr[objArr.length - 1];
            try {
                return this.f12845e ? l.b(dVarB, aVar) : l.a(dVarB, aVar);
            } catch (Exception e2) {
                return l.d(e2, aVar);
            }
        }
    }

    /* JADX INFO: compiled from: HttpServiceMethod.java */
    static final class c<ResponseT> extends j<ResponseT, Object> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final e<ResponseT, d<ResponseT>> f12846d;

        c(r rVar, e.j.a aVar, h<j0, ResponseT> hVar, e<ResponseT, d<ResponseT>> eVar) {
            super(rVar, aVar, hVar);
            this.f12846d = eVar;
        }

        @Override // retrofit2.j
        protected Object c(d<ResponseT> dVar, Object[] objArr) {
            d<ResponseT> dVarB = this.f12846d.b(dVar);
            kotlin.m.a aVar = (kotlin.m.a) objArr[objArr.length - 1];
            try {
                return l.c(dVarB, aVar);
            } catch (Exception e2) {
                return l.d(e2, aVar);
            }
        }
    }

    j(r rVar, e.j.a aVar, h<j0, ResponseT> hVar) {
        this.f12840a = rVar;
        this.f12841b = aVar;
        this.f12842c = hVar;
    }

    private static <ResponseT, ReturnT> e<ResponseT, ReturnT> d(t tVar, Method method, Type type, Annotation[] annotationArr) {
        try {
            return (e<ResponseT, ReturnT>) tVar.a(type, annotationArr);
        } catch (RuntimeException e2) {
            throw x.n(method, e2, "Unable to create call adapter for %s", type);
        }
    }

    private static <ResponseT> h<j0, ResponseT> e(t tVar, Method method, Type type) {
        try {
            return tVar.h(type, method.getAnnotations());
        } catch (RuntimeException e2) {
            throw x.n(method, e2, "Unable to create converter for %s", type);
        }
    }

    static <ResponseT, ReturnT> j<ResponseT, ReturnT> f(t tVar, Method method, r rVar) {
        Type genericReturnType;
        boolean z;
        boolean z2 = rVar.k;
        Annotation[] annotations = method.getAnnotations();
        if (z2) {
            Type[] genericParameterTypes = method.getGenericParameterTypes();
            Type typeF = x.f(0, (ParameterizedType) genericParameterTypes[genericParameterTypes.length - 1]);
            if (x.h(typeF) == s.class && (typeF instanceof ParameterizedType)) {
                typeF = x.g(0, (ParameterizedType) typeF);
                z = true;
            } else {
                z = false;
            }
            genericReturnType = new x.b(null, d.class, typeF);
            annotations = w.a(annotations);
        } else {
            genericReturnType = method.getGenericReturnType();
            z = false;
        }
        e eVarD = d(tVar, method, genericReturnType, annotations);
        Type typeA = eVarD.a();
        if (typeA == i0.class) {
            throw x.m(method, "'" + x.h(typeA).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
        }
        if (typeA == s.class) {
            throw x.m(method, "Response must include generic type (e.g., Response<String>)", new Object[0]);
        }
        if (rVar.f12920c.equals("HEAD") && !Void.class.equals(typeA)) {
            throw x.m(method, "HEAD method must use Void as response type.", new Object[0]);
        }
        h hVarE = e(tVar, method, typeA);
        e.j.a aVar = tVar.f12933b;
        if (z2) {
            return z ? new c(rVar, aVar, hVarE, eVarD) : new b(rVar, aVar, hVarE, eVarD, false);
        }
        return new a(rVar, aVar, hVarE, eVarD);
    }

    @Override // retrofit2.u
    final ReturnT a(Object[] objArr) {
        return c(new m(this.f12840a, objArr, this.f12841b, this.f12842c), objArr);
    }

    protected abstract ReturnT c(d<ResponseT> dVar, Object[] objArr);
}
