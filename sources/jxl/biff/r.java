package jxl.biff;

/* JADX INFO: compiled from: DataValidityListRecord.java */
/* JADX INFO: loaded from: classes2.dex */
public class r extends l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p f11901c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f11902d;

    static {
        jxl.common.b.a(r.class);
    }

    public r(p pVar) {
        super(i0.I0);
        this.f11901c = pVar;
    }

    void A() {
        if (this.f11901c == null) {
            this.f11901c = new p(this.f11902d);
        }
        this.f11901c.a();
    }

    void B() {
        if (this.f11901c == null) {
            this.f11901c = new p(this.f11902d);
        }
        this.f11901c.b();
    }

    public boolean C() {
        p pVar = this.f11901c;
        return pVar == null || pVar.d() > 0;
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        p pVar = this.f11901c;
        return pVar == null ? this.f11902d : pVar.c();
    }
}
