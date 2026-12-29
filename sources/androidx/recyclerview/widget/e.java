package androidx.recyclerview.widget;

/* JADX INFO: compiled from: BatchingListUpdateCallback.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final n f1934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f1935b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f1936c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f1937d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Object f1938e = null;

    public e(n nVar) {
        this.f1934a = nVar;
    }

    @Override // androidx.recyclerview.widget.n
    public void a(int i, int i2) {
        int i3;
        if (this.f1935b == 2 && (i3 = this.f1936c) >= i && i3 <= i + i2) {
            this.f1937d += i2;
            this.f1936c = i;
        } else {
            e();
            this.f1936c = i;
            this.f1937d = i2;
            this.f1935b = 2;
        }
    }

    @Override // androidx.recyclerview.widget.n
    public void b(int i, int i2) {
        e();
        this.f1934a.b(i, i2);
    }

    @Override // androidx.recyclerview.widget.n
    public void c(int i, int i2) {
        int i3;
        if (this.f1935b == 1 && i >= (i3 = this.f1936c)) {
            int i4 = this.f1937d;
            if (i <= i3 + i4) {
                this.f1937d = i4 + i2;
                this.f1936c = Math.min(i, i3);
                return;
            }
        }
        e();
        this.f1936c = i;
        this.f1937d = i2;
        this.f1935b = 1;
    }

    @Override // androidx.recyclerview.widget.n
    public void d(int i, int i2, Object obj) {
        int i3;
        if (this.f1935b == 3) {
            int i4 = this.f1936c;
            int i5 = this.f1937d;
            if (i <= i4 + i5 && (i3 = i + i2) >= i4 && this.f1938e == obj) {
                this.f1936c = Math.min(i, i4);
                this.f1937d = Math.max(i5 + i4, i3) - this.f1936c;
                return;
            }
        }
        e();
        this.f1936c = i;
        this.f1937d = i2;
        this.f1938e = obj;
        this.f1935b = 3;
    }

    public void e() {
        int i = this.f1935b;
        if (i == 0) {
            return;
        }
        if (i == 1) {
            this.f1934a.c(this.f1936c, this.f1937d);
        } else if (i == 2) {
            this.f1934a.a(this.f1936c, this.f1937d);
        } else if (i == 3) {
            this.f1934a.d(this.f1936c, this.f1937d, this.f1938e);
        }
        this.f1938e = null;
        this.f1935b = 0;
    }
}
