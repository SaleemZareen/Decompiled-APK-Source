package retrofit2;

import e.h0;
import e.j0;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: BuiltInConverters.java */
/* JADX INFO: loaded from: classes2.dex */
final class c extends h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f12822a = true;

    /* JADX INFO: compiled from: BuiltInConverters.java */
    static final class a implements h<j0, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final a f12823a = new a();

        a() {
        }

        @Override // retrofit2.h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public j0 a(j0 j0Var) throws IOException {
            try {
                return x.a(j0Var);
            } finally {
                j0Var.close();
            }
        }
    }

    /* JADX INFO: compiled from: BuiltInConverters.java */
    static final class b implements h<h0, h0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f12824a = new b();

        b() {
        }

        @Override // retrofit2.h
        public /* bridge */ /* synthetic */ h0 a(h0 h0Var) throws IOException {
            h0 h0Var2 = h0Var;
            b(h0Var2);
            return h0Var2;
        }

        public h0 b(h0 h0Var) {
            return h0Var;
        }
    }

    /* JADX INFO: renamed from: retrofit2.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BuiltInConverters.java */
    static final class C0362c implements h<j0, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C0362c f12825a = new C0362c();

        C0362c() {
        }

        @Override // retrofit2.h
        public /* bridge */ /* synthetic */ j0 a(j0 j0Var) throws IOException {
            j0 j0Var2 = j0Var;
            b(j0Var2);
            return j0Var2;
        }

        public j0 b(j0 j0Var) {
            return j0Var;
        }
    }

    /* JADX INFO: compiled from: BuiltInConverters.java */
    static final class d implements h<Object, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final d f12826a = new d();

        d() {
        }

        @Override // retrofit2.h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public String a(Object obj) {
            return obj.toString();
        }
    }

    /* JADX INFO: compiled from: BuiltInConverters.java */
    static final class e implements h<j0, kotlin.l> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final e f12827a = new e();

        e() {
        }

        @Override // retrofit2.h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public kotlin.l a(j0 j0Var) {
            j0Var.close();
            return kotlin.l.f12215a;
        }
    }

    /* JADX INFO: compiled from: BuiltInConverters.java */
    static final class f implements h<j0, Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final f f12828a = new f();

        f() {
        }

        @Override // retrofit2.h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(j0 j0Var) {
            j0Var.close();
            return null;
        }
    }

    c() {
    }

    @Override // retrofit2.h.a
    public h<?, h0> c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, t tVar) {
        if (h0.class.isAssignableFrom(x.h(type))) {
            return b.f12824a;
        }
        return null;
    }

    @Override // retrofit2.h.a
    public h<j0, ?> d(Type type, Annotation[] annotationArr, t tVar) {
        if (type == j0.class) {
            return x.l(annotationArr, retrofit2.z.w.class) ? C0362c.f12825a : a.f12823a;
        }
        if (type == Void.class) {
            return f.f12828a;
        }
        if (!this.f12822a || type != kotlin.l.class) {
            return null;
        }
        try {
            return e.f12827a;
        } catch (NoClassDefFoundError unused) {
            this.f12822a = false;
            return null;
        }
    }
}
