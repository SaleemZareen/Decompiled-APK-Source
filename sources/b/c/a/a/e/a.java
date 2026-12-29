package b.c.a.a.e;

import com.github.mikephil.charting.data.BarEntry;

/* JADX INFO: compiled from: BarHighlighter.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends b<b.c.a.a.f.a.a> {
    public a(b.c.a.a.f.a.a aVar) {
        super(aVar);
    }

    @Override // b.c.a.a.e.b, b.c.a.a.e.e
    public c a(float f2, float f3) {
        c cVarA = super.a(f2, f3);
        if (cVarA == null) {
            return null;
        }
        b.c.a.a.i.d dVarJ = j(f2, f3);
        b.c.a.a.f.b.a aVar = (b.c.a.a.f.b.a) ((b.c.a.a.f.a.a) this.f2203a).getBarData().e(cVarA.c());
        if (aVar.U()) {
            return l(cVarA, aVar, (float) dVarJ.f2247c, (float) dVarJ.f2248d);
        }
        b.c.a.a.i.d.c(dVarJ);
        return cVarA;
    }

    @Override // b.c.a.a.e.b
    protected com.github.mikephil.charting.data.c d() {
        return ((b.c.a.a.f.a.a) this.f2203a).getBarData();
    }

    @Override // b.c.a.a.e.b
    protected float e(float f2, float f3, float f4, float f5) {
        return Math.abs(f2 - f4);
    }

    protected int k(i[] iVarArr, float f2) {
        if (iVarArr == null || iVarArr.length == 0) {
            return 0;
        }
        int i = 0;
        for (i iVar : iVarArr) {
            if (iVar.a(f2)) {
                return i;
            }
            i++;
        }
        int iMax = Math.max(iVarArr.length - 1, 0);
        if (f2 > iVarArr[iMax].f2214b) {
            return iMax;
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c l(c cVar, b.c.a.a.f.b.a aVar, float f2, float f3) {
        BarEntry barEntry = (BarEntry) aVar.D(f2, f3);
        if (barEntry == null) {
            return null;
        }
        if (barEntry.j() == null) {
            return cVar;
        }
        i[] iVarArrI = barEntry.i();
        if (iVarArrI.length <= 0) {
            return null;
        }
        int iK = k(iVarArrI, f3);
        b.c.a.a.i.d dVarA = ((b.c.a.a.f.a.a) this.f2203a).a(aVar.a0()).a(cVar.g(), iVarArrI[iK].f2214b);
        c cVar2 = new c(barEntry.f(), barEntry.c(), (float) dVarA.f2247c, (float) dVarA.f2248d, cVar.c(), iK, cVar.b());
        b.c.a.a.i.d.c(dVarA);
        return cVar2;
    }
}
