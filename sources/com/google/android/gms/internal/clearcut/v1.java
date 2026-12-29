package com.google.android.gms.internal.clearcut;

/* JADX INFO: loaded from: classes.dex */
final class v1 extends s1 {
    private v1() {
        super();
    }

    private static <E> j1<E> e(Object obj, long j) {
        return (j1) y3.M(obj, j);
    }

    @Override // com.google.android.gms.internal.clearcut.s1
    final void a(Object obj, long j) {
        e(obj, j).k();
    }

    @Override // com.google.android.gms.internal.clearcut.s1
    final <E> void b(Object obj, Object obj2, long j) {
        j1 j1VarE = e(obj, j);
        j1 j1VarE2 = e(obj2, j);
        int size = j1VarE.size();
        int size2 = j1VarE2.size();
        if (size > 0 && size2 > 0) {
            if (!j1VarE.h()) {
                j1VarE = j1VarE.P(size2 + size);
            }
            j1VarE.addAll(j1VarE2);
        }
        if (size > 0) {
            j1VarE2 = j1VarE;
        }
        y3.i(obj, j, j1VarE2);
    }
}
