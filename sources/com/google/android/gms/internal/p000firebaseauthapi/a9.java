package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class a9 extends zm<c9, a9> implements u {
    private a9() {
        super(c9.zzg);
    }

    /* synthetic */ a9(z8 z8Var) {
        super(c9.zzg);
    }

    public final a9 k(String str) {
        if (this.h) {
            d();
            this.h = false;
        }
        c9.E((c9) this.g, str);
        return this;
    }

    public final a9 s(bm bmVar) {
        if (this.h) {
            d();
            this.h = false;
        }
        c9.F((c9) this.g, bmVar);
        return this;
    }

    public final a9 t(b9 b9Var) {
        if (this.h) {
            d();
            this.h = false;
        }
        ((c9) this.g).zzf = b9Var.zza();
        return this;
    }
}
