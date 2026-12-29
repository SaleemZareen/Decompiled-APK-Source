package com.google.firebase.installations;

/* JADX INFO: compiled from: GetAuthTokenListener.java */
/* JADX INFO: loaded from: classes.dex */
class i implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f9193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.tasks.k<k> f9194b;

    public i(n nVar, com.google.android.gms.tasks.k<k> kVar) {
        this.f9193a = nVar;
        this.f9194b = kVar;
    }

    @Override // com.google.firebase.installations.m
    public boolean a(Exception exc) {
        this.f9194b.d(exc);
        return true;
    }

    @Override // com.google.firebase.installations.m
    public boolean b(com.google.firebase.installations.p.d dVar) {
        if (!dVar.k() || this.f9193a.f(dVar)) {
            return false;
        }
        com.google.android.gms.tasks.k<k> kVar = this.f9194b;
        k.a aVarA = k.a();
        aVarA.b(dVar.b());
        aVarA.d(dVar.c());
        aVarA.c(dVar.h());
        kVar.c(aVarA.a());
        return true;
    }
}
