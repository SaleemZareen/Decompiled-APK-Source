package b.d.a.a.i.x.j;

/* JADX INFO: compiled from: SQLiteEventStore_Factory.java */
/* JADX INFO: loaded from: classes.dex */
public final class c0 implements b.d.a.a.i.u.a.b<b0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d.a.a<b.d.a.a.i.y.a> f2378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d.a.a<b.d.a.a.i.y.a> f2379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d.a.a<d> f2380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d.a.a<h0> f2381d;

    public c0(d.a.a<b.d.a.a.i.y.a> aVar, d.a.a<b.d.a.a.i.y.a> aVar2, d.a.a<d> aVar3, d.a.a<h0> aVar4) {
        this.f2378a = aVar;
        this.f2379b = aVar2;
        this.f2380c = aVar3;
        this.f2381d = aVar4;
    }

    public static c0 a(d.a.a<b.d.a.a.i.y.a> aVar, d.a.a<b.d.a.a.i.y.a> aVar2, d.a.a<d> aVar3, d.a.a<h0> aVar4) {
        return new c0(aVar, aVar2, aVar3, aVar4);
    }

    public static b0 c(b.d.a.a.i.y.a aVar, b.d.a.a.i.y.a aVar2, Object obj, Object obj2) {
        return new b0(aVar, aVar2, (d) obj, (h0) obj2);
    }

    @Override // d.a.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b0 get() {
        return c(this.f2378a.get(), this.f2379b.get(), this.f2380c.get(), this.f2381d.get());
    }
}
