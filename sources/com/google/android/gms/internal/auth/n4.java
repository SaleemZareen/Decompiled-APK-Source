package com.google.android.gms.internal.auth;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
final class n4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Unsafe f5314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class f5315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f5316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final m4 f5317d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final boolean f5318e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final boolean f5319f;
    static final boolean g;

    /* JADX WARN: Code duplicated, block: B:11:0x0046  */
    static {
        boolean z;
        boolean z2;
        m4 m4Var;
        Unsafe unsafeG = g();
        f5314a = unsafeG;
        f5315b = a1.a();
        Class<?> cls = Long.TYPE;
        boolean zS = s(cls);
        f5316c = zS;
        boolean zS2 = s(Integer.TYPE);
        m4 k4Var = null;
        if (unsafeG != null) {
            if (zS) {
                k4Var = new l4(unsafeG);
            } else if (zS2) {
                k4Var = new k4(unsafeG);
            }
        }
        f5317d = k4Var;
        if (k4Var == null) {
            z = false;
        } else {
            try {
                Class<?> cls2 = k4Var.f5309a.getClass();
                cls2.getMethod("objectFieldOffset", Field.class);
                cls2.getMethod("getLong", Object.class, cls);
                if (y() == null) {
                    z = false;
                } else {
                    z = true;
                }
            } catch (Throwable th) {
                h(th);
            }
        }
        f5318e = z;
        m4 m4Var2 = f5317d;
        if (m4Var2 == null) {
            z2 = false;
        } else {
            try {
                Class<?> cls3 = m4Var2.f5309a.getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("arrayBaseOffset", Class.class);
                cls3.getMethod("arrayIndexScale", Class.class);
                Class<?> cls4 = Long.TYPE;
                cls3.getMethod("getInt", Object.class, cls4);
                cls3.getMethod("putInt", Object.class, cls4, Integer.TYPE);
                cls3.getMethod("getLong", Object.class, cls4);
                cls3.getMethod("putLong", Object.class, cls4, cls4);
                cls3.getMethod("getObject", Object.class, cls4);
                cls3.getMethod("putObject", Object.class, cls4, Object.class);
                z2 = true;
            } catch (Throwable th2) {
                h(th2);
                z2 = false;
            }
        }
        f5319f = z2;
        w(byte[].class);
        w(boolean[].class);
        x(boolean[].class);
        w(int[].class);
        x(int[].class);
        w(long[].class);
        x(long[].class);
        w(float[].class);
        x(float[].class);
        w(double[].class);
        x(double[].class);
        w(Object[].class);
        x(Object[].class);
        Field fieldY = y();
        if (fieldY != null && (m4Var = f5317d) != null) {
            m4Var.k(fieldY);
        }
        g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private n4() {
    }

    static double a(Object obj, long j) {
        return f5317d.a(obj, j);
    }

    static float b(Object obj, long j) {
        return f5317d.b(obj, j);
    }

    static int c(Object obj, long j) {
        return f5317d.i(obj, j);
    }

    static long d(Object obj, long j) {
        return f5317d.j(obj, j);
    }

    static Object e(Class cls) {
        try {
            return f5314a.allocateInstance(cls);
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    static Object f(Object obj, long j) {
        return f5317d.l(obj, j);
    }

    static Unsafe g() {
        try {
            return (Unsafe) AccessController.doPrivileged(new j4());
        } catch (Throwable unused) {
            return null;
        }
    }

    static /* bridge */ /* synthetic */ void h(Throwable th) {
        Logger.getLogger(n4.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
    }

    static /* synthetic */ void i(Object obj, long j, boolean z) {
        long j2 = (-4) & j;
        m4 m4Var = f5317d;
        int i = ((((int) j) ^ (-1)) & 3) << 3;
        m4Var.m(obj, j2, ((z ? 1 : 0) << i) | (((255 << i) ^ (-1)) & m4Var.i(obj, j2)));
    }

    static /* synthetic */ void j(Object obj, long j, boolean z) {
        long j2 = (-4) & j;
        m4 m4Var = f5317d;
        int i = (((int) j) & 3) << 3;
        m4Var.m(obj, j2, ((z ? 1 : 0) << i) | (((255 << i) ^ (-1)) & m4Var.i(obj, j2)));
    }

    static void k(Object obj, long j, boolean z) {
        f5317d.c(obj, j, z);
    }

    static void l(Object obj, long j, double d2) {
        f5317d.d(obj, j, d2);
    }

    static void m(Object obj, long j, float f2) {
        f5317d.e(obj, j, f2);
    }

    static void n(Object obj, long j, int i) {
        f5317d.m(obj, j, i);
    }

    static void o(Object obj, long j, long j2) {
        f5317d.n(obj, j, j2);
    }

    static void p(Object obj, long j, Object obj2) {
        f5317d.o(obj, j, obj2);
    }

    static /* bridge */ /* synthetic */ boolean q(Object obj, long j) {
        return ((byte) ((f5317d.i(obj, (-4) & j) >>> ((int) (((j ^ (-1)) & 3) << 3))) & 255)) != 0;
    }

    static /* bridge */ /* synthetic */ boolean r(Object obj, long j) {
        return ((byte) ((f5317d.i(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255)) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static boolean s(Class cls) {
        int i = a1.f5238a;
        try {
            Class cls2 = f5315b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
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

    static boolean t(Object obj, long j) {
        return f5317d.f(obj, j);
    }

    static boolean u() {
        return f5319f;
    }

    static boolean v() {
        return f5318e;
    }

    private static int w(Class cls) {
        if (f5319f) {
            return f5317d.g(cls);
        }
        return -1;
    }

    private static int x(Class cls) {
        if (f5319f) {
            return f5317d.h(cls);
        }
        return -1;
    }

    private static Field y() {
        int i = a1.f5238a;
        Field fieldZ = z(Buffer.class, "effectiveDirectAddress");
        if (fieldZ != null) {
            return fieldZ;
        }
        Field fieldZ2 = z(Buffer.class, "address");
        if (fieldZ2 == null || fieldZ2.getType() != Long.TYPE) {
            return null;
        }
        return fieldZ2;
    }

    private static Field z(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }
}
