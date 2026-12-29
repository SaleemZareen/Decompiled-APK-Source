package com.google.android.gms.internal.p000firebaseauthapi;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Unsafe f5846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class<?> f5847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f5848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f5849d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final e1 f5850e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final boolean f5851f;
    private static final boolean g;
    static final long h;
    static final boolean i;

    /* JADX WARN: Code duplicated, block: B:40:0x013e  */
    /* JADX WARN: Code duplicated, block: B:44:0x01be  */
    /* JADX WARN: Code duplicated, block: B:46:0x01c3 A[Catch: all -> 0x0239, TRY_LEAVE, TryCatch #4 {all -> 0x0239, blocks: (B:42:0x0143, B:46:0x01c3, B:49:0x01e3, B:52:0x0201, B:55:0x021f), top: B:83:0x0143 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x029e  */
    /* JADX WARN: Code duplicated, block: B:71:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:72:0x02af  */
    /* JADX WARN: Code duplicated, block: B:83:0x0143 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    static {
        Class cls;
        Class cls2;
        boolean z;
        Unsafe unsafe;
        Class<?> cls3;
        Class<?> cls4;
        boolean z2;
        Field fieldD;
        boolean z3;
        e1 e1Var;
        Unsafe unsafeA = A();
        f5846a = unsafeA;
        f5847b = ll.b();
        Class<?> cls5 = Long.TYPE;
        boolean zC = c(cls5);
        f5848c = zC;
        Class<?> cls6 = Integer.TYPE;
        boolean zC2 = c(cls6);
        f5849d = zC2;
        e1 d1Var = null;
        if (unsafeA != null) {
            if (!ll.a()) {
                d1Var = new d1(unsafeA);
            } else if (zC) {
                d1Var = new b1(unsafeA);
            } else if (zC2) {
                d1Var = new a1(unsafeA);
            }
        }
        f5850e = d1Var;
        if (unsafeA != null) {
            try {
                Class<?> cls7 = unsafeA.getClass();
                cls = int[].class;
                try {
                    cls7.getMethod("objectFieldOffset", Field.class);
                    cls7.getMethod("getLong", Object.class, cls5);
                    if (d() != null) {
                        if (ll.a()) {
                            cls2 = boolean[].class;
                        } else {
                            cls7.getMethod("getByte", cls5);
                            Class<?>[] clsArr = new Class[2];
                            clsArr[0] = cls5;
                            cls2 = boolean[].class;
                            try {
                                clsArr[1] = Byte.TYPE;
                                cls7.getMethod("putByte", clsArr);
                                cls7.getMethod("getInt", cls5);
                                cls7.getMethod("putInt", cls5, cls6);
                                cls7.getMethod("getLong", cls5);
                                cls7.getMethod("putLong", cls5, cls5);
                                cls7.getMethod("copyMemory", cls5, cls5, cls5);
                                cls7.getMethod("copyMemory", Object.class, cls5, Object.class, cls5, cls5);
                            } catch (Throwable th) {
                                th = th;
                                Logger logger = Logger.getLogger(f1.class.getName());
                                Level level = Level.WARNING;
                                String strValueOf = String.valueOf(th);
                                StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 71);
                                sb.append("platform method missing - proto runtime falling back to safer methods: ");
                                sb.append(strValueOf);
                                logger.logp(level, "com.google.protobuf.UnsafeUtil", "supportsUnsafeByteBufferOperations", sb.toString());
                                z = false;
                            }
                        }
                        z = true;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cls2 = boolean[].class;
                    Logger logger2 = Logger.getLogger(f1.class.getName());
                    Level level2 = Level.WARNING;
                    String strValueOf2 = String.valueOf(th);
                    StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf2).length() + 71);
                    sb2.append("platform method missing - proto runtime falling back to safer methods: ");
                    sb2.append(strValueOf2);
                    logger2.logp(level2, "com.google.protobuf.UnsafeUtil", "supportsUnsafeByteBufferOperations", sb2.toString());
                    z = false;
                    f5851f = z;
                    unsafe = f5846a;
                    if (unsafe != null) {
                        try {
                            cls3 = unsafe.getClass();
                            cls3.getMethod("objectFieldOffset", Field.class);
                            cls3.getMethod("arrayBaseOffset", Class.class);
                            cls3.getMethod("arrayIndexScale", Class.class);
                            cls4 = Long.TYPE;
                            cls3.getMethod("getInt", Object.class, cls4);
                            cls3.getMethod("putInt", Object.class, cls4, Integer.TYPE);
                            cls3.getMethod("getLong", Object.class, cls4);
                            cls3.getMethod("putLong", Object.class, cls4, cls4);
                            cls3.getMethod("getObject", Object.class, cls4);
                            cls3.getMethod("putObject", Object.class, cls4, Object.class);
                            if (!ll.a()) {
                                cls3.getMethod("getByte", Object.class, cls4);
                                cls3.getMethod("putByte", Object.class, cls4, Byte.TYPE);
                                Class<?>[] clsArr2 = new Class[2];
                                clsArr2[0] = Object.class;
                                try {
                                    clsArr2[1] = cls4;
                                    cls3.getMethod("getBoolean", clsArr2);
                                    cls3.getMethod("putBoolean", Object.class, cls4, Boolean.TYPE);
                                    Class<?>[] clsArr3 = new Class[2];
                                    clsArr3[0] = Object.class;
                                    clsArr3[1] = cls4;
                                    cls3.getMethod("getFloat", clsArr3);
                                    cls3.getMethod("putFloat", Object.class, cls4, Float.TYPE);
                                    Class<?>[] clsArr4 = new Class[2];
                                    clsArr4[0] = Object.class;
                                    clsArr4[1] = cls4;
                                    cls3.getMethod("getDouble", clsArr4);
                                    Class<?>[] clsArr5 = new Class[3];
                                    clsArr5[0] = Object.class;
                                    clsArr5[1] = cls4;
                                    clsArr5[2] = Double.TYPE;
                                    cls3.getMethod("putDouble", clsArr5);
                                } catch (Throwable th3) {
                                    th = th3;
                                    Logger logger3 = Logger.getLogger(f1.class.getName());
                                    Level level3 = Level.WARNING;
                                    String strValueOf3 = String.valueOf(th);
                                    StringBuilder sb3 = new StringBuilder(String.valueOf(strValueOf3).length() + 71);
                                    sb3.append("platform method missing - proto runtime falling back to safer methods: ");
                                    sb3.append(strValueOf3);
                                    logger3.logp(level3, "com.google.protobuf.UnsafeUtil", "supportsUnsafeArrayOperations", sb3.toString());
                                    z2 = false;
                                }
                            }
                            z2 = true;
                        } catch (Throwable th4) {
                            th = th4;
                        }
                        g = z2;
                        h = a(byte[].class);
                        a(cls2);
                        b(cls2);
                        a(cls);
                        b(cls);
                        a(long[].class);
                        b(long[].class);
                        a(float[].class);
                        b(float[].class);
                        a(double[].class);
                        b(double[].class);
                        a(Object[].class);
                        b(Object[].class);
                        fieldD = d();
                        if (fieldD != null) {
                            e1Var.i(fieldD);
                        }
                        if (ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        i = z3;
                    }
                    z2 = false;
                    g = z2;
                    h = a(byte[].class);
                    a(cls2);
                    b(cls2);
                    a(cls);
                    b(cls);
                    a(long[].class);
                    b(long[].class);
                    a(float[].class);
                    b(float[].class);
                    a(double[].class);
                    b(double[].class);
                    a(Object[].class);
                    b(Object[].class);
                    fieldD = d();
                    if (fieldD != null) {
                        e1Var.i(fieldD);
                    }
                    if (ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    i = z3;
                }
            } catch (Throwable th5) {
                th = th5;
                cls = int[].class;
            }
            f5851f = z;
            unsafe = f5846a;
            if (unsafe != null) {
                cls3 = unsafe.getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("arrayBaseOffset", Class.class);
                cls3.getMethod("arrayIndexScale", Class.class);
                cls4 = Long.TYPE;
                cls3.getMethod("getInt", Object.class, cls4);
                cls3.getMethod("putInt", Object.class, cls4, Integer.TYPE);
                cls3.getMethod("getLong", Object.class, cls4);
                cls3.getMethod("putLong", Object.class, cls4, cls4);
                cls3.getMethod("getObject", Object.class, cls4);
                cls3.getMethod("putObject", Object.class, cls4, Object.class);
                if (!ll.a()) {
                    cls3.getMethod("getByte", Object.class, cls4);
                    cls3.getMethod("putByte", Object.class, cls4, Byte.TYPE);
                    Class<?>[] clsArr6 = new Class[2];
                    clsArr6[0] = Object.class;
                    clsArr6[1] = cls4;
                    cls3.getMethod("getBoolean", clsArr6);
                    cls3.getMethod("putBoolean", Object.class, cls4, Boolean.TYPE);
                    Class<?>[] clsArr7 = new Class[2];
                    clsArr7[0] = Object.class;
                    clsArr7[1] = cls4;
                    cls3.getMethod("getFloat", clsArr7);
                    cls3.getMethod("putFloat", Object.class, cls4, Float.TYPE);
                    Class<?>[] clsArr8 = new Class[2];
                    clsArr8[0] = Object.class;
                    clsArr8[1] = cls4;
                    cls3.getMethod("getDouble", clsArr8);
                    Class<?>[] clsArr9 = new Class[3];
                    clsArr9[0] = Object.class;
                    clsArr9[1] = cls4;
                    clsArr9[2] = Double.TYPE;
                    cls3.getMethod("putDouble", clsArr9);
                }
                z2 = true;
                g = z2;
                h = a(byte[].class);
                a(cls2);
                b(cls2);
                a(cls);
                b(cls);
                a(long[].class);
                b(long[].class);
                a(float[].class);
                b(float[].class);
                a(double[].class);
                b(double[].class);
                a(Object[].class);
                b(Object[].class);
                fieldD = d();
                if (fieldD != null && (e1Var = f5850e) != null) {
                    e1Var.i(fieldD);
                }
                if (ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                i = z3;
            }
            z2 = false;
            g = z2;
            h = a(byte[].class);
            a(cls2);
            b(cls2);
            a(cls);
            b(cls);
            a(long[].class);
            b(long[].class);
            a(float[].class);
            b(float[].class);
            a(double[].class);
            b(double[].class);
            a(Object[].class);
            b(Object[].class);
            fieldD = d();
            if (fieldD != null) {
                e1Var.i(fieldD);
            }
            if (ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN) {
                z3 = true;
            } else {
                z3 = false;
            }
            i = z3;
        }
        cls = int[].class;
        cls2 = boolean[].class;
        z = false;
        f5851f = z;
        unsafe = f5846a;
        if (unsafe != null) {
            cls3 = unsafe.getClass();
            cls3.getMethod("objectFieldOffset", Field.class);
            cls3.getMethod("arrayBaseOffset", Class.class);
            cls3.getMethod("arrayIndexScale", Class.class);
            cls4 = Long.TYPE;
            cls3.getMethod("getInt", Object.class, cls4);
            cls3.getMethod("putInt", Object.class, cls4, Integer.TYPE);
            cls3.getMethod("getLong", Object.class, cls4);
            cls3.getMethod("putLong", Object.class, cls4, cls4);
            cls3.getMethod("getObject", Object.class, cls4);
            cls3.getMethod("putObject", Object.class, cls4, Object.class);
            if (!ll.a()) {
                cls3.getMethod("getByte", Object.class, cls4);
                cls3.getMethod("putByte", Object.class, cls4, Byte.TYPE);
                Class<?>[] clsArr10 = new Class[2];
                clsArr10[0] = Object.class;
                clsArr10[1] = cls4;
                cls3.getMethod("getBoolean", clsArr10);
                cls3.getMethod("putBoolean", Object.class, cls4, Boolean.TYPE);
                Class<?>[] clsArr11 = new Class[2];
                clsArr11[0] = Object.class;
                clsArr11[1] = cls4;
                cls3.getMethod("getFloat", clsArr11);
                cls3.getMethod("putFloat", Object.class, cls4, Float.TYPE);
                Class<?>[] clsArr12 = new Class[2];
                clsArr12[0] = Object.class;
                clsArr12[1] = cls4;
                cls3.getMethod("getDouble", clsArr12);
                Class<?>[] clsArr13 = new Class[3];
                clsArr13[0] = Object.class;
                clsArr13[1] = cls4;
                clsArr13[2] = Double.TYPE;
                cls3.getMethod("putDouble", clsArr13);
            }
            z2 = true;
            g = z2;
            h = a(byte[].class);
            a(cls2);
            b(cls2);
            a(cls);
            b(cls);
            a(long[].class);
            b(long[].class);
            a(float[].class);
            b(float[].class);
            a(double[].class);
            b(double[].class);
            a(Object[].class);
            b(Object[].class);
            fieldD = d();
            if (fieldD != null) {
                e1Var.i(fieldD);
            }
            if (ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN) {
                z3 = true;
            } else {
                z3 = false;
            }
            i = z3;
        }
        z2 = false;
        g = z2;
        h = a(byte[].class);
        a(cls2);
        b(cls2);
        a(cls);
        b(cls);
        a(long[].class);
        b(long[].class);
        a(float[].class);
        b(float[].class);
        a(double[].class);
        b(double[].class);
        a(Object[].class);
        b(Object[].class);
        fieldD = d();
        if (fieldD != null) {
            e1Var.i(fieldD);
        }
        if (ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN) {
            z3 = true;
        } else {
            z3 = false;
        }
        i = z3;
    }

    private f1() {
    }

    static Unsafe A() {
        try {
            return (Unsafe) AccessController.doPrivileged(new z0());
        } catch (Throwable unused) {
            return null;
        }
    }

    static /* synthetic */ boolean F(Object obj, long j) {
        return f(obj, j) != 0;
    }

    static /* synthetic */ boolean G(Object obj, long j) {
        return g(obj, j) != 0;
    }

    private static int a(Class<?> cls) {
        if (g) {
            return f5850e.p(cls);
        }
        return -1;
    }

    private static int b(Class<?> cls) {
        if (g) {
            return f5850e.q(cls);
        }
        return -1;
    }

    private static boolean c(Class<?> cls) {
        if (!ll.a()) {
            return false;
        }
        try {
            Class<?> cls2 = f5847b;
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

    private static Field d() {
        Field fieldE;
        if (ll.a() && (fieldE = e(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldE;
        }
        Field fieldE2 = e(Buffer.class, "address");
        if (fieldE2 == null || fieldE2.getType() != Long.TYPE) {
            return null;
        }
        return fieldE2;
    }

    private static Field e(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte f(Object obj, long j) {
        return (byte) ((f5850e.j(obj, (-4) & j) >>> ((int) (((j ^ (-1)) & 3) << 3))) & 255);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte g(Object obj, long j) {
        return (byte) ((f5850e.j(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void h(Object obj, long j, byte b2) {
        long j2 = (-4) & j;
        e1 e1Var = f5850e;
        int i2 = ((((int) j) ^ (-1)) & 3) << 3;
        e1Var.k(obj, j2, ((255 & b2) << i2) | (e1Var.j(obj, j2) & ((255 << i2) ^ (-1))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void i(Object obj, long j, byte b2) {
        long j2 = (-4) & j;
        e1 e1Var = f5850e;
        int i2 = (((int) j) & 3) << 3;
        e1Var.k(obj, j2, ((255 & b2) << i2) | (e1Var.j(obj, j2) & ((255 << i2) ^ (-1))));
    }

    static boolean j() {
        return g;
    }

    static boolean k() {
        return f5851f;
    }

    static <T> T l(Class<T> cls) {
        try {
            return (T) f5846a.allocateInstance(cls);
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    static int m(Object obj, long j) {
        return f5850e.j(obj, j);
    }

    static void n(Object obj, long j, int i2) {
        f5850e.k(obj, j, i2);
    }

    static long o(Object obj, long j) {
        return f5850e.l(obj, j);
    }

    static void p(Object obj, long j, long j2) {
        f5850e.m(obj, j, j2);
    }

    static boolean q(Object obj, long j) {
        return f5850e.c(obj, j);
    }

    static void r(Object obj, long j, boolean z) {
        f5850e.d(obj, j, z);
    }

    static float s(Object obj, long j) {
        return f5850e.e(obj, j);
    }

    static void t(Object obj, long j, float f2) {
        f5850e.f(obj, j, f2);
    }

    static double u(Object obj, long j) {
        return f5850e.g(obj, j);
    }

    static void v(Object obj, long j, double d2) {
        f5850e.h(obj, j, d2);
    }

    static Object w(Object obj, long j) {
        return f5850e.n(obj, j);
    }

    static void x(Object obj, long j, Object obj2) {
        f5850e.o(obj, j, obj2);
    }

    static byte y(byte[] bArr, long j) {
        return f5850e.a(bArr, h + j);
    }

    static void z(byte[] bArr, long j, byte b2) {
        f5850e.b(bArr, h + j, b2);
    }
}
