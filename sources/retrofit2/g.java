package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: compiled from: CompletableFutureCallAdapterFactory.java */
/* JADX INFO: loaded from: classes2.dex */
@IgnoreJRERequirement
final class g extends e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final e.a f12829a = new g();

    /* JADX INFO: compiled from: CompletableFutureCallAdapterFactory.java */
    @IgnoreJRERequirement
    private static final class a<R> implements e<R, CompletableFuture<R>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Type f12830a;

        /* JADX INFO: renamed from: retrofit2.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CompletableFutureCallAdapterFactory.java */
        @IgnoreJRERequirement
        private class C0363a implements f<R> {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private final CompletableFuture<R> f12831f;

            public C0363a(a aVar, CompletableFuture<R> completableFuture) {
                this.f12831f = completableFuture;
            }

            @Override // retrofit2.f
            public void a(d<R> dVar, s<R> sVar) {
                if (sVar.d()) {
                    this.f12831f.complete(sVar.a());
                } else {
                    this.f12831f.completeExceptionally(new HttpException(sVar));
                }
            }

            @Override // retrofit2.f
            public void b(d<R> dVar, Throwable th) {
                this.f12831f.completeExceptionally(th);
            }
        }

        a(Type type) {
            this.f12830a = type;
        }

        @Override // retrofit2.e
        public Type a() {
            return this.f12830a;
        }

        @Override // retrofit2.e
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public CompletableFuture<R> b(d<R> dVar) {
            b bVar = new b(dVar);
            dVar.B1(new C0363a(this, bVar));
            return bVar;
        }
    }

    /* JADX INFO: compiled from: CompletableFutureCallAdapterFactory.java */
    @IgnoreJRERequirement
    private static final class b<T> extends CompletableFuture<T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final d<?> f12832f;

        b(d<?> dVar) {
            this.f12832f = dVar;
        }

        @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
        public boolean cancel(boolean z) {
            if (z) {
                this.f12832f.cancel();
            }
            return super.cancel(z);
        }
    }

    /* JADX INFO: compiled from: CompletableFutureCallAdapterFactory.java */
    @IgnoreJRERequirement
    private static final class c<R> implements e<R, CompletableFuture<s<R>>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Type f12833a;

        /* JADX INFO: compiled from: CompletableFutureCallAdapterFactory.java */
        @IgnoreJRERequirement
        private class a implements f<R> {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private final CompletableFuture<s<R>> f12834f;

            public a(c cVar, CompletableFuture<s<R>> completableFuture) {
                this.f12834f = completableFuture;
            }

            @Override // retrofit2.f
            public void a(d<R> dVar, s<R> sVar) {
                this.f12834f.complete(sVar);
            }

            @Override // retrofit2.f
            public void b(d<R> dVar, Throwable th) {
                this.f12834f.completeExceptionally(th);
            }
        }

        c(Type type) {
            this.f12833a = type;
        }

        @Override // retrofit2.e
        public Type a() {
            return this.f12833a;
        }

        @Override // retrofit2.e
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public CompletableFuture<s<R>> b(d<R> dVar) {
            b bVar = new b(dVar);
            dVar.B1(new a(this, bVar));
            return bVar;
        }
    }

    g() {
    }

    @Override // retrofit2.e.a
    public e<?, ?> a(Type type, Annotation[] annotationArr, t tVar) {
        if (e.a.c(type) != CompletableFuture.class) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
        }
        Type typeB = e.a.b(0, (ParameterizedType) type);
        if (e.a.c(typeB) != s.class) {
            return new a(typeB);
        }
        if (typeB instanceof ParameterizedType) {
            return new c(e.a.b(0, (ParameterizedType) typeB));
        }
        throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
    }
}
