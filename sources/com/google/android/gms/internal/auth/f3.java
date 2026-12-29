package com.google.android.gms.internal.auth;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
final class f3 implements m3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a3 f5260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c4 f5261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s1 f5262c;

    private f3(c4 c4Var, s1 s1Var, a3 a3Var) {
        this.f5261b = c4Var;
        this.f5262c = s1Var;
        this.f5260a = a3Var;
    }

    static f3 f(c4 c4Var, s1 s1Var, a3 a3Var) {
        return new f3(c4Var, s1Var, a3Var);
    }

    @Override // com.google.android.gms.internal.auth.m3
    public final void a(Object obj) {
        this.f5261b.e(obj);
        this.f5262c.b(obj);
    }

    @Override // com.google.android.gms.internal.auth.m3
    public final boolean b(Object obj) {
        this.f5262c.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.auth.m3
    public final void c(Object obj, byte[] bArr, int i, int i2, b1 b1Var) throws IOException {
        b2 b2Var = (b2) obj;
        if (b2Var.zzc == d4.a()) {
            b2Var.zzc = d4.c();
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.auth.m3
    public final boolean d(Object obj, Object obj2) {
        return this.f5261b.a(obj).equals(this.f5261b.a(obj2));
    }

    @Override // com.google.android.gms.internal.auth.m3
    public final void e(Object obj, Object obj2) {
        o3.f(this.f5261b, obj, obj2);
    }

    @Override // com.google.android.gms.internal.auth.m3
    public final int zza(Object obj) {
        return this.f5261b.a(obj).hashCode();
    }

    @Override // com.google.android.gms.internal.auth.m3
    public final Object zzd() {
        return ((z1) ((b2) this.f5260a).g(5, null, null)).zzg();
    }
}
