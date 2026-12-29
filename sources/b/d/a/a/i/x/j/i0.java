package b.d.a.a.i.x.j;

import android.content.Context;

/* JADX INFO: compiled from: SchemaManager_Factory.java */
/* JADX INFO: loaded from: classes.dex */
public final class i0 implements b.d.a.a.i.u.a.b<h0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d.a.a<Context> f2391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d.a.a<String> f2392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d.a.a<Integer> f2393c;

    public i0(d.a.a<Context> aVar, d.a.a<String> aVar2, d.a.a<Integer> aVar3) {
        this.f2391a = aVar;
        this.f2392b = aVar2;
        this.f2393c = aVar3;
    }

    public static i0 a(d.a.a<Context> aVar, d.a.a<String> aVar2, d.a.a<Integer> aVar3) {
        return new i0(aVar, aVar2, aVar3);
    }

    public static h0 c(Context context, String str, int i) {
        return new h0(context, str, i);
    }

    @Override // d.a.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h0 get() {
        return c(this.f2391a.get(), this.f2392b.get(), this.f2393c.get().intValue());
    }
}
