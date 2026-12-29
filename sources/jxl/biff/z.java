package jxl.biff;

/* JADX INFO: compiled from: FormatRecord.java */
/* JADX INFO: loaded from: classes2.dex */
public class z extends l0 implements t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f11919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f11920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f11921e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f11922f;
    private boolean g;
    private boolean h;

    static {
        jxl.common.b.a(z.class);
    }

    protected z() {
        super(i0.w);
        this.f11919c = false;
    }

    protected final String A(String str, String str2, String str3) {
        int iIndexOf = str.indexOf(str2);
        while (iIndexOf != -1) {
            StringBuffer stringBuffer = new StringBuffer(str.substring(0, iIndexOf));
            stringBuffer.append(str3);
            stringBuffer.append(str.substring(iIndexOf + str2.length()));
            str = stringBuffer.toString();
            iIndexOf = str.indexOf(str2);
        }
        return str;
    }

    protected final void B(String str) {
        this.f11922f = str;
    }

    @Override // jxl.biff.t
    public boolean a() {
        return this.f11919c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        if (!this.f11919c || !zVar.f11919c) {
            return this.f11922f.equals(zVar.f11922f);
        }
        if (this.g == zVar.g && this.h == zVar.h) {
            return this.f11922f.equals(zVar.f11922f);
        }
        return false;
    }

    @Override // jxl.biff.t
    public void g(int i) {
        this.f11921e = i;
        this.f11919c = true;
    }

    public int hashCode() {
        return this.f11922f.hashCode();
    }

    @Override // jxl.biff.t
    public boolean k() {
        return false;
    }

    @Override // jxl.biff.t
    public int n() {
        return this.f11921e;
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        byte[] bArr = new byte[(this.f11922f.length() * 2) + 3 + 2];
        this.f11920d = bArr;
        d0.f(this.f11921e, bArr, 0);
        d0.f(this.f11922f.length(), this.f11920d, 2);
        byte[] bArr2 = this.f11920d;
        bArr2[4] = 1;
        h0.e(this.f11922f, bArr2, 5);
        return this.f11920d;
    }
}
