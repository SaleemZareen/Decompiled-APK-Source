package com.google.android.gms.internal.auth;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
final class p3 extends z3 {
    p3(int i) {
        super(i, null);
    }

    @Override // com.google.android.gms.internal.auth.z3
    public final void a() {
        if (!j()) {
            for (int i = 0; i < b(); i++) {
                Map.Entry entryG = g(i);
                if (((v1) entryG.getKey()).zzc()) {
                    entryG.setValue(Collections.unmodifiableList((List) entryG.getValue()));
                }
            }
            for (Map.Entry entry : c()) {
                if (((v1) entry.getKey()).zzc()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.a();
    }
}
