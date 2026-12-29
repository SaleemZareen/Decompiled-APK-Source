package retrofit2;

import e.g0;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: DefaultCallAdapterFactory.java */
/* JADX INFO: loaded from: classes2.dex */
final class i extends e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f12835a;

    /* JADX INFO: compiled from: DefaultCallAdapterFactory.java */
    class a implements e<Object, d<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Type f12836a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Executor f12837b;

        a(i iVar, Type type, Executor executor) {
            this.f12836a = type;
            this.f12837b = executor;
        }

        @Override // retrofit2.e
        public Type a() {
            return this.f12836a;
        }

        @Override // retrofit2.e
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public d<Object> b(d<Object> dVar) {
            Executor executor = this.f12837b;
            return executor == null ? dVar : new b(executor, dVar);
        }
    }

    /* JADX INFO: compiled from: DefaultCallAdapterFactory.java */
    static final class b<T> implements d<T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final Executor f12838f;
        final d<T> g;

        /* JADX INFO: compiled from: DefaultCallAdapterFactory.java */
        class a implements f<T> {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ f f12839f;

            a(f fVar) {
                this.f12839f = fVar;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public /* synthetic */ void d(f fVar, Throwable th) {
                fVar.b(b.this, th);
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public /* synthetic */ void f(f fVar, s sVar) {
                if (b.this.g.x()) {
                    fVar.b(b.this, new IOException("Canceled"));
                } else {
                    fVar.a(b.this, sVar);
                }
            }

            @Override // retrofit2.f
            public void a(d<T> dVar, final s<T> sVar) {
                Executor executor = b.this.f12838f;
                final f fVar = this.f12839f;
                executor.execute(new Runnable() { // from class: retrofit2.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f12821f.f(fVar, sVar);
                    }
                });
            }

            @Override // retrofit2.f
            public void b(d<T> dVar, final Throwable th) {
                Executor executor = b.this.f12838f;
                final f fVar = this.f12839f;
                executor.execute(new Runnable() { // from class: retrofit2.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f12804f.d(fVar, th);
                    }
                });
            }
        }

        b(Executor executor, d<T> dVar) {
            this.f12838f = executor;
            this.g = dVar;
        }

        @Override // retrofit2.d
        public void B1(f<T> fVar) {
            Objects.requireNonNull(fVar, "callback == null");
            this.g.B1(new a(fVar));
        }

        @Override // retrofit2.d
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public d<T> clone() {
            return new b(this.f12838f, this.g.clone());
        }

        @Override // retrofit2.d
        public void cancel() {
            this.g.cancel();
        }

        @Override // retrofit2.d
        public s<T> j() throws IOException {
            return this.g.j();
        }

        @Override // retrofit2.d
        public g0 n() {
            return this.g.n();
        }

        @Override // retrofit2.d
        public boolean x() {
            return this.g.x();
        }
    }

    i(Executor executor) {
        this.f12835a = executor;
    }

    @Override // retrofit2.e.a
    public e<?, ?> a(Type type, Annotation[] annotationArr, t tVar) {
        if (e.a.c(type) != d.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            return new a(this, x.g(0, (ParameterizedType) type), x.l(annotationArr, v.class) ? null : this.f12835a);
        }
        throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
    }
}
