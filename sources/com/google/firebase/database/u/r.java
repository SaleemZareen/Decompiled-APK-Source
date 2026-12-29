package com.google.firebase.database.u;

import com.google.firebase.database.DatabaseException;

/* JADX INFO: compiled from: PriorityUtilities.java */
/* JADX INFO: loaded from: classes.dex */
public class r {
    public static n a() {
        return g.Q();
    }

    public static boolean b(n nVar) {
        return nVar.K().isEmpty() && (nVar.isEmpty() || (nVar instanceof f) || (nVar instanceof t) || (nVar instanceof e));
    }

    public static n c(com.google.firebase.database.s.l lVar, Object obj) {
        String str;
        n nVarA = o.a(obj);
        if (nVarA instanceof l) {
            nVarA = new f(Double.valueOf(((Long) nVarA.getValue()).longValue()), a());
        }
        if (b(nVarA)) {
            return nVarA;
        }
        StringBuilder sb = new StringBuilder();
        if (lVar != null) {
            str = "Path '" + lVar + "'";
        } else {
            str = "Node";
        }
        sb.append(str);
        sb.append(" contains invalid priority: Must be a string, double, ServerValue, or null");
        throw new DatabaseException(sb.toString());
    }

    public static n d(Object obj) {
        return c(null, obj);
    }
}
