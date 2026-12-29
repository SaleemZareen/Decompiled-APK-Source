package com.google.android.gms.internal.drive;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class z4 implements y4 {
    z4() {
    }

    @Override // com.google.android.gms.internal.drive.y4
    public final Map<?, ?> b(Object obj) {
        return (x4) obj;
    }

    @Override // com.google.android.gms.internal.drive.y4
    public final Object d(Object obj) {
        ((x4) obj).d();
        return obj;
    }

    @Override // com.google.android.gms.internal.drive.y4
    public final int e(int i, Object obj, Object obj2) {
        x4 x4Var = (x4) obj;
        if (x4Var.isEmpty()) {
            return 0;
        }
        Iterator it = x4Var.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.drive.y4
    public final w4<?, ?> f(Object obj) {
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.drive.y4
    public final Object zzb(Object obj, Object obj2) {
        x4 x4VarE = (x4) obj;
        x4 x4Var = (x4) obj2;
        if (!x4Var.isEmpty()) {
            if (!x4VarE.a()) {
                x4VarE = x4VarE.e();
            }
            x4VarE.c(x4Var);
        }
        return x4VarE;
    }
}
