package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzfl extends zzfj {
    private final /* synthetic */ zzfj zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzfl(zzfj zzfjVar, zzfj zzfjVar2) {
        super(zzfjVar2, null);
        this.zza = zzfjVar;
    }

    @Override // com.google.android.libraries.places.internal.zzfj
    public final <A extends Appendable> A zza(A a2, Iterator<?> it) throws IOException {
        zzft.zza(a2, "appendable");
        zzft.zza(it, "parts");
        while (it.hasNext()) {
            Object next = it.next();
            if (next != null) {
                a2.append(this.zza.zza(next));
                break;
            }
        }
        while (it.hasNext()) {
            Object next2 = it.next();
            if (next2 != null) {
                a2.append(this.zza.zza);
                a2.append(this.zza.zza(next2));
            }
        }
        return a2;
    }

    @Override // com.google.android.libraries.places.internal.zzfj
    public final zzfo zzb(String str) {
        throw new UnsupportedOperationException("can't use .skipNulls() with maps");
    }
}
