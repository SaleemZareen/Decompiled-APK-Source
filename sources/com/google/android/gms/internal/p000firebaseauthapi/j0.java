package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class j0 extends q0 {
    j0(int i) {
        super(i, null);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.q0
    public final void a() {
        if (!b()) {
            for (int i = 0; i < c(); i++) {
                Map.Entry entryD = d(i);
                if (((um) entryD.getKey()).zzb()) {
                    entryD.setValue(Collections.unmodifiableList((List) entryD.getValue()));
                }
            }
            for (Map.Entry entry : e()) {
                if (((um) entry.getKey()).zzb()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.a();
    }
}
