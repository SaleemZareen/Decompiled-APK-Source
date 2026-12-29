package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import android.os.Binder;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.6.0 */
/* JADX INFO: loaded from: classes.dex */
public final class u extends p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Context f4661f;

    public u(Context context) {
        this.f4661f = context;
    }

    private final void y2() {
        if (com.google.android.gms.common.util.p.a(this.f4661f, Binder.getCallingUid())) {
            return;
        }
        throw new SecurityException("Calling UID " + Binder.getCallingUid() + " is not Google Play services.");
    }

    @Override // com.google.android.gms.auth.api.signin.internal.q
    public final void S() {
        y2();
        o.b(this.f4661f).c();
    }

    @Override // com.google.android.gms.auth.api.signin.internal.q
    public final void y0() {
        y2();
        b bVarB = b.b(this.f4661f);
        GoogleSignInAccount googleSignInAccountC = bVarB.c();
        GoogleSignInOptions googleSignInOptionsD = GoogleSignInOptions.p;
        if (googleSignInAccountC != null) {
            googleSignInOptionsD = bVarB.d();
        }
        com.google.android.gms.auth.api.signin.c cVarB = com.google.android.gms.auth.api.signin.a.b(this.f4661f, googleSignInOptionsD);
        if (googleSignInAccountC != null) {
            cVarB.z();
        } else {
            cVarB.A();
        }
    }
}
