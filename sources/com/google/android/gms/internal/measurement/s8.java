package com.google.android.gms.internal.measurement;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class s8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Unsafe f6452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class<?> f6453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f6454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f6455d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final r8 f6456e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final boolean f6457f;
    private static final boolean g;
    static final long h;
    static final boolean i;

    static {
        Unsafe unsafeC = C();
        f6452a = unsafeC;
        f6453b = s4.b();
        boolean zE = e(Long.TYPE);
        f6454c = zE;
        boolean zE2 = e(Integer.TYPE);
        f6455d = zE2;
        r8 q8Var = null;
        if (unsafeC != null) {
            if (!s4.a()) {
                q8Var = new q8(unsafeC);
            } else if (zE) {
                q8Var = new p8(unsafeC);
            } else if (zE2) {
                q8Var = new o8(unsafeC);
            }
        }
        f6456e = q8Var;
        f6457f = q8Var == null ? false : q8Var.j();
        g = q8Var == null ? false : q8Var.i();
        h = c(byte[].class);
        c(boolean[].class);
        d(boolean[].class);
        c(int[].class);
        d(int[].class);
        c(long[].class);
        d(long[].class);
        c(float[].class);
        d(float[].class);
        c(double[].class);
        d(double[].class);
        c(Object[].class);
        d(Object[].class);
        Field fieldF = f();
        if (fieldF != null && q8Var != null) {
            q8Var.k(fieldF);
        }
        i = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private s8() {
    }

    static byte A(byte[] bArr, long j) {
        return f6456e.a(bArr, h + j);
    }

    static void B(byte[] bArr, long j, byte b2) {
        f6456e.b(bArr, h + j, b2);
    }

    static Unsafe C() {
        try {
            return (Unsafe) AccessController.doPrivileged(new n8());
        } catch (Throwable unused) {
            return null;
        }
    }

    static /* synthetic */ void D(Throwable th) {
        Logger logger = Logger.getLogger(s8.class.getName());
        Level level = Level.WARNING;
        String strValueOf = String.valueOf(th);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 71);
        sb.append("platform method missing - proto runtime falling back to safer methods: ");
        sb.append(strValueOf);
        logger.logp(level, "com.google.protobuf.UnsafeUtil", "logMissingMethod", sb.toString());
    }

    static /* synthetic */ boolean J(Object obj, long j) {
        return h(obj, j) != 0;
    }

    static /* synthetic */ boolean K(Object obj, long j) {
        return i(obj, j) != 0;
    }

    private static int c(Class<?> cls) {
        if (g) {
            return f6456e.l(cls);
        }
        return -1;
    }

    private static int d(Class<?> cls) {
        if (g) {
            return f6456e.m(cls);
        }
        return -1;
    }

    private static boolean e(Class<?> cls) {
        if (!s4.a()) {
            return false;
        }
        try {
            Class<?> cls2 = f6453b;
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

    /* JADX INFO: Access modifiers changed from: private */
    public static Field f() {
        Field fieldG;
        if (s4.a() && (fieldG = g(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldG;
        }
        Field fieldG2 = g(Buffer.class, "address");
        if (fieldG2 == null || fieldG2.getType() != Long.TYPE) {
            return null;
        }
        return fieldG2;
    }

    private static Field g(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte h(Object obj, long j) {
        return (byte) ((f6456e.n(obj, (-4) & j) >>> ((int) (((j ^ (-1)) & 3) << 3))) & 255);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte i(Object obj, long j) {
        return (byte) ((f6456e.n(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void j(Object obj, long j, byte b2) {
        long j2 = (-4) & j;
        r8 r8Var = f6456e;
        int i2 = ((((int) j) ^ (-1)) & 3) << 3;
        r8Var.o(obj, j2, ((255 & b2) << i2) | (r8Var.n(obj, j2) & ((255 << i2) ^ (-1))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void k(Object obj, long j, byte b2) {
        long j2 = (-4) & j;
        r8 r8Var = f6456e;
        int i2 = (((int) j) & 3) << 3;
        r8Var.o(obj, j2, ((255 & b2) << i2) | (r8Var.n(obj, j2) & ((255 << i2) ^ (-1))));
    }

    static boolean l() {
        return g;
    }

    static boolean m() {
        return f6457f;
    }

    static <T> T n(Class<T> cls) {
        try {
            return (T) f6452a.allocateInstance(cls);
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    static int o(Object obj, long j) {
        return f6456e.n(obj, j);
    }

    static void p(Object obj, long j, int i2) {
        f6456e.o(obj, j, i2);
    }

    static long q(Object obj, long j) {
        return f6456e.p(obj, j);
    }

    static void r(Object obj, long j, long j2) {
        f6456e.q(obj, j, j2);
    }

    static boolean s(Object obj, long j) {
        return f6456e.c(obj, j);
    }

    static void t(Object obj, long j, boolean z) {
        f6456e.d(obj, j, z);
    }

    static float u(Object obj, long j) {
        return f6456e.e(obj, j);
    }

    static void v(Object obj, long j, float f2) {
        f6456e.f(obj, j, f2);
    }

    static double w(Object obj, long j) {
        return f6456e.g(obj, j);
    }

    static void x(Object obj, long j, double d2) {
        f6456e.h(obj, j, d2);
    }

    static Object y(Object obj, long j) {
        return f6456e.r(obj, j);
    }

    static void z(Object obj, long j, Object obj2) {
        f6456e.s(obj, j, obj2);
    }
}
