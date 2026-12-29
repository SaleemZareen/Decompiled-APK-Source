package jxl.write.biff;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: ExternalSheetRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class c0 extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList f12016c;

    /* JADX INFO: compiled from: ExternalSheetRecord.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f12017a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f12018b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f12019c;

        a(int i, int i2, int i3) {
            this.f12017a = i;
            this.f12018b = i2;
            this.f12019c = i3;
        }

        void a(int i) {
            int i2 = this.f12018b;
            if (i2 >= i) {
                this.f12018b = i2 + 1;
            }
            int i3 = this.f12019c;
            if (i3 >= i) {
                this.f12019c = i3 + 1;
            }
        }
    }

    public c0() {
        super(jxl.biff.i0.g);
        this.f12016c = new ArrayList();
    }

    public int A(int i) {
        return ((a) this.f12016c.get(i)).f12018b;
    }

    int B(int i, int i2) {
        Iterator it = this.f12016c.iterator();
        boolean z = false;
        int i3 = 0;
        while (it.hasNext() && !z) {
            a aVar = (a) it.next();
            if (aVar.f12017a == i && aVar.f12018b == i2) {
                z = true;
            } else {
                i3++;
            }
        }
        if (z) {
            return i3;
        }
        this.f12016c.add(new a(i, i2, i2));
        return this.f12016c.size() - 1;
    }

    public int C(int i) {
        return ((a) this.f12016c.get(i)).f12017a;
    }

    void D(int i) {
        Iterator it = this.f12016c.iterator();
        while (it.hasNext()) {
            ((a) it.next()).a(i);
        }
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        int i = 2;
        byte[] bArr = new byte[(this.f12016c.size() * 6) + 2];
        jxl.biff.d0.f(this.f12016c.size(), bArr, 0);
        for (a aVar : this.f12016c) {
            jxl.biff.d0.f(aVar.f12017a, bArr, i);
            jxl.biff.d0.f(aVar.f12018b, bArr, i + 2);
            jxl.biff.d0.f(aVar.f12019c, bArr, i + 4);
            i += 6;
        }
        return bArr;
    }
}
