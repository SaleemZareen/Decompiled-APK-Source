package retrofit2;

import e.h0;
import e.j0;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: Converter.java */
/* JADX INFO: loaded from: classes2.dex */
public interface h<F, T> {

    /* JADX INFO: compiled from: Converter.java */
    public static abstract class a {
        protected static Type a(int i, ParameterizedType parameterizedType) {
            return x.g(i, parameterizedType);
        }

        protected static Class<?> b(Type type) {
            return x.h(type);
        }

        public h<?, h0> c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, t tVar) {
            return null;
        }

        public h<j0, ?> d(Type type, Annotation[] annotationArr, t tVar) {
            return null;
        }

        public h<?, String> e(Type type, Annotation[] annotationArr, t tVar) {
            return null;
        }
    }

    T a(F f2) throws IOException;
}
