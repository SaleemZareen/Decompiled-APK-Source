package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class df implements si<zzvx> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ si f5802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzwg f5803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ ef f5804c;

    df(ef efVar, si siVar, zzwg zzwgVar) {
        this.f5804c = efVar;
        this.f5802a = siVar;
        this.f5803b = zzwgVar;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.ri
    public final void zza(String str) {
        this.f5802a.zza(str);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.si
    public final /* bridge */ /* synthetic */ void zzb(zzvx zzvxVar) {
        List<zzvz> listW1 = zzvxVar.W1();
        if (listW1 == null || listW1.isEmpty()) {
            this.f5802a.zza("No users");
        } else {
            this.f5804c.f5832a.b(this.f5803b, listW1.get(0));
        }
    }
}
