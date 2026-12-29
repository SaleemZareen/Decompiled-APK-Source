package a.f.b.k;

import java.util.ArrayList;

/* JADX INFO: compiled from: Chain.java */
/* JADX INFO: loaded from: classes.dex */
public class b {
    /* JADX WARN: Code duplicated, block: B:100:0x0177  */
    /* JADX WARN: Code duplicated, block: B:102:0x0198  */
    /* JADX WARN: Code duplicated, block: B:172:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:25:0x0042 A[PHI: r14 r15
      0x0042: PHI (r14v3 boolean) = (r14v1 boolean), (r14v30 boolean) binds: [B:24:0x0040, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]
      0x0042: PHI (r15v3 boolean) = (r15v1 boolean), (r15v37 boolean) binds: [B:24:0x0040, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:26:0x0044 A[PHI: r14 r15
      0x0044: PHI (r14v28 boolean) = (r14v1 boolean), (r14v30 boolean) binds: [B:24:0x0040, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]
      0x0044: PHI (r15v35 boolean) = (r15v1 boolean), (r15v37 boolean) binds: [B:24:0x0040, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:96:0x016e  */
    /* JADX WARN: Code duplicated, block: B:98:0x0171  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r38v0, types: [a.f.b.d] */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28, types: [a.f.b.i] */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [a.f.b.k.e] */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34 */
    static void a(f fVar, a.f.b.d dVar, int i, int i2, c cVar) {
        boolean z;
        boolean z2;
        boolean z3;
        Object obj;
        int i3;
        int i4;
        d dVar2;
        a.f.b.i iVar;
        a.f.b.i iVar2;
        d dVar3;
        a.f.b.i iVar3;
        a.f.b.i iVar4;
        ?? r5;
        a.f.b.i iVar5;
        int size;
        d dVar4;
        int i5;
        e eVar = cVar.f230a;
        e eVar2 = cVar.f232c;
        e eVar3 = cVar.f231b;
        e eVar4 = cVar.f233d;
        e eVar5 = cVar.f234e;
        float f2 = cVar.k;
        e eVar6 = cVar.f235f;
        e eVar7 = cVar.g;
        boolean z4 = fVar.Q[i] == e.b.WRAP_CONTENT;
        if (i == 0) {
            int i6 = eVar5.h0;
            z = i6 == 0;
            z2 = i6 == 1;
            if (i6 == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            int i7 = eVar5.i0;
            z = i7 == 0;
            z2 = i7 == 1;
            if (i7 == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        ?? r7 = eVar;
        boolean z5 = false;
        while (true) {
            obj = null;
            if (z5) {
                break;
            }
            d dVar5 = r7.N[i2];
            int i8 = z3 ? 1 : 4;
            int iE = dVar5.e();
            float f3 = f2;
            e.b bVar = r7.Q[i];
            boolean z6 = z5;
            e.b bVar2 = e.b.MATCH_CONSTRAINT;
            boolean z7 = bVar == bVar2 && r7.p[i] == 0;
            d dVar6 = dVar5.f241f;
            if (dVar6 != null && r7 != eVar) {
                iE += dVar6.e();
            }
            int i9 = iE;
            if (z3 && r7 != eVar && r7 != eVar3) {
                i8 = 8;
            }
            d dVar7 = dVar5.f241f;
            if (dVar7 != null) {
                if (r7 == eVar3) {
                    dVar.h(dVar5.i, dVar7.i, i9, 6);
                } else {
                    dVar.h(dVar5.i, dVar7.i, i9, 8);
                }
                dVar.e(dVar5.i, dVar5.f241f.i, i9, (!z7 || z3) ? i8 : 5);
            } else {
                eVar5 = eVar5;
                eVar = eVar;
            }
            if (z4) {
                if (r7.Q() == 8 || r7.Q[i] != bVar2) {
                    i5 = 0;
                } else {
                    d[] dVarArr = r7.N;
                    i5 = 0;
                    dVar.h(dVarArr[i2 + 1].i, dVarArr[i2].i, 0, 5);
                }
                dVar.h(r7.N[i2].i, fVar.N[i2].i, i5, 8);
            }
            d dVar8 = r7.N[i2 + 1].f241f;
            if (dVar8 != null) {
                e eVar8 = dVar8.f239d;
                d[] dVarArr2 = eVar8.N;
                if (dVarArr2[i2].f241f != null && dVarArr2[i2].f241f.f239d == r7) {
                    obj = eVar8;
                }
            }
            if (obj != null) {
                r7 = obj;
                z5 = z6;
            } else {
                z5 = true;
            }
            z = z;
            f2 = f3;
            z2 = z2;
            eVar5 = eVar5;
            eVar = eVar;
            r7 = r7;
        }
        e eVar9 = eVar5;
        float f4 = f2;
        e eVar10 = eVar;
        boolean z8 = z;
        boolean z9 = z2;
        if (eVar4 != null) {
            int i10 = i2 + 1;
            if (eVar2.N[i10].f241f != null) {
                d dVar9 = eVar4.N[i10];
                if ((eVar4.Q[i] == e.b.MATCH_CONSTRAINT && eVar4.p[i] == 0) && !z3) {
                    d dVar10 = dVar9.f241f;
                    if (dVar10.f239d == fVar) {
                        dVar.e(dVar9.i, dVar10.i, -dVar9.e(), 5);
                    } else if (z3) {
                        dVar4 = dVar9.f241f;
                        if (dVar4.f239d == fVar) {
                            dVar.e(dVar9.i, dVar4.i, -dVar9.e(), 4);
                        }
                    }
                } else if (z3) {
                    dVar4 = dVar9.f241f;
                    if (dVar4.f239d == fVar) {
                        dVar.e(dVar9.i, dVar4.i, -dVar9.e(), 4);
                    }
                }
                dVar.j(dVar9.i, eVar2.N[i10].f241f.i, -dVar9.e(), 6);
            }
        }
        if (z4) {
            int i11 = i2 + 1;
            a.f.b.i iVar6 = fVar.N[i11].i;
            d[] dVarArr3 = eVar2.N;
            dVar.h(iVar6, dVarArr3[i11].i, dVarArr3[i11].e(), 8);
        }
        ArrayList<e> arrayList = cVar.h;
        if (arrayList != null && (size = arrayList.size()) > 1) {
            float f5 = (!cVar.q || cVar.s) ? f4 : cVar.j;
            float f6 = 0.0f;
            e eVar11 = null;
            int i12 = 0;
            float f7 = 0.0f;
            while (i12 < size) {
                e eVar12 = arrayList.get(i12);
                float f8 = eVar12.j0[i];
                if (f8 < f6) {
                    if (cVar.s) {
                        d[] dVarArr4 = eVar12.N;
                        dVar.e(dVarArr4[i2 + 1].i, dVarArr4[i2].i, 0, 4);
                    } else {
                        f8 = 1.0f;
                    }
                    arrayList = arrayList;
                    i12++;
                    arrayList = arrayList;
                    f6 = 0.0f;
                }
                if (f8 == f6) {
                    d[] dVarArr5 = eVar12.N;
                    dVar.e(dVarArr5[i2 + 1].i, dVarArr5[i2].i, 0, 8);
                    arrayList = arrayList;
                } else {
                    if (eVar11 != null) {
                        d[] dVarArr6 = eVar11.N;
                        a.f.b.i iVar7 = dVarArr6[i2].i;
                        int i13 = i2 + 1;
                        a.f.b.i iVar8 = dVarArr6[i13].i;
                        d[] dVarArr7 = eVar12.N;
                        a.f.b.i iVar9 = dVarArr7[i2].i;
                        a.f.b.i iVar10 = dVarArr7[i13].i;
                        a.f.b.b bVarR = dVar.r();
                        bVarR.l(f7, f5, f8, iVar7, iVar8, iVar9, iVar10);
                        dVar.d(bVarR);
                    }
                    eVar11 = eVar12;
                    f7 = f8;
                }
                i12++;
                arrayList = arrayList;
                f6 = 0.0f;
            }
        }
        if (eVar3 != null && (eVar3 == eVar4 || z3)) {
            d dVar11 = eVar10.N[i2];
            int i14 = i2 + 1;
            d dVar12 = eVar2.N[i14];
            d dVar13 = dVar11.f241f;
            a.f.b.i iVar11 = dVar13 != null ? dVar13.i : null;
            d dVar14 = dVar12.f241f;
            a.f.b.i iVar12 = dVar14 != null ? dVar14.i : null;
            d dVar15 = eVar3.N[i2];
            d dVar16 = eVar4.N[i14];
            if (iVar11 != null && iVar12 != null) {
                dVar.c(dVar15.i, iVar11, dVar15.e(), i == 0 ? eVar9.b0 : eVar9.c0, iVar12, dVar16.i, dVar16.e(), 7);
            }
        } else if (!z8 || eVar3 == null) {
            int i15 = 8;
            if (z9 && eVar3 != null) {
                int i16 = cVar.j;
                boolean z10 = i16 > 0 && cVar.i == i16;
                e eVar13 = eVar3;
                e eVar14 = eVar13;
                while (eVar13 != null) {
                    e eVar15 = eVar13.l0[i];
                    while (eVar15 != null && eVar15.Q() == i15) {
                        eVar15 = eVar15.l0[i];
                    }
                    if (eVar13 == eVar3 || eVar13 == eVar4 || eVar15 == null) {
                        eVar14 = eVar14;
                        i4 = 8;
                    } else {
                        e eVar16 = eVar15 == eVar4 ? null : eVar15;
                        d dVar17 = eVar13.N[i2];
                        a.f.b.i iVar13 = dVar17.i;
                        d dVar18 = dVar17.f241f;
                        if (dVar18 != null) {
                            a.f.b.i iVar14 = dVar18.i;
                        }
                        int i17 = i2 + 1;
                        a.f.b.i iVar15 = eVar14.N[i17].i;
                        int iE2 = dVar17.e();
                        int iE3 = eVar13.N[i17].e();
                        if (eVar16 != null) {
                            dVar2 = eVar16.N[i2];
                            iVar = dVar2.i;
                            d dVar19 = dVar2.f241f;
                            iVar2 = dVar19 != null ? dVar19.i : null;
                        } else {
                            dVar2 = eVar4.N[i2];
                            iVar = dVar2 != null ? dVar2.i : null;
                            iVar2 = eVar13.N[i17].i;
                        }
                        if (dVar2 != null) {
                            iE3 += dVar2.e();
                        }
                        int i18 = iE3;
                        if (eVar14 != null) {
                            iE2 += eVar14.N[i17].e();
                        }
                        int i19 = iE2;
                        int i20 = z10 ? 8 : 4;
                        if (iVar13 == null || iVar15 == null || iVar == null || iVar2 == null) {
                            i4 = 8;
                        } else {
                            i4 = 8;
                            dVar.c(iVar13, iVar15, i19, 0.5f, iVar, iVar2, i18, i20);
                        }
                        eVar15 = eVar16;
                    }
                    if (eVar13.Q() == i4) {
                        eVar13 = eVar14;
                    }
                    eVar14 = eVar13;
                    i15 = 8;
                    eVar13 = eVar15;
                }
                d dVar20 = eVar3.N[i2];
                d dVar21 = eVar10.N[i2].f241f;
                int i21 = i2 + 1;
                d dVar22 = eVar4.N[i21];
                d dVar23 = eVar2.N[i21].f241f;
                if (dVar21 == null) {
                    i3 = 5;
                } else if (eVar3 != eVar4) {
                    i3 = 5;
                    dVar.e(dVar20.i, dVar21.i, dVar20.e(), 5);
                } else {
                    i3 = 5;
                    if (dVar23 != null) {
                        dVar.c(dVar20.i, dVar21.i, dVar20.e(), 0.5f, dVar22.i, dVar23.i, dVar22.e(), 5);
                    }
                }
                if (dVar23 != null && eVar3 != eVar4) {
                    dVar.e(dVar22.i, dVar23.i, -dVar22.e(), i3);
                }
            }
        } else {
            int i22 = cVar.j;
            boolean z11 = i22 > 0 && cVar.i == i22;
            e eVar17 = eVar3;
            e eVar18 = eVar17;
            while (eVar17 != null) {
                e eVar19 = eVar17.l0[i];
                while (eVar19 != null && eVar19.Q() == 8) {
                    eVar19 = eVar19.l0[i];
                }
                if (eVar19 != null || eVar17 == eVar4) {
                    d dVar24 = eVar17.N[i2];
                    a.f.b.i iVar16 = dVar24.i;
                    d dVar25 = dVar24.f241f;
                    a.f.b.i iVar17 = dVar25 != null ? dVar25.i : null;
                    if (eVar18 != eVar17) {
                        iVar17 = eVar18.N[i2 + 1].i;
                    } else if (eVar17 == eVar3 && eVar18 == eVar17) {
                        d[] dVarArr8 = eVar10.N;
                        iVar17 = dVarArr8[i2].f241f != null ? dVarArr8[i2].f241f.i : null;
                    }
                    int iE4 = dVar24.e();
                    int i23 = i2 + 1;
                    int iE5 = eVar17.N[i23].e();
                    if (eVar19 != null) {
                        dVar3 = eVar19.N[i2];
                        a.f.b.i iVar18 = dVar3.i;
                        iVar4 = eVar17.N[i23].i;
                        iVar3 = iVar18;
                    } else {
                        dVar3 = eVar2.N[i23].f241f;
                        iVar3 = dVar3 != null ? dVar3.i : null;
                        iVar4 = eVar17.N[i23].i;
                    }
                    if (dVar3 != null) {
                        iE5 += dVar3.e();
                    }
                    if (eVar18 != null) {
                        iE4 += eVar18.N[i23].e();
                    }
                    if (iVar16 != null && iVar17 != null && iVar3 != null && iVar4 != null) {
                        if (eVar17 == eVar3) {
                            iE4 = eVar3.N[i2].e();
                        }
                        dVar.c(iVar16, iVar17, iE4, 0.5f, iVar3, iVar4, eVar17 == eVar4 ? eVar4.N[i23].e() : iE5, z11 ? 8 : 5);
                    }
                }
                if (eVar17.Q() != 8) {
                    eVar18 = eVar17;
                }
                eVar17 = eVar19;
            }
        }
        if ((!z8 && !z9) || eVar3 == null || eVar3 == eVar4) {
            return;
        }
        d[] dVarArr9 = eVar3.N;
        d dVar26 = dVarArr9[i2];
        int i24 = i2 + 1;
        d dVar27 = eVar4.N[i24];
        d dVar28 = dVar26.f241f;
        a.f.b.i iVar19 = dVar28 != null ? dVar28.i : null;
        d dVar29 = dVar27.f241f;
        if (dVar29 != null) {
            iVar5 = dVar29.i;
        } else {
            r5 = 0;
        }
        if (eVar2 != eVar4) {
            d dVar30 = eVar2.N[i24].f241f;
            if (dVar30 != null) {
                r5 = iVar5;
                obj = dVar30.i;
            }
            r5 = iVar5;
            r5 = obj;
        }
        if (eVar3 == eVar4) {
            dVar26 = dVarArr9[i2];
            dVar27 = dVarArr9[i24];
        }
        if (iVar19 == null || r5 == 0) {
            return;
        }
        int iE6 = dVar26.e();
        if (eVar4 != null) {
            eVar2 = eVar4;
        }
        dVar.c(dVar26.i, iVar19, iE6, 0.5f, r5, dVar27.i, eVar2.N[i24].e(), 5);
    }

    public static void b(f fVar, a.f.b.d dVar, ArrayList<e> arrayList, int i) {
        c[] cVarArr;
        int i2;
        int i3;
        if (i == 0) {
            i2 = fVar.y0;
            cVarArr = fVar.B0;
            i3 = 0;
        } else {
            int i4 = fVar.z0;
            cVarArr = fVar.A0;
            i2 = i4;
            i3 = 2;
        }
        for (int i5 = 0; i5 < i2; i5++) {
            c cVar = cVarArr[i5];
            cVar.a();
            if (arrayList == null || (arrayList != null && arrayList.contains(cVar.f230a))) {
                a(fVar, dVar, i, i3, cVar);
            }
        }
    }
}
