package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a.b;
import com.google.android.gms.common.api.h;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d<R extends com.google.android.gms.common.api.h, A extends com.google.android.gms.common.api.a.b> extends BasePendingResult<R> implements e<R> {
    private final com.google.android.gms.common.api.a.c<A> r;
    private final com.google.android.gms.common.api.a<?> s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Deprecated
    protected d(com.google.android.gms.common.api.a.c<A> cVar, com.google.android.gms.common.api.d dVar) {
        super(dVar);
        com.google.android.gms.common.internal.p.l(dVar, "GoogleApiClient must not be null");
        com.google.android.gms.common.internal.p.k(cVar);
        this.r = cVar;
        this.s = null;
    }

    private void x(RemoteException remoteException) {
        y(new Status(8, remoteException.getLocalizedMessage(), (PendingIntent) null));
    }

    public /* bridge */ /* synthetic */ void a(Object obj) {
        super.k((com.google.android.gms.common.api.h) obj);
    }

    protected abstract void s(A a2) throws RemoteException;

    public final com.google.android.gms.common.api.a<?> t() {
        return this.s;
    }

    public final com.google.android.gms.common.api.a.c<A> u() {
        return this.r;
    }

    protected void v(R r) {
    }

    public final void w(A a2) throws DeadObjectException {
        try {
            s(a2);
        } catch (DeadObjectException e2) {
            x(e2);
            throw e2;
        } catch (RemoteException e3) {
            x(e3);
        }
    }

    public final void y(Status status) {
        com.google.android.gms.common.internal.p.b(!status.a2(), "Failed result must not be success");
        R rF = f(status);
        k(rF);
        v(rF);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected d(com.google.android.gms.common.api.a<?> aVar, com.google.android.gms.common.api.d dVar) {
        super(dVar);
        com.google.android.gms.common.internal.p.l(dVar, "GoogleApiClient must not be null");
        com.google.android.gms.common.internal.p.l(aVar, "Api must not be null");
        this.r = (com.google.android.gms.common.api.a.c<A>) aVar.b();
        this.s = aVar;
    }
}
