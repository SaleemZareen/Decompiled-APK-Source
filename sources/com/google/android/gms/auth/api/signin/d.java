package com.google.android.gms.auth.api.signin;

import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.6.0 */
/* JADX INFO: loaded from: classes.dex */
public class d implements com.google.android.gms.common.api.h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Status f4643f;
    private final GoogleSignInAccount g;

    public d(GoogleSignInAccount googleSignInAccount, Status status) {
        this.g = googleSignInAccount;
        this.f4643f = status;
    }

    @Override // com.google.android.gms.common.api.h
    public Status I0() {
        return this.f4643f;
    }

    public GoogleSignInAccount a() {
        return this.g;
    }

    public boolean b() {
        return this.f4643f.a2();
    }
}
