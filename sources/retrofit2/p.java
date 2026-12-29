package retrofit2;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: compiled from: Platform.java */
/* JADX INFO: loaded from: classes2.dex */
class p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final p f12906c = e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f12907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Constructor<MethodHandles.Lookup> f12908b;

    /* JADX INFO: compiled from: Platform.java */
    static final class a extends p {

        /* JADX INFO: renamed from: retrofit2.p$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Platform.java */
        static final class ExecutorC0365a implements Executor {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Handler f12909a = new Handler(Looper.getMainLooper());

            ExecutorC0365a() {
            }

            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                this.f12909a.post(runnable);
            }
        }

        a() {
            super(Build.VERSION.SDK_INT >= 24);
        }

        @Override // retrofit2.p
        public Executor b() {
            return new ExecutorC0365a();
        }

        @Override // retrofit2.p
        Object g(Method method, Class<?> cls, Object obj, Object... objArr) throws Throwable {
            if (Build.VERSION.SDK_INT >= 26) {
                return super.g(method, cls, obj, objArr);
            }
            throw new UnsupportedOperationException("Calling default methods on API 24 and 25 is not supported");
        }
    }

    p(boolean z) {
        this.f12907a = z;
        Constructor<MethodHandles.Lookup> declaredConstructor = null;
        if (z) {
            try {
                declaredConstructor = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class, Integer.TYPE);
                declaredConstructor.setAccessible(true);
            } catch (NoClassDefFoundError | NoSuchMethodException unused) {
            }
        }
        this.f12908b = declaredConstructor;
    }

    private static p e() {
        return "Dalvik".equals(System.getProperty("java.vm.name")) ? new a() : new p(true);
    }

    static p f() {
        return f12906c;
    }

    List<? extends e.a> a(Executor executor) {
        i iVar = new i(executor);
        return this.f12907a ? Arrays.asList(g.f12829a, iVar) : Collections.singletonList(iVar);
    }

    Executor b() {
        return null;
    }

    List<? extends h.a> c() {
        return this.f12907a ? Collections.singletonList(n.f12859a) : Collections.emptyList();
    }

    int d() {
        return this.f12907a ? 1 : 0;
    }

    @IgnoreJRERequirement
    Object g(Method method, Class<?> cls, Object obj, Object... objArr) throws Throwable {
        Constructor<MethodHandles.Lookup> constructor = this.f12908b;
        return (constructor != null ? constructor.newInstance(cls, -1) : MethodHandles.lookup()).unreflectSpecial(method, cls).bindTo(obj).invokeWithArguments(objArr);
    }

    @IgnoreJRERequirement
    boolean h(Method method) {
        return this.f12907a && method.isDefault();
    }
}
