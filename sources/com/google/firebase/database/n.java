package com.google.firebase.database;

/* JADX INFO: compiled from: Transaction.java */
/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: compiled from: Transaction.java */
    public interface b {
        void a(com.google.firebase.database.b bVar, boolean z, com.google.firebase.database.a aVar);

        c b(j jVar);
    }

    /* JADX INFO: compiled from: Transaction.java */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f8580a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private com.google.firebase.database.u.n f8581b;

        public com.google.firebase.database.u.n a() {
            return this.f8581b;
        }

        public boolean b() {
            return this.f8580a;
        }

        private c(boolean z, com.google.firebase.database.u.n nVar) {
            this.f8580a = z;
            this.f8581b = nVar;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static c a() {
        return new c(false, null);
    }
}
