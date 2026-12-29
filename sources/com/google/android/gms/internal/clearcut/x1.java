package com.google.android.gms.internal.clearcut;

/* JADX INFO: loaded from: classes.dex */
final class x1 implements b3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final h2 f5527b = new y1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h2 f5528a;

    public x1() {
        this(new z1(d1.a(), c()));
    }

    private x1(h2 h2Var) {
        g1.e(h2Var, "messageInfoFactory");
        this.f5528a = h2Var;
    }

    private static boolean b(g2 g2Var) {
        return g2Var.a() == e1.e.i;
    }

    private static h2 c() {
        try {
            return (h2) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return f5527b;
        }
    }

    @Override // com.google.android.gms.internal.clearcut.b3
    public final <T> a3<T> a(Class<T> cls) {
        c3.I(cls);
        g2 g2VarZzb = this.f5528a.zzb(cls);
        if (g2VarZzb.b()) {
            return e1.class.isAssignableFrom(cls) ? o2.d(c3.B(), u0.b(), g2VarZzb.c()) : o2.d(c3.z(), u0.c(), g2VarZzb.c());
        }
        if (!e1.class.isAssignableFrom(cls)) {
            boolean zB = b(g2VarZzb);
            q2 q2VarA = s2.a();
            s1 s1VarC = s1.c();
            return zB ? m2.s(cls, g2VarZzb, q2VarA, s1VarC, c3.z(), u0.c(), f2.a()) : m2.s(cls, g2VarZzb, q2VarA, s1VarC, c3.A(), null, f2.a());
        }
        boolean zB2 = b(g2VarZzb);
        q2 q2VarB = s2.b();
        s1 s1VarD = s1.d();
        r3<?, ?> r3VarB = c3.B();
        return zB2 ? m2.s(cls, g2VarZzb, q2VarB, s1VarD, r3VarB, u0.b(), f2.b()) : m2.s(cls, g2VarZzb, q2VarB, s1VarD, r3VarB, null, f2.b());
    }
}
