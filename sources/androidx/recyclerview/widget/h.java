package androidx.recyclerview.widget;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: DiffUtil.java */
/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Comparator<g> f1980a = new a();

    /* JADX INFO: compiled from: DiffUtil.java */
    static class a implements Comparator<g> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(g gVar, g gVar2) {
            int i = gVar.f1994a - gVar2.f1994a;
            return i == 0 ? gVar.f1995b - gVar2.f1995b : i;
        }
    }

    /* JADX INFO: compiled from: DiffUtil.java */
    public static abstract class b {
        public abstract boolean a(int i, int i2);

        public abstract boolean b(int i, int i2);

        public abstract Object c(int i, int i2);

        public abstract int d();

        public abstract int e();
    }

    /* JADX INFO: compiled from: DiffUtil.java */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<g> f1981a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f1982b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f1983c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final b f1984d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f1985e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f1986f;
        private final boolean g;

        c(b bVar, List<g> list, int[] iArr, int[] iArr2, boolean z) {
            this.f1981a = list;
            this.f1982b = iArr;
            this.f1983c = iArr2;
            Arrays.fill(iArr, 0);
            Arrays.fill(iArr2, 0);
            this.f1984d = bVar;
            this.f1985e = bVar.e();
            this.f1986f = bVar.d();
            this.g = z;
            a();
            g();
        }

        private void a() {
            g gVar = this.f1981a.isEmpty() ? null : this.f1981a.get(0);
            if (gVar != null && gVar.f1994a == 0 && gVar.f1995b == 0) {
                return;
            }
            g gVar2 = new g();
            gVar2.f1994a = 0;
            gVar2.f1995b = 0;
            gVar2.f1997d = false;
            gVar2.f1996c = 0;
            gVar2.f1998e = false;
            this.f1981a.add(0, gVar2);
        }

        private void b(List<e> list, n nVar, int i, int i2, int i3) {
            if (!this.g) {
                nVar.c(i, i2);
                return;
            }
            for (int i4 = i2 - 1; i4 >= 0; i4--) {
                int[] iArr = this.f1983c;
                int i5 = i3 + i4;
                int i6 = iArr[i5] & 31;
                if (i6 == 0) {
                    nVar.c(i, 1);
                    Iterator<e> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().f1988b++;
                    }
                } else if (i6 == 4 || i6 == 8) {
                    int i7 = iArr[i5] >> 5;
                    nVar.b(i(list, i7, true).f1988b, i);
                    if (i6 == 4) {
                        nVar.d(i, 1, this.f1984d.c(i7, i5));
                    }
                } else {
                    if (i6 != 16) {
                        throw new IllegalStateException("unknown flag for pos " + i5 + " " + Long.toBinaryString(i6));
                    }
                    list.add(new e(i5, i, false));
                }
            }
        }

        private void c(List<e> list, n nVar, int i, int i2, int i3) {
            if (!this.g) {
                nVar.a(i, i2);
                return;
            }
            for (int i4 = i2 - 1; i4 >= 0; i4--) {
                int[] iArr = this.f1982b;
                int i5 = i3 + i4;
                int i6 = iArr[i5] & 31;
                if (i6 == 0) {
                    nVar.a(i + i4, 1);
                    Iterator<e> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().f1988b--;
                    }
                } else if (i6 == 4 || i6 == 8) {
                    int i7 = iArr[i5] >> 5;
                    e eVarI = i(list, i7, false);
                    nVar.b(i + i4, eVarI.f1988b - 1);
                    if (i6 == 4) {
                        nVar.d(eVarI.f1988b - 1, 1, this.f1984d.c(i5, i7));
                    }
                } else {
                    if (i6 != 16) {
                        throw new IllegalStateException("unknown flag for pos " + i5 + " " + Long.toBinaryString(i6));
                    }
                    list.add(new e(i5, i + i4, true));
                }
            }
        }

        private void e(int i, int i2, int i3) {
            if (this.f1982b[i - 1] != 0) {
                return;
            }
            f(i, i2, i3, false);
        }

        private boolean f(int i, int i2, int i3, boolean z) {
            int i4;
            int i5;
            int i6;
            if (z) {
                i2--;
                i5 = i;
                i4 = i2;
            } else {
                i4 = i - 1;
                i5 = i4;
            }
            while (i3 >= 0) {
                g gVar = this.f1981a.get(i3);
                int i7 = gVar.f1994a;
                int i8 = gVar.f1996c;
                int i9 = i7 + i8;
                int i10 = gVar.f1995b + i8;
                if (z) {
                    for (int i11 = i5 - 1; i11 >= i9; i11--) {
                        if (this.f1984d.b(i11, i4)) {
                            i6 = this.f1984d.a(i11, i4) ? 8 : 4;
                            this.f1983c[i4] = (i11 << 5) | 16;
                            this.f1982b[i11] = (i4 << 5) | i6;
                            return true;
                        }
                    }
                } else {
                    for (int i12 = i2 - 1; i12 >= i10; i12--) {
                        if (this.f1984d.b(i4, i12)) {
                            i6 = this.f1984d.a(i4, i12) ? 8 : 4;
                            int i13 = i - 1;
                            this.f1982b[i13] = (i12 << 5) | 16;
                            this.f1983c[i12] = (i13 << 5) | i6;
                            return true;
                        }
                    }
                }
                i5 = gVar.f1994a;
                i2 = gVar.f1995b;
                i3--;
            }
            return false;
        }

        private void g() {
            int i = this.f1985e;
            int i2 = this.f1986f;
            for (int size = this.f1981a.size() - 1; size >= 0; size--) {
                g gVar = this.f1981a.get(size);
                int i3 = gVar.f1994a;
                int i4 = gVar.f1996c;
                int i5 = i3 + i4;
                int i6 = gVar.f1995b + i4;
                if (this.g) {
                    while (i > i5) {
                        e(i, i2, size);
                        i--;
                    }
                    while (i2 > i6) {
                        h(i, i2, size);
                        i2--;
                    }
                }
                for (int i7 = 0; i7 < gVar.f1996c; i7++) {
                    int i8 = gVar.f1994a + i7;
                    int i9 = gVar.f1995b + i7;
                    int i10 = this.f1984d.a(i8, i9) ? 1 : 2;
                    this.f1982b[i8] = (i9 << 5) | i10;
                    this.f1983c[i9] = (i8 << 5) | i10;
                }
                i = gVar.f1994a;
                i2 = gVar.f1995b;
            }
        }

        private void h(int i, int i2, int i3) {
            if (this.f1983c[i2 - 1] != 0) {
                return;
            }
            f(i, i2, i3, true);
        }

        private static e i(List<e> list, int i, boolean z) {
            int size = list.size() - 1;
            while (size >= 0) {
                e eVar = list.get(size);
                if (eVar.f1987a == i && eVar.f1989c == z) {
                    list.remove(size);
                    while (size < list.size()) {
                        list.get(size).f1988b += z ? 1 : -1;
                        size++;
                    }
                    return eVar;
                }
                size--;
            }
            return null;
        }

        public void d(n nVar) {
            androidx.recyclerview.widget.e eVar = nVar instanceof androidx.recyclerview.widget.e ? (androidx.recyclerview.widget.e) nVar : new androidx.recyclerview.widget.e(nVar);
            List<e> arrayList = new ArrayList<>();
            int i = this.f1985e;
            int i2 = this.f1986f;
            for (int size = this.f1981a.size() - 1; size >= 0; size--) {
                g gVar = this.f1981a.get(size);
                int i3 = gVar.f1996c;
                int i4 = gVar.f1994a + i3;
                int i5 = gVar.f1995b + i3;
                if (i4 < i) {
                    c(arrayList, eVar, i4, i - i4, i4);
                }
                if (i5 < i2) {
                    b(arrayList, eVar, i4, i2 - i5, i5);
                }
                for (int i6 = i3 - 1; i6 >= 0; i6--) {
                    int[] iArr = this.f1982b;
                    int i7 = gVar.f1994a;
                    if ((iArr[i7 + i6] & 31) == 2) {
                        eVar.d(i7 + i6, 1, this.f1984d.c(i7 + i6, gVar.f1995b + i6));
                    }
                }
                i = gVar.f1994a;
                i2 = gVar.f1995b;
            }
            eVar.e();
        }
    }

    /* JADX INFO: compiled from: DiffUtil.java */
    public static abstract class d<T> {
        public abstract boolean areContentsTheSame(T t, T t2);

        public abstract boolean areItemsTheSame(T t, T t2);

        public Object getChangePayload(T t, T t2) {
            return null;
        }
    }

    /* JADX INFO: compiled from: DiffUtil.java */
    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1987a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f1988b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f1989c;

        public e(int i, int i2, boolean z) {
            this.f1987a = i;
            this.f1988b = i2;
            this.f1989c = z;
        }
    }

    /* JADX INFO: compiled from: DiffUtil.java */
    static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1990a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f1991b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f1992c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f1993d;

        public f() {
        }

        public f(int i, int i2, int i3, int i4) {
            this.f1990a = i;
            this.f1991b = i2;
            this.f1992c = i3;
            this.f1993d = i4;
        }
    }

    /* JADX INFO: compiled from: DiffUtil.java */
    static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1994a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f1995b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f1996c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f1997d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f1998e;

        g() {
        }
    }

    public static c a(b bVar) {
        return b(bVar, true);
    }

    public static c b(b bVar, boolean z) {
        int iE = bVar.e();
        int iD = bVar.d();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new f(0, iE, 0, iD));
        int iAbs = iE + iD + Math.abs(iE - iD);
        int i = iAbs * 2;
        int[] iArr = new int[i];
        int[] iArr2 = new int[i];
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            f fVar = (f) arrayList2.remove(arrayList2.size() - 1);
            g gVarC = c(bVar, fVar.f1990a, fVar.f1991b, fVar.f1992c, fVar.f1993d, iArr, iArr2, iAbs);
            if (gVarC != null) {
                if (gVarC.f1996c > 0) {
                    arrayList.add(gVarC);
                }
                gVarC.f1994a += fVar.f1990a;
                gVarC.f1995b += fVar.f1992c;
                f fVar2 = arrayList3.isEmpty() ? new f() : (f) arrayList3.remove(arrayList3.size() - 1);
                fVar2.f1990a = fVar.f1990a;
                fVar2.f1992c = fVar.f1992c;
                if (gVarC.f1998e) {
                    fVar2.f1991b = gVarC.f1994a;
                    fVar2.f1993d = gVarC.f1995b;
                } else if (gVarC.f1997d) {
                    fVar2.f1991b = gVarC.f1994a - 1;
                    fVar2.f1993d = gVarC.f1995b;
                } else {
                    fVar2.f1991b = gVarC.f1994a;
                    fVar2.f1993d = gVarC.f1995b - 1;
                }
                arrayList2.add(fVar2);
                if (!gVarC.f1998e) {
                    int i2 = gVarC.f1994a;
                    int i3 = gVarC.f1996c;
                    fVar.f1990a = i2 + i3;
                    fVar.f1992c = gVarC.f1995b + i3;
                } else if (gVarC.f1997d) {
                    int i4 = gVarC.f1994a;
                    int i5 = gVarC.f1996c;
                    fVar.f1990a = i4 + i5 + 1;
                    fVar.f1992c = gVarC.f1995b + i5;
                } else {
                    int i6 = gVarC.f1994a;
                    int i7 = gVarC.f1996c;
                    fVar.f1990a = i6 + i7;
                    fVar.f1992c = gVarC.f1995b + i7 + 1;
                }
                arrayList2.add(fVar);
            } else {
                arrayList3.add(fVar);
            }
        }
        Collections.sort(arrayList, f1980a);
        return new c(bVar, arrayList, iArr, iArr2, z);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004d  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:52:0x00cd
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    private static androidx.recyclerview.widget.h.g c(androidx.recyclerview.widget.h.b r19, int r20, int r21, int r22, int r23, int[] r24, int[] r25, int r26) {
        /*
            Method dump skipped, instruction units count: 305
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.h.c(androidx.recyclerview.widget.h$b, int, int, int, int, int[], int[], int):androidx.recyclerview.widget.h$g");
    }
}
