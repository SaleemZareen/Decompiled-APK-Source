package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class w7 extends d8 {
    w7(int i) {
        super(i, null);
    }

    @Override // com.google.android.gms.internal.measurement.d8
    public final void a() {
        if (!b()) {
            for (int i = 0; i < c(); i++) {
                Map.Entry entryD = d(i);
                if (((w5) entryD.getKey()).zzc()) {
                    entryD.setValue(Collections.unmodifiableList((List) entryD.getValue()));
                }
            }
            for (Map.Entry entry : e()) {
                if (((w5) entry.getKey()).zzc()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.a();
    }
}
