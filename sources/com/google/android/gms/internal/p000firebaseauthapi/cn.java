package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.internal.p000firebaseauthapi.cn;
import com.google.android.gms.internal.p000firebaseauthapi.zm;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cn<MessageType extends cn<MessageType, BuilderType>, BuilderType extends zm<MessageType, BuilderType>> extends jl<MessageType, BuilderType> {
    private static final Map<Object, cn<?, ?>> zzb = new ConcurrentHashMap();
    protected u0 zzc = u0.a();
    protected int zzd = -1;

    static Object e(Method method, Object obj, Object... objArr) {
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

    protected static <E> gn<E> g() {
        return d0.c();
    }

    protected static <E> gn<E> h(gn<E> gnVar) {
        int size = gnVar.size();
        return gnVar.m(size == 0 ? 10 : size + size);
    }

    static <T extends cn<T, ?>> T i(T t, byte[] bArr, int i, int i2, qm qmVar) throws zzzw {
        T t2 = (T) t.o(4, null, null);
        try {
            g0 g0VarB = b0.a().b(t2.getClass());
            g0VarB.f(t2, bArr, 0, i2, new ml(qmVar));
            g0VarB.c(t2);
            if (t2.zza == 0) {
                return t2;
            }
            throw new RuntimeException();
        } catch (IOException e2) {
            if (e2.getCause() instanceof zzzw) {
                throw ((zzzw) e2.getCause());
            }
            zzzw zzzwVar = new zzzw(e2.getMessage());
            zzzwVar.a(t2);
            throw zzzwVar;
        } catch (IndexOutOfBoundsException unused) {
            zzzw zzzwVarB = zzzw.b();
            zzzwVarB.a(t2);
            throw zzzwVarB;
        }
    }

    protected static <T extends cn<T, ?>> T j(T t, bm bmVar, qm qmVar) throws zzzw {
        try {
            em emVarQ = bmVar.q();
            T t2 = (T) t.o(4, null, null);
            try {
                g0 g0VarB = b0.a().b(t2.getClass());
                g0VarB.h(t2, fm.M(emVarQ), qmVar);
                g0VarB.c(t2);
                try {
                    emVarQ.b(0);
                    n(t2);
                    return t2;
                } catch (zzzw e2) {
                    e2.a(t2);
                    throw e2;
                }
            } catch (IOException e3) {
                if (e3.getCause() instanceof zzzw) {
                    throw ((zzzw) e3.getCause());
                }
                zzzw zzzwVar = new zzzw(e3.getMessage());
                zzzwVar.a(t2);
                throw zzzwVar;
            } catch (RuntimeException e4) {
                if (e4.getCause() instanceof zzzw) {
                    throw ((zzzw) e4.getCause());
                }
                throw e4;
            }
        } catch (zzzw e5) {
            throw e5;
        }
    }

    protected static <T extends cn<T, ?>> T k(T t, byte[] bArr, qm qmVar) throws zzzw {
        T t2 = (T) i(t, bArr, 0, bArr.length, qmVar);
        n(t2);
        return t2;
    }

    private static <T extends cn<T, ?>> T n(T t) throws zzzw {
        if (t == null || t.t()) {
            return t;
        }
        zzzw zzzwVar = new zzzw(new zzabq(t).getMessage());
        zzzwVar.a(t);
        throw zzzwVar;
    }

    static <T extends cn> T v(Class<T> cls) {
        Map<Object, cn<?, ?>> map = zzb;
        cn<?, ?> cnVar = map.get(cls);
        if (cnVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                cnVar = map.get(cls);
            } catch (ClassNotFoundException e2) {
                throw new IllegalStateException("Class initialization cannot fail.", e2);
            }
        }
        if (cnVar == null) {
            cnVar = (cn) ((cn) f1.l(cls)).o(6, null, null);
            if (cnVar == null) {
                throw new IllegalStateException();
            }
            map.put(cls, cnVar);
        }
        return cnVar;
    }

    protected static <T extends cn> void w(Class<T> cls, T t) {
        zzb.put(cls, t);
    }

    protected static Object x(t tVar, String str, Object[] objArr) {
        return new e0(tVar, str, objArr);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.jl
    final int c() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.jl
    final void d(int i) {
        this.zzd = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return b0.a().b(getClass()).zzb(this, (cn) obj);
        }
        return false;
    }

    public final int hashCode() {
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iZzc = b0.a().b(getClass()).zzc(this);
        this.zza = iZzc;
        return iZzc;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.t
    public final int l() {
        int i = this.zzd;
        if (i != -1) {
            return i;
        }
        int iA = b0.a().b(getClass()).a(this);
        this.zzd = iA;
        return iA;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.u
    public final /* bridge */ /* synthetic */ t m() {
        return (cn) o(6, null, null);
    }

    protected abstract Object o(int i, Object obj, Object obj2);

    @Override // com.google.android.gms.internal.p000firebaseauthapi.t
    public final /* bridge */ /* synthetic */ s p() {
        zm zmVar = (zm) o(5, null, null);
        zmVar.i(this);
        return zmVar;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.t
    public final /* bridge */ /* synthetic */ s q() {
        return (zm) o(5, null, null);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.t
    public final void r(km kmVar) throws IOException {
        b0.a().b(getClass()).g(this, lm.l(kmVar));
    }

    protected final <MessageType extends cn<MessageType, BuilderType>, BuilderType extends zm<MessageType, BuilderType>> BuilderType s() {
        return (BuilderType) o(5, null, null);
    }

    public final boolean t() {
        byte bByteValue = ((Byte) o(1, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zD = b0.a().b(getClass()).d(this);
        o(2, true != zD ? null : this, null);
        return zD;
    }

    public final String toString() {
        return v.a(this, super.toString());
    }

    public final BuilderType u() {
        BuilderType buildertype = (BuilderType) o(5, null, null);
        buildertype.i(this);
        return buildertype;
    }
}
