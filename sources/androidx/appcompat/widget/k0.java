package androidx.appcompat.widget;

/* JADX INFO: compiled from: RtlSpacingHelper.java */
/* JADX INFO: loaded from: classes.dex */
class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1138a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1139b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1140c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1141d = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1142e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1143f = 0;
    private boolean g = false;
    private boolean h = false;

    k0() {
    }

    public int a() {
        return this.g ? this.f1138a : this.f1139b;
    }

    public int b() {
        return this.f1138a;
    }

    public int c() {
        return this.f1139b;
    }

    public int d() {
        return this.g ? this.f1139b : this.f1138a;
    }

    public void e(int i, int i2) {
        this.h = false;
        if (i != Integer.MIN_VALUE) {
            this.f1142e = i;
            this.f1138a = i;
        }
        if (i2 != Integer.MIN_VALUE) {
            this.f1143f = i2;
            this.f1139b = i2;
        }
    }

    public void f(boolean z) {
        if (z == this.g) {
            return;
        }
        this.g = z;
        if (!this.h) {
            this.f1138a = this.f1142e;
            this.f1139b = this.f1143f;
            return;
        }
        if (z) {
            int i = this.f1141d;
            if (i == Integer.MIN_VALUE) {
                i = this.f1142e;
            }
            this.f1138a = i;
            int i2 = this.f1140c;
            if (i2 == Integer.MIN_VALUE) {
                i2 = this.f1143f;
            }
            this.f1139b = i2;
            return;
        }
        int i3 = this.f1140c;
        if (i3 == Integer.MIN_VALUE) {
            i3 = this.f1142e;
        }
        this.f1138a = i3;
        int i4 = this.f1141d;
        if (i4 == Integer.MIN_VALUE) {
            i4 = this.f1143f;
        }
        this.f1139b = i4;
    }

    public void g(int i, int i2) {
        this.f1140c = i;
        this.f1141d = i2;
        this.h = true;
        if (this.g) {
            if (i2 != Integer.MIN_VALUE) {
                this.f1138a = i2;
            }
            if (i != Integer.MIN_VALUE) {
                this.f1139b = i;
                return;
            }
            return;
        }
        if (i != Integer.MIN_VALUE) {
            this.f1138a = i;
        }
        if (i2 != Integer.MIN_VALUE) {
            this.f1139b = i2;
        }
    }
}
