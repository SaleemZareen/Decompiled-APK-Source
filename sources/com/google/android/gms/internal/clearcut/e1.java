package com.google.android.gms.internal.clearcut;

import com.google.android.gms.internal.clearcut.e1;
import com.google.android.gms.internal.clearcut.e1.a;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class e1<MessageType extends e1<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends q<MessageType, BuilderType> {
    private static Map<Object, e1<?, ?>> zzjr = new ConcurrentHashMap();
    protected s3 zzjp = s3.h();
    private int zzjq = -1;

    public static abstract class a<MessageType extends e1<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends r<MessageType, BuilderType> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final MessageType f5404f;
        protected MessageType g;
        protected boolean h = false;

        protected a(MessageType messagetype) {
            this.f5404f = messagetype;
            this.g = (MessageType) messagetype.k(e.f5409d, null, null);
        }

        private static void m(MessageType messagetype, MessageType messagetype2) {
            v2.a().d(messagetype).c(messagetype, messagetype2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public /* synthetic */ Object clone() throws CloneNotSupportedException {
            a aVar = (a) this.f5404f.k(e.f5410e, null, null);
            aVar.l((e1) R1());
            return aVar;
        }

        @Override // com.google.android.gms.internal.clearcut.k2
        public final /* synthetic */ i2 i() {
            return this.f5404f;
        }

        @Override // com.google.android.gms.internal.clearcut.r
        protected final /* synthetic */ r k(q qVar) {
            l((e1) qVar);
            return this;
        }

        public final BuilderType l(MessageType messagetype) {
            p();
            m(this.g, messagetype);
            return this;
        }

        @Override // com.google.android.gms.internal.clearcut.j2
        public final /* synthetic */ i2 o() {
            e1 e1Var = (e1) R1();
            byte bByteValue = ((Byte) e1Var.k(e.f5406a, null, null)).byteValue();
            boolean zJ = true;
            if (bByteValue != 1) {
                if (bByteValue == 0) {
                    zJ = false;
                } else {
                    zJ = v2.a().d(e1Var).j(e1Var);
                    e1Var.k(e.f5407b, zJ ? e1Var : null, null);
                }
            }
            if (zJ) {
                return e1Var;
            }
            throw new zzew(e1Var);
        }

        protected void p() {
            if (this.h) {
                MessageType messagetype = (MessageType) this.g.k(e.f5409d, null, null);
                m(messagetype, this.g);
                this.g = messagetype;
                this.h = false;
            }
        }

        @Override // com.google.android.gms.internal.clearcut.j2
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public MessageType R1() {
            if (this.h) {
                return this.g;
            }
            MessageType messagetype = this.g;
            v2.a().d(messagetype).zzc(messagetype);
            this.h = true;
            return this.g;
        }

        public final MessageType r() {
            MessageType messagetype = (MessageType) R1();
            byte bByteValue = ((Byte) messagetype.k(e.f5406a, null, null)).byteValue();
            boolean zJ = true;
            if (bByteValue != 1) {
                if (bByteValue == 0) {
                    zJ = false;
                } else {
                    zJ = v2.a().d(messagetype).j(messagetype);
                    messagetype.k(e.f5407b, zJ ? messagetype : null, null);
                }
            }
            if (zJ) {
                return messagetype;
            }
            throw new zzew(messagetype);
        }
    }

    public static class b<T extends e1<T, ?>> extends s<T> {
        public b(T t) {
        }
    }

    public static abstract class c<MessageType extends c<MessageType, BuilderType>, BuilderType extends Object<MessageType, BuilderType>> extends e1<MessageType, BuilderType> implements k2 {
        protected v0<d> zzjv = v0.l();
    }

    static final class d implements y0<d> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final int f5405f;
        final g4 g;

        @Override // com.google.android.gms.internal.clearcut.y0
        public final l4 B() {
            return this.g.a();
        }

        @Override // com.google.android.gms.internal.clearcut.y0
        public final boolean b() {
            return false;
        }

        @Override // java.lang.Comparable
        public final /* synthetic */ int compareTo(Object obj) {
            return this.f5405f - ((d) obj).f5405f;
        }

        @Override // com.google.android.gms.internal.clearcut.y0
        public final g4 d() {
            return this.g;
        }

        @Override // com.google.android.gms.internal.clearcut.y0
        public final boolean f() {
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.gms.internal.clearcut.y0
        public final j2 q(j2 j2Var, i2 i2Var) {
            return ((a) j2Var).l((e1) i2Var);
        }

        @Override // com.google.android.gms.internal.clearcut.y0
        public final p2 x(p2 p2Var, p2 p2Var2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.android.gms.internal.clearcut.y0
        public final int zzc() {
            return this.f5405f;
        }
    }

    public static final enum e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int f5406a = 1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f5407b = 2;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f5408c = 3;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f5409d = 4;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f5410e = 5;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f5411f = 6;
        public static final int g = 7;
        private static final /* synthetic */ int[] h = {1, 2, 3, 4, 5, 6, 7};
        public static final int i = 1;
        public static final int j = 2;
        public static final int k = 1;
        public static final int l = 2;

        public static int[] a() {
            return (int[]) h.clone();
        }
    }

    private static <T extends e1<T, ?>> T j(T t, byte[] bArr) throws zzco {
        T t2 = (T) t.k(e.f5409d, null, null);
        try {
            v2.a().d(t2).i(t2, bArr, 0, bArr.length, new w());
            v2.a().d(t2).zzc(t2);
            if (t2.zzex == 0) {
                return t2;
            }
            throw new RuntimeException();
        } catch (IOException e2) {
            if (e2.getCause() instanceof zzco) {
                throw ((zzco) e2.getCause());
            }
            zzco zzcoVar = new zzco(e2.getMessage());
            zzcoVar.f(t2);
            throw zzcoVar;
        } catch (IndexOutOfBoundsException unused) {
            zzco zzcoVarA = zzco.a();
            zzcoVarA.f(t2);
            throw zzcoVarA;
        }
    }

    protected static Object l(i2 i2Var, String str, Object[] objArr) {
        return new x2(i2Var, str, objArr);
    }

    static Object m(Method method, Object obj, Object... objArr) {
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

    protected static <T extends e1<?, ?>> void n(Class<T> cls, T t) {
        zzjr.put(cls, t);
    }

    protected static <T extends e1<T, ?>> T p(T t, byte[] bArr) throws zzco {
        y4 y4Var = (T) j(t, bArr);
        if (y4Var != null) {
            byte bByteValue = ((Byte) y4Var.k(e.f5406a, null, null)).byteValue();
            boolean zJ = true;
            if (bByteValue != 1) {
                if (bByteValue == 0) {
                    zJ = false;
                } else {
                    zJ = v2.a().d(y4Var).j(y4Var);
                    y4Var.k(e.f5407b, zJ ? y4Var : null, null);
                }
            }
            if (!zJ) {
                zzco zzcoVar = new zzco(new zzew(y4Var).getMessage());
                zzcoVar.f(y4Var);
                throw zzcoVar;
            }
        }
        return y4Var;
    }

    protected static <E> j1<E> q() {
        return w2.c();
    }

    static <T extends e1<?, ?>> T r(Class<T> cls) {
        T t = (T) zzjr.get(cls);
        if (t == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                t = (T) zzjr.get(cls);
            } catch (ClassNotFoundException e2) {
                throw new IllegalStateException("Class initialization cannot fail.", e2);
            }
        }
        if (t != null) {
            return t;
        }
        String strValueOf = String.valueOf(cls.getName());
        throw new IllegalStateException(strValueOf.length() != 0 ? "Unable to get default instance for: ".concat(strValueOf) : new String("Unable to get default instance for: "));
    }

    @Override // com.google.android.gms.internal.clearcut.k2
    public final boolean a() {
        byte bByteValue = ((Byte) k(e.f5406a, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zJ = v2.a().d(this).j(this);
        k(e.f5407b, zJ ? this : null, null);
        return zJ;
    }

    @Override // com.google.android.gms.internal.clearcut.q
    final void b(int i) {
        this.zzjq = i;
    }

    @Override // com.google.android.gms.internal.clearcut.i2
    public final /* synthetic */ j2 c() {
        return (a) k(e.f5410e, null, null);
    }

    @Override // com.google.android.gms.internal.clearcut.i2
    public final int e() {
        if (this.zzjq == -1) {
            this.zzjq = v2.a().d(this).f(this);
        }
        return this.zzjq;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (((e1) k(e.f5411f, null, null)).getClass().isInstance(obj)) {
            return v2.a().d(this).a(this, (e1) obj);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.clearcut.q
    final int f() {
        return this.zzjq;
    }

    @Override // com.google.android.gms.internal.clearcut.i2
    public final void g(zzbn zzbnVar) throws IOException {
        v2.a().b(getClass()).h(this, n0.o(zzbnVar));
    }

    @Override // com.google.android.gms.internal.clearcut.i2
    public final /* synthetic */ j2 h() {
        a aVar = (a) k(e.f5410e, null, null);
        aVar.l(this);
        return aVar;
    }

    public int hashCode() {
        int i = this.zzex;
        if (i != 0) {
            return i;
        }
        int iB = v2.a().d(this).b(this);
        this.zzex = iB;
        return iB;
    }

    @Override // com.google.android.gms.internal.clearcut.k2
    public final /* synthetic */ i2 i() {
        return (e1) k(e.f5411f, null, null);
    }

    protected abstract Object k(int i, Object obj, Object obj2);

    public String toString() {
        return l2.a(this, super.toString());
    }
}
