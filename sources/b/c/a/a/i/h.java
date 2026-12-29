package b.c.a.a.i;

/* JADX INFO: compiled from: TransformerHorizontalBarChart.java */
/* JADX INFO: loaded from: classes.dex */
public class h extends g {
    public h(j jVar) {
        super(jVar);
    }

    @Override // b.c.a.a.i.g
    public void f(boolean z) {
        this.f2261b.reset();
        if (!z) {
            this.f2261b.postTranslate(this.f2262c.G(), this.f2262c.l() - this.f2262c.F());
        } else {
            this.f2261b.setTranslate(-(this.f2262c.m() - this.f2262c.H()), this.f2262c.l() - this.f2262c.F());
            this.f2261b.postScale(-1.0f, 1.0f);
        }
    }
}
