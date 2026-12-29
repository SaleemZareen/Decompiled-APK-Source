package jxl.k;

/* JADX INFO: compiled from: Orientation.java */
/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static g[] f11963b = new g[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static g f11964c = new g(0, "horizontal");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f11965a;

    static {
        new g(255, "vertical");
        new g(90, "up 90");
        new g(180, "down 90");
        new g(45, "up 45");
        new g(135, "down 45");
        new g(255, "stacked");
    }

    protected g(int i, String str) {
        this.f11965a = i;
        g[] gVarArr = f11963b;
        g[] gVarArr2 = new g[gVarArr.length + 1];
        f11963b = gVarArr2;
        System.arraycopy(gVarArr, 0, gVarArr2, 0, gVarArr.length);
        f11963b[gVarArr.length] = this;
    }

    public int a() {
        return this.f11965a;
    }
}
