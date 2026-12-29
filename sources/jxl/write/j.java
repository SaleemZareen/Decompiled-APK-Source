package jxl.write;

import jxl.write.biff.p2;

/* JADX INFO: compiled from: WritableFont.java */
/* JADX INFO: loaded from: classes2.dex */
public class j extends p2 {
    public static final b o = new b("Arial");
    public static final a p = new a(400);

    /* JADX INFO: compiled from: WritableFont.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12201a;

        a(int i) {
            this.f12201a = i;
        }
    }

    /* JADX INFO: compiled from: WritableFont.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f12202a;

        b(String str) {
            this.f12202a = str;
        }
    }

    public j(b bVar) {
        this(bVar, 10, p, false, jxl.k.m.f11978c, jxl.k.e.f11959d, jxl.k.l.f11975c);
    }

    @Override // jxl.biff.x, jxl.k.f
    public boolean d() {
        return super.d();
    }

    public j(jxl.k.f fVar) {
        super(fVar);
    }

    public j(b bVar, int i, a aVar, boolean z, jxl.k.m mVar, jxl.k.e eVar) {
        this(bVar, i, aVar, z, mVar, eVar, jxl.k.l.f11975c);
    }

    public j(b bVar, int i, a aVar, boolean z, jxl.k.m mVar, jxl.k.e eVar, jxl.k.l lVar) {
        super(bVar.f12202a, i, aVar.f12201a, z, mVar.b(), eVar.b(), lVar.b());
    }
}
