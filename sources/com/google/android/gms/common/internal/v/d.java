package com.google.android.gms.common.internal.v;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.api.internal.p;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.common.internal.t;
import com.google.android.gms.common.internal.u;
import com.google.android.gms.tasks.j;
import com.google.android.gms.tasks.k;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class d extends com.google.android.gms.common.api.c<u> implements t {
    private static final com.google.android.gms.common.api.a.g<e> k;
    private static final com.google.android.gms.common.api.a.AbstractC0175a<e, u> l;
    private static final com.google.android.gms.common.api.a<u> m;
    public static final /* synthetic */ int n = 0;

    static {
        com.google.android.gms.common.api.a.g<e> gVar = new com.google.android.gms.common.api.a.g<>();
        k = gVar;
        c cVar = new c();
        l = cVar;
        m = new com.google.android.gms.common.api.a<>("ClientTelemetry.API", cVar, gVar);
    }

    public d(Context context, u uVar) {
        super(context, m, uVar, com.google.android.gms.common.api.c.a.f4778c);
    }

    @Override // com.google.android.gms.common.internal.t
    public final j<Void> b(final TelemetryData telemetryData) {
        com.google.android.gms.common.api.internal.t.a aVarA = com.google.android.gms.common.api.internal.t.a();
        aVarA.d(b.d.a.c.d.d.d.f2456a);
        aVarA.c(false);
        aVarA.b(new p() { // from class: com.google.android.gms.common.internal.v.b
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.p
            public final void a(Object obj, Object obj2) throws RemoteException {
                TelemetryData telemetryData2 = telemetryData;
                int i = d.n;
                ((a) ((e) obj).J()).A2(telemetryData2);
                ((k) obj2).c(null);
            }
        });
        return g(aVarA.a());
    }
}
