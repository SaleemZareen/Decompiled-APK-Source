package retrofit2;

import java.lang.reflect.Method;
import kotlin.KotlinNullPointerException;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.Dispatchers;
import me.zhanghai.android.materialprogressbar.R;

/* JADX INFO: compiled from: KotlinExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<java.lang.Throwable, kotlin.l>] */
    /* JADX INFO: compiled from: KotlinExtensions.kt */
    static final class a extends kotlin.n.c.g {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ retrofit2.d f12849f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(retrofit2.d dVar) {
            super(1);
            this.f12849f = dVar;
        }
    }

    /* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<java.lang.Throwable, kotlin.l>] */
    /* JADX INFO: compiled from: KotlinExtensions.kt */
    static final class b extends kotlin.n.c.g {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ retrofit2.d f12850f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(retrofit2.d dVar) {
            super(1);
            this.f12850f = dVar;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: KotlinExtensions.kt */
    public static final class c<T> implements retrofit2.f<T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ CancellableContinuation f12851f;

        c(CancellableContinuation cancellableContinuation) {
            this.f12851f = cancellableContinuation;
        }

        @Override // retrofit2.f
        public void a(retrofit2.d<T> dVar, s<T> sVar) {
            kotlin.n.c.f.c(dVar, "call");
            kotlin.n.c.f.c(sVar, "response");
            if (!sVar.d()) {
                kotlin.m.a aVar = this.f12851f;
                HttpException httpException = new HttpException(sVar);
                kotlin.h.a aVar2 = kotlin.h.f12211f;
                Object objA = kotlin.i.a(httpException);
                kotlin.h.a(objA);
                aVar.a(objA);
                return;
            }
            T tA = sVar.a();
            if (tA != null) {
                kotlin.m.a aVar3 = this.f12851f;
                kotlin.h.a aVar4 = kotlin.h.f12211f;
                kotlin.h.a(tA);
                aVar3.a(tA);
                return;
            }
            Object objH = dVar.n().h(k.class);
            if (objH == null) {
                kotlin.n.c.f.f();
                throw null;
            }
            kotlin.n.c.f.b(objH, "call.request().tag(Invocation::class.java)!!");
            Method methodA = ((k) objH).a();
            StringBuilder sb = new StringBuilder();
            sb.append("Response from ");
            kotlin.n.c.f.b(methodA, "method");
            Class<?> declaringClass = methodA.getDeclaringClass();
            kotlin.n.c.f.b(declaringClass, "method.declaringClass");
            sb.append(declaringClass.getName());
            sb.append('.');
            sb.append(methodA.getName());
            sb.append(" was null but response body type was declared as non-null");
            KotlinNullPointerException kotlinNullPointerException = new KotlinNullPointerException(sb.toString());
            kotlin.m.a aVar5 = this.f12851f;
            kotlin.h.a aVar6 = kotlin.h.f12211f;
            Object objA2 = kotlin.i.a(kotlinNullPointerException);
            kotlin.h.a(objA2);
            aVar5.a(objA2);
        }

        @Override // retrofit2.f
        public void b(retrofit2.d<T> dVar, Throwable th) {
            kotlin.n.c.f.c(dVar, "call");
            kotlin.n.c.f.c(th, "t");
            kotlin.m.a aVar = this.f12851f;
            kotlin.h.a aVar2 = kotlin.h.f12211f;
            Object objA = kotlin.i.a(th);
            kotlin.h.a(objA);
            aVar.a(objA);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: KotlinExtensions.kt */
    public static final class d<T> implements retrofit2.f<T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ CancellableContinuation f12852f;

        d(CancellableContinuation cancellableContinuation) {
            this.f12852f = cancellableContinuation;
        }

        @Override // retrofit2.f
        public void a(retrofit2.d<T> dVar, s<T> sVar) {
            kotlin.n.c.f.c(dVar, "call");
            kotlin.n.c.f.c(sVar, "response");
            if (sVar.d()) {
                kotlin.m.a aVar = this.f12852f;
                T tA = sVar.a();
                kotlin.h.a aVar2 = kotlin.h.f12211f;
                kotlin.h.a(tA);
                aVar.a(tA);
                return;
            }
            kotlin.m.a aVar3 = this.f12852f;
            HttpException httpException = new HttpException(sVar);
            kotlin.h.a aVar4 = kotlin.h.f12211f;
            Object objA = kotlin.i.a(httpException);
            kotlin.h.a(objA);
            aVar3.a(objA);
        }

        @Override // retrofit2.f
        public void b(retrofit2.d<T> dVar, Throwable th) {
            kotlin.n.c.f.c(dVar, "call");
            kotlin.n.c.f.c(th, "t");
            kotlin.m.a aVar = this.f12852f;
            kotlin.h.a aVar2 = kotlin.h.f12211f;
            Object objA = kotlin.i.a(th);
            kotlin.h.a(objA);
            aVar.a(objA);
        }
    }

    /* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<java.lang.Throwable, kotlin.l>] */
    /* JADX INFO: compiled from: KotlinExtensions.kt */
    static final class e extends kotlin.n.c.g {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ retrofit2.d f12853f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(retrofit2.d dVar) {
            super(1);
            this.f12853f = dVar;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: KotlinExtensions.kt */
    public static final class f<T> implements retrofit2.f<T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ CancellableContinuation f12854f;

        f(CancellableContinuation cancellableContinuation) {
            this.f12854f = cancellableContinuation;
        }

        @Override // retrofit2.f
        public void a(retrofit2.d<T> dVar, s<T> sVar) {
            kotlin.n.c.f.c(dVar, "call");
            kotlin.n.c.f.c(sVar, "response");
            kotlin.m.a aVar = this.f12854f;
            kotlin.h.a aVar2 = kotlin.h.f12211f;
            kotlin.h.a(sVar);
            aVar.a(sVar);
        }

        @Override // retrofit2.f
        public void b(retrofit2.d<T> dVar, Throwable th) {
            kotlin.n.c.f.c(dVar, "call");
            kotlin.n.c.f.c(th, "t");
            kotlin.m.a aVar = this.f12854f;
            kotlin.h.a aVar2 = kotlin.h.f12211f;
            Object objA = kotlin.i.a(th);
            kotlin.h.a(objA);
            aVar.a(objA);
        }
    }

    /* JADX INFO: compiled from: KotlinExtensions.kt */
    static final class g implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ kotlin.m.a f12855f;
        final /* synthetic */ Exception g;

        g(kotlin.m.a aVar, Exception exc) {
            this.f12855f = aVar;
            this.g = exc;
        }

        @Override // java.lang.Runnable
        public final void run() {
            kotlin.m.a aVarA = kotlin.m.d.c.a(this.f12855f);
            Exception exc = this.g;
            kotlin.h.a aVar = kotlin.h.f12211f;
            Object objA = kotlin.i.a(exc);
            kotlin.h.a(objA);
            aVarA.a(objA);
        }
    }

    /* JADX INFO: compiled from: KotlinExtensions.kt */
    @kotlin.m.e.a.d(c = "retrofit2.KotlinExtensions", f = "KotlinExtensions.kt", l = {R.styleable.AppCompatTheme_tooltipFrameBackground}, m = "suspendAndThrow")
    static final class h extends kotlin.m.e.a.c {
        /* synthetic */ Object i;
        int j;
        Object k;

        h(kotlin.m.a aVar) {
            super(aVar);
        }

        @Override // kotlin.m.e.a.a
        public final Object d(Object obj) {
            this.i = obj;
            this.j |= Integer.MIN_VALUE;
            return l.d(null, this);
        }
    }

    public static final <T> Object a(retrofit2.d<T> dVar, kotlin.m.a<? super T> aVar) {
        CancellableContinuation cancellableContinuationImpl = new CancellableContinuationImpl(kotlin.m.d.c.a(aVar), 1);
        CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
        cancellableContinuation.invokeOnCancellation(new a(dVar));
        dVar.B1(new c(cancellableContinuation));
        Object result = cancellableContinuationImpl.getResult();
        if (result == kotlin.m.d.d.b()) {
            kotlin.m.e.a.f.b(aVar);
        }
        return result;
    }

    public static final <T> Object b(retrofit2.d<T> dVar, kotlin.m.a<? super T> aVar) {
        CancellableContinuation cancellableContinuationImpl = new CancellableContinuationImpl(kotlin.m.d.c.a(aVar), 1);
        CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
        cancellableContinuation.invokeOnCancellation(new b(dVar));
        dVar.B1(new d(cancellableContinuation));
        Object result = cancellableContinuationImpl.getResult();
        if (result == kotlin.m.d.d.b()) {
            kotlin.m.e.a.f.b(aVar);
        }
        return result;
    }

    public static final <T> Object c(retrofit2.d<T> dVar, kotlin.m.a<? super s<T>> aVar) {
        CancellableContinuation cancellableContinuationImpl = new CancellableContinuationImpl(kotlin.m.d.c.a(aVar), 1);
        CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
        cancellableContinuation.invokeOnCancellation(new e(dVar));
        dVar.B1(new f(cancellableContinuation));
        Object result = cancellableContinuationImpl.getResult();
        if (result == kotlin.m.d.d.b()) {
            kotlin.m.e.a.f.b(aVar);
        }
        return result;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object d(Exception exc, kotlin.m.a<?> aVar) throws Throwable {
        h hVar;
        if (aVar instanceof h) {
            hVar = (h) aVar;
            int i = hVar.j;
            if ((i & Integer.MIN_VALUE) != 0) {
                hVar.j = i - Integer.MIN_VALUE;
            } else {
                hVar = new h(aVar);
            }
        } else {
            hVar = new h(aVar);
        }
        Object obj = hVar.i;
        Object objB = kotlin.m.d.d.b();
        int i2 = hVar.j;
        if (i2 == 0) {
            kotlin.i.b(obj);
            hVar.k = exc;
            hVar.j = 1;
            Dispatchers.getDefault().dispatch(hVar.c(), new g(hVar, exc));
            Object objB2 = kotlin.m.d.d.b();
            if (objB2 == kotlin.m.d.d.b()) {
                kotlin.m.e.a.f.b(hVar);
            }
            if (objB2 == objB) {
                return objB;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.i.b(obj);
        }
        return kotlin.l.f12215a;
    }
}
