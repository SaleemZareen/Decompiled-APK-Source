package com.google.firebase.auth;

import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.p000firebaseauthapi.zzwg;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class FirebaseUser extends AbstractSafeParcelable implements g {
    @Override // com.google.firebase.auth.g
    public abstract String V();

    public abstract d W1();

    public abstract List<? extends g> X1();

    public abstract String Y1();

    public abstract boolean Z1();

    public com.google.android.gms.tasks.j<AuthResult> a2(AuthCredential authCredential) {
        com.google.android.gms.common.internal.p.k(authCredential);
        return FirebaseAuth.getInstance(f2()).x(this, authCredential);
    }

    public com.google.android.gms.tasks.j<AuthResult> b2(AuthCredential authCredential) {
        com.google.android.gms.common.internal.p.k(authCredential);
        return FirebaseAuth.getInstance(f2()).w(this, authCredential);
    }

    public abstract List<String> c2();

    public abstract FirebaseUser d2(List<? extends g> list);

    public abstract FirebaseUser e2();

    public abstract com.google.firebase.c f2();

    public abstract zzwg g2();

    public abstract void h2(zzwg zzwgVar);

    public abstract String i2();

    public abstract String j2();

    public abstract void k2(List<MultiFactorInfo> list);
}
