package jxl.biff;

/* JADX INFO: compiled from: IndexMapping.java */
/* JADX INFO: loaded from: classes2.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f11646a;

    static {
        jxl.common.b.a(c0.class);
    }

    public c0(int i) {
        this.f11646a = new int[i];
    }

    public int a(int i) {
        return this.f11646a[i];
    }

    public void b(int i, int i2) {
        this.f11646a[i] = i2;
    }
}
