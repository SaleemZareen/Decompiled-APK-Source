package b.c.a.a.e;

import b.c.a.a.f.a.b;
import com.github.mikephil.charting.data.Entry;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ChartHighlighter.java */
/* JADX INFO: loaded from: classes.dex */
public class b<T extends b.c.a.a.f.a.b> implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected T f2203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected List<c> f2204b = new ArrayList();

    public b(T t) {
        this.f2203a = t;
    }

    @Override // b.c.a.a.e.e
    public c a(float f2, float f3) {
        b.c.a.a.i.d dVarJ = j(f2, f3);
        float f4 = (float) dVarJ.f2247c;
        b.c.a.a.i.d.c(dVarJ);
        return f(f4, f2, f3);
    }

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
            b.c.a.a.i.d dVarA = this.f2203a.a(dVar.a0()).a(entry.f(), entry.c());
            arrayList.add(new c(entry.f(), entry.c(), (float) dVarA.f2247c, (float) dVarA.f2248d, i, dVar.a0()));
        }
        return arrayList;
    }

    public c c(List<c> list, float f2, float f3, b.c.a.a.c.i.a aVar, float f4) {
        c cVar = null;
        for (int i = 0; i < list.size(); i++) {
            c cVar2 = list.get(i);
            if (aVar == null || cVar2.b() == aVar) {
                float fE = e(f2, f3, cVar2.h(), cVar2.j());
                if (fE < f4) {
                    cVar = cVar2;
                    f4 = fE;
                }
            }
        }
        return cVar;
    }

    protected com.github.mikephil.charting.data.c d() {
        return this.f2203a.getData();
    }

    protected float e(float f2, float f3, float f4, float f5) {
        return (float) Math.hypot(f2 - f4, f3 - f5);
    }

    protected c f(float f2, float f3, float f4) {
        List<c> listH = h(f2, f3, f4);
        if (listH.isEmpty()) {
            return null;
        }
        b.c.a.a.c.i.a aVar = b.c.a.a.c.i.a.LEFT;
        float fI = i(listH, f4, aVar);
        b.c.a.a.c.i.a aVar2 = b.c.a.a.c.i.a.RIGHT;
        return c(listH, f3, f4, fI < i(listH, f4, aVar2) ? aVar : aVar2, this.f2203a.getMaxHighlightDistance());
    }

    protected float g(c cVar) {
        return cVar.j();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [b.c.a.a.f.b.d] */
    protected List<c> h(float f2, float f3, float f4) {
        this.f2204b.clear();
        com.github.mikephil.charting.data.c cVarD = d();
        if (cVarD == null) {
            return this.f2204b;
        }
        int iF = cVarD.f();
        for (int i = 0; i < iF; i++) {
            ?? E = cVarD.e(i);
            if (E.i0()) {
                this.f2204b.addAll(b(E, i, f2, com.github.mikephil.charting.data.h.a.CLOSEST));
            }
        }
        return this.f2204b;
    }

    protected float i(List<c> list, float f2, b.c.a.a.c.i.a aVar) {
        float f3 = Float.MAX_VALUE;
        for (int i = 0; i < list.size(); i++) {
            c cVar = list.get(i);
            if (cVar.b() == aVar) {
                float fAbs = Math.abs(g(cVar) - f2);
                if (fAbs < f3) {
                    f3 = fAbs;
                }
            }
        }
        return f3;
    }

    protected b.c.a.a.i.d j(float f2, float f3) {
        return this.f2203a.a(b.c.a.a.c.i.a.LEFT).b(f2, f3);
    }
}
