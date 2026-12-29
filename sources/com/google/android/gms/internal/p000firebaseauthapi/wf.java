package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.internal.t;
import com.google.android.gms.internal.p000firebaseauthapi.tf;
import com.google.android.gms.tasks.j;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class wf<T extends tf> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private sf<T> f6145a;

    abstract Future<sf<T>> a();

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final <ResultT, A extends a.b> j<ResultT> b(vf<A, ResultT> vfVar) {
        return d().f6074a.i((t<A, TResult>) vfVar.zzb());
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final <ResultT, A extends a.b> j<ResultT> c(vf<A, ResultT> vfVar) {
        return d().f6074a.n((t<A, TResult>) vfVar.zzb());
    }

    public final sf<T> d() {
        sf<T> sfVar;
        synchronized (this) {
            if (this.f6145a == null) {
                try {
                    this.f6145a = a().get();
                } catch (Exception e2) {
                    String strValueOf = String.valueOf(e2.getMessage());
                    throw new RuntimeException(strValueOf.length() != 0 ? "There was an error while initializing the connection to the GoogleApi: ".concat(strValueOf) : new String("There was an error while initializing the connection to the GoogleApi: "));
                }
            }
            sfVar = this.f6145a;
        }
        return sfVar;
    }
}
