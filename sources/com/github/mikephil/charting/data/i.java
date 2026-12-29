package com.github.mikephil.charting.data;

/* JADX INFO: compiled from: PieData.java */
/* JADX INFO: loaded from: classes.dex */
public class i extends g<b.c.a.a.f.b.g> {
    @Override // com.github.mikephil.charting.data.g
    public Entry i(b.c.a.a.e.c cVar) {
        return w().l0((int) cVar.g());
    }

    public b.c.a.a.f.b.g w() {
        return (b.c.a.a.f.b.g) this.i.get(0);
    }

    @Override // com.github.mikephil.charting.data.g
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public b.c.a.a.f.b.g e(int i) {
        if (i == 0) {
            return w();
        }
        return null;
    }

    public float y() {
        float fC = 0.0f;
        for (int i = 0; i < w().e0(); i++) {
            fC += w().l0(i).c();
        }
        return fC;
    }
}
