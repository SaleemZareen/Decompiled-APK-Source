package com.google.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: UnsafeUtil.java */
/* JADX INFO: loaded from: classes.dex */
final class p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Unsafe f9831a = B();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class<?> f9832b = com.google.protobuf.d.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f9833c = m(Long.TYPE);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f9834d = m(Integer.TYPE);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final e f9835e = z();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final boolean f9836f = Q();
    private static final boolean g = P();
    static final long h = j(byte[].class);
    static final boolean i;

    /* JADX INFO: compiled from: UnsafeUtil.java */
    static class a implements PrivilegedExceptionAction<Unsafe> {
        a() {
        }

        @Override // java.security.PrivilegedExceptionAction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unsafe run() throws Exception {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: UnsafeUtil.java */
    private static final class b extends e {
        b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.protobuf.p1.e
        public boolean c(Object obj, long j) {
            return p1.i ? p1.q(obj, j) : p1.r(obj, j);
        }

        @Override // com.google.protobuf.p1.e
        public byte d(Object obj, long j) {
            return p1.i ? p1.t(obj, j) : p1.u(obj, j);
        }

        @Override // com.google.protobuf.p1.e
        public double e(Object obj, long j) {
            return Double.longBitsToDouble(h(obj, j));
        }

        @Override // com.google.protobuf.p1.e
        public float f(Object obj, long j) {
            return Float.intBitsToFloat(g(obj, j));
        }

        @Override // com.google.protobuf.p1.e
        public void k(Object obj, long j, boolean z) {
            if (p1.i) {
                p1.F(obj, j, z);
            } else {
                p1.G(obj, j, z);
            }
        }

        @Override // com.google.protobuf.p1.e
        public void l(Object obj, long j, byte b2) {
            if (p1.i) {
                p1.I(obj, j, b2);
            } else {
                p1.J(obj, j, b2);
            }
        }

        @Override // com.google.protobuf.p1.e
        public void m(Object obj, long j, double d2) {
            p(obj, j, Double.doubleToLongBits(d2));
        }

        @Override // com.google.protobuf.p1.e
        public void n(Object obj, long j, float f2) {
            o(obj, j, Float.floatToIntBits(f2));
        }
    }

    /* JADX INFO: compiled from: UnsafeUtil.java */
    private static final class c extends e {
        c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.protobuf.p1.e
        public boolean c(Object obj, long j) {
            return p1.i ? p1.q(obj, j) : p1.r(obj, j);
        }

        @Override // com.google.protobuf.p1.e
        public byte d(Object obj, long j) {
            return p1.i ? p1.t(obj, j) : p1.u(obj, j);
        }

        @Override // com.google.protobuf.p1.e
        public double e(Object obj, long j) {
            return Double.longBitsToDouble(h(obj, j));
        }

        @Override // com.google.protobuf.p1.e
        public float f(Object obj, long j) {
            return Float.intBitsToFloat(g(obj, j));
        }

        @Override // com.google.protobuf.p1.e
        public void k(Object obj, long j, boolean z) {
            if (p1.i) {
                p1.F(obj, j, z);
            } else {
                p1.G(obj, j, z);
            }
        }

        @Override // com.google.protobuf.p1.e
        public void l(Object obj, long j, byte b2) {
            if (p1.i) {
                p1.I(obj, j, b2);
            } else {
                p1.J(obj, j, b2);
            }
        }

        @Override // com.google.protobuf.p1.e
        public void m(Object obj, long j, double d2) {
            p(obj, j, Double.doubleToLongBits(d2));
        }

        @Override // com.google.protobuf.p1.e
        public void n(Object obj, long j, float f2) {
            o(obj, j, Float.floatToIntBits(f2));
        }
    }

    /* JADX INFO: compiled from: UnsafeUtil.java */
    private static final class d extends e {
        d(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.protobuf.p1.e
        public boolean c(Object obj, long j) {
            return this.f9837a.getBoolean(obj, j);
        }

        @Override // com.google.protobuf.p1.e
        public byte d(Object obj, long j) {
            return this.f9837a.getByte(obj, j);
        }

        @Override // com.google.protobuf.p1.e
        public double e(Object obj, long j) {
            return this.f9837a.getDouble(obj, j);
        }

        @Override // com.google.protobuf.p1.e
        public float f(Object obj, long j) {
            return this.f9837a.getFloat(obj, j);
        }

        @Override // com.google.protobuf.p1.e
        public void k(Object obj, long j, boolean z) {
            this.f9837a.putBoolean(obj, j, z);
        }

        @Override // com.google.protobuf.p1.e
        public void l(Object obj, long j, byte b2) {
            this.f9837a.putByte(obj, j, b2);
        }

        @Override // com.google.protobuf.p1.e
        public void m(Object obj, long j, double d2) {
            this.f9837a.putDouble(obj, j, d2);
        }

        @Override // com.google.protobuf.p1.e
        public void n(Object obj, long j, float f2) {
            this.f9837a.putFloat(obj, j, f2);
        }
    }

    /* JADX INFO: compiled from: UnsafeUtil.java */
    private static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Unsafe f9837a;

        e(Unsafe unsafe) {
            this.f9837a = unsafe;
        }

        public final int a(Class<?> cls) {
            return this.f9837a.arrayBaseOffset(cls);
        }

        public final int b(Class<?> cls) {
            return this.f9837a.arrayIndexScale(cls);
        }

        public abstract boolean c(Object obj, long j);

        public abstract byte d(Object obj, long j);

        public abstract double e(Object obj, long j);

        public abstract float f(Object obj, long j);

        public final int g(Object obj, long j) {
            return this.f9837a.getInt(obj, j);
        }

        public final long h(Object obj, long j) {
            return this.f9837a.getLong(obj, j);
        }

        public final Object i(Object obj, long j) {
            return this.f9837a.getObject(obj, j);
        }

        public final long j(Field field) {
            return this.f9837a.objectFieldOffset(field);
        }

        public abstract void k(Object obj, long j, boolean z);

        public abstract void l(Object obj, long j, byte b2);

        public abstract void m(Object obj, long j, double d2);

        public abstract void n(Object obj, long j, float f2);

        public final void o(Object obj, long j, int i) {
            this.f9837a.putInt(obj, j, i);
        }

        public final void p(Object obj, long j, long j2) {
            this.f9837a.putLong(obj, j, j2);
        }

        public final void q(Object obj, long j, Object obj2) {
            this.f9837a.putObject(obj, j, obj2);
        }
    }

    static {
        j(boolean[].class);
        k(boolean[].class);
        j(int[].class);
        k(int[].class);
        j(long[].class);
        k(long[].class);
        j(float[].class);
        k(float[].class);
        j(double[].class);
        k(double[].class);
        j(Object[].class);
        k(Object[].class);
        o(l());
        i = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private p1() {
    }

    static Object A(Object obj, long j) {
        return f9835e.i(obj, j);
    }

    static Unsafe B() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    static boolean C() {
        return g;
    }

    static boolean D() {
        return f9836f;
    }

    static void E(Object obj, long j, boolean z) {
        f9835e.k(obj, j, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void F(Object obj, long j, boolean z) {
        I(obj, j, z ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void G(Object obj, long j, boolean z) {
        J(obj, j, z ? (byte) 1 : (byte) 0);
    }

    static void H(byte[] bArr, long j, byte b2) {
        f9835e.l(bArr, h + j, b2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void I(Object obj, long j, byte b2) {
        long j2 = (-4) & j;
        int i2 = ((((int) j) ^ (-1)) & 3) << 3;
        M(obj, j2, ((255 & b2) << i2) | (x(obj, j2) & ((255 << i2) ^ (-1))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void J(Object obj, long j, byte b2) {
        long j2 = (-4) & j;
        int i2 = (((int) j) & 3) << 3;
        M(obj, j2, ((255 & b2) << i2) | (x(obj, j2) & ((255 << i2) ^ (-1))));
    }

    static void K(Object obj, long j, double d2) {
        f9835e.m(obj, j, d2);
    }

    static void L(Object obj, long j, float f2) {
        f9835e.n(obj, j, f2);
    }

    static void M(Object obj, long j, int i2) {
        f9835e.o(obj, j, i2);
    }

    static void N(Object obj, long j, long j2) {
        f9835e.p(obj, j, j2);
    }

    static void O(Object obj, long j, Object obj2) {
        f9835e.q(obj, j, obj2);
    }

    private static boolean P() {
        Unsafe unsafe = f9831a;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            cls.getMethod("arrayBaseOffset", Class.class);
            cls.getMethod("arrayIndexScale", Class.class);
            Class<?> cls2 = Long.TYPE;
            cls.getMethod("getInt", Object.class, cls2);
            cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
            cls.getMethod("getLong", Object.class, cls2);
            cls.getMethod("putLong", Object.class, cls2, cls2);
            cls.getMethod("getObject", Object.class, cls2);
            cls.getMethod("putObject", Object.class, cls2, Object.class);
            if (com.google.protobuf.d.c()) {
                return true;
            }
            cls.getMethod("getByte", Object.class, cls2);
            cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
            cls.getMethod("getBoolean", Object.class, cls2);
            cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
            cls.getMethod("getFloat", Object.class, cls2);
            cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
            cls.getMethod("getDouble", Object.class, cls2);
            cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
            return true;
        } catch (Throwable th) {
            Logger.getLogger(p1.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
            return false;
        }
    }

    private static boolean Q() {
        Unsafe unsafe = f9831a;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            Class<?> cls2 = Long.TYPE;
            cls.getMethod("getLong", Object.class, cls2);
            if (l() == null) {
                return false;
            }
            if (com.google.protobuf.d.c()) {
                return true;
            }
            cls.getMethod("getByte", cls2);
            cls.getMethod("putByte", cls2, Byte.TYPE);
            cls.getMethod("getInt", cls2);
            cls.getMethod("putInt", cls2, Integer.TYPE);
            cls.getMethod("getLong", cls2);
            cls.getMethod("putLong", cls2, cls2);
            cls.getMethod("copyMemory", cls2, cls2, cls2);
            cls.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
            return true;
        } catch (Throwable th) {
            Logger.getLogger(p1.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
            return false;
        }
    }

    static <T> T i(Class<T> cls) {
        try {
            return (T) f9831a.allocateInstance(cls);
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    private static int j(Class<?> cls) {
        if (g) {
            return f9835e.a(cls);
        }
        return -1;
    }

    private static int k(Class<?> cls) {
        if (g) {
            return f9835e.b(cls);
        }
        return -1;
    }

    private static Field l() {
        Field fieldN;
        if (com.google.protobuf.d.c() && (fieldN = n(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldN;
        }
        Field fieldN2 = n(Buffer.class, "address");
        if (fieldN2 == null || fieldN2.getType() != Long.TYPE) {
            return null;
        }
        return fieldN2;
    }

    private static boolean m(Class<?> cls) {
        if (!com.google.protobuf.d.c()) {
            return false;
        }
        try {
            Class<?> cls2 = f9832b;
            Class<?> cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class<?> cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static Field n(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static long o(Field field) {
        e eVar;
        if (field == null || (eVar = f9835e) == null) {
            return -1L;
        }
        return eVar.j(field);
    }

    static boolean p(Object obj, long j) {
        return f9835e.c(obj, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean q(Object obj, long j) {
        return t(obj, j) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean r(Object obj, long j) {
        return u(obj, j) != 0;
    }

    static byte s(byte[] bArr, long j) {
        return f9835e.d(bArr, h + j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte t(Object obj, long j) {
        return (byte) ((x(obj, (-4) & j) >>> ((int) (((j ^ (-1)) & 3) << 3))) & 255);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte u(Object obj, long j) {
        return (byte) ((x(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255);
    }

    static double v(Object obj, long j) {
        return f9835e.e(obj, j);
    }

    static float w(Object obj, long j) {
        return f9835e.f(obj, j);
    }

    static int x(Object obj, long j) {
        return f9835e.g(obj, j);
    }

    static long y(Object obj, long j) {
        return f9835e.h(obj, j);
    }

    private static e z() {
        Unsafe unsafe = f9831a;
        if (unsafe == null) {
            return null;
        }
        if (!com.google.protobuf.d.c()) {
            return new d(unsafe);
        }
        if (f9833c) {
            return new c(unsafe);
        }
        if (f9834d) {
            return new b(unsafe);
        }
        return null;
    }
}
