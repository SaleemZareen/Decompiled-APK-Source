package com.google.android.gms.internal.clearcut;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class e2 implements d2 {
    e2() {
    }

    @Override // com.google.android.gms.internal.clearcut.d2
    public final boolean b(Object obj) {
        return !((c2) obj).a();
    }

    @Override // com.google.android.gms.internal.clearcut.d2
    public final Object c(Object obj) {
        ((c2) obj).i();
        return obj;
    }

    @Override // com.google.android.gms.internal.clearcut.d2
    public final Object d(Object obj) {
        return c2.d().e();
    }

    @Override // com.google.android.gms.internal.clearcut.d2
    public final int e(int i, Object obj, Object obj2) {
        c2 c2Var = (c2) obj;
        if (c2Var.isEmpty()) {
            return 0;
        }
        Iterator it = c2Var.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.clearcut.d2
    public final Map<?, ?> f(Object obj) {
        return (c2) obj;
    }

    @Override // com.google.android.gms.internal.clearcut.d2
    public final b2<?, ?> g(Object obj) {
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.clearcut.d2
    public final Map<?, ?> h(Object obj) {
        return (c2) obj;
    }

    @Override // com.google.android.gms.internal.clearcut.d2
    public final Object zzb(Object obj, Object obj2) {
        c2 c2VarE = (c2) obj;
        c2 c2Var = (c2) obj2;
        if (!c2Var.isEmpty()) {
            if (!c2VarE.a()) {
                c2VarE = c2VarE.e();
            }
            c2VarE.c(c2Var);
        }
        return c2VarE;
    }
}
