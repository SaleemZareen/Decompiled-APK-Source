package com.google.android.gms.internal.clearcut;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
final class y3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f5538a = Logger.getLogger(y3.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Unsafe f5539b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Class<?> f5540c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f5541d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final boolean f5542e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final d f5543f;
    private static final boolean g;
    private static final boolean h;
    private static final long i;
    private static final long j;
    private static final boolean k;

    static final class a extends d {
        a(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.android.gms.internal.clearcut.y3.d
        public final void b(long j, byte b2) {
            Memory.pokeByte((int) (j & (-1)), b2);
        }

        @Override // com.google.android.gms.internal.clearcut.y3.d
        public final void c(Object obj, long j, double d2) {
            f(obj, j, Double.doubleToLongBits(d2));
        }

        @Override // com.google.android.gms.internal.clearcut.y3.d
        public final void d(Object obj, long j, float f2) {
            e(obj, j, Float.floatToIntBits(f2));
        }

        @Override // com.google.android.gms.internal.clearcut.y3.d
        public final void g(Object obj, long j, boolean z) {
            if (y3.k) {
                y3.r(obj, j, z);
            } else {
                y3.t(obj, j, z);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.y3.d
        public final void h(byte[] bArr, long j, long j2, long j3) {
            Memory.pokeByteArray((int) (j2 & (-1)), bArr, (int) j, (int) j3);
        }

        @Override // com.google.android.gms.internal.clearcut.y3.d
        public final void i(Object obj, long j, byte b2) {
            if (y3.k) {
                y3.d(obj, j, b2);
            } else {
                y3.q(obj, j, b2);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.y3.d
        public final boolean l(Object obj, long j) {
            return y3.k ? y3.P(obj, j) : y3.Q(obj, j);
        }

        @Override // com.google.android.gms.internal.clearcut.y3.d
        public final float m(Object obj, long j) {
            return Float.intBitsToFloat(j(obj, j));
        }

        @Override // com.google.android.gms.internal.clearcut.y3.d
        public final double n(Object obj, long j) {
            return Double.longBitsToDouble(k(obj, j));
        }

        @Override // com.google.android.gms.internal.clearcut.y3.d
        public final byte o(Object obj, long j) {
            return y3.k ? y3.N(obj, j) : y3.O(obj, j);
        }
    }

    static final class b extends d {
        b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.android.gms.internal.clearcut.y3.d
        public final void b(long j, byte b2) {
            Memory.pokeByte(j, b2);
        }

        @Override // com.google.android.gms.internal.clearcut.y3.d
        public final void c(Object obj, long j, double d2) {
            f(obj, j, Double.doubleToLongBits(d2));
        }

        @Override // com.google.android.gms.internal.clearcut.y3.d
        public final void d(Object obj, long j, float f2) {
            e(obj, j, Float.floatToIntBits(f2));
        }

        @Override // com.google.android.gms.internal.clearcut.y3.d
        public final void g(Object obj, long j, boolean z) {
            if (y3.k) {
                y3.r(obj, j, z);
            } else {
                y3.t(obj, j, z);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.y3.d
        public final void h(byte[] bArr, long j, long j2, long j3) {
            Memory.pokeByteArray(j2, bArr, (int) j, (int) j3);
        }

        @Override // com.google.android.gms.internal.clearcut.y3.d
        public final void i(Object obj, long j, byte b2) {
            if (y3.k) {
                y3.d(obj, j, b2);
            } else {
                y3.q(obj, j, b2);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.y3.d
        public final boolean l(Object obj, long j) {
            return y3.k ? y3.P(obj, j) : y3.Q(obj, j);
        }

        @Override // com.google.android.gms.internal.clearcut.y3.d
        public final float m(Object obj, long j) {
            return Float.intBitsToFloat(j(obj, j));
        }

        @Override // com.google.android.gms.internal.clearcut.y3.d
        public final double n(Object obj, long j) {
            return Double.longBitsToDouble(k(obj, j));
        }

        @Override // com.google.android.gms.internal.clearcut.y3.d
        public final byte o(Object obj, long j) {
            return y3.k ? y3.N(obj, j) : y3.O(obj, j);
        }
    }

    static final class c extends d {
        c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.android.gms.internal.clearcut.y3.d
        public final void b(long j, byte b2) {
            this.f5544a.putByte(j, b2);
        }

        @Override // com.google.android.gms.internal.clearcut.y3.d
        public final void c(Object obj, long j, double d2) {
            this.f5544a.putDouble(obj, j, d2);
        }

        @Override // com.google.android.gms.internal.clearcut.y3.d
        public final void d(Object obj, long j, float f2) {
            this.f5544a.putFloat(obj, j, f2);
        }

        @Override // com.google.android.gms.internal.clearcut.y3.d
        public final void g(Object obj, long j, boolean z) {
            this.f5544a.putBoolean(obj, j, z);
        }

        @Override // com.google.android.gms.internal.clearcut.y3.d
        public final void h(byte[] bArr, long j, long j2, long j3) {
            this.f5544a.copyMemory(bArr, y3.i + j, (Object) null, j2, j3);
        }

        @Override // com.google.android.gms.internal.clearcut.y3.d
        public final void i(Object obj, long j, byte b2) {
            this.f5544a.putByte(obj, j, b2);
        }

        @Override // com.google.android.gms.internal.clearcut.y3.d
        public final boolean l(Object obj, long j) {
            return this.f5544a.getBoolean(obj, j);
        }

        @Override // com.google.android.gms.internal.clearcut.y3.d
        public final float m(Object obj, long j) {
            return this.f5544a.getFloat(obj, j);
        }

        @Override // com.google.android.gms.internal.clearcut.y3.d
        public final double n(Object obj, long j) {
            return this.f5544a.getDouble(obj, j);
        }

        @Override // com.google.android.gms.internal.clearcut.y3.d
        public final byte o(Object obj, long j) {
            return this.f5544a.getByte(obj, j);
        }
    }

    static abstract class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Unsafe f5544a;

        d(Unsafe unsafe) {
            this.f5544a = unsafe;
        }

        public final long a(Field field) {
            return this.f5544a.objectFieldOffset(field);
        }

        public abstract void b(long j, byte b2);

        public abstract void c(Object obj, long j, double d2);

        public abstract void d(Object obj, long j, float f2);

        public final void e(Object obj, long j, int i) {
            this.f5544a.putInt(obj, j, i);
        }

        public final void f(Object obj, long j, long j2) {
            this.f5544a.putLong(obj, j, j2);
        }

        public abstract void g(Object obj, long j, boolean z);

        public abstract void h(byte[] bArr, long j, long j2, long j3);

        public abstract void i(Object obj, long j, byte b2);

        public final int j(Object obj, long j) {
            return this.f5544a.getInt(obj, j);
        }

        public final long k(Object obj, long j) {
            return this.f5544a.getLong(obj, j);
        }

        public abstract boolean l(Object obj, long j);

        public abstract float m(Object obj, long j);

        public abstract double n(Object obj, long j);

        public abstract byte o(Object obj, long j);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0037  */
    static {
        d cVar;
        Unsafe unsafeZ = z();
        f5539b = unsafeZ;
        f5540c = u.c();
        boolean zG = G(Long.TYPE);
        f5541d = zG;
        boolean zG2 = G(Integer.TYPE);
        f5542e = zG2;
        Field field = null;
        if (unsafeZ == null) {
            cVar = null;
        } else if (!u.b()) {
            cVar = new c(unsafeZ);
        } else if (zG) {
            cVar = new b(unsafeZ);
        } else if (zG2) {
            cVar = new a(unsafeZ);
        } else {
            cVar = null;
        }
        f5543f = cVar;
        g = B();
        h = A();
        i = E(byte[].class);
        E(boolean[].class);
        F(boolean[].class);
        E(int[].class);
        F(int[].class);
        E(long[].class);
        F(long[].class);
        E(float[].class);
        F(float[].class);
        E(double[].class);
        F(double[].class);
        E(Object[].class);
        F(Object[].class);
        j = n(C());
        Field fieldP = p(String.class, "value");
        if (fieldP != null && fieldP.getType() == char[].class) {
            field = fieldP;
        }
        n(field);
        k = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private y3() {
    }

    private static boolean A() {
        Unsafe unsafe = f5539b;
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
            if (u.b()) {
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
            Logger logger = f5538a;
            Level level = Level.WARNING;
            String strValueOf = String.valueOf(th);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 71);
            sb.append("platform method missing - proto runtime falling back to safer methods: ");
            sb.append(strValueOf);
            logger.logp(level, "com.google.protobuf.UnsafeUtil", "supportsUnsafeArrayOperations", sb.toString());
            return false;
        }
    }

    private static boolean B() {
        Unsafe unsafe = f5539b;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            Class<?> cls2 = Long.TYPE;
            cls.getMethod("getLong", Object.class, cls2);
            if (C() == null) {
                return false;
            }
            if (u.b()) {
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
            Logger logger = f5538a;
            Level level = Level.WARNING;
            String strValueOf = String.valueOf(th);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 71);
            sb.append("platform method missing - proto runtime falling back to safer methods: ");
            sb.append(strValueOf);
            logger.logp(level, "com.google.protobuf.UnsafeUtil", "supportsUnsafeByteBufferOperations", sb.toString());
            return false;
        }
    }

    private static Field C() {
        Field fieldP;
        if (u.b() && (fieldP = p(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldP;
        }
        Field fieldP2 = p(Buffer.class, "address");
        if (fieldP2 == null || fieldP2.getType() != Long.TYPE) {
            return null;
        }
        return fieldP2;
    }

    private static int E(Class<?> cls) {
        if (h) {
            return f5543f.f5544a.arrayBaseOffset(cls);
        }
        return -1;
    }

    private static int F(Class<?> cls) {
        if (h) {
            return f5543f.f5544a.arrayIndexScale(cls);
        }
        return -1;
    }

    private static boolean G(Class<?> cls) {
        if (!u.b()) {
            return false;
        }
        try {
            Class<?> cls2 = f5540c;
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

    static int H(Object obj, long j2) {
        return f5543f.j(obj, j2);
    }

    static long I(Object obj, long j2) {
        return f5543f.k(obj, j2);
    }

    static boolean J(Object obj, long j2) {
        return f5543f.l(obj, j2);
    }

    static float K(Object obj, long j2) {
        return f5543f.m(obj, j2);
    }

    static double L(Object obj, long j2) {
        return f5543f.n(obj, j2);
    }

    static Object M(Object obj, long j2) {
        return f5543f.f5544a.getObject(obj, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte N(Object obj, long j2) {
        return (byte) (H(obj, (-4) & j2) >>> ((int) (((j2 ^ (-1)) & 3) << 3)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte O(Object obj, long j2) {
        return (byte) (H(obj, (-4) & j2) >>> ((int) ((j2 & 3) << 3)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean P(Object obj, long j2) {
        return N(obj, j2) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean Q(Object obj, long j2) {
        return O(obj, j2) != 0;
    }

    static byte a(byte[] bArr, long j2) {
        return f5543f.o(bArr, i + j2);
    }

    static long b(Field field) {
        return f5543f.a(field);
    }

    static void c(long j2, byte b2) {
        f5543f.b(j2, b2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(Object obj, long j2, byte b2) {
        long j3 = (-4) & j2;
        int i2 = ((((int) j2) ^ (-1)) & 3) << 3;
        g(obj, j3, ((255 & b2) << i2) | (H(obj, j3) & ((255 << i2) ^ (-1))));
    }

    static void e(Object obj, long j2, double d2) {
        f5543f.c(obj, j2, d2);
    }

    static void f(Object obj, long j2, float f2) {
        f5543f.d(obj, j2, f2);
    }

    static void g(Object obj, long j2, int i2) {
        f5543f.e(obj, j2, i2);
    }

    static void h(Object obj, long j2, long j3) {
        f5543f.f(obj, j2, j3);
    }

    static void i(Object obj, long j2, Object obj2) {
        f5543f.f5544a.putObject(obj, j2, obj2);
    }

    static void j(Object obj, long j2, boolean z) {
        f5543f.g(obj, j2, z);
    }

    static void k(byte[] bArr, long j2, byte b2) {
        f5543f.i(bArr, i + j2, b2);
    }

    static void l(byte[] bArr, long j2, long j3, long j4) {
        f5543f.h(bArr, j2, j3, j4);
    }

    private static long n(Field field) {
        d dVar;
        if (field == null || (dVar = f5543f) == null) {
            return -1L;
        }
        return dVar.a(field);
    }

    static long o(ByteBuffer byteBuffer) {
        return f5543f.k(byteBuffer, j);
    }

    private static Field p(Class<?> cls, String str) {
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void q(Object obj, long j2, byte b2) {
        long j3 = (-4) & j2;
        int i2 = (((int) j2) & 3) << 3;
        g(obj, j3, ((255 & b2) << i2) | (H(obj, j3) & ((255 << i2) ^ (-1))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void r(Object obj, long j2, boolean z) {
        d(obj, j2, z ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void t(Object obj, long j2, boolean z) {
        q(obj, j2, z ? (byte) 1 : (byte) 0);
    }

    static boolean x() {
        return h;
    }

    static boolean y() {
        return g;
    }

    static Unsafe z() {
        try {
            return (Unsafe) AccessController.doPrivileged(new z3());
        } catch (Throwable unused) {
            return null;
        }
    }
}
