package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.common.j.a;
import com.google.android.gms.tasks.f;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class aj implements f {
    aj(ej ejVar) {
    }

    @Override // com.google.android.gms.tasks.f
    public final void c(Exception exc) {
        a aVar = ej.f5838d;
        String strValueOf = String.valueOf(exc.getMessage());
        aVar.c(strValueOf.length() != 0 ? "SmsRetrieverClient failed to start: ".concat(strValueOf) : new String("SmsRetrieverClient failed to start: "), new Object[0]);
    }
}
