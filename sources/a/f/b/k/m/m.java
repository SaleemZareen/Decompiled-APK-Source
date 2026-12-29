package a.f.b.k.m;

import java.util.ArrayList;

/* JADX INFO: compiled from: RunGroup.java */
/* JADX INFO: loaded from: classes.dex */
class m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f279d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    p f281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ArrayList<p> f282c = new ArrayList<>();

    public m(p pVar, int i) {
        this.f281b = null;
        f279d++;
        this.f281b = pVar;
    }

    private long c(f fVar, long j) {
        p pVar = fVar.f273d;
        if (pVar instanceof k) {
            return j;
        }
        int size = fVar.k.size();
        long jMin = j;
        for (int i = 0; i < size; i++) {
            d dVar = fVar.k.get(i);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f273d != pVar) {
                    jMin = Math.min(jMin, c(fVar2, ((long) fVar2.f275f) + j));
                }
            }
        }
        if (fVar != pVar.i) {
            return jMin;
        }
        long j2 = j - pVar.j();
        return Math.min(Math.min(jMin, c(pVar.h, j2)), j2 - ((long) pVar.h.f275f));
    }

    private long d(f fVar, long j) {
        p pVar = fVar.f273d;
        if (pVar instanceof k) {
            return j;
        }
        int size = fVar.k.size();
        long jMax = j;
        for (int i = 0; i < size; i++) {
            d dVar = fVar.k.get(i);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f273d != pVar) {
                    jMax = Math.max(jMax, d(fVar2, ((long) fVar2.f275f) + j));
                }
            }
        }
        if (fVar != pVar.h) {
            return jMax;
        }
        long j2 = j + pVar.j();
        return Math.max(Math.max(jMax, d(pVar.i, j2)), j2 - ((long) pVar.i.f275f));
    }

    public void a(p pVar) {
        this.f282c.add(pVar);
    }

    public long b(a.f.b.k.f fVar, int i) {
        long j;
        int i2;
        p pVar = this.f281b;
        if (pVar instanceof c) {
            if (((c) pVar).f295f != i) {
                return 0L;
            }
        } else if (i == 0) {
            if (!(pVar instanceof l)) {
                return 0L;
            }
        } else if (!(pVar instanceof n)) {
            return 0L;
        }
        f fVar2 = (i == 0 ? fVar.f247d : fVar.f248e).h;
        f fVar3 = (i == 0 ? fVar.f247d : fVar.f248e).i;
        boolean zContains = pVar.h.l.contains(fVar2);
        boolean zContains2 = this.f281b.i.l.contains(fVar3);
        long j2 = this.f281b.j();
        if (zContains && zContains2) {
            long jD = d(this.f281b.h, 0L);
            long jC = c(this.f281b.i, 0L);
            long j3 = jD - j2;
            p pVar2 = this.f281b;
            int i3 = pVar2.i.f275f;
            if (j3 >= (-i3)) {
                j3 += (long) i3;
            }
            int i4 = pVar2.h.f275f;
            long j4 = ((-jC) - j2) - ((long) i4);
            if (j4 >= i4) {
                j4 -= (long) i4;
            }
            float fO = pVar2.f291b.o(i);
            float f2 = fO > 0.0f ? (long) ((j4 / fO) + (j3 / (1.0f - fO))) : 0L;
            long j5 = ((long) ((f2 * fO) + 0.5f)) + j2 + ((long) ((f2 * (1.0f - fO)) + 0.5f));
            p pVar3 = this.f281b;
            j = ((long) pVar3.h.f275f) + j5;
            i2 = pVar3.i.f275f;
        } else {
            if (zContains) {
                f fVar4 = this.f281b.h;
                return Math.max(d(fVar4, fVar4.f275f), ((long) this.f281b.h.f275f) + j2);
            }
            if (zContains2) {
                f fVar5 = this.f281b.i;
                return Math.max(-c(fVar5, fVar5.f275f), ((long) (-this.f281b.i.f275f)) + j2);
            }
            p pVar4 = this.f281b;
            j = ((long) pVar4.h.f275f) + pVar4.j();
            i2 = this.f281b.i.f275f;
        }
        return j - ((long) i2);
    }
}
