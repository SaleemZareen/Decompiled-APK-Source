package f;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: Options.java */
/* JADX INFO: loaded from: classes2.dex */
public final class m extends AbstractList<f> implements RandomAccess {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final f[] f11601f;
    final int[] g;

    private m(f[] fVarArr, int[] iArr) {
        this.f11601f = fVarArr;
        this.g = iArr;
    }

    private static void b(long j, c cVar, int i, List<f> list, int i2, int i3, List<Integer> list2) {
        int i4;
        int i5;
        int i6 = i2;
        if (i6 >= i3) {
            throw new AssertionError();
        }
        for (int i7 = i6; i7 < i3; i7++) {
            if (list.get(i7).O() < i) {
                throw new AssertionError();
            }
        }
        f fVar = list.get(i2);
        f fVar2 = list.get(i3 - 1);
        int iIntValue = -1;
        if (i == fVar.O()) {
            iIntValue = list2.get(i6).intValue();
            i6++;
            fVar = list.get(i6);
        }
        int i8 = i6;
        if (fVar.u(i) == fVar2.u(i)) {
            int i9 = 0;
            int iMin = Math.min(fVar.O(), fVar2.O());
            for (int i10 = i; i10 < iMin && fVar.u(i10) == fVar2.u(i10); i10++) {
                i9++;
            }
            long jD = 1 + j + ((long) d(cVar)) + 2 + ((long) i9);
            cVar.k0(-i9);
            cVar.k0(iIntValue);
            int i11 = i;
            while (true) {
                i4 = i + i9;
                if (i11 >= i4) {
                    break;
                }
                cVar.k0(fVar.u(i11) & 255);
                i11++;
            }
            if (i8 + 1 == i3) {
                if (i4 != list.get(i8).O()) {
                    throw new AssertionError();
                }
                cVar.k0(list2.get(i8).intValue());
                return;
            } else {
                c cVar2 = new c();
                cVar.k0((int) ((((long) d(cVar2)) + jD) * (-1)));
                b(jD, cVar2, i4, list, i8, i3, list2);
                cVar.C(cVar2, cVar2.P());
                return;
            }
        }
        int i12 = 1;
        for (int i13 = i8 + 1; i13 < i3; i13++) {
            if (list.get(i13 - 1).u(i) != list.get(i13).u(i)) {
                i12++;
            }
        }
        long jD2 = j + ((long) d(cVar)) + 2 + ((long) (i12 * 2));
        cVar.k0(i12);
        cVar.k0(iIntValue);
        for (int i14 = i8; i14 < i3; i14++) {
            byte bU = list.get(i14).u(i);
            if (i14 == i8 || bU != list.get(i14 - 1).u(i)) {
                cVar.k0(bU & 255);
            }
        }
        c cVar3 = new c();
        int i15 = i8;
        while (i15 < i3) {
            byte bU2 = list.get(i15).u(i);
            int i16 = i15 + 1;
            int i17 = i16;
            while (true) {
                if (i17 >= i3) {
                    i5 = i3;
                    break;
                } else {
                    if (bU2 != list.get(i17).u(i)) {
                        i5 = i17;
                        break;
                    }
                    i17++;
                }
            }
            if (i16 == i5 && i + 1 == list.get(i15).O()) {
                cVar.k0(list2.get(i15).intValue());
            } else {
                cVar.k0((int) ((((long) d(cVar3)) + jD2) * (-1)));
                b(jD2, cVar3, i + 1, list, i15, i5, list2);
            }
            cVar3 = cVar3;
            i15 = i5;
        }
        c cVar4 = cVar3;
        cVar.C(cVar4, cVar4.P());
    }

    private static int d(c cVar) {
        return (int) (cVar.P() / 4);
    }

    public static m e(f... fVarArr) {
        if (fVarArr.length == 0) {
            return new m(new f[0], new int[]{0, -1});
        }
        ArrayList arrayList = new ArrayList(Arrays.asList(fVarArr));
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            arrayList2.add(-1);
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            arrayList2.set(Collections.binarySearch(arrayList, fVarArr[i2]), Integer.valueOf(i2));
        }
        if (((f) arrayList.get(0)).O() == 0) {
            throw new IllegalArgumentException("the empty byte string is not a supported option");
        }
        int i3 = 0;
        while (i3 < arrayList.size()) {
            f fVar = (f) arrayList.get(i3);
            int i4 = i3 + 1;
            int i5 = i4;
            while (i5 < arrayList.size()) {
                f fVar2 = (f) arrayList.get(i5);
                if (!fVar2.P(fVar)) {
                    break;
                }
                if (fVar2.O() == fVar.O()) {
                    throw new IllegalArgumentException("duplicate option: " + fVar2);
                }
                if (((Integer) arrayList2.get(i5)).intValue() > ((Integer) arrayList2.get(i3)).intValue()) {
                    arrayList.remove(i5);
                    arrayList2.remove(i5);
                } else {
                    i5++;
                }
            }
            i3 = i4;
        }
        c cVar = new c();
        b(0L, cVar, 0, arrayList, 0, arrayList.size(), arrayList2);
        int iD = d(cVar);
        int[] iArr = new int[iD];
        for (int i6 = 0; i6 < iD; i6++) {
            iArr[i6] = cVar.readInt();
        }
        if (cVar.x0()) {
            return new m((f[]) fVarArr.clone(), iArr);
        }
        throw new AssertionError();
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public f get(int i) {
        return this.f11601f[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f11601f.length;
    }
}
