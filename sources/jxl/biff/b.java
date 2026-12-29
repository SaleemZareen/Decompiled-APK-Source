package jxl.biff;

/* JADX INFO: compiled from: BaseCellFeatures.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {
    public static jxl.common.b k = jxl.common.b.a(b.class);
    public static final a l = new a(o.x);
    public static final a m = new a(o.y);
    public static final a n = new a(o.z);
    public static final a o = new a(o.A);
    public static final a p = new a(o.B);
    public static final a q = new a(o.C);
    public static final a r = new a(o.D);
    public static final a s = new a(o.E);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f11627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double f11628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double f11629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private jxl.biff.drawing.i f11630d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private jxl.biff.drawing.h f11631e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private s f11632f;
    private o g;
    private boolean h;
    private boolean i;
    private jxl.write.biff.j j;

    /* JADX INFO: compiled from: BaseCellFeatures.java */
    protected static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static a[] f11633a = new a[0];

        a(o.a aVar) {
            a[] aVarArr = f11633a;
            a[] aVarArr2 = new a[aVarArr.length + 1];
            f11633a = aVarArr2;
            System.arraycopy(aVarArr, 0, aVarArr2, 0, aVarArr.length);
            f11633a[aVarArr.length] = this;
        }
    }

    protected b() {
    }

    private void a() {
        this.f11632f = null;
        this.g = null;
        this.h = false;
        this.f11631e = null;
        this.i = false;
    }

    protected String b() {
        return this.f11627a;
    }

    public double c() {
        return this.f11629c;
    }

    public double d() {
        return this.f11628b;
    }

    public o e() {
        o oVar = this.g;
        if (oVar != null) {
            return oVar;
        }
        if (this.f11632f == null) {
            return null;
        }
        o oVar2 = new o(this.f11632f.A());
        this.g = oVar2;
        return oVar2;
    }

    public boolean f() {
        return this.i;
    }

    public boolean g() {
        return this.h;
    }

    public void h() {
        this.f11627a = null;
        jxl.biff.drawing.i iVar = this.f11630d;
        if (iVar != null) {
            this.j.E(iVar);
            this.f11630d = null;
        }
    }

    public void i() {
        if (this.i) {
            o oVarE = e();
            if (!oVarE.b()) {
                this.j.F();
                a();
                return;
            }
            k.e("Cannot remove data validation from " + jxl.c.b(this.j) + " as it is part of the shared reference " + jxl.c.a(oVarE.d(), oVarE.e()) + "-" + jxl.c.a(oVarE.f(), oVarE.g()));
        }
    }

    public void j(jxl.biff.drawing.h hVar) {
        this.f11631e = hVar;
    }

    public final void k(jxl.biff.drawing.i iVar) {
        this.f11630d = iVar;
    }

    public final void l(jxl.write.biff.j jVar) {
        this.j = jVar;
    }

    public void m(b bVar) {
        if (this.i) {
            k.e("Attempting to share a data validation on cell " + jxl.c.b(this.j) + " which already has a data validation");
            return;
        }
        a();
        this.g = bVar.e();
        this.f11632f = null;
        this.i = true;
        this.h = bVar.h;
        this.f11631e = bVar.f11631e;
    }
}
