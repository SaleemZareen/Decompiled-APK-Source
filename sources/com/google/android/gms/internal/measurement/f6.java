package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.c6;
import com.google.android.gms.internal.measurement.f6;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f6<MessageType extends f6<MessageType, BuilderType>, BuilderType extends c6<MessageType, BuilderType>> extends q4<MessageType, BuilderType> {
    private static final Map<Object, f6<?, ?>> zza = new ConcurrentHashMap();
    protected h8 zzc = h8.a();
    protected int zzd = -1;

    static Object k(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e2);
        } catch (InvocationTargetException e3) {
            Throwable cause = e3.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected static j6 l() {
        return g6.c();
    }

    protected static k6 m() {
        return w6.c();
    }

    protected static k6 n(k6 k6Var) {
        int size = k6Var.size();
        return k6Var.m(size == 0 ? 10 : size + size);
    }

    protected static <E> l6<E> o() {
        return r7.c();
    }

    protected static <E> l6<E> p(l6<E> l6Var) {
        int size = l6Var.size();
        return l6Var.m(size == 0 ? 10 : size + size);
    }

    static <T extends f6> T s(Class<T> cls) {
        Map<Object, f6<?, ?>> map = zza;
        f6<?, ?> f6Var = map.get(cls);
        if (f6Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                f6Var = map.get(cls);
            } catch (ClassNotFoundException e2) {
                throw new IllegalStateException("Class initialization cannot fail.", e2);
            }
        }
        if (f6Var == null) {
            f6Var = (f6) ((f6) s8.n(cls)).v(6, null, null);
            if (f6Var == null) {
                throw new IllegalStateException();
            }
            map.put(cls, f6Var);
        }
        return f6Var;
    }

    protected static <T extends f6> void t(Class<T> cls, T t) {
        zza.put(cls, t);
    }

    protected static Object u(h7 h7Var, String str, Object[] objArr) {
        return new s7(h7Var, str, objArr);
    }

    @Override // com.google.android.gms.internal.measurement.h7
    public final int a() {
        int i = this.zzd;
        if (i != -1) {
            return i;
        }
        int iA = q7.a().b(getClass()).a(this);
        this.zzd = iA;
        return iA;
    }

    @Override // com.google.android.gms.internal.measurement.h7
    public final /* bridge */ /* synthetic */ g7 c() {
        return (c6) v(5, null, null);
    }

    @Override // com.google.android.gms.internal.measurement.h7
    public final void d(m5 m5Var) throws IOException {
        q7.a().b(getClass()).d(this, o5.l(m5Var));
    }

    @Override // com.google.android.gms.internal.measurement.i7
    public final /* bridge */ /* synthetic */ h7 e() {
        return (f6) v(6, null, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return q7.a().b(getClass()).zzb(this, (f6) obj);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.q4
    final int f() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.measurement.h7
    public final /* bridge */ /* synthetic */ g7 g() {
        c6 c6Var = (c6) v(5, null, null);
        c6Var.q(this);
        return c6Var;
    }

    @Override // com.google.android.gms.internal.measurement.q4
    final void h(int i) {
        this.zzd = i;
    }

    public final int hashCode() {
        int i = this.zzb;
        if (i != 0) {
            return i;
        }
        int iZzc = q7.a().b(getClass()).zzc(this);
        this.zzb = iZzc;
        return iZzc;
    }

    protected final <MessageType extends f6<MessageType, BuilderType>, BuilderType extends c6<MessageType, BuilderType>> BuilderType q() {
        return (BuilderType) v(5, null, null);
    }

    public final BuilderType r() {
        BuilderType buildertype = (BuilderType) v(5, null, null);
        buildertype.q(this);
        return buildertype;
    }

    public final String toString() {
        return j7.a(this, super.toString());
    }

    protected abstract Object v(int i, Object obj, Object obj2);
}
