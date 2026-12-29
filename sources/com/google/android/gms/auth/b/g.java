package com.google.android.gms.auth.b;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.internal.d;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.6.0 */
/* JADX INFO: loaded from: classes.dex */
final class g extends com.google.android.gms.common.api.a.AbstractC0175a {
    g() {
    }

    @Override // com.google.android.gms.common.api.a.e
    public final /* bridge */ /* synthetic */ List a(Object obj) {
        GoogleSignInOptions googleSignInOptions = (GoogleSignInOptions) obj;
        return googleSignInOptions == null ? Collections.emptyList() : googleSignInOptions.Y1();
    }

    @Override // com.google.android.gms.common.api.a.AbstractC0175a
    public final /* synthetic */ com.google.android.gms.common.api.a.f c(Context context, Looper looper, d dVar, Object obj, com.google.android.gms.common.api.d.b bVar, com.google.android.gms.common.api.d.c cVar) {
        return new com.google.android.gms.auth.api.signin.internal.h(context, looper, dVar, (GoogleSignInOptions) obj, bVar, cVar);
    }
}
