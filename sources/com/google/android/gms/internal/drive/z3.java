package com.google.android.gms.internal.drive;

import com.google.android.gms.internal.drive.z3;
import com.google.android.gms.internal.drive.z3.a;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class z3<MessageType extends z3<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends u2<MessageType, BuilderType> {
    private static Map<Object, z3<?, ?>> zzrs = new ConcurrentHashMap();
    protected j6 zzrq = j6.h();
    private int zzrr = -1;

    public static abstract class a<MessageType extends z3<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends v2<MessageType, BuilderType> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final MessageType f5701f;
        protected MessageType g;
        private boolean h = false;

        protected a(MessageType messagetype) {
            this.f5701f = messagetype;
            this.g = (MessageType) messagetype.j(d.f5705d, null, null);
        }

        private static void l(MessageType messagetype, MessageType messagetype2) {
            p5.a().c(messagetype).c(messagetype, messagetype2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public /* synthetic */ Object clone() throws CloneNotSupportedException {
            a aVar = (a) this.f5701f.j(d.f5706e, null, null);
            aVar.k((z3) r0());
            return aVar;
        }

        @Override // com.google.android.gms.internal.drive.f5
        public final /* synthetic */ d5 d() {
            return this.f5701f;
        }

        @Override // com.google.android.gms.internal.drive.v2
        protected final /* synthetic */ v2 i(u2 u2Var) {
            k((z3) u2Var);
            return this;
        }

        public final BuilderType k(MessageType messagetype) {
            m();
            l(this.g, messagetype);
            return this;
        }

        protected final void m() {
            if (this.h) {
                MessageType messagetype = (MessageType) this.g.j(d.f5705d, null, null);
                l(messagetype, this.g);
                this.g = messagetype;
                this.h = false;
            }
        }

        @Override // com.google.android.gms.internal.drive.e5
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public MessageType r0() {
            if (this.h) {
                return this.g;
            }
            this.g.o();
            this.h = true;
            return this.g;
        }

        @Override // com.google.android.gms.internal.drive.e5
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public final MessageType c1() {
            MessageType messagetype = (MessageType) r0();
            if (messagetype.a()) {
                return messagetype;
            }
            throw new zzmw(messagetype);
        }
    }

    public static class b<T extends z3<T, ?>> extends w2<T> {
        public b(T t) {
        }
    }

    public static abstract class c<MessageType extends c<MessageType, BuilderType>, BuilderType> extends z3<MessageType, BuilderType> implements f5 {
        protected s3<Object> zzrw = s3.p();

        final s3<Object> r() {
            if (this.zzrw.b()) {
                this.zzrw = (s3) this.zzrw.clone();
            }
            return this.zzrw;
        }
    }

    public static final enum d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int f5702a = 1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f5703b = 2;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f5704c = 3;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f5705d = 4;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f5706e = 5;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f5707f = 6;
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

    protected static Object k(d5 d5Var, String str, Object[] objArr) {
        return new q5(d5Var, str, objArr);
    }

    static Object l(Method method, Object obj, Object... objArr) {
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

    protected static <T extends z3<?, ?>> void m(Class<T> cls, T t) {
        zzrs.put(cls, t);
    }

    protected static final <T extends z3<T, ?>> boolean n(T t, boolean z) {
        byte bByteValue = ((Byte) t.j(d.f5702a, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zF = p5.a().c(t).f(t);
        if (z) {
            t.j(d.f5703b, zF ? t : null, null);
        }
        return zF;
    }

    static <T extends z3<?, ?>> T q(Class<T> cls) {
        z3<?, ?> z3Var = zzrs.get(cls);
        if (z3Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                z3Var = zzrs.get(cls);
            } catch (ClassNotFoundException e2) {
                throw new IllegalStateException("Class initialization cannot fail.", e2);
            }
        }
        if (z3Var == null) {
            z3Var = (T) ((z3) o6.x(cls)).j(d.f5707f, null, null);
            if (z3Var == null) {
                throw new IllegalStateException();
            }
            zzrs.put(cls, z3Var);
        }
        return (T) z3Var;
    }

    @Override // com.google.android.gms.internal.drive.f5
    public final boolean a() {
        return n(this, true);
    }

    @Override // com.google.android.gms.internal.drive.f5
    public final /* synthetic */ d5 d() {
        return (z3) j(d.f5707f, null, null);
    }

    @Override // com.google.android.gms.internal.drive.d5
    public final void e(zzjr zzjrVar) throws IOException {
        p5.a().b(getClass()).e(this, m3.o(zzjrVar));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (((z3) j(d.f5707f, null, null)).getClass().isInstance(obj)) {
            return p5.a().c(this).a(this, (z3) obj);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.drive.u2
    final int f() {
        return this.zzrr;
    }

    @Override // com.google.android.gms.internal.drive.d5
    public final int g() {
        if (this.zzrr == -1) {
            this.zzrr = p5.a().c(this).d(this);
        }
        return this.zzrr;
    }

    @Override // com.google.android.gms.internal.drive.d5
    public final /* synthetic */ e5 h() {
        a aVar = (a) j(d.f5706e, null, null);
        aVar.k(this);
        return aVar;
    }

    public int hashCode() {
        int i = this.zzne;
        if (i != 0) {
            return i;
        }
        int iB = p5.a().c(this).b(this);
        this.zzne = iB;
        return iB;
    }

    @Override // com.google.android.gms.internal.drive.u2
    final void i(int i) {
        this.zzrr = i;
    }

    protected abstract Object j(int i, Object obj, Object obj2);

    protected final void o() {
        p5.a().c(this).zzd(this);
    }

    protected final <MessageType extends z3<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> BuilderType p() {
        return (BuilderType) j(d.f5706e, null, null);
    }

    public String toString() {
        return g5.a(this, super.toString());
    }
}
