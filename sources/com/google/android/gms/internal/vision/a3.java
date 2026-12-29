package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
final class a3 implements d4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final k3 f6533b = new z2();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k3 f6534a;

    public a3() {
        this(new c3(d2.a(), a()));
    }

    private static k3 a() {
        try {
            return (k3) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return f6533b;
        }
    }

    private static boolean b(h3 h3Var) {
        return h3Var.zza() == y3.f6668a;
    }

    @Override // com.google.android.gms.internal.vision.d4
    public final <T> b4<T> zza(Class<T> cls) {
        c4.p(cls);
        h3 h3VarZzb = this.f6534a.zzb(cls);
        if (h3VarZzb.zzb()) {
            return c2.class.isAssignableFrom(cls) ? p3.c(c4.B(), s1.a(), h3VarZzb.zzc()) : p3.c(c4.f(), s1.b(), h3VarZzb.zzc());
        }
        if (c2.class.isAssignableFrom(cls)) {
            return b(h3VarZzb) ? n3.j(cls, h3VarZzb, t3.b(), t2.c(), c4.B(), s1.a(), i3.b()) : n3.j(cls, h3VarZzb, t3.b(), t2.c(), c4.B(), null, i3.b());
        }
        return b(h3VarZzb) ? n3.j(cls, h3VarZzb, t3.a(), t2.a(), c4.f(), s1.b(), i3.a()) : n3.j(cls, h3VarZzb, t3.a(), t2.a(), c4.v(), null, i3.a());
    }

    private a3(k3 k3Var) {
        g2.f(k3Var, "messageInfoFactory");
        this.f6534a = k3Var;
    }
}
