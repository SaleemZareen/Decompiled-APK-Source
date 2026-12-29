package com.google.android.gms.internal.auth;

import com.google.android.gms.internal.auth.b2;
import com.google.android.gms.internal.auth.z1;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b2<MessageType extends b2<MessageType, BuilderType>, BuilderType extends z1<MessageType, BuilderType>> extends y0<MessageType, BuilderType> {
    private static final Map zzb = new ConcurrentHashMap();
    protected d4 zzc = d4.a();

    static b2 a(Class cls) {
        Map map = zzb;
        b2 b2Var = (b2) map.get(cls);
        if (b2Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                b2Var = (b2) map.get(cls);
            } catch (ClassNotFoundException e2) {
                throw new IllegalStateException("Class initialization cannot fail.", e2);
            }
        }
        if (b2Var == null) {
            b2Var = (b2) ((b2) n4.e(cls)).g(6, null, null);
            if (b2Var == null) {
                throw new IllegalStateException();
            }
            map.put(cls, b2Var);
        }
        return b2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
    
        if (r1 != false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected static com.google.android.gms.internal.auth.b2 b(com.google.android.gms.internal.auth.b2 r3, byte[] r4) throws com.google.android.gms.internal.auth.zzfa {
        /*
            int r0 = r4.length
            com.google.android.gms.internal.auth.r1 r1 = com.google.android.gms.internal.auth.r1.f5336a
            r2 = 0
            com.google.android.gms.internal.auth.b2 r3 = h(r3, r4, r2, r0, r1)
            if (r3 == 0) goto L44
            r4 = 1
            r0 = 0
            java.lang.Object r1 = r3.g(r4, r0, r0)
            java.lang.Byte r1 = (java.lang.Byte) r1
            byte r1 = r1.byteValue()
            if (r1 != r4) goto L19
            goto L44
        L19:
            if (r1 == 0) goto L37
            com.google.android.gms.internal.auth.j3 r1 = com.google.android.gms.internal.auth.j3.a()
            java.lang.Class r2 = r3.getClass()
            com.google.android.gms.internal.auth.m3 r1 = r1.b(r2)
            boolean r1 = r1.b(r3)
            if (r4 == r1) goto L2f
            r4 = r0
            goto L30
        L2f:
            r4 = r3
        L30:
            r2 = 2
            r3.g(r2, r4, r0)
            if (r1 == 0) goto L37
            goto L44
        L37:
            com.google.android.gms.internal.auth.zzgx r4 = new com.google.android.gms.internal.auth.zzgx
            r4.<init>(r3)
            com.google.android.gms.internal.auth.zzfa r4 = r4.a()
            r4.e(r3)
            throw r4
        L44:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.auth.b2.b(com.google.android.gms.internal.auth.b2, byte[]):com.google.android.gms.internal.auth.b2");
    }

    protected static e2 c() {
        return k3.c();
    }

    static Object d(Method method, Object obj, Object... objArr) {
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

    protected static Object e(a3 a3Var, String str, Object[] objArr) {
        return new l3(a3Var, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", objArr);
    }

    protected static void f(Class cls, b2 b2Var) {
        zzb.put(cls, b2Var);
    }

    private static b2 h(b2 b2Var, byte[] bArr, int i, int i2, r1 r1Var) throws zzfa {
        b2 b2Var2 = (b2) b2Var.g(4, null, null);
        try {
            m3 m3VarB = j3.a().b(b2Var2.getClass());
            m3VarB.c(b2Var2, bArr, 0, i2, new b1(r1Var));
            m3VarB.a(b2Var2);
            if (b2Var2.zza == 0) {
                return b2Var2;
            }
            throw new RuntimeException();
        } catch (zzfa e2) {
            e2.e(b2Var2);
            throw e2;
        } catch (zzgx e3) {
            zzfa zzfaVarA = e3.a();
            zzfaVarA.e(b2Var2);
            throw zzfaVarA;
        } catch (IOException e4) {
            if (e4.getCause() instanceof zzfa) {
                throw ((zzfa) e4.getCause());
            }
            zzfa zzfaVar = new zzfa(e4);
            zzfaVar.e(b2Var2);
            throw zzfaVar;
        } catch (IndexOutOfBoundsException unused) {
            zzfa zzfaVarF = zzfa.f();
            zzfaVarF.e(b2Var2);
            throw zzfaVarF;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return j3.a().b(getClass()).d(this, (b2) obj);
        }
        return false;
    }

    protected abstract Object g(int i, Object obj, Object obj2);

    public final int hashCode() {
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iZza = j3.a().b(getClass()).zza(this);
        this.zza = iZza;
        return iZza;
    }

    public final String toString() {
        return c3.a(this, super.toString());
    }

    @Override // com.google.android.gms.internal.auth.a3
    public final /* synthetic */ z2 zzd() {
        z1 z1Var = (z1) g(5, null, null);
        z1Var.d(this);
        return z1Var;
    }

    @Override // com.google.android.gms.internal.auth.b3
    public final /* synthetic */ a3 zzh() {
        return (b2) g(6, null, null);
    }
}
