package com.google.android.gms.auth.api.signin.internal;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.6.0 */
/* JADX INFO: loaded from: classes.dex */
final class x implements a.o.a.a.InterfaceC0025a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ SignInHubActivity f4662f;

    /* synthetic */ x(SignInHubActivity signInHubActivity, w wVar) {
        this.f4662f = signInHubActivity;
    }

    @Override // a.o.a.a.InterfaceC0025a
    public final /* bridge */ /* synthetic */ void m(a.o.b.b bVar, Object obj) {
        SignInHubActivity signInHubActivity = this.f4662f;
        signInHubActivity.setResult(signInHubActivity.i, signInHubActivity.j);
        this.f4662f.finish();
    }

    @Override // a.o.a.a.InterfaceC0025a
    public final a.o.b.b n(int i, Bundle bundle) {
        return new f(this.f4662f, com.google.android.gms.common.api.d.i());
    }

    @Override // a.o.a.a.InterfaceC0025a
    public final void x(a.o.b.b bVar) {
    }
}
