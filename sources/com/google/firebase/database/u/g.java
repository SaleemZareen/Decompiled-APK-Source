package com.google.firebase.database.u;

import java.util.Collections;
import java.util.Iterator;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: EmptyNode.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends c implements n {
    private static final g j = new g();

    private g() {
    }

    public static g Q() {
        return j;
    }

    @Override // com.google.firebase.database.u.c, com.google.firebase.database.u.n
    public /* bridge */ /* synthetic */ n A0(n nVar) {
        R(nVar);
        return this;
    }

    @Override // com.google.firebase.database.u.c, com.google.firebase.database.u.n
    public boolean C0() {
        return false;
    }

    @Override // com.google.firebase.database.u.c, com.google.firebase.database.u.n
    public n F(b bVar) {
        return this;
    }

    @Override // com.google.firebase.database.u.c, com.google.firebase.database.u.n
    public Iterator<m> F1() {
        return Collections.emptyList().iterator();
    }

    @Override // com.google.firebase.database.u.c, java.lang.Comparable
    /* JADX INFO: renamed from: I */
    public int compareTo(n nVar) {
        return nVar.isEmpty() ? 0 : -1;
    }

    @Override // com.google.firebase.database.u.c, com.google.firebase.database.u.n
    public n K() {
        return this;
    }

    public g R(n nVar) {
        return this;
    }

    @Override // com.google.firebase.database.u.c, com.google.firebase.database.u.n
    public b U0(b bVar) {
        return null;
    }

    @Override // com.google.firebase.database.u.c, com.google.firebase.database.u.n
    public String U1(n.b bVar) {
        return BuildConfig.FLAVOR;
    }

    @Override // com.google.firebase.database.u.c, com.google.firebase.database.u.n
    public boolean W0(b bVar) {
        return false;
    }

    @Override // com.google.firebase.database.u.c
    public boolean equals(Object obj) {
        if (obj instanceof g) {
            return true;
        }
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (nVar.isEmpty()) {
                K();
                if (equals(nVar.K())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.firebase.database.u.c, com.google.firebase.database.u.n
    public Object getValue() {
        return null;
    }

    @Override // com.google.firebase.database.u.c
    public int hashCode() {
        return 0;
    }

    @Override // com.google.firebase.database.u.c, com.google.firebase.database.u.n
    public boolean isEmpty() {
        return true;
    }

    @Override // com.google.firebase.database.u.c, java.lang.Iterable
    public Iterator<m> iterator() {
        return Collections.emptyList().iterator();
    }

    @Override // com.google.firebase.database.u.c, com.google.firebase.database.u.n
    public n k0(com.google.firebase.database.s.l lVar) {
        return this;
    }

    @Override // com.google.firebase.database.u.c, com.google.firebase.database.u.n
    public n n1(b bVar, n nVar) {
        return (nVar.isEmpty() || bVar.H()) ? this : new c().n1(bVar, nVar);
    }

    @Override // com.google.firebase.database.u.c, com.google.firebase.database.u.n
    public n q1(com.google.firebase.database.s.l lVar, n nVar) {
        if (lVar.isEmpty()) {
            return nVar;
        }
        b bVarU = lVar.U();
        F(bVarU);
        return n1(bVarU, q1(lVar.X(), nVar));
    }

    @Override // com.google.firebase.database.u.c, com.google.firebase.database.u.n
    public int s() {
        return 0;
    }

    @Override // com.google.firebase.database.u.c
    public String toString() {
        return "<Empty Node>";
    }

    @Override // com.google.firebase.database.u.c, com.google.firebase.database.u.n
    public Object u1(boolean z) {
        return null;
    }

    @Override // com.google.firebase.database.u.c, com.google.firebase.database.u.n
    public String y() {
        return BuildConfig.FLAVOR;
    }
}
