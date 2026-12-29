package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class c7 {
    c7() {
    }

    public static final int a(int i, Object obj, Object obj2) {
        b7 b7Var = (b7) obj;
        if (b7Var.isEmpty()) {
            return 0;
        }
        Iterator it = b7Var.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw null;
    }

    public static final Object b(Object obj, Object obj2) {
        b7 b7VarD = (b7) obj;
        b7 b7Var = (b7) obj2;
        if (!b7Var.isEmpty()) {
            if (!b7VarD.g()) {
                b7VarD = b7VarD.d();
            }
            b7VarD.c(b7Var);
        }
        return b7VarD;
    }
}
