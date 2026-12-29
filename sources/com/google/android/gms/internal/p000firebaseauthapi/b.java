package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class b extends c1 {
    final /* synthetic */ mg k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    b(c0 c0Var, p1 p1Var, CharSequence charSequence, mg mgVar) {
        super(p1Var, charSequence);
        this.k = mgVar;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.c1
    public final int g(int i) {
        if (((ch) this.k).f5786a.find(i)) {
            return ((ch) this.k).f5786a.start();
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.c1
    public final int h(int i) {
        return ((ch) this.k).f5786a.end();
    }
}
