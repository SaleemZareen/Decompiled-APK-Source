package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class l implements h0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final r f5952b = new j();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f5953a;

    public l() {
        r rVar;
        r[] rVarArr = new r[2];
        rVarArr[0] = ym.b();
        try {
            rVar = (r) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            rVar = f5952b;
        }
        rVarArr[1] = rVar;
        k kVar = new k(rVarArr);
        hn.b(kVar, "messageInfoFactory");
        this.f5953a = kVar;
    }

    private static boolean a(q qVar) {
        return qVar.zzc() == 1;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.h0
    public final <T> g0<T> zza(Class<T> cls) {
        i0.A(cls);
        q qVarA = this.f5953a.a(cls);
        if (qVarA.zza()) {
            return cn.class.isAssignableFrom(cls) ? x.b(i0.c(), tm.a(), qVarA.zzb()) : x.b(i0.a(), tm.b(), qVarA.zzb());
        }
        if (cn.class.isAssignableFrom(cls)) {
            return a(qVarA) ? w.H(cls, qVarA, z.b(), h.e(), i0.c(), tm.a(), p.b()) : w.H(cls, qVarA, z.b(), h.e(), i0.c(), null, p.b());
        }
        return a(qVarA) ? w.H(cls, qVarA, z.a(), h.d(), i0.a(), tm.b(), p.a()) : w.H(cls, qVarA, z.a(), h.d(), i0.b(), null, p.a());
    }
}
