package b.c.a.a.h;

import com.github.mikephil.charting.data.Entry;

/* JADX INFO: compiled from: BarLineScatterCandleBubbleRenderer.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class c extends d {
    public c(b.c.a.a.a.a aVar, b.c.a.a.i.j jVar) {
        super(aVar, jVar);
    }

    protected boolean i(Entry entry, b.c.a.a.f.b.b bVar) {
        if (entry == null) {
            return false;
        }
        return entry != null && ((float) bVar.v(entry)) < ((float) bVar.e0()) * this.f2225b.a();
    }

    protected boolean j(b.c.a.a.f.b.d dVar) {
        return dVar.isVisible() && (dVar.V() || dVar.H());
    }
}
