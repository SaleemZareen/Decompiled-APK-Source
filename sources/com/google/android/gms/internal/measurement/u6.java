package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class u6 extends v6 {
    /* synthetic */ u6(s6 s6Var) {
        super(null);
    }

    @Override // com.google.android.gms.internal.measurement.v6
    final void a(Object obj, long j) {
        ((l6) s8.y(obj, j)).zzb();
    }

    @Override // com.google.android.gms.internal.measurement.v6
    final <E> void b(Object obj, Object obj2, long j) {
        l6 l6VarM = (l6) s8.y(obj, j);
        l6 l6Var = (l6) s8.y(obj2, j);
        int size = l6VarM.size();
        int size2 = l6Var.size();
        if (size > 0 && size2 > 0) {
            if (!l6VarM.zza()) {
                l6VarM = l6VarM.m(size2 + size);
            }
            l6VarM.addAll(l6Var);
        }
        if (size > 0) {
            l6Var = l6VarM;
        }
        s8.z(obj, j, l6Var);
    }
}
