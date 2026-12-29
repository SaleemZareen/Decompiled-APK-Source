package com.google.android.gms.internal.drive;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
final class o6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f5635a = Logger.getLogger(o6.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Unsafe f5636b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Class<?> f5637c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f5638d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final boolean f5639e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final d f5640f;
    private static final boolean g;
    private static final boolean h;
    private static final long i;
    static final boolean j;

    static final class a extends d {
        a(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.android.gms.internal.drive.o6.d
        public final void a(Object obj, long j, double d2) {
            d(obj, j, Double.doubleToLongBits(d2));
        }

        @Override // com.google.android.gms.internal.drive.o6.d
        public final void b(Object obj, long j, float f2) {
            c(obj, j, Float.floatToIntBits(f2));
        }

        @Override // com.google.android.gms.internal.drive.o6.d
        public final void e(Object obj, long j, boolean z) {
            if (o6.j) {
                o6.l(obj, j, z);
            } else {
                o6.n(obj, j, z);
            }
        }

        @Override // com.google.android.gms.internal.drive.o6.d
        public final void f(Object obj, long j, byte b2) {
            if (o6.j) {
                o6.b(obj, j, b2);
            } else {
                o6.k(obj, j, b2);
            }
        }

        @Override // com.google.android.gms.internal.drive.o6.d
        public final boolean i(Object obj, long j) {
            return o6.j ? o6.J(obj, j) : o6.K(obj, j);
        }

        @Override // com.google.android.gms.internal.drive.o6.d
        public final float j(Object obj, long j) {
            return Float.intBitsToFloat(g(obj, j));
        }

        @Override // com.google.android.gms.internal.drive.o6.d
        public final double k(Object obj, long j) {
            return Double.longBitsToDouble(h(obj, j));
        }

        @Override // com.google.android.gms.internal.drive.o6.d
        public final byte l(Object obj, long j) {
            return o6.j ? o6.H(obj, j) : o6.I(obj, j);
        }
    }

    static final class b extends d {
        b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.android.gms.internal.drive.o6.d
        public final void a(Object obj, long j, double d2) {
            d(obj, j, Double.doubleToLongBits(d2));
        }

        @Override // com.google.android.gms.internal.drive.o6.d
        public final void b(Object obj, long j, float f2) {
            c(obj, j, Float.floatToIntBits(f2));
        }

        @Override // com.google.android.gms.internal.drive.o6.d
        public final void e(Object obj, long j, boolean z) {
            if (o6.j) {
                o6.l(obj, j, z);
            } else {
                o6.n(obj, j, z);
            }
        }

        @Override // com.google.android.gms.internal.drive.o6.d
        public final void f(Object obj, long j, byte b2) {
            if (o6.j) {
                o6.b(obj, j, b2);
            } else {
                o6.k(obj, j, b2);
            }
        }

        @Override // com.google.android.gms.internal.drive.o6.d
        public final boolean i(Object obj, long j) {
            return o6.j ? o6.J(obj, j) : o6.K(obj, j);
        }

        @Override // com.google.android.gms.internal.drive.o6.d
        public final float j(Object obj, long j) {
            return Float.intBitsToFloat(g(obj, j));
        }

        @Override // com.google.android.gms.internal.drive.o6.d
        public final double k(Object obj, long j) {
            return Double.longBitsToDouble(h(obj, j));
        }

        @Override // com.google.android.gms.internal.drive.o6.d
        public final byte l(Object obj, long j) {
            return o6.j ? o6.H(obj, j) : o6.I(obj, j);
        }
    }

    static final class c extends d {
        c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.android.gms.internal.drive.o6.d
        public final void a(Object obj, long j, double d2) {
            this.f5641a.putDouble(obj, j, d2);
        }

        @Override // com.google.android.gms.internal.drive.o6.d
        public final void b(Object obj, long j, float f2) {
            this.f5641a.putFloat(obj, j, f2);
        }

        @Override // com.google.android.gms.internal.drive.o6.d
        public final void e(Object obj, long j, boolean z) {
            this.f5641a.putBoolean(obj, j, z);
        }

        @Override // com.google.android.gms.internal.drive.o6.d
        public final void f(Object obj, long j, byte b2) {
            this.f5641a.putByte(obj, j, b2);
        }

        @Override // com.google.android.gms.internal.drive.o6.d
        public final boolean i(Object obj, long j) {
            return this.f5641a.getBoolean(obj, j);
        }

        @Override // com.google.android.gms.internal.drive.o6.d
        public final float j(Object obj, long j) {
            return this.f5641a.getFloat(obj, j);
        }

        @Override // com.google.android.gms.internal.drive.o6.d
        public final double k(Object obj, long j) {
            return this.f5641a.getDouble(obj, j);
        }

        @Override // com.google.android.gms.internal.drive.o6.d
        public final byte l(Object obj, long j) {
            return this.f5641a.getByte(obj, j);
        }
    }

    static abstract class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Unsafe f5641a;

        d(Unsafe unsafe) {
            this.f5641a = unsafe;
        }

        public abstract void a(Object obj, long j, double d2);

        public abstract void b(Object obj, long j, float f2);

        public final void c(Object obj, long j, int i) {
            this.f5641a.putInt(obj, j, i);
        }

        public final void d(Object obj, long j, long j2) {
            this.f5641a.putLong(obj, j, j2);
        }

        public abstract void e(Object obj, long j, boolean z);

        public abstract void f(Object obj, long j, byte b2);

        public final int g(Object obj, long j) {
            return this.f5641a.getInt(obj, j);
        }

        public final long h(Object obj, long j) {
            return this.f5641a.getLong(obj, j);
        }

        public abstract boolean i(Object obj, long j);

        public abstract float j(Object obj, long j);

        public abstract double k(Object obj, long j);

        public abstract byte l(Object obj, long j);
    }

    static {
        Unsafe unsafeT = t();
        f5636b = unsafeT;
        f5637c = y2.b();
        boolean zC = C(Long.TYPE);
        f5638d = zC;
        boolean zC2 = C(Integer.TYPE);
        f5639e = zC2;
        d cVar = null;
        if (unsafeT != null) {
            if (!y2.a()) {
                cVar = new c(unsafeT);
            } else if (zC) {
                cVar = new b(unsafeT);
            } else if (zC2) {
                cVar = new a(unsafeT);
            }
        }
        f5640f = cVar;
        g = v();
        h = u();
        i = y(byte[].class);
        y(boolean[].class);
        z(boolean[].class);
        y(int[].class);
        z(int[].class);
        y(long[].class);
        z(long[].class);
        y(float[].class);
        z(float[].class);
        y(double[].class);
        z(double[].class);
        y(Object[].class);
        z(Object[].class);
        Field fieldW = w();
        if (fieldW != null && cVar != null) {
            cVar.f5641a.objectFieldOffset(fieldW);
        }
        j = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private o6() {
    }

    static int A(Object obj, long j2) {
        return f5640f.g(obj, j2);
    }

    static long B(Object obj, long j2) {
        return f5640f.h(obj, j2);
    }

    private static boolean C(Class<?> cls) {
        if (!y2.a()) {
            return false;
        }
        try {
            Class<?> cls2 = f5637c;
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

    static boolean D(Object obj, long j2) {
        return f5640f.i(obj, j2);
    }

    static float E(Object obj, long j2) {
        return f5640f.j(obj, j2);
    }

    static double F(Object obj, long j2) {
        return f5640f.k(obj, j2);
    }

    static Object G(Object obj, long j2) {
        return f5640f.f5641a.getObject(obj, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte H(Object obj, long j2) {
        return (byte) (A(obj, (-4) & j2) >>> ((int) (((j2 ^ (-1)) & 3) << 3)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte I(Object obj, long j2) {
        return (byte) (A(obj, (-4) & j2) >>> ((int) ((j2 & 3) << 3)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean J(Object obj, long j2) {
        return H(obj, j2) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean K(Object obj, long j2) {
        return I(obj, j2) != 0;
    }

    static byte a(byte[] bArr, long j2) {
        return f5640f.l(bArr, i + j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Object obj, long j2, byte b2) {
        long j3 = (-4) & j2;
        int i2 = ((((int) j2) ^ (-1)) & 3) << 3;
        e(obj, j3, ((255 & b2) << i2) | (A(obj, j3) & ((255 << i2) ^ (-1))));
    }

    static void c(Object obj, long j2, double d2) {
        f5640f.a(obj, j2, d2);
    }

    static void d(Object obj, long j2, float f2) {
        f5640f.b(obj, j2, f2);
    }

    static void e(Object obj, long j2, int i2) {
        f5640f.c(obj, j2, i2);
    }

    static void f(Object obj, long j2, long j3) {
        f5640f.d(obj, j2, j3);
    }

    static void g(Object obj, long j2, Object obj2) {
        f5640f.f5641a.putObject(obj, j2, obj2);
    }

    static void h(Object obj, long j2, boolean z) {
        f5640f.e(obj, j2, z);
    }

    static void i(byte[] bArr, long j2, byte b2) {
        f5640f.f(bArr, i + j2, b2);
    }

    private static Field j(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void k(Object obj, long j2, byte b2) {
        long j3 = (-4) & j2;
        int i2 = (((int) j2) & 3) << 3;
        e(obj, j3, ((255 & b2) << i2) | (A(obj, j3) & ((255 << i2) ^ (-1))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void l(Object obj, long j2, boolean z) {
        b(obj, j2, z ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void n(Object obj, long j2, boolean z) {
        k(obj, j2, z ? (byte) 1 : (byte) 0);
    }

    static boolean r() {
        return h;
    }

    static boolean s() {
        return g;
    }

    static Unsafe t() {
        try {
            return (Unsafe) AccessController.doPrivileged(new p6());
        } catch (Throwable unused) {
            return null;
        }
    }

    private static boolean u() {
        Unsafe unsafe = f5636b;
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
            if (y2.a()) {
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
            Logger logger = f5635a;
            Level level = Level.WARNING;
            String strValueOf = String.valueOf(th);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 71);
            sb.append("platform method missing - proto runtime falling back to safer methods: ");
            sb.append(strValueOf);
            logger.logp(level, "com.google.protobuf.UnsafeUtil", "supportsUnsafeArrayOperations", sb.toString());
            return false;
        }
    }

    private static boolean v() {
        Unsafe unsafe = f5636b;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            Class<?> cls2 = Long.TYPE;
            cls.getMethod("getLong", Object.class, cls2);
            if (w() == null) {
                return false;
            }
            if (y2.a()) {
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
            Logger logger = f5635a;
            Level level = Level.WARNING;
            String strValueOf = String.valueOf(th);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 71);
            sb.append("platform method missing - proto runtime falling back to safer methods: ");
            sb.append(strValueOf);
            logger.logp(level, "com.google.protobuf.UnsafeUtil", "supportsUnsafeByteBufferOperations", sb.toString());
            return false;
        }
    }

    private static Field w() {
        Field fieldJ;
        if (y2.a() && (fieldJ = j(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldJ;
        }
        Field fieldJ2 = j(Buffer.class, "address");
        if (fieldJ2 == null || fieldJ2.getType() != Long.TYPE) {
            return null;
        }
        return fieldJ2;
    }

    static <T> T x(Class<T> cls) {
        try {
            return (T) f5636b.allocateInstance(cls);
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    private static int y(Class<?> cls) {
        if (h) {
            return f5640f.f5641a.arrayBaseOffset(cls);
        }
        return -1;
    }

    private static int z(Class<?> cls) {
        if (h) {
            return f5640f.f5641a.arrayIndexScale(cls);
        }
        return -1;
    }
}
