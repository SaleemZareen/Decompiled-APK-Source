package com.google.firebase.auth.api.fallback.service;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.common.internal.GetServiceRequest;
import com.google.android.gms.common.internal.e;
import com.google.android.gms.common.internal.k;
import com.google.android.gms.internal.p000firebaseauthapi.ih;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class a extends e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ FirebaseAuthFallbackService f7947f;

    protected a(FirebaseAuthFallbackService firebaseAuthFallbackService, Context context) {
        this.f7947f = firebaseAuthFallbackService;
    }

    @Override // com.google.android.gms.common.internal.l
    public final void x0(k kVar, GetServiceRequest getServiceRequest) throws RemoteException {
        Bundle bundleW1 = getServiceRequest.W1();
        if (bundleW1 == null) {
            throw new IllegalArgumentException("ExtraArgs is null.");
        }
        String string = bundleW1.getString("com.google.firebase.auth.API_KEY");
        if (TextUtils.isEmpty(string)) {
            throw new IllegalArgumentException("ApiKey must not be empty.");
        }
        kVar.u2(0, new ih(this.f7947f, string), null);
    }
}
