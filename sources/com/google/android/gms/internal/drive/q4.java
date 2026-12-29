package com.google.android.gms.internal.drive;

/* JADX INFO: loaded from: classes.dex */
final class q4 extends n4 {
    private q4() {
        super();
    }

    private static <E> d4<E> e(Object obj, long j) {
        return (d4) o6.G(obj, j);
    }

    @Override // com.google.android.gms.internal.drive.n4
    final void a(Object obj, long j) {
        e(obj, j).n0();
    }

    @Override // com.google.android.gms.internal.drive.n4
    final <E> void b(Object obj, Object obj2, long j) {
        d4 d4VarE = e(obj, j);
        d4 d4VarE2 = e(obj2, j);
        int size = d4VarE.size();
        int size2 = d4VarE2.size();
        if (size > 0 && size2 > 0) {
            if (!d4VarE.i()) {
                d4VarE = d4VarE.e0(size2 + size);
            }
            d4VarE.addAll(d4VarE2);
        }
        if (size > 0) {
            d4VarE2 = d4VarE;
        }
        o6.g(obj, j, d4VarE2);
    }
}
