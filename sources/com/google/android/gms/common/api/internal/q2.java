package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
abstract class q2<T> extends s1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final com.google.android.gms.tasks.k<T> f4901b;

    public q2(int i, com.google.android.gms.tasks.k<T> kVar) {
        super(i);
        this.f4901b = kVar;
    }

    @Override // com.google.android.gms.common.api.internal.y2
    public final void a(Status status) {
        this.f4901b.d(new ApiException(status));
    }

    @Override // com.google.android.gms.common.api.internal.y2
    public final void b(Exception exc) {
        this.f4901b.d(exc);
    }

    @Override // com.google.android.gms.common.api.internal.y2
    public final void c(j1<?> j1Var) throws DeadObjectException {
        try {
            h(j1Var);
        } catch (DeadObjectException e2) {
            a(y2.e(e2));
            throw e2;
        } catch (RemoteException e3) {
            a(y2.e(e3));
        } catch (RuntimeException e4) {
            this.f4901b.d(e4);
        }
    }

    protected abstract void h(j1<?> j1Var) throws RemoteException;
}
