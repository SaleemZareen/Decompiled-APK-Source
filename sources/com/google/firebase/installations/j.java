package com.google.firebase.installations;

/* JADX INFO: compiled from: GetIdListener.java */
/* JADX INFO: loaded from: classes.dex */
class j implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final com.google.android.gms.tasks.k<String> f9195a;

    public j(com.google.android.gms.tasks.k<String> kVar) {
        this.f9195a = kVar;
    }

    @Override // com.google.firebase.installations.m
    public boolean a(Exception exc) {
        return false;
    }

    @Override // com.google.firebase.installations.m
    public boolean b(com.google.firebase.installations.p.d dVar) {
        if (!dVar.l() && !dVar.k() && !dVar.i()) {
            return false;
        }
        this.f9195a.e(dVar.d());
        return true;
    }
}
