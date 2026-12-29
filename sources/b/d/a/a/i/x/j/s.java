package b.d.a.a.i.x.j;

/* JADX INFO: compiled from: SQLiteEventStore.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class s implements b0.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h0 f2407a;

    private s(h0 h0Var) {
        this.f2407a = h0Var;
    }

    public static b0.d b(h0 h0Var) {
        return new s(h0Var);
    }

    @Override // b.d.a.a.i.x.j.b0.d
    public Object a() {
        return this.f2407a.getWritableDatabase();
    }
}
