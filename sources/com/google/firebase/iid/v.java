package com.google.firebase.iid;

import android.util.Log;
import android.util.Pair;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.firebase:firebase-iid@@21.0.1 */
/* JADX INFO: loaded from: classes.dex */
class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f9152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Pair<String, String>, com.google.android.gms.tasks.j<p>> f9153b = new a.e.a();

    /* JADX INFO: compiled from: com.google.firebase:firebase-iid@@21.0.1 */
    interface a {
        com.google.android.gms.tasks.j<p> start();
    }

    v(Executor executor) {
        this.f9152a = executor;
    }

    synchronized com.google.android.gms.tasks.j<p> a(String str, String str2, a aVar) {
        final Pair<String, String> pair = new Pair<>(str, str2);
        com.google.android.gms.tasks.j<p> jVar = this.f9153b.get(pair);
        if (jVar != null) {
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                String strValueOf = String.valueOf(pair);
                StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 29);
                sb.append("Joining ongoing request for: ");
                sb.append(strValueOf);
                Log.d("FirebaseInstanceId", sb.toString());
            }
            return jVar;
        }
        if (Log.isLoggable("FirebaseInstanceId", 3)) {
            String strValueOf2 = String.valueOf(pair);
            StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf2).length() + 24);
            sb2.append("Making new request for: ");
            sb2.append(strValueOf2);
            Log.d("FirebaseInstanceId", sb2.toString());
        }
        com.google.android.gms.tasks.j jVarM = aVar.start().m(this.f9152a, new com.google.android.gms.tasks.c(this, pair) { // from class: com.google.firebase.iid.u

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final v f9150a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Pair f9151b;

            {
                this.f9150a = this;
                this.f9151b = pair;
            }

            @Override // com.google.android.gms.tasks.c
            public Object then(com.google.android.gms.tasks.j jVar2) throws Exception {
                this.f9150a.b(this.f9151b, jVar2);
                return jVar2;
            }
        });
        this.f9153b.put(pair, (com.google.android.gms.tasks.j<p>) jVarM);
        return jVarM;
    }

    final /* synthetic */ com.google.android.gms.tasks.j b(Pair pair, com.google.android.gms.tasks.j jVar) throws Exception {
        synchronized (this) {
            this.f9153b.remove(pair);
        }
        return jVar;
    }
}
