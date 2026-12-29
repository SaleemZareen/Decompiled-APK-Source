package b.c.a.a.c;

/* JADX INFO: compiled from: XAxis.java */
/* JADX INFO: loaded from: classes.dex */
public class h extends b.c.a.a.c.a {
    public int I;
    public int J;
    public int K = 1;
    public int L = 1;
    protected float M = 0.0f;
    private boolean N = false;
    private a O = a.TOP;

    /* JADX INFO: compiled from: XAxis.java */
    public enum a {
        TOP,
        BOTTOM,
        BOTH_SIDED,
        TOP_INSIDE,
        BOTTOM_INSIDE
    }

    public h() {
        this.f2178c = b.c.a.a.i.i.e(4.0f);
    }

    public float L() {
        return this.M;
    }

    public a M() {
        return this.O;
    }

    public boolean N() {
        return this.N;
    }

    public void O(a aVar) {
        this.O = aVar;
    }
}
