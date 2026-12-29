package com.google.firebase.iid;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;

/* JADX INFO: compiled from: com.google.firebase:firebase-iid@@21.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class b0 extends Binder {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a f9100f;

    /* JADX INFO: compiled from: com.google.firebase:firebase-iid@@21.0.1 */
    public interface a {
        com.google.android.gms.tasks.j<Void> a(Intent intent);
    }

    public b0(a aVar) {
        this.f9100f = aVar;
    }

    void b(final e0.a aVar) {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        if (Log.isLoggable("FirebaseInstanceId", 3)) {
            Log.d("FirebaseInstanceId", "service received new intent via bind strategy");
        }
        this.f9100f.a(aVar.f9113a).c(h.a(), new com.google.android.gms.tasks.e(aVar) { // from class: com.google.firebase.iid.a0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final e0.a f9098a;

            {
                this.f9098a = aVar;
            }

            @Override // com.google.android.gms.tasks.e
            public void onComplete(com.google.android.gms.tasks.j jVar) {
                this.f9098a.b();
            }
        });
    }
}
