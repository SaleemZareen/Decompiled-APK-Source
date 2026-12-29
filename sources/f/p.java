package f;

/* JADX INFO: compiled from: Segment.java */
/* JADX INFO: loaded from: classes2.dex */
final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final byte[] f11605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f11606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f11607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f11608d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f11609e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    p f11610f;
    p g;

    p() {
        this.f11605a = new byte[8192];
        this.f11609e = true;
        this.f11608d = false;
    }

    public final void a() {
        p pVar = this.g;
        if (pVar == this) {
            throw new IllegalStateException();
        }
        if (pVar.f11609e) {
            int i = this.f11607c - this.f11606b;
            if (i > (8192 - pVar.f11607c) + (pVar.f11608d ? 0 : pVar.f11606b)) {
                return;
            }
            f(pVar, i);
            b();
            q.a(this);
        }
    }

    public final p b() {
        p pVar = this.f11610f;
        p pVar2 = pVar != this ? pVar : null;
        p pVar3 = this.g;
        pVar3.f11610f = pVar;
        this.f11610f.g = pVar3;
        this.f11610f = null;
        this.g = null;
        return pVar2;
    }

    public final p c(p pVar) {
        pVar.g = this;
        pVar.f11610f = this.f11610f;
        this.f11610f.g = pVar;
        this.f11610f = pVar;
        return pVar;
    }

    final p d() {
        this.f11608d = true;
        return new p(this.f11605a, this.f11606b, this.f11607c, true, false);
    }

    public final p e(int i) {
        p pVarB;
        if (i <= 0 || i > this.f11607c - this.f11606b) {
            throw new IllegalArgumentException();
        }
        if (i >= 1024) {
            pVarB = d();
        } else {
            pVarB = q.b();
            System.arraycopy(this.f11605a, this.f11606b, pVarB.f11605a, 0, i);
        }
        pVarB.f11607c = pVarB.f11606b + i;
        this.f11606b += i;
        this.g.c(pVarB);
        return pVarB;
    }

    public final void f(p pVar, int i) {
        if (!pVar.f11609e) {
            throw new IllegalArgumentException();
        }
        int i2 = pVar.f11607c;
        if (i2 + i > 8192) {
            if (pVar.f11608d) {
                throw new IllegalArgumentException();
            }
            int i3 = pVar.f11606b;
            if ((i2 + i) - i3 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = pVar.f11605a;
            System.arraycopy(bArr, i3, bArr, 0, i2 - i3);
            pVar.f11607c -= pVar.f11606b;
            pVar.f11606b = 0;
        }
        System.arraycopy(this.f11605a, this.f11606b, pVar.f11605a, pVar.f11607c, i);
        pVar.f11607c += i;
        this.f11606b += i;
    }

    p(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        this.f11605a = bArr;
        this.f11606b = i;
        this.f11607c = i2;
        this.f11608d = z;
        this.f11609e = z2;
    }
}
