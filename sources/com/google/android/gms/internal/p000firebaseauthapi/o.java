package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class o {
    o() {
    }

    public static final int a(int i, Object obj, Object obj2) {
        n nVar = (n) obj;
        if (nVar.isEmpty()) {
            return 0;
        }
        Iterator it = nVar.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw null;
    }

    public static final boolean b(Object obj) {
        return !((n) obj).g();
    }

    public static final Object c(Object obj, Object obj2) {
        n nVarD = (n) obj;
        n nVar = (n) obj2;
        if (!nVar.isEmpty()) {
            if (!nVarD.g()) {
                nVarD = nVarD.d();
            }
            nVarD.c(nVar);
        }
        return nVarD;
    }
}
