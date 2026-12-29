package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
class CompositeGeneratedAdaptersObserver implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e[] f1705a;

    CompositeGeneratedAdaptersObserver(e[] eVarArr) {
        this.f1705a = eVarArr;
    }

    @Override // androidx.lifecycle.i
    public void d(k kVar, g.a aVar) {
        o oVar = new o();
        for (e eVar : this.f1705a) {
            eVar.a(kVar, aVar, false, oVar);
        }
        for (e eVar2 : this.f1705a) {
            eVar2.a(kVar, aVar, true, oVar);
        }
    }
}
