package com.google.android.gms.internal.auth;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
final class m2 extends o2 {
    /* synthetic */ m2(l2 l2Var) {
        super(null);
    }

    @Override // com.google.android.gms.internal.auth.o2
    final void a(Object obj, long j) {
        ((e2) n4.f(obj, j)).zzb();
    }

    @Override // com.google.android.gms.internal.auth.o2
    final void b(Object obj, Object obj2, long j) {
        e2 e2VarG = (e2) n4.f(obj, j);
        e2 e2Var = (e2) n4.f(obj2, j);
        int size = e2VarG.size();
        int size2 = e2Var.size();
        if (size > 0 && size2 > 0) {
            if (!e2VarG.zzc()) {
                e2VarG = e2VarG.g(size2 + size);
            }
            e2VarG.addAll(e2Var);
        }
        if (size > 0) {
            e2Var = e2VarG;
        }
        n4.p(obj, j, e2Var);
    }
}
