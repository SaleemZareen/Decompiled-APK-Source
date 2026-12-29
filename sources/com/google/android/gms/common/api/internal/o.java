package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.a.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class o<A extends com.google.android.gms.common.api.a.b, L> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n<A, L> f4886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v<A, L> f4887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Runnable f4888c;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    public static class a<A extends com.google.android.gms.common.api.a.b, L> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private p<A, com.google.android.gms.tasks.k<Void>> f4889a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private p<A, com.google.android.gms.tasks.k<Boolean>> f4890b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private j<L> f4892d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Feature[] f4893e;
        private int g;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Runnable f4891c = new Runnable() { // from class: com.google.android.gms.common.api.internal.b2
            @Override // java.lang.Runnable
            public final void run() {
            }
        };

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f4894f = true;

        /* synthetic */ a(e2 e2Var) {
        }

        public o<A, L> a() {
            com.google.android.gms.common.internal.p.b(this.f4889a != null, "Must set register function");
            com.google.android.gms.common.internal.p.b(this.f4890b != null, "Must set unregister function");
            com.google.android.gms.common.internal.p.b(this.f4892d != null, "Must set holder");
            j.a<L> aVarB = this.f4892d.b();
            com.google.android.gms.common.internal.p.l(aVarB, "Key must not be null");
            return new o<>(new c2(this, this.f4892d, this.f4893e, this.f4894f, this.g), new d2(this, aVarB), this.f4891c, null);
        }

        public a<A, L> b(p<A, com.google.android.gms.tasks.k<Void>> pVar) {
            this.f4889a = pVar;
            return this;
        }

        public a<A, L> c(int i) {
            this.g = i;
            return this;
        }

        public a<A, L> d(p<A, com.google.android.gms.tasks.k<Boolean>> pVar) {
            this.f4890b = pVar;
            return this;
        }

        public a<A, L> e(j<L> jVar) {
            this.f4892d = jVar;
            return this;
        }
    }

    /* synthetic */ o(n nVar, v vVar, Runnable runnable, f2 f2Var) {
        this.f4886a = nVar;
        this.f4887b = vVar;
        this.f4888c = runnable;
    }

    public static <A extends com.google.android.gms.common.api.a.b, L> a<A, L> a() {
        return new a<>(null);
    }
}
