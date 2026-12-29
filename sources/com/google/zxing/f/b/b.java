package com.google.zxing.f.b;

/* JADX INFO: compiled from: BinaryShiftToken.java */
/* JADX INFO: loaded from: classes.dex */
final class b extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final short f9897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final short f9898d;

    b(g gVar, int i, int i2) {
        super(gVar);
        this.f9897c = (short) i;
        this.f9898d = (short) i2;
    }

    @Override // com.google.zxing.f.b.g
    public void c(com.google.zxing.g.a aVar, byte[] bArr) {
        int i = 0;
        while (true) {
            short s = this.f9898d;
            if (i >= s) {
                return;
            }
            if (i == 0 || (i == 31 && s <= 62)) {
                aVar.d(31, 5);
                short s2 = this.f9898d;
                if (s2 > 62) {
                    aVar.d(s2 - 31, 16);
                } else if (i == 0) {
                    aVar.d(Math.min((int) s2, 31), 5);
                } else {
                    aVar.d(s2 - 31, 5);
                }
            }
            aVar.d(bArr[this.f9897c + i], 8);
            i++;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("<");
        sb.append((int) this.f9897c);
        sb.append("::");
        sb.append((this.f9897c + this.f9898d) - 1);
        sb.append('>');
        return sb.toString();
    }
}
