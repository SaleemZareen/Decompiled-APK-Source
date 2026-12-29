package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: CallAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
public interface e<R, T> {

    /* JADX INFO: compiled from: CallAdapter.java */
    public static abstract class a {
        protected static Type b(int i, ParameterizedType parameterizedType) {
            return x.g(i, parameterizedType);
        }

        protected static Class<?> c(Type type) {
            return x.h(type);
        }

        public abstract e<?, ?> a(Type type, Annotation[] annotationArr, t tVar);
    }

    Type a();

    T b(d<R> dVar);
}
