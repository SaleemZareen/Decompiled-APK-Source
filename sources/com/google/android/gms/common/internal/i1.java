package com.google.android.gms.common.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class i1 extends r0 {
    final /* synthetic */ c g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(c cVar, int i, Bundle bundle) {
        super(cVar, i, null);
        this.g = cVar;
    }

    @Override // com.google.android.gms.common.internal.r0
    protected final void f(ConnectionResult connectionResult) {
        if (this.g.z() && c.n0(this.g)) {
            c.j0(this.g, 16);
        } else {
            this.g.o.a(connectionResult);
            this.g.R(connectionResult);
        }
    }

    @Override // com.google.android.gms.common.internal.r0
    protected final boolean g() {
        this.g.o.a(ConnectionResult.j);
        return true;
    }
}
