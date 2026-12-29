package com.google.firebase.components;

/* JADX INFO: compiled from: ComponentRuntime.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class j implements com.google.firebase.o.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f8063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f8064b;

    private j(n nVar, d dVar) {
        this.f8063a = nVar;
        this.f8064b = dVar;
    }

    public static com.google.firebase.o.b a(n nVar, d dVar) {
        return new j(nVar, dVar);
    }

    @Override // com.google.firebase.o.b
    public Object get() {
        n nVar = this.f8063a;
        d dVar = this.f8064b;
        return dVar.d().a(new z(dVar, nVar));
    }
}
