package com.google.android.gms.internal.auth;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
final class b extends com.google.android.gms.common.api.c implements e3 {
    private static final com.google.android.gms.common.api.a.g k;
    private static final com.google.android.gms.common.api.a.AbstractC0175a l;
    private static final com.google.android.gms.common.api.a m;
    private static final com.google.android.gms.common.j.a n;

    static {
        com.google.android.gms.common.api.a.g gVar = new com.google.android.gms.common.api.a.g();
        k = gVar;
        g5 g5Var = new g5();
        l = g5Var;
        m = new com.google.android.gms.common.api.a("GoogleAuthService.API", g5Var, gVar);
        n = com.google.android.gms.auth.c.a("GoogleAuthServiceClient");
    }

    b(Context context) {
        super(context, (com.google.android.gms.common.api.a<com.google.android.gms.common.api.a.d.c>) m, com.google.android.gms.common.api.a.d.f4771c, com.google.android.gms.common.api.c.a.f4778c);
    }

    static /* bridge */ /* synthetic */ void y(Status status, Object obj, com.google.android.gms.tasks.k kVar) {
        if (com.google.android.gms.common.api.internal.u.d(status, obj, kVar)) {
            return;
        }
        n.h("The task is already complete.", new Object[0]);
    }

    @Override // com.google.android.gms.internal.auth.e3
    public final com.google.android.gms.tasks.j a(final Account account, final String str, final Bundle bundle) {
        com.google.android.gms.common.internal.p.l(account, "Account name cannot be null!");
        com.google.android.gms.common.internal.p.h(str, "Scope cannot be null!");
        com.google.android.gms.common.api.internal.t.a aVarA = com.google.android.gms.common.api.internal.t.a();
        aVarA.d(com.google.android.gms.auth.d.j);
        aVarA.b(new com.google.android.gms.common.api.internal.p() { // from class: com.google.android.gms.internal.auth.f5
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.p
            public final void a(Object obj, Object obj2) throws RemoteException {
                b bVar = this.f5263a;
                ((e5) ((b5) obj).J()).A2(new h5(bVar, (com.google.android.gms.tasks.k) obj2), account, str, bundle);
            }
        });
        aVarA.e(1512);
        return n(aVarA.a());
    }
}
