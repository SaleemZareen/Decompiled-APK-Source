package com.google.android.gms.internal.p000firebaseauthapi;

import android.text.TextUtils;
import com.google.firebase.auth.PhoneAuthCredential;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class wi {
    public static dl a(PhoneAuthCredential phoneAuthCredential) {
        return !TextUtils.isEmpty(phoneAuthCredential.f2()) ? dl.b(phoneAuthCredential.c2(), phoneAuthCredential.f2(), phoneAuthCredential.e2()) : dl.a(phoneAuthCredential.b2(), phoneAuthCredential.Y1(), phoneAuthCredential.e2());
    }
}
