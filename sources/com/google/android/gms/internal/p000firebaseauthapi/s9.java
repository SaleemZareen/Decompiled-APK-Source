package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class s9 extends zm<t9, s9> implements u {
    private s9() {
        super(t9.zzh);
    }

    /* synthetic */ s9(q9 q9Var) {
        super(t9.zzh);
    }

    public final s9 k(String str) {
        if (this.h) {
            d();
            this.h = false;
        }
        t9.B((t9) this.g, str);
        return this;
    }

    public final s9 s(d9 d9Var) {
        if (this.h) {
            d();
            this.h = false;
        }
        ((t9) this.g).zze = d9Var.zza();
        return this;
    }

    public final s9 t(int i) {
        if (this.h) {
            d();
            this.h = false;
        }
        ((t9) this.g).zzf = i;
        return this;
    }

    public final s9 u(ha haVar) {
        if (this.h) {
            d();
            this.h = false;
        }
        ((t9) this.g).zzg = haVar.zza();
        return this;
    }
}
