package jxl.write.biff;

import java.util.ArrayList;

/* JADX INFO: compiled from: MergedCellsRecord.java */
/* JADX INFO: loaded from: classes2.dex */
public class y0 extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList f12179c;

    protected y0(ArrayList arrayList) {
        super(jxl.biff.i0.p0);
        this.f12179c = arrayList;
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        int i = 2;
        byte[] bArr = new byte[(this.f12179c.size() * 8) + 2];
        jxl.biff.d0.f(this.f12179c.size(), bArr, 0);
        for (int i2 = 0; i2 < this.f12179c.size(); i2++) {
            jxl.f fVar = (jxl.f) this.f12179c.get(i2);
            jxl.a aVarB = fVar.b();
            jxl.a aVarA = fVar.a();
            jxl.biff.d0.f(aVarB.s(), bArr, i);
            jxl.biff.d0.f(aVarA.s(), bArr, i + 2);
            jxl.biff.d0.f(aVarB.u(), bArr, i + 4);
            jxl.biff.d0.f(aVarA.u(), bArr, i + 6);
            i += 8;
        }
        return bArr;
    }
}
