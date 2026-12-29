package com.google.android.gms.internal.vision;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
final class f3 implements g3 {
    f3() {
    }

    @Override // com.google.android.gms.internal.vision.g3
    public final Object a(Object obj) {
        ((d3) obj).g();
        return obj;
    }

    @Override // com.google.android.gms.internal.vision.g3
    public final Object b(Object obj) {
        return d3.c().e();
    }

    @Override // com.google.android.gms.internal.vision.g3
    public final Map<?, ?> zza(Object obj) {
        return (d3) obj;
    }

    @Override // com.google.android.gms.internal.vision.g3
    public final e3<?, ?> zzb(Object obj) {
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.vision.g3
    public final Map<?, ?> zzc(Object obj) {
        return (d3) obj;
    }

    @Override // com.google.android.gms.internal.vision.g3
    public final boolean zzd(Object obj) {
        return !((d3) obj).h();
    }

    @Override // com.google.android.gms.internal.vision.g3
    public final Object zza(Object obj, Object obj2) {
        d3 d3VarE = (d3) obj;
        d3 d3Var = (d3) obj2;
        if (!d3Var.isEmpty()) {
            if (!d3VarE.h()) {
                d3VarE = d3VarE.e();
            }
            d3VarE.d(d3Var);
        }
        return d3VarE;
    }

    @Override // com.google.android.gms.internal.vision.g3
    public final int zza(int i, Object obj, Object obj2) {
        d3 d3Var = (d3) obj;
        if (d3Var.isEmpty()) {
            return 0;
        }
        Iterator it = d3Var.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw new NoSuchMethodError();
    }
}
