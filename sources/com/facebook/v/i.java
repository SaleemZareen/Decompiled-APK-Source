package com.facebook.v;

/* JADX INFO: compiled from: AppEventsManager.java */
/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: compiled from: AppEventsManager.java */
    static class a implements com.facebook.internal.j.c {
        a() {
        }

        @Override // com.facebook.internal.j.c
        public void a(boolean z) {
            if (z) {
                com.facebook.v.q.a.c();
            }
        }
    }

    /* JADX INFO: compiled from: AppEventsManager.java */
    static class b implements com.facebook.internal.j.c {
        b() {
        }

        @Override // com.facebook.internal.j.c
        public void a(boolean z) {
            if (z) {
                com.facebook.v.v.b.a();
            }
        }
    }

    /* JADX INFO: compiled from: AppEventsManager.java */
    static class c implements com.facebook.internal.j.c {
        c() {
        }

        @Override // com.facebook.internal.j.c
        public void a(boolean z) {
            if (z) {
                com.facebook.v.u.b.g();
            }
        }
    }

    /* JADX INFO: compiled from: AppEventsManager.java */
    static class d implements com.facebook.internal.j.c {
        d() {
        }

        @Override // com.facebook.internal.j.c
        public void a(boolean z) {
            if (z) {
                com.facebook.v.s.a.a();
            }
        }
    }

    public static void a() {
        if (com.facebook.h.i()) {
            com.facebook.internal.j.a(com.facebook.internal.j.d.AAM, new a());
            com.facebook.internal.j.a(com.facebook.internal.j.d.RestrictiveDataFiltering, new b());
            com.facebook.internal.j.a(com.facebook.internal.j.d.PrivacyProtection, new c());
            com.facebook.internal.j.a(com.facebook.internal.j.d.EventDeactivation, new d());
        }
    }
}
