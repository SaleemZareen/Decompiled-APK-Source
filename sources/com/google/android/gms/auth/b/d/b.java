package com.google.android.gms.auth.b.d;

import android.content.Context;
import b.d.a.c.d.b.i;
import com.google.android.gms.tasks.j;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object] */
/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-api-phone@@17.5.1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b extends com.google.android.gms.common.api.c<com.google.android.gms.common.api.a.d.c> {
    private static final com.google.android.gms.common.api.a.g<i> k;
    private static final com.google.android.gms.common.api.a.AbstractC0175a<i, com.google.android.gms.common.api.a.d.c> l;
    private static final com.google.android.gms.common.api.a<com.google.android.gms.common.api.a.d.c> m;

    static {
        com.google.android.gms.common.api.a.g<i> gVar = new com.google.android.gms.common.api.a.g<>();
        k = gVar;
        c cVar = new c();
        l = cVar;
        m = new com.google.android.gms.common.api.a<>("SmsRetriever.API", cVar, gVar);
    }

    public b(Context context) {
        super(context, m, com.google.android.gms.common.api.a.d.f4771c, com.google.android.gms.common.api.c.a.f4778c);
    }

    public abstract j<Void> y();
}
