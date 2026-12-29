package jxl.write.biff;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: ColumnInfoRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class m extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f12089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f12090d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private jxl.biff.n0 f12091e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f12092f;
    private int g;
    private boolean h;
    private int i;
    private boolean j;

    public jxl.biff.n0 A() {
        return this.f12091e;
    }

    void B(jxl.biff.c0 c0Var) {
        this.f12092f = c0Var.a(this.f12092f);
    }

    void C(int i) {
        this.g = i;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (this.f12090d != mVar.f12090d || this.f12092f != mVar.f12092f || this.g != mVar.g || this.h != mVar.h || this.i != mVar.i || this.j != mVar.j) {
            return false;
        }
        jxl.biff.n0 n0Var = this.f12091e;
        if ((n0Var != null || mVar.f12091e == null) && (n0Var == null || mVar.f12091e != null)) {
            return n0Var.equals(mVar.f12091e);
        }
        return false;
    }

    public int hashCode() {
        int i = ((((((10823 + this.f12090d) * 79) + this.f12092f) * 79) + this.g) * 79) + (this.h ? 1 : 0);
        jxl.biff.n0 n0Var = this.f12091e;
        return n0Var != null ? i ^ n0Var.hashCode() : i;
    }

    public int u() {
        return this.f12090d;
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        byte[] bArr = new byte[12];
        this.f12089c = bArr;
        jxl.biff.d0.f(this.f12090d, bArr, 0);
        jxl.biff.d0.f(this.f12090d, this.f12089c, 2);
        jxl.biff.d0.f(this.g, this.f12089c, 4);
        jxl.biff.d0.f(this.f12092f, this.f12089c, 6);
        int i = (this.i << 8) | 6;
        if (this.h) {
            i |= 1;
        }
        this.i = (i & 1792) / 256;
        if (this.j) {
            i |= RecyclerView.l.FLAG_APPEARED_IN_PRE_LAYOUT;
        }
        jxl.biff.d0.f(i, this.f12089c, 8);
        return this.f12089c;
    }
}
