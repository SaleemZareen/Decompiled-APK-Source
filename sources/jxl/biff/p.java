package jxl.biff;

/* JADX INFO: compiled from: DValParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f11890f;
    private static int g;
    private static int h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f11891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f11892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f11893c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11894d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f11895e;

    static {
        jxl.common.b.a(p.class);
        f11890f = 1;
        g = 2;
        h = 4;
    }

    public p(byte[] bArr) {
        int iC = d0.c(bArr[0], bArr[1]);
        this.f11891a = (f11890f & iC) != 0;
        this.f11892b = (g & iC) != 0;
        this.f11893c = (iC & h) != 0;
        this.f11895e = d0.d(bArr[10], bArr[11], bArr[12], bArr[13]);
        this.f11894d = d0.d(bArr[14], bArr[15], bArr[16], bArr[17]);
    }

    public void a() {
        this.f11894d++;
    }

    public void b() {
        this.f11894d--;
    }

    public byte[] c() {
        byte[] bArr = new byte[18];
        int i = this.f11891a ? f11890f | 0 : 0;
        if (this.f11892b) {
            i |= g;
        }
        if (this.f11893c) {
            i |= h;
        }
        d0.f(i, bArr, 0);
        d0.a(this.f11895e, bArr, 10);
        d0.a(this.f11894d, bArr, 14);
        return bArr;
    }

    public int d() {
        return this.f11894d;
    }

    public p(int i, int i2) {
        this.f11895e = i;
        this.f11894d = i2;
        this.f11893c = true;
    }
}
