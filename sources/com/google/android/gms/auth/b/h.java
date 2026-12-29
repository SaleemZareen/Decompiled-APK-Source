package com.google.android.gms.auth.b;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.internal.m;
import com.google.android.gms.common.internal.d;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
final class h extends com.google.android.gms.common.api.a.AbstractC0175a {
    h() {
    }

    @Override // com.google.android.gms.common.api.a.AbstractC0175a
    public final /* synthetic */ com.google.android.gms.common.api.a.f d(Context context, Looper looper, d dVar, Object obj, com.google.android.gms.common.api.internal.f fVar, m mVar) {
        return new com.google.android.gms.internal.auth.d(context, looper, dVar, (c) obj, fVar, mVar);
    }
}
