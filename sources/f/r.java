package f;

import java.util.Arrays;

/* JADX INFO: compiled from: SegmentedByteString.java */
/* JADX INFO: loaded from: classes2.dex */
final class r extends f {
    final transient byte[][] k;
    final transient int[] l;

    r(c cVar, int i) {
        super(null);
        v.b(cVar.g, 0L, i);
        p pVar = cVar.f11589f;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            int i5 = pVar.f11607c;
            int i6 = pVar.f11606b;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            pVar = pVar.f11610f;
        }
        this.k = new byte[i4][];
        this.l = new int[i4 * 2];
        p pVar2 = cVar.f11589f;
        int i7 = 0;
        while (i2 < i) {
            byte[][] bArr = this.k;
            bArr[i7] = pVar2.f11605a;
            int i8 = pVar2.f11607c;
            int i9 = pVar2.f11606b;
            i2 += i8 - i9;
            if (i2 > i) {
                i2 = i;
            }
            int[] iArr = this.l;
            iArr[i7] = i2;
            iArr[bArr.length + i7] = i9;
            pVar2.f11608d = true;
            i7++;
            pVar2 = pVar2.f11610f;
        }
    }

    private int V(int i) {
        int iBinarySearch = Arrays.binarySearch(this.l, 0, this.k.length, i + 1);
        return iBinarySearch >= 0 ? iBinarySearch : iBinarySearch ^ (-1);
    }

    private f W() {
        return new f(S());
    }

    private Object writeReplace() {
        return W();
    }

    @Override // f.f
    public boolean I(int i, f fVar, int i2, int i3) {
        if (i < 0 || i > O() - i3) {
            return false;
        }
        int iV = V(i);
        while (i3 > 0) {
            int i4 = iV == 0 ? 0 : this.l[iV - 1];
            int iMin = Math.min(i3, ((this.l[iV] - i4) + i4) - i);
            int[] iArr = this.l;
            byte[][] bArr = this.k;
            if (!fVar.J(i2, bArr[iV], (i - i4) + iArr[bArr.length + iV], iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iV++;
        }
        return true;
    }

    @Override // f.f
    public boolean J(int i, byte[] bArr, int i2, int i3) {
        if (i < 0 || i > O() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int iV = V(i);
        while (i3 > 0) {
            int i4 = iV == 0 ? 0 : this.l[iV - 1];
            int iMin = Math.min(i3, ((this.l[iV] - i4) + i4) - i);
            int[] iArr = this.l;
            byte[][] bArr2 = this.k;
            if (!v.a(bArr2[iV], (i - i4) + iArr[bArr2.length + iV], bArr, i2, iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iV++;
        }
        return true;
    }

    @Override // f.f
    public f M() {
        return W().M();
    }

    @Override // f.f
    public f N() {
        return W().N();
    }

    @Override // f.f
    public int O() {
        return this.l[this.k.length - 1];
    }

    @Override // f.f
    public f Q(int i, int i2) {
        return W().Q(i, i2);
    }

    @Override // f.f
    public f R() {
        return W().R();
    }

    @Override // f.f
    public byte[] S() {
        int[] iArr = this.l;
        byte[][] bArr = this.k;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr2 = this.l;
            int i3 = iArr2[length + i];
            int i4 = iArr2[i];
            System.arraycopy(this.k[i], i3, bArr2, i2, i4 - i2);
            i++;
            i2 = i4;
        }
        return bArr2;
    }

    @Override // f.f
    public String T() {
        return W().T();
    }

    @Override // f.f
    void U(c cVar) {
        int length = this.k.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.l;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            p pVar = new p(this.k[i], i3, (i3 + i4) - i2, true, false);
            p pVar2 = cVar.f11589f;
            if (pVar2 == null) {
                pVar.g = pVar;
                pVar.f11610f = pVar;
                cVar.f11589f = pVar;
            } else {
                pVar2.g.c(pVar);
            }
            i++;
            i2 = i4;
        }
        cVar.g += (long) i2;
    }

    @Override // f.f
    public String a() {
        return W().a();
    }

    @Override // f.f
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (fVar.O() == O() && I(0, fVar, 0, O())) {
                return true;
            }
        }
        return false;
    }

    @Override // f.f
    public int hashCode() {
        int i = this.g;
        if (i != 0) {
            return i;
        }
        int length = this.k.length;
        int i2 = 0;
        int i3 = 0;
        int i4 = 1;
        while (i2 < length) {
            byte[] bArr = this.k[i2];
            int[] iArr = this.l;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            int i7 = (i6 - i3) + i5;
            while (i5 < i7) {
                i4 = (i4 * 31) + bArr[i5];
                i5++;
            }
            i2++;
            i3 = i6;
        }
        this.g = i4;
        return i4;
    }

    @Override // f.f
    public String toString() {
        return W().toString();
    }

    @Override // f.f
    public byte u(int i) {
        v.b(this.l[this.k.length - 1], i, 1L);
        int iV = V(i);
        int i2 = iV == 0 ? 0 : this.l[iV - 1];
        int[] iArr = this.l;
        byte[][] bArr = this.k;
        return bArr[iV][(i - i2) + iArr[bArr.length + iV]];
    }

    @Override // f.f
    public String v() {
        return W().v();
    }
}
