package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class z6 implements u7 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final f7 f6521b = new x6();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f7 f6522a;

    public z6() {
        f7 f7Var;
        f7[] f7VarArr = new f7[2];
        f7VarArr[0] = b6.b();
        try {
            f7Var = (f7) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            f7Var = f6521b;
        }
        f7VarArr[1] = f7Var;
        y6 y6Var = new y6(f7VarArr);
        n6.b(y6Var, "messageInfoFactory");
        this.f6522a = y6Var;
    }

    private static boolean a(e7 e7Var) {
        return e7Var.zzc() == 1;
    }

    @Override // com.google.android.gms.internal.measurement.u7
    public final <T> t7<T> zza(Class<T> cls) {
        v7.A(cls);
        e7 e7VarA = this.f6522a.a(cls);
        if (e7VarA.zza()) {
            return f6.class.isAssignableFrom(cls) ? m7.g(v7.c(), v5.a(), e7VarA.zzb()) : m7.g(v7.a(), v5.b(), e7VarA.zzb());
        }
        if (f6.class.isAssignableFrom(cls)) {
            return a(e7VarA) ? l7.C(cls, e7VarA, o7.b(), v6.d(), v7.c(), v5.a(), d7.b()) : l7.C(cls, e7VarA, o7.b(), v6.d(), v7.c(), null, d7.b());
        }
        return a(e7VarA) ? l7.C(cls, e7VarA, o7.a(), v6.c(), v7.a(), v5.b(), d7.a()) : l7.C(cls, e7VarA, o7.a(), v6.c(), v7.b(), null, d7.a());
    }
}
