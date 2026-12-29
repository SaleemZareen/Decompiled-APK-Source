package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.firebase.auth.internal.g;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class re implements si<zzwg> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ zzxg f6063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ eh f6064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ rf f6065c;

    re(rf rfVar, zzxg zzxgVar, eh ehVar) {
        this.f6065c = rfVar;
        this.f6063a = zzxgVar;
        this.f6064b = ehVar;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.ri
    public final void zza(String str) {
        this.f6064b.k(g.a(str));
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.si
    public final /* bridge */ /* synthetic */ void zzb(zzwg zzwgVar) {
        this.f6063a.a2(true);
        this.f6063a.W1(zzwgVar.Z1());
        this.f6065c.f6066a.c(null, this.f6063a, new qe(this, this));
    }
}
