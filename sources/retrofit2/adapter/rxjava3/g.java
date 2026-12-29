package retrofit2.adapter.rxjava3;

import c.a.a.b.h;
import c.a.a.b.i;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import retrofit2.s;
import retrofit2.t;

/* JADX INFO: compiled from: RxJava3CallAdapterFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends retrofit2.e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f12819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f12820b;

    private g(h hVar, boolean z) {
        this.f12819a = hVar;
        this.f12820b = z;
    }

    public static g d() {
        return new g(null, true);
    }

    @Override // retrofit2.e.a
    public retrofit2.e<?, ?> a(Type type, Annotation[] annotationArr, t tVar) {
        Type typeB;
        boolean z;
        boolean z2;
        String str;
        Class<?> clsC = retrofit2.e.a.c(type);
        if (clsC == c.a.a.b.b.class) {
            return new f(Void.class, this.f12819a, this.f12820b, false, true, false, false, false, true);
        }
        boolean z3 = clsC == c.a.a.b.c.class;
        boolean z4 = clsC == i.class;
        boolean z5 = clsC == c.a.a.b.d.class;
        if (clsC != c.a.a.b.e.class && !z3 && !z4 && !z5) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            if (z3) {
                str = "Flowable";
            } else if (z4) {
                str = "Single";
            } else {
                str = z5 ? "Maybe" : "Observable";
            }
            throw new IllegalStateException(str + " return type must be parameterized as " + str + "<Foo> or " + str + "<? extends Foo>");
        }
        Type typeB2 = retrofit2.e.a.b(0, (ParameterizedType) type);
        Class<?> clsC2 = retrofit2.e.a.c(typeB2);
        if (clsC2 != s.class) {
            if (clsC2 != d.class) {
                typeB = typeB2;
                z = false;
                z2 = true;
            } else {
                if (!(typeB2 instanceof ParameterizedType)) {
                    throw new IllegalStateException("Result must be parameterized as Result<Foo> or Result<? extends Foo>");
                }
                typeB = retrofit2.e.a.b(0, (ParameterizedType) typeB2);
                z = true;
            }
            return new f(typeB, this.f12819a, this.f12820b, z, z2, z3, z4, z5, false);
        }
        if (!(typeB2 instanceof ParameterizedType)) {
            throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
        }
        typeB = retrofit2.e.a.b(0, (ParameterizedType) typeB2);
        z = false;
        z2 = false;
        return new f(typeB, this.f12819a, this.f12820b, z, z2, z3, z4, z5, false);
    }
}
