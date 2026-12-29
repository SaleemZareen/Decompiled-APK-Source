package com.google.android.gms.internal.auth;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
final class s2 implements n3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final y2 f5339b = new q2();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y2 f5340a;

    public s2() {
        y2 y2Var;
        y2[] y2VarArr = new y2[2];
        y2VarArr[0] = y1.b();
        try {
            y2Var = (y2) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            y2Var = f5339b;
        }
        y2VarArr[1] = y2Var;
        r2 r2Var = new r2(y2VarArr);
        f2.f(r2Var, "messageInfoFactory");
        this.f5340a = r2Var;
    }

    private static boolean a(x2 x2Var) {
        return x2Var.zzc() == 1;
    }

    @Override // com.google.android.gms.internal.auth.n3
    public final m3 zza(Class cls) {
        o3.g(cls);
        x2 x2VarZzb = this.f5340a.zzb(cls);
        if (x2VarZzb.zzb()) {
            return b2.class.isAssignableFrom(cls) ? f3.f(o3.c(), u1.b(), x2VarZzb.zza()) : f3.f(o3.a(), u1.a(), x2VarZzb.zza());
        }
        if (b2.class.isAssignableFrom(cls)) {
            return a(x2VarZzb) ? d3.r(cls, x2VarZzb, h3.b(), o2.d(), o3.c(), u1.b(), w2.b()) : d3.r(cls, x2VarZzb, h3.b(), o2.d(), o3.c(), null, w2.b());
        }
        return a(x2VarZzb) ? d3.r(cls, x2VarZzb, h3.a(), o2.c(), o3.a(), u1.a(), w2.a()) : d3.r(cls, x2VarZzb, h3.a(), o2.c(), o3.b(), null, w2.a());
    }
}
