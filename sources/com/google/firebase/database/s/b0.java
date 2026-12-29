package com.google.firebase.database.s;

import java.util.ArrayList;

/* JADX INFO: compiled from: ValueProvider.java */
/* JADX INFO: loaded from: classes.dex */
abstract class b0 {

    /* JADX INFO: compiled from: ValueProvider.java */
    public static class a extends b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final v f8731a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final l f8732b;

        a(v vVar, l lVar) {
            this.f8731a = vVar;
            this.f8732b = lVar;
        }

        @Override // com.google.firebase.database.s.b0
        public b0 a(com.google.firebase.database.u.b bVar) {
            return new a(this.f8731a, this.f8732b.N(bVar));
        }

        @Override // com.google.firebase.database.s.b0
        public com.google.firebase.database.u.n b() {
            return this.f8731a.I(this.f8732b, new ArrayList());
        }
    }

    /* JADX INFO: compiled from: ValueProvider.java */
    public static class b extends b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.firebase.database.u.n f8733a;

        b(com.google.firebase.database.u.n nVar) {
            this.f8733a = nVar;
        }

        @Override // com.google.firebase.database.s.b0
        public b0 a(com.google.firebase.database.u.b bVar) {
            return new b(this.f8733a.F(bVar));
        }

        @Override // com.google.firebase.database.s.b0
        public com.google.firebase.database.u.n b() {
            return this.f8733a;
        }
    }

    b0() {
    }

    public abstract b0 a(com.google.firebase.database.u.b bVar);

    public abstract com.google.firebase.database.u.n b();
}
