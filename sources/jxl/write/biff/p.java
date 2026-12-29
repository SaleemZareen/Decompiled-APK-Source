package jxl.write.biff;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: DBCellRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class p extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f12120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f12121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList f12122e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f12123f;

    public p(int i) {
        super(jxl.biff.i0.o);
        this.f12120c = i;
        this.f12122e = new ArrayList(10);
    }

    void A(int i) {
        this.f12122e.add(new Integer(i));
    }

    void B(int i) {
        this.f12121d = i;
    }

    void C(int i) {
        this.f12123f = i;
    }

    @Override // jxl.biff.l0
    protected byte[] y() {
        int i = 4;
        byte[] bArr = new byte[(this.f12122e.size() * 2) + 4];
        jxl.biff.d0.a(this.f12123f - this.f12120c, bArr, 0);
        int i2 = this.f12121d;
        Iterator it = this.f12122e.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            jxl.biff.d0.f(iIntValue - i2, bArr, i);
            i += 2;
            i2 = iIntValue;
        }
        return bArr;
    }
}
