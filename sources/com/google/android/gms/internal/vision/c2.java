package com.google.android.gms.internal.vision;

import com.google.android.gms.internal.vision.c2;
import com.google.android.gms.internal.vision.c2.b;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c2<MessageType extends c2<MessageType, BuilderType>, BuilderType extends b<MessageType, BuilderType>> extends m0<MessageType, BuilderType> {
    private static Map<Object, c2<?, ?>> zzd = new ConcurrentHashMap();
    protected u4 zzb = u4.a();
    private int zzc = -1;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
    protected static class a<T extends c2<T, ?>> extends n0<T> {
        public a(T t) {
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
    public static abstract class b<MessageType extends c2<MessageType, BuilderType>, BuilderType extends b<MessageType, BuilderType>> extends l0<MessageType, BuilderType> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final MessageType f6538f;
        protected MessageType g;
        protected boolean h = false;

        protected b(MessageType messagetype) {
            this.f6538f = messagetype;
            this.g = (MessageType) messagetype.m(f.f6545d, null, null);
        }

        private static void m(MessageType messagetype, MessageType messagetype2) {
            x3.a().c(messagetype).zzb(messagetype, messagetype2);
        }

        private final BuilderType p(byte[] bArr, int i, int i2, p1 p1Var) throws zzjk {
            if (this.h) {
                q();
                this.h = false;
            }
            try {
                x3.a().c(this.g).b(this.g, bArr, 0, i2, new t0(p1Var));
                return this;
            } catch (zzjk e2) {
                throw e2;
            } catch (IOException e3) {
                throw new RuntimeException("Reading from byte array should not throw IOException.", e3);
            } catch (IndexOutOfBoundsException unused) {
                throw zzjk.a();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public /* synthetic */ Object clone() throws CloneNotSupportedException {
            b bVar = (b) this.f6538f.m(f.f6546e, null, null);
            bVar.l((c2) zze());
            return bVar;
        }

        @Override // com.google.android.gms.internal.vision.l3
        public final /* synthetic */ j3 d() {
            return this.f6538f;
        }

        @Override // com.google.android.gms.internal.vision.l0
        protected final /* synthetic */ l0 h(m0 m0Var) {
            l((c2) m0Var);
            return this;
        }

        @Override // com.google.android.gms.internal.vision.l0
        public final /* synthetic */ l0 k(byte[] bArr, int i, int i2, p1 p1Var) throws zzjk {
            p(bArr, 0, i2, p1Var);
            return this;
        }

        public final BuilderType l(MessageType messagetype) {
            if (this.h) {
                q();
                this.h = false;
            }
            m(this.g, messagetype);
            return this;
        }

        protected void q() {
            MessageType messagetype = (MessageType) this.g.m(f.f6545d, null, null);
            m(messagetype, this.g);
            this.g = messagetype;
        }

        @Override // com.google.android.gms.internal.vision.m3
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public MessageType zze() {
            if (this.h) {
                return this.g;
            }
            MessageType messagetype = this.g;
            x3.a().c(messagetype).zzc(messagetype);
            this.h = true;
            return this.g;
        }

        @Override // com.google.android.gms.internal.vision.m3
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public final MessageType zzf() {
            MessageType messagetype = (MessageType) zze();
            if (messagetype.c()) {
                return messagetype;
            }
            throw new zzlv(messagetype);
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
    public static abstract class c<MessageType extends c<MessageType, BuilderType>, BuilderType extends Object<MessageType, BuilderType>> extends c2<MessageType, BuilderType> implements l3 {
        protected v1<e> zzc = v1.c();

        final v1<e> u() {
            if (this.zzc.o()) {
                this.zzc = (v1) this.zzc.clone();
            }
            return this.zzc;
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
    public static class d<ContainingType extends j3, Type> extends n1<ContainingType, Type> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final j3 f6539a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final e f6540b;
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
    static final class e implements x1<e> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final int f6541f;
        final i5 g;
        final boolean h;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.gms.internal.vision.x1
        public final m3 C(m3 m3Var, j3 j3Var) {
            b bVar = (b) m3Var;
            bVar.l((c2) j3Var);
            return bVar;
        }

        @Override // java.lang.Comparable
        public final /* synthetic */ int compareTo(Object obj) {
            return this.f6541f - ((e) obj).f6541f;
        }

        @Override // com.google.android.gms.internal.vision.x1
        public final s3 l(s3 s3Var, s3 s3Var2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.android.gms.internal.vision.x1
        public final int zza() {
            return this.f6541f;
        }

        @Override // com.google.android.gms.internal.vision.x1
        public final i5 zzb() {
            return this.g;
        }

        @Override // com.google.android.gms.internal.vision.x1
        public final l5 zzc() {
            return this.g.a();
        }

        @Override // com.google.android.gms.internal.vision.x1
        public final boolean zzd() {
            return this.h;
        }

        @Override // com.google.android.gms.internal.vision.x1
        public final boolean zze() {
            return false;
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
    public static final enum f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int f6542a = 1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f6543b = 2;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f6544c = 3;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f6545d = 4;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f6546e = 5;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f6547f = 6;
        public static final int g = 7;
        private static final /* synthetic */ int[] h = {1, 2, 3, 4, 5, 6, 7};

        public static int[] a() {
            return (int[]) h.clone();
        }
    }

    static <T extends c2<?, ?>> T k(Class<T> cls) {
        c2<?, ?> c2Var = zzd.get(cls);
        if (c2Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                c2Var = zzd.get(cls);
            } catch (ClassNotFoundException e2) {
                throw new IllegalStateException("Class initialization cannot fail.", e2);
            }
        }
        if (c2Var == null) {
            c2Var = (T) ((c2) x4.c(cls)).m(f.f6547f, null, null);
            if (c2Var == null) {
                throw new IllegalStateException();
            }
            zzd.put(cls, c2Var);
        }
        return (T) c2Var;
    }

    protected static <E> l2<E> l(l2<E> l2Var) {
        int size = l2Var.size();
        return l2Var.zza(size == 0 ? 10 : size << 1);
    }

    protected static Object n(j3 j3Var, String str, Object[] objArr) {
        return new z3(j3Var, str, objArr);
    }

    static Object o(Method method, Object obj, Object... objArr) {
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

    protected static <T extends c2<?, ?>> void p(Class<T> cls, T t) {
        zzd.put(cls, t);
    }

    protected static final <T extends c2<T, ?>> boolean q(T t, boolean z) {
        byte bByteValue = ((Byte) t.m(f.f6542a, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zZzd = x3.a().c(t).zzd(t);
        if (z) {
            t.m(f.f6543b, zZzd ? t : null, null);
        }
        return zZzd;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.vision.e2, com.google.android.gms.internal.vision.k2] */
    protected static k2 s() {
        return e2.e();
    }

    protected static <E> l2<E> t() {
        return a4.e();
    }

    @Override // com.google.android.gms.internal.vision.j3
    public final void a(zzii zziiVar) throws IOException {
        x3.a().c(this).a(this, m1.g(zziiVar));
    }

    @Override // com.google.android.gms.internal.vision.l3
    public final boolean c() {
        return q(this, true);
    }

    @Override // com.google.android.gms.internal.vision.l3
    public final /* synthetic */ j3 d() {
        return (c2) m(f.f6547f, null, null);
    }

    @Override // com.google.android.gms.internal.vision.j3
    public final /* synthetic */ m3 e() {
        b bVar = (b) m(f.f6546e, null, null);
        bVar.l(this);
        return bVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return x3.a().c(this).zza(this, (c2) obj);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.vision.m0
    final void f(int i) {
        this.zzc = i;
    }

    @Override // com.google.android.gms.internal.vision.j3
    public final int g() {
        if (this.zzc == -1) {
            this.zzc = x3.a().c(this).zzb(this);
        }
        return this.zzc;
    }

    public int hashCode() {
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iZza = x3.a().c(this).zza(this);
        this.zza = iZza;
        return iZza;
    }

    @Override // com.google.android.gms.internal.vision.j3
    public final /* synthetic */ m3 i() {
        return (b) m(f.f6546e, null, null);
    }

    @Override // com.google.android.gms.internal.vision.m0
    final int j() {
        return this.zzc;
    }

    protected abstract Object m(int i, Object obj, Object obj2);

    protected final <MessageType extends c2<MessageType, BuilderType>, BuilderType extends b<MessageType, BuilderType>> BuilderType r() {
        return (BuilderType) m(f.f6546e, null, null);
    }

    public String toString() {
        return o3.a(this, super.toString());
    }
}
