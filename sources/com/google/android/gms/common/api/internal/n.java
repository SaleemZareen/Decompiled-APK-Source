package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.a.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n<A extends com.google.android.gms.common.api.a.b, L> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j<L> f4874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Feature[] f4875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f4876c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f4877d;

    protected n(j<L> jVar, Feature[] featureArr, boolean z, int i) {
        this.f4874a = jVar;
        this.f4875b = featureArr;
        this.f4876c = z;
        this.f4877d = i;
    }

    public void a() {
        this.f4874a.a();
    }

    public j.a<L> b() {
        return this.f4874a.b();
    }

    public Feature[] c() {
        return this.f4875b;
    }

    protected abstract void d(A a2, com.google.android.gms.tasks.k<Void> kVar) throws RemoteException;

    public final int e() {
        return this.f4877d;
    }

    public final boolean f() {
        return this.f4876c;
    }
}
