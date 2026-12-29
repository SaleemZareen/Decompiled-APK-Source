package com.google.firebase.database.u;

import java.util.Iterator;

/* JADX INFO: compiled from: Node.java */
/* JADX INFO: loaded from: classes.dex */
public interface n extends Comparable<n>, Iterable<m> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f9042e = new a();

    /* JADX INFO: compiled from: Node.java */
    class a extends c {
        a() {
        }

        @Override // com.google.firebase.database.u.c, com.google.firebase.database.u.n
        public n F(com.google.firebase.database.u.b bVar) {
            if (!bVar.H()) {
                return g.Q();
            }
            K();
            return this;
        }

        @Override // com.google.firebase.database.u.c, java.lang.Comparable
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public int compareTo(n nVar) {
            return nVar == this ? 0 : 1;
        }

        @Override // com.google.firebase.database.u.c, com.google.firebase.database.u.n
        public n K() {
            return this;
        }

        @Override // com.google.firebase.database.u.c, com.google.firebase.database.u.n
        public boolean W0(com.google.firebase.database.u.b bVar) {
            return false;
        }

        @Override // com.google.firebase.database.u.c
        public boolean equals(Object obj) {
            return obj == this;
        }

        @Override // com.google.firebase.database.u.c, com.google.firebase.database.u.n
        public boolean isEmpty() {
            return false;
        }

        @Override // com.google.firebase.database.u.c
        public String toString() {
            return "<Max Node>";
        }
    }

    /* JADX INFO: compiled from: Node.java */
    public enum b {
        V1,
        V2
    }

    n A0(n nVar);

    boolean C0();

    n F(com.google.firebase.database.u.b bVar);

    Iterator<m> F1();

    n K();

    com.google.firebase.database.u.b U0(com.google.firebase.database.u.b bVar);

    String U1(b bVar);

    boolean W0(com.google.firebase.database.u.b bVar);

    Object getValue();

    boolean isEmpty();

    n k0(com.google.firebase.database.s.l lVar);

    n n1(com.google.firebase.database.u.b bVar, n nVar);

    n q1(com.google.firebase.database.s.l lVar, n nVar);

    int s();

    Object u1(boolean z);

    String y();
}
