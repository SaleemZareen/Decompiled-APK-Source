package jxl.biff.drawing;

import java.util.ArrayList;

/* JADX INFO: compiled from: Opt.java */
/* JADX INFO: loaded from: classes2.dex */
class b0 extends r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f11662c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11663d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList f11664e;

    static {
        jxl.common.b.a(b0.class);
    }

    public b0(u uVar) {
        super(uVar);
        this.f11663d = d();
        o();
    }

    private void o() {
        this.f11664e = new ArrayList();
        byte[] bArrA = a();
        int i = 0;
        for (int i2 = 0; i2 < this.f11663d; i2++) {
            int iC = jxl.biff.d0.c(bArrA[i], bArrA[i + 1]);
            int i3 = iC & 16383;
            int iD = jxl.biff.d0.d(bArrA[i + 2], bArrA[i + 3], bArrA[i + 4], bArrA[i + 5]);
            boolean z = true;
            boolean z2 = (iC & 16384) != 0;
            if ((iC & 32768) == 0) {
                z = false;
            }
            i += 6;
            this.f11664e.add(new a(i3, z2, z, iD));
        }
        for (a aVar : this.f11664e) {
            if (aVar.f11667c) {
                aVar.f11669e = jxl.biff.h0.g(bArrA, aVar.f11668d / 2, i);
                i += aVar.f11668d;
            }
        }
    }

    @Override // jxl.biff.drawing.r, jxl.biff.drawing.t
    byte[] b() {
        String str;
        int size = this.f11664e.size();
        this.f11663d = size;
        k(size);
        this.f11662c = new byte[this.f11663d * 6];
        int i = 0;
        for (a aVar : this.f11664e) {
            int i2 = aVar.f11665a & 16383;
            if (aVar.f11666b) {
                i2 |= 16384;
            }
            if (aVar.f11667c) {
                i2 |= 32768;
            }
            jxl.biff.d0.f(i2, this.f11662c, i);
            jxl.biff.d0.a(aVar.f11668d, this.f11662c, i + 2);
            i += 6;
        }
        for (a aVar2 : this.f11664e) {
            if (aVar2.f11667c && (str = aVar2.f11669e) != null) {
                byte[] bArr = new byte[this.f11662c.length + (str.length() * 2)];
                byte[] bArr2 = this.f11662c;
                System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
                jxl.biff.h0.e(aVar2.f11669e, bArr, this.f11662c.length);
                this.f11662c = bArr;
            }
        }
        return j(this.f11662c);
    }

    void m(int i, boolean z, boolean z2, int i2) {
        this.f11664e.add(new a(i, z, z2, i2));
    }

    void n(int i, boolean z, boolean z2, int i2, String str) {
        this.f11664e.add(new a(i, z, z2, i2, str));
    }

    public b0() {
        super(v.n);
        this.f11664e = new ArrayList();
        l(3);
    }

    /* JADX INFO: compiled from: Opt.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11665a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f11666b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f11667c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f11668d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        String f11669e;

        public a(int i, boolean z, boolean z2, int i2) {
            this.f11665a = i;
            this.f11666b = z;
            this.f11667c = z2;
            this.f11668d = i2;
        }

        public a(int i, boolean z, boolean z2, int i2, String str) {
            this.f11665a = i;
            this.f11666b = z;
            this.f11667c = z2;
            this.f11668d = i2;
            this.f11669e = str;
        }
    }
}
