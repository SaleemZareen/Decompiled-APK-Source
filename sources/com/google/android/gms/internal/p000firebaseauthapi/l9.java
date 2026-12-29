package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class l9 extends zm<p9, l9> implements u {
    private l9() {
        super(p9.zzf);
    }

    /* synthetic */ l9(k9 k9Var) {
        super(p9.zzf);
    }

    public final l9 k(int i) {
        if (this.h) {
            d();
            this.h = false;
        }
        ((p9) this.g).zzb = i;
        return this;
    }

    public final List<o9> s() {
        return Collections.unmodifiableList(((p9) this.g).z());
    }

    public final int t() {
        return ((p9) this.g).A();
    }

    public final o9 u(int i) {
        return ((p9) this.g).B(i);
    }

    public final l9 v(o9 o9Var) {
        if (this.h) {
            d();
            this.h = false;
        }
        p9.G((p9) this.g, o9Var);
        return this;
    }
}
