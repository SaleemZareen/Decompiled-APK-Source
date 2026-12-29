package jxl.write.biff;

import jxl.write.WriteException;

/* JADX INFO: compiled from: CellXFRecord.java */
/* JADX INFO: loaded from: classes2.dex */
public class k extends jxl.biff.n0 {
    protected k(jxl.biff.x xVar, jxl.biff.t tVar) {
        super(xVar, tVar);
        S(jxl.biff.n0.M, 0);
    }

    public void V(jxl.k.b bVar, jxl.k.c cVar, jxl.k.e eVar) throws WriteException {
        if (a()) {
            throw new JxlWriteException(JxlWriteException.f11986f);
        }
        if (bVar == jxl.k.b.f11948b) {
            super.Q(jxl.k.b.f11951e, cVar, eVar);
            super.Q(jxl.k.b.f11952f, cVar, eVar);
            super.Q(jxl.k.b.f11949c, cVar, eVar);
            super.Q(jxl.k.b.f11950d, cVar, eVar);
            return;
        }
        if (bVar != jxl.k.b.f11947a) {
            super.Q(bVar, cVar, eVar);
            return;
        }
        jxl.k.b bVar2 = jxl.k.b.f11951e;
        jxl.k.c cVar2 = jxl.k.c.f11954d;
        jxl.k.e eVar2 = jxl.k.e.f11959d;
        super.Q(bVar2, cVar2, eVar2);
        super.Q(jxl.k.b.f11952f, cVar2, eVar2);
        super.Q(jxl.k.b.f11949c, cVar2, eVar2);
        super.Q(jxl.k.b.f11950d, cVar2, eVar2);
    }

    k(jxl.biff.n0 n0Var) {
        super(n0Var);
        S(jxl.biff.n0.M, 0);
    }
}
