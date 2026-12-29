package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class g extends h {
    /* synthetic */ g(e eVar) {
        super(null);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.h
    final <L> List<L> a(Object obj, long j) {
        gn gnVar = (gn) f1.w(obj, j);
        if (gnVar.zza()) {
            return gnVar;
        }
        int size = gnVar.size();
        gn gnVarM = gnVar.m(size == 0 ? 10 : size + size);
        f1.x(obj, j, gnVarM);
        return gnVarM;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.h
    final void b(Object obj, long j) {
        ((gn) f1.w(obj, j)).zzb();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.h
    final <E> void c(Object obj, Object obj2, long j) {
        gn gnVarM = (gn) f1.w(obj, j);
        gn gnVar = (gn) f1.w(obj2, j);
        int size = gnVarM.size();
        int size2 = gnVar.size();
        if (size > 0 && size2 > 0) {
            if (!gnVarM.zza()) {
                gnVarM = gnVarM.m(size2 + size);
            }
            gnVarM.addAll(gnVar);
        }
        if (size > 0) {
            gnVar = gnVarM;
        }
        f1.x(obj, j, gnVar);
    }
}
