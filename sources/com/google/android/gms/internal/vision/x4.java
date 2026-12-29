package com.google.android.gms.internal.vision;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
final class x4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Unsafe f6660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class<?> f6661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f6662c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f6663d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final d f6664e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final boolean f6665f;
    private static final boolean g;
    private static final long h;
    static final boolean i;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
    private static final class a extends d {
        a(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.android.gms.internal.vision.x4.d
        public final byte a(Object obj, long j) {
            return x4.i ? x4.L(obj, j) : x4.M(obj, j);
        }

        @Override // com.google.android.gms.internal.vision.x4.d
        public final void b(Object obj, long j, byte b2) {
            if (x4.i) {
                x4.u(obj, j, b2);
            } else {
                x4.y(obj, j, b2);
            }
        }

        @Override // com.google.android.gms.internal.vision.x4.d
        public final void c(Object obj, long j, double d2) {
            f(obj, j, Double.doubleToLongBits(d2));
        }

        @Override // com.google.android.gms.internal.vision.x4.d
        public final void d(Object obj, long j, float f2) {
            e(obj, j, Float.floatToIntBits(f2));
        }

        @Override // com.google.android.gms.internal.vision.x4.d
        public final void g(Object obj, long j, boolean z) {
            if (x4.i) {
                x4.z(obj, j, z);
            } else {
                x4.D(obj, j, z);
            }
        }

        @Override // com.google.android.gms.internal.vision.x4.d
        public final boolean h(Object obj, long j) {
            return x4.i ? x4.N(obj, j) : x4.O(obj, j);
        }

        @Override // com.google.android.gms.internal.vision.x4.d
        public final float i(Object obj, long j) {
            return Float.intBitsToFloat(k(obj, j));
        }

        @Override // com.google.android.gms.internal.vision.x4.d
        public final double j(Object obj, long j) {
            return Double.longBitsToDouble(l(obj, j));
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
    private static final class b extends d {
        b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.android.gms.internal.vision.x4.d
        public final byte a(Object obj, long j) {
            return this.f6666a.getByte(obj, j);
        }

        @Override // com.google.android.gms.internal.vision.x4.d
        public final void b(Object obj, long j, byte b2) {
            this.f6666a.putByte(obj, j, b2);
        }

        @Override // com.google.android.gms.internal.vision.x4.d
        public final void c(Object obj, long j, double d2) {
            this.f6666a.putDouble(obj, j, d2);
        }

        @Override // com.google.android.gms.internal.vision.x4.d
        public final void d(Object obj, long j, float f2) {
            this.f6666a.putFloat(obj, j, f2);
        }

        @Override // com.google.android.gms.internal.vision.x4.d
        public final void g(Object obj, long j, boolean z) {
            this.f6666a.putBoolean(obj, j, z);
        }

        @Override // com.google.android.gms.internal.vision.x4.d
        public final boolean h(Object obj, long j) {
            return this.f6666a.getBoolean(obj, j);
        }

        @Override // com.google.android.gms.internal.vision.x4.d
        public final float i(Object obj, long j) {
            return this.f6666a.getFloat(obj, j);
        }

        @Override // com.google.android.gms.internal.vision.x4.d
        public final double j(Object obj, long j) {
            return this.f6666a.getDouble(obj, j);
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
    private static final class c extends d {
        c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.android.gms.internal.vision.x4.d
        public final byte a(Object obj, long j) {
            return x4.i ? x4.L(obj, j) : x4.M(obj, j);
        }

        @Override // com.google.android.gms.internal.vision.x4.d
        public final void b(Object obj, long j, byte b2) {
            if (x4.i) {
                x4.u(obj, j, b2);
            } else {
                x4.y(obj, j, b2);
            }
        }

        @Override // com.google.android.gms.internal.vision.x4.d
        public final void c(Object obj, long j, double d2) {
            f(obj, j, Double.doubleToLongBits(d2));
        }

        @Override // com.google.android.gms.internal.vision.x4.d
        public final void d(Object obj, long j, float f2) {
            e(obj, j, Float.floatToIntBits(f2));
        }

        @Override // com.google.android.gms.internal.vision.x4.d
        public final void g(Object obj, long j, boolean z) {
            if (x4.i) {
                x4.z(obj, j, z);
            } else {
                x4.D(obj, j, z);
            }
        }

        @Override // com.google.android.gms.internal.vision.x4.d
        public final boolean h(Object obj, long j) {
            return x4.i ? x4.N(obj, j) : x4.O(obj, j);
        }

        @Override // com.google.android.gms.internal.vision.x4.d
        public final float i(Object obj, long j) {
            return Float.intBitsToFloat(k(obj, j));
        }

        @Override // com.google.android.gms.internal.vision.x4.d
        public final double j(Object obj, long j) {
            return Double.longBitsToDouble(l(obj, j));
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
    private static abstract class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Unsafe f6666a;

        d(Unsafe unsafe) {
            this.f6666a = unsafe;
        }

        public abstract byte a(Object obj, long j);

        public abstract void b(Object obj, long j, byte b2);

        public abstract void c(Object obj, long j, double d2);

        public abstract void d(Object obj, long j, float f2);

        public final void e(Object obj, long j, int i) {
            this.f6666a.putInt(obj, j, i);
        }

        public final void f(Object obj, long j, long j2) {
            this.f6666a.putLong(obj, j, j2);
        }

        public abstract void g(Object obj, long j, boolean z);

        public abstract boolean h(Object obj, long j);

        public abstract float i(Object obj, long j);

        public abstract double j(Object obj, long j);

        public final int k(Object obj, long j) {
            return this.f6666a.getInt(obj, j);
        }

        public final long l(Object obj, long j) {
            return this.f6666a.getLong(obj, j);
        }
    }

    static {
        Unsafe unsafeT = t();
        f6660a = unsafeT;
        f6661b = p0.c();
        boolean zB = B(Long.TYPE);
        f6662c = zB;
        boolean zB2 = B(Integer.TYPE);
        f6663d = zB2;
        d bVar = null;
        if (unsafeT != null) {
            if (!p0.b()) {
                bVar = new b(unsafeT);
            } else if (zB) {
                bVar = new c(unsafeT);
            } else if (zB2) {
                bVar = new a(unsafeT);
            }
        }
        f6664e = bVar;
        f6665f = E();
        g = A();
        h = n(byte[].class);
        n(boolean[].class);
        s(boolean[].class);
        n(int[].class);
        s(int[].class);
        n(long[].class);
        s(long[].class);
        n(float[].class);
        s(float[].class);
        n(double[].class);
        s(double[].class);
        n(Object[].class);
        s(Object[].class);
        Field fieldG = G();
        if (fieldG != null && bVar != null) {
            bVar.f6666a.objectFieldOffset(fieldG);
        }
        i = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private x4() {
    }

    private static boolean A() {
        Unsafe unsafe = f6660a;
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
            if (p0.b()) {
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
            Logger logger = Logger.getLogger(x4.class.getName());
            Level level = Level.WARNING;
            String strValueOf = String.valueOf(th);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 71);
            sb.append("platform method missing - proto runtime falling back to safer methods: ");
            sb.append(strValueOf);
            logger.logp(level, "com.google.protobuf.UnsafeUtil", "supportsUnsafeArrayOperations", sb.toString());
            return false;
        }
    }

    private static boolean B(Class<?> cls) {
        if (!p0.b()) {
            return false;
        }
        try {
            Class<?> cls2 = f6661b;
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

    static double C(Object obj, long j) {
        return f6664e.j(obj, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void D(Object obj, long j, boolean z) {
        y(obj, j, z ? (byte) 1 : (byte) 0);
    }

    private static boolean E() {
        Unsafe unsafe = f6660a;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            Class<?> cls2 = Long.TYPE;
            cls.getMethod("getLong", Object.class, cls2);
            if (G() == null) {
                return false;
            }
            if (p0.b()) {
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
            Logger logger = Logger.getLogger(x4.class.getName());
            Level level = Level.WARNING;
            String strValueOf = String.valueOf(th);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 71);
            sb.append("platform method missing - proto runtime falling back to safer methods: ");
            sb.append(strValueOf);
            logger.logp(level, "com.google.protobuf.UnsafeUtil", "supportsUnsafeByteBufferOperations", sb.toString());
            return false;
        }
    }

    static Object F(Object obj, long j) {
        return f6664e.f6666a.getObject(obj, j);
    }

    private static Field G() {
        Field fieldD;
        if (p0.b() && (fieldD = d(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldD;
        }
        Field fieldD2 = d(Buffer.class, "address");
        if (fieldD2 == null || fieldD2.getType() != Long.TYPE) {
            return null;
        }
        return fieldD2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte L(Object obj, long j) {
        return (byte) (b(obj, (-4) & j) >>> ((int) (((j ^ (-1)) & 3) << 3)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte M(Object obj, long j) {
        return (byte) (b(obj, (-4) & j) >>> ((int) ((j & 3) << 3)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean N(Object obj, long j) {
        return L(obj, j) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean O(Object obj, long j) {
        return M(obj, j) != 0;
    }

    static byte a(byte[] bArr, long j) {
        return f6664e.a(bArr, h + j);
    }

    static int b(Object obj, long j) {
        return f6664e.k(obj, j);
    }

    static <T> T c(Class<T> cls) {
        try {
            return (T) f6660a.allocateInstance(cls);
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    private static Field d(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    static void f(Object obj, long j, double d2) {
        f6664e.c(obj, j, d2);
    }

    static void g(Object obj, long j, float f2) {
        f6664e.d(obj, j, f2);
    }

    static void h(Object obj, long j, int i2) {
        f6664e.e(obj, j, i2);
    }

    static void i(Object obj, long j, long j2) {
        f6664e.f(obj, j, j2);
    }

    static void j(Object obj, long j, Object obj2) {
        f6664e.f6666a.putObject(obj, j, obj2);
    }

    static void k(Object obj, long j, boolean z) {
        f6664e.g(obj, j, z);
    }

    static void l(byte[] bArr, long j, byte b2) {
        f6664e.b(bArr, h + j, b2);
    }

    static boolean m() {
        return g;
    }

    private static int n(Class<?> cls) {
        if (g) {
            return f6664e.f6666a.arrayBaseOffset(cls);
        }
        return -1;
    }

    static long o(Object obj, long j) {
        return f6664e.l(obj, j);
    }

    static boolean r() {
        return f6665f;
    }

    private static int s(Class<?> cls) {
        if (g) {
            return f6664e.f6666a.arrayIndexScale(cls);
        }
        return -1;
    }

    static Unsafe t() {
        try {
            return (Unsafe) AccessController.doPrivileged(new z4());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void u(Object obj, long j, byte b2) {
        long j2 = (-4) & j;
        int i2 = ((((int) j) ^ (-1)) & 3) << 3;
        h(obj, j2, ((255 & b2) << i2) | (b(obj, j2) & ((255 << i2) ^ (-1))));
    }

    static boolean w(Object obj, long j) {
        return f6664e.h(obj, j);
    }

    static float x(Object obj, long j) {
        return f6664e.i(obj, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void y(Object obj, long j, byte b2) {
        long j2 = (-4) & j;
        int i2 = (((int) j) & 3) << 3;
        h(obj, j2, ((255 & b2) << i2) | (b(obj, j2) & ((255 << i2) ^ (-1))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void z(Object obj, long j, boolean z) {
        u(obj, j, z ? (byte) 1 : (byte) 0);
    }
}
