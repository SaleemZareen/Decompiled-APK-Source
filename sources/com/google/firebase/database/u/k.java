package com.google.firebase.database.u;

import com.google.firebase.database.u.k;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: LeafNode.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class k<T extends k> implements n {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final n f9035f;
    private String g;

    /* JADX INFO: compiled from: LeafNode.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9036a;

        static {
            int[] iArr = new int[n.b.values().length];
            f9036a = iArr;
            try {
                iArr[n.b.V1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9036a[n.b.V2.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: LeafNode.java */
    protected enum b {
        DeferredValue,
        Boolean,
        Number,
        String
    }

    k(n nVar) {
        this.f9035f = nVar;
    }

    private static int I(l lVar, f fVar) {
        return Double.valueOf(((Long) lVar.getValue()).longValue()).compareTo((Double) fVar.getValue());
    }

    @Override // com.google.firebase.database.u.n
    public boolean C0() {
        return true;
    }

    @Override // com.google.firebase.database.u.n
    public n F(com.google.firebase.database.u.b bVar) {
        return bVar.H() ? this.f9035f : g.Q();
    }

    @Override // com.google.firebase.database.u.n
    public Iterator<m> F1() {
        return Collections.emptyList().iterator();
    }

    protected abstract int H(T t);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public int compareTo(n nVar) {
        if (nVar.isEmpty()) {
            return 1;
        }
        if (nVar instanceof c) {
            return -1;
        }
        com.google.firebase.database.s.h0.l.g(nVar.C0(), "Node is not leaf node!");
        if ((this instanceof l) && (nVar instanceof f)) {
            return I((l) this, (f) nVar);
        }
        return ((this instanceof f) && (nVar instanceof l)) ? I((l) nVar, (f) this) * (-1) : N((k) nVar);
    }

    @Override // com.google.firebase.database.u.n
    public n K() {
        return this.f9035f;
    }

    protected abstract b L();

    protected String M(n.b bVar) {
        int i = a.f9036a[bVar.ordinal()];
        if (i != 1 && i != 2) {
            throw new IllegalArgumentException("Unknown hash version: " + bVar);
        }
        if (this.f9035f.isEmpty()) {
            return BuildConfig.FLAVOR;
        }
        return "priority:" + this.f9035f.U1(bVar) + ":";
    }

    protected int N(k<?> kVar) {
        b bVarL = L();
        b bVarL2 = kVar.L();
        return bVarL.equals(bVarL2) ? H(kVar) : bVarL.compareTo(bVarL2);
    }

    @Override // com.google.firebase.database.u.n
    public com.google.firebase.database.u.b U0(com.google.firebase.database.u.b bVar) {
        return null;
    }

    @Override // com.google.firebase.database.u.n
    public boolean W0(com.google.firebase.database.u.b bVar) {
        return false;
    }

    @Override // com.google.firebase.database.u.n
    public boolean isEmpty() {
        return false;
    }

    @Override // java.lang.Iterable
    public Iterator<m> iterator() {
        return Collections.emptyList().iterator();
    }

    @Override // com.google.firebase.database.u.n
    public n k0(com.google.firebase.database.s.l lVar) {
        if (lVar.isEmpty()) {
            return this;
        }
        return lVar.U().H() ? this.f9035f : g.Q();
    }

    @Override // com.google.firebase.database.u.n
    public n n1(com.google.firebase.database.u.b bVar, n nVar) {
        if (bVar.H()) {
            return A0(nVar);
        }
        return nVar.isEmpty() ? this : g.Q().n1(bVar, nVar).A0(this.f9035f);
    }

    @Override // com.google.firebase.database.u.n
    public n q1(com.google.firebase.database.s.l lVar, n nVar) {
        com.google.firebase.database.u.b bVarU = lVar.U();
        if (bVarU == null) {
            return nVar;
        }
        if (nVar.isEmpty() && !bVarU.H()) {
            return this;
        }
        boolean z = true;
        if (lVar.U().H() && lVar.size() != 1) {
            z = false;
        }
        com.google.firebase.database.s.h0.l.f(z);
        return n1(bVarU, g.Q().q1(lVar.X(), nVar));
    }

    @Override // com.google.firebase.database.u.n
    public int s() {
        return 0;
    }

    public String toString() {
        String string = u1(true).toString();
        if (string.length() <= 100) {
            return string;
        }
        return string.substring(0, 100) + "...";
    }

    @Override // com.google.firebase.database.u.n
    public Object u1(boolean z) {
        if (!z || this.f9035f.isEmpty()) {
            return getValue();
        }
        HashMap map = new HashMap();
        map.put(".value", getValue());
        map.put(".priority", this.f9035f.getValue());
        return map;
    }

    @Override // com.google.firebase.database.u.n
    public String y() {
        if (this.g == null) {
            this.g = com.google.firebase.database.s.h0.l.i(U1(n.b.V1));
        }
        return this.g;
    }
}
