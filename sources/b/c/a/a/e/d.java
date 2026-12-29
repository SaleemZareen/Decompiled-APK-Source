package b.c.a.a.e;

import com.github.mikephil.charting.data.Entry;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: HorizontalBarHighlighter.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends a {
    public d(b.c.a.a.f.a.a aVar) {
        super(aVar);
    }

    @Override // b.c.a.a.e.a, b.c.a.a.e.b, b.c.a.a.e.e
    public c a(float f2, float f3) {
        com.github.mikephil.charting.data.a barData = ((b.c.a.a.f.a.a) this.f2203a).getBarData();
        b.c.a.a.i.d dVarJ = j(f3, f2);
        c cVarF = f((float) dVarJ.f2248d, f3, f2);
        if (cVarF == null) {
            return null;
        }
        b.c.a.a.f.b.a aVar = (b.c.a.a.f.b.a) barData.e(cVarF.c());
        if (aVar.U()) {
            return l(cVarF, aVar, (float) dVarJ.f2248d, (float) dVarJ.f2247c);
        }
        b.c.a.a.i.d.c(dVarJ);
        return cVarF;
    }

    @Override // b.c.a.a.e.b
    protected List<c> b(b.c.a.a.f.b.d dVar, int i, float f2, com.github.mikephil.charting.data.h.a aVar) {
        Entry entryO;
        ArrayList arrayList = new ArrayList();
        List<Entry> listJ = dVar.J(f2);
        if (listJ.size() == 0 && (entryO = dVar.o(f2, Float.NaN, aVar)) != null) {
            listJ = dVar.J(entryO.f());
        }
        if (listJ.size() == 0) {
            return arrayList;
        }
        for (Entry entry : listJ) {
            b.c.a.a.i.d dVarA = ((b.c.a.a.f.a.a) this.f2203a).a(dVar.a0()).a(entry.c(), entry.f());
            arrayList.add(new c(entry.f(), entry.c(), (float) dVarA.f2247c, (float) dVarA.f2248d, i, dVar.a0()));
        }
        return arrayList;
    }

    @Override // b.c.a.a.e.a, b.c.a.a.e.b
    protected float e(float f2, float f3, float f4, float f5) {
        return Math.abs(f3 - f5);
    }
}
