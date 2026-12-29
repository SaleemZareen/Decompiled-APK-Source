package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.a.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t<A extends com.google.android.gms.common.api.a.b, ResultT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Feature[] f4914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f4915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f4916c;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    public static class a<A extends com.google.android.gms.common.api.a.b, ResultT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private p<A, com.google.android.gms.tasks.k<ResultT>> f4917a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Feature[] f4919c;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f4918b = true;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f4920d = 0;

        /* synthetic */ a(m2 m2Var) {
        }

        public t<A, ResultT> a() {
            com.google.android.gms.common.internal.p.b(this.f4917a != null, "execute parameter required");
            return new l2(this, this.f4919c, this.f4918b, this.f4920d);
        }

        public a<A, ResultT> b(p<A, com.google.android.gms.tasks.k<ResultT>> pVar) {
            this.f4917a = pVar;
            return this;
        }

        public a<A, ResultT> c(boolean z) {
            this.f4918b = z;
            return this;
        }

        public a<A, ResultT> d(Feature... featureArr) {
            this.f4919c = featureArr;
            return this;
        }

        public a<A, ResultT> e(int i) {
            this.f4920d = i;
            return this;
        }
    }

    @Deprecated
    public t() {
        this.f4914a = null;
        this.f4915b = false;
        this.f4916c = 0;
    }

    protected t(Feature[] featureArr, boolean z, int i) {
        this.f4914a = featureArr;
        boolean z2 = false;
        if (featureArr != null && z) {
            z2 = true;
        }
        this.f4915b = z2;
        this.f4916c = i;
    }

    public static <A extends com.google.android.gms.common.api.a.b, ResultT> a<A, ResultT> a() {
        return new a<>(null);
    }

    protected abstract void b(A a2, com.google.android.gms.tasks.k<ResultT> kVar) throws RemoteException;

    public boolean c() {
        return this.f4915b;
    }

    public final int d() {
        return this.f4916c;
    }

    public final Feature[] e() {
        return this.f4914a;
    }
}
