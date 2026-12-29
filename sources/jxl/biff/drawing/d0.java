package jxl.biff.drawing;

/* JADX INFO: compiled from: ShapeType.java */
/* JADX INFO: loaded from: classes2.dex */
final class d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static d0[] f11677b = new d0[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d0 f11678c = new d0(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d0 f11679d = new d0(75);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d0 f11680e = new d0(201);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d0 f11681f = new d0(202);
    public static final d0 g = new d0(-1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f11682a;

    d0(int i) {
        this.f11682a = i;
        d0[] d0VarArr = f11677b;
        d0[] d0VarArr2 = new d0[d0VarArr.length + 1];
        f11677b = d0VarArr2;
        System.arraycopy(d0VarArr, 0, d0VarArr2, 0, d0VarArr.length);
        f11677b[d0VarArr.length] = this;
    }

    public int a() {
        return this.f11682a;
    }
}
