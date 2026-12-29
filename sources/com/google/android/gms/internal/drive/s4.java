package com.google.android.gms.internal.drive;

/* JADX INFO: loaded from: classes.dex */
final class s4 implements s5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c5 f5662b = new t4();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c5 f5663a;

    public s4() {
        this(new u4(y3.b(), c()));
    }

    private static boolean b(b5 b5Var) {
        return b5Var.a() == z3.d.i;
    }

    private static c5 c() {
        try {
            return (c5) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return f5662b;
        }
    }

    @Override // com.google.android.gms.internal.drive.s5
    public final <T> r5<T> a(Class<T> cls) {
        t5.H(cls);
        b5 b5VarA = this.f5663a.a(cls);
        if (b5VarA.b()) {
            return z3.class.isAssignableFrom(cls) ? i5.g(t5.z(), r3.b(), b5VarA.c()) : i5.g(t5.x(), r3.c(), b5VarA.c());
        }
        if (z3.class.isAssignableFrom(cls)) {
            return b(b5VarA) ? h5.h(cls, b5VarA, m5.b(), n4.d(), t5.z(), r3.b(), a5.b()) : h5.h(cls, b5VarA, m5.b(), n4.d(), t5.z(), null, a5.b());
        }
        return b(b5VarA) ? h5.h(cls, b5VarA, m5.a(), n4.c(), t5.x(), r3.c(), a5.a()) : h5.h(cls, b5VarA, m5.a(), n4.c(), t5.y(), null, a5.a());
    }

    private s4(c5 c5Var) {
        b4.e(c5Var, "messageInfoFactory");
        this.f5663a = c5Var;
    }
}
