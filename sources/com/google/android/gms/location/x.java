package com.google.android.gms.location;

import android.content.Context;
import android.os.Looper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes.dex */
final class x extends com.google.android.gms.common.api.a.AbstractC0175a<com.google.android.gms.internal.location.o, com.google.android.gms.common.api.a.d.c> {
    x() {
    }

    @Override // com.google.android.gms.common.api.a.AbstractC0175a
    public final /* bridge */ /* synthetic */ com.google.android.gms.common.api.a.f c(Context context, Looper looper, com.google.android.gms.common.internal.d dVar, com.google.android.gms.common.api.a.d.c cVar, com.google.android.gms.common.api.d.b bVar, com.google.android.gms.common.api.d.c cVar2) {
        return new com.google.android.gms.internal.location.o(context, looper, bVar, cVar2, "locationServices", dVar);
    }
}
