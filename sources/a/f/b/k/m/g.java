package a.f.b.k.m;

/* JADX INFO: compiled from: DimensionDependency.java */
/* JADX INFO: loaded from: classes.dex */
class g extends f {
    public int m;

    public g(p pVar) {
        super(pVar);
        if (pVar instanceof l) {
            this.f274e = f.a.HORIZONTAL_DIMENSION;
        } else {
            this.f274e = f.a.VERTICAL_DIMENSION;
        }
    }

    @Override // a.f.b.k.m.f
    public void d(int i) {
        if (this.j) {
            return;
        }
        this.j = true;
        this.g = i;
        for (d dVar : this.k) {
            dVar.a(dVar);
        }
    }
}
