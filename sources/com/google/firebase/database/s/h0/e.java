package com.google.firebase.database.s.h0;

import com.google.firebase.database.u.n;
import com.google.firebase.database.u.t;
import java.util.Iterator;

/* JADX INFO: compiled from: NodeSizeEstimator.java */
/* JADX INFO: loaded from: classes.dex */
public class e {
    private static long a(com.google.firebase.database.u.k<?> kVar) {
        long length = 8;
        if (!(kVar instanceof com.google.firebase.database.u.f) && !(kVar instanceof com.google.firebase.database.u.l)) {
            if (kVar instanceof com.google.firebase.database.u.a) {
                length = 4;
            } else {
                if (!(kVar instanceof t)) {
                    throw new IllegalArgumentException("Unknown leaf node type: " + kVar.getClass());
                }
                length = 2 + ((long) ((String) kVar.getValue()).length());
            }
        }
        return kVar.K().isEmpty() ? length : length + 24 + a((com.google.firebase.database.u.k) kVar.K());
    }

    public static long b(n nVar) {
        if (nVar.isEmpty()) {
            return 4L;
        }
        if (nVar.C0()) {
            return a((com.google.firebase.database.u.k) nVar);
        }
        l.g(nVar instanceof com.google.firebase.database.u.c, "Unexpected node type: " + nVar.getClass());
        long length = 1;
        for (com.google.firebase.database.u.m mVar : nVar) {
            length = length + ((long) mVar.c().g().length()) + 4 + b(mVar.d());
        }
        return !nVar.K().isEmpty() ? length + 12 + a((com.google.firebase.database.u.k) nVar.K()) : length;
    }

    public static int c(n nVar) {
        int iC = 0;
        if (nVar.isEmpty()) {
            return 0;
        }
        if (nVar.C0()) {
            return 1;
        }
        l.g(nVar instanceof com.google.firebase.database.u.c, "Unexpected node type: " + nVar.getClass());
        Iterator<com.google.firebase.database.u.m> it = nVar.iterator();
        while (it.hasNext()) {
            iC += c(it.next().d());
        }
        return iC;
    }
}
