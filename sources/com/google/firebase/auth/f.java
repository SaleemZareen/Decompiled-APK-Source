package com.google.firebase.auth;

import com.google.firebase.FirebaseException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.gms.common.j.a f7954a = new com.google.android.gms.common.j.a("PhoneAuthProvider", new String[0]);

    public void a(String str) {
        f7954a.e("Sms auto retrieval timed-out.", new Object[0]);
    }

    public void b(String str, PhoneAuthProvider$ForceResendingToken phoneAuthProvider$ForceResendingToken) {
    }

    public abstract void c(PhoneAuthCredential phoneAuthCredential);

    public abstract void d(FirebaseException firebaseException);
}
