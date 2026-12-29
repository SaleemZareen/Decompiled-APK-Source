package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
final class y2 extends t2 {
    private y2() {
        super();
    }

    private static <E> l2<E> e(Object obj, long j) {
        return (l2) x4.F(obj, j);
    }

    @Override // com.google.android.gms.internal.vision.t2
    final <E> void b(Object obj, Object obj2, long j) {
        l2 l2VarE = e(obj, j);
        l2 l2VarE2 = e(obj2, j);
        int size = l2VarE.size();
        int size2 = l2VarE2.size();
        if (size > 0 && size2 > 0) {
            if (!l2VarE.zza()) {
                l2VarE = l2VarE.zza(size2 + size);
            }
            l2VarE.addAll(l2VarE2);
        }
        if (size > 0) {
            l2VarE2 = l2VarE;
        }
        x4.j(obj, j, l2VarE2);
    }

    @Override // com.google.android.gms.internal.vision.t2
    final void d(Object obj, long j) {
        e(obj, j).zzb();
    }
}
