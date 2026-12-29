package retrofit2;

import e.j0;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: compiled from: OptionalConverterFactory.java */
/* JADX INFO: loaded from: classes2.dex */
@IgnoreJRERequirement
final class n extends h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final h.a f12859a = new n();

    /* JADX INFO: compiled from: OptionalConverterFactory.java */
    @IgnoreJRERequirement
    static final class a<T> implements h<j0, Optional<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final h<j0, T> f12860a;

        a(h<j0, T> hVar) {
            this.f12860a = hVar;
        }

        @Override // retrofit2.h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Optional<T> a(j0 j0Var) throws IOException {
            return Optional.ofNullable(this.f12860a.a(j0Var));
        }
    }

    n() {
    }

    @Override // retrofit2.h.a
    public h<j0, ?> d(Type type, Annotation[] annotationArr, t tVar) {
        if (h.a.b(type) != Optional.class) {
            return null;
        }
        return new a(tVar.h(h.a.a(0, (ParameterizedType) type), annotationArr));
    }
}
