package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.a.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v<A extends com.google.android.gms.common.api.a.b, L> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j.a<L> f4929a;

    protected v(j.a<L> aVar) {
        this.f4929a = aVar;
    }

    public j.a<L> a() {
        return this.f4929a;
    }

    protected abstract void b(A a2, com.google.android.gms.tasks.k<Boolean> kVar) throws RemoteException;
}
