package jxl.biff;

/* JADX INFO: compiled from: FontRecord.java */
/* JADX INFO: loaded from: classes2.dex */
public class x extends l0 implements jxl.k.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11914c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11915d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f11916e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f11917f;
    private int g;
    private byte h;
    private byte i;
    private boolean j;
    private boolean k;
    private String l;
    private boolean m;
    private int n;

    static {
        jxl.common.b.a(x.class);
    }

    protected x(String str, int i, int i2, boolean z, int i3, int i4, int i5) {
        super(i0.h0);
        this.f11916e = i2;
        this.g = i3;
        this.l = str;
        this.f11914c = i;
        this.j = z;
        this.f11917f = i5;
        this.f11915d = i4;
        this.m = false;
        this.k = false;
    }

    public final int A() {
        return this.n;
    }

    public final void B() {
        this.m = false;
    }

    public final boolean a() {
        return this.m;
    }

    @Override // jxl.k.f
    public boolean d() {
        return this.k;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return this.f11914c == xVar.f11914c && this.f11915d == xVar.f11915d && this.f11916e == xVar.f11916e && this.f11917f == xVar.f11917f && this.g == xVar.g && this.j == xVar.j && this.k == xVar.k && this.h == xVar.h && this.i == xVar.i && this.l.equals(xVar.l);
    }

    public final void g(int i) {
        this.n = i;
        this.m = true;
    }

    @Override // jxl.k.f
    public String getName() {
        return this.l;
    }

    @Override // jxl.k.f
    public int h() {
        return this.f11914c;
    }

    public int hashCode() {
        return this.l.hashCode();
    }

    @Override // jxl.k.f
    public jxl.k.l i() {
        return jxl.k.l.a(this.f11917f);
    }

    @Override // jxl.k.f
    public jxl.k.m l() {
        return jxl.k.m.a(this.g);
    }

    @Override // jxl.k.f
    public jxl.k.e o() {
        return jxl.k.e.a(this.f11915d);
    }

    @Override // jxl.k.f
    public int q() {
        return this.f11916e;
    }

    @Override // jxl.k.f
    public boolean r() {
        return this.j;
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        byte[] bArr = new byte[(this.l.length() * 2) + 16];
        d0.f(this.f11914c * 20, bArr, 0);
        if (this.j) {
            bArr[2] = (byte) (bArr[2] | 2);
        }
        if (this.k) {
            bArr[2] = (byte) (bArr[2] | 8);
        }
        d0.f(this.f11915d, bArr, 4);
        d0.f(this.f11916e, bArr, 6);
        d0.f(this.f11917f, bArr, 8);
        bArr[10] = (byte) this.g;
        bArr[11] = this.h;
        bArr[12] = this.i;
        bArr[13] = 0;
        bArr[14] = (byte) this.l.length();
        bArr[15] = 1;
        h0.e(this.l, bArr, 16);
        return bArr;
    }

    protected x(jxl.k.f fVar) {
        super(i0.h0);
        jxl.common.a.a(fVar != null);
        this.f11914c = fVar.h();
        this.f11915d = fVar.o().b();
        this.f11916e = fVar.q();
        this.f11917f = fVar.i().b();
        this.g = fVar.l().b();
        this.j = fVar.r();
        this.l = fVar.getName();
        this.k = fVar.d();
        this.m = false;
    }
}
