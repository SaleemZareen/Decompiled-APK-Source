package com.google.protobuf;

import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: CodedOutputStreamWriter.java */
/* JADX INFO: loaded from: classes.dex */
final class k implements s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CodedOutputStream f9809a;

    /* JADX INFO: compiled from: CodedOutputStreamWriter.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9810a;

        static {
            int[] iArr = new int[r1.b.values().length];
            f9810a = iArr;
            try {
                iArr[r1.b.o.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9810a[r1.b.n.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9810a[r1.b.l.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9810a[r1.b.v.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9810a[r1.b.x.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9810a[r1.b.t.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f9810a[r1.b.m.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f9810a[r1.b.j.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f9810a[r1.b.w.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f9810a[r1.b.y.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f9810a[r1.b.k.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f9810a[r1.b.p.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private k(CodedOutputStream codedOutputStream) {
        z.b(codedOutputStream, "output");
        CodedOutputStream codedOutputStream2 = codedOutputStream;
        this.f9809a = codedOutputStream2;
        codedOutputStream2.f9734a = this;
    }

    public static k P(CodedOutputStream codedOutputStream) {
        k kVar = codedOutputStream.f9734a;
        return kVar != null ? kVar : new k(codedOutputStream);
    }

    private <V> void Q(int i, boolean z, V v, j0.a<Boolean, V> aVar) throws IOException {
        this.f9809a.T0(i, 2);
        this.f9809a.V0(j0.b(aVar, Boolean.valueOf(z), v));
        j0.e(this.f9809a, aVar, Boolean.valueOf(z), v);
    }

    private <V> void R(int i, j0.a<Integer, V> aVar, Map<Integer, V> map) throws IOException {
        int size = map.size();
        int[] iArr = new int[size];
        Iterator<Integer> it = map.keySet().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            iArr[i2] = it.next().intValue();
            i2++;
        }
        Arrays.sort(iArr);
        for (int i3 = 0; i3 < size; i3++) {
            int i4 = iArr[i3];
            V v = map.get(Integer.valueOf(i4));
            this.f9809a.T0(i, 2);
            this.f9809a.V0(j0.b(aVar, Integer.valueOf(i4), v));
            j0.e(this.f9809a, aVar, Integer.valueOf(i4), v);
        }
    }

    private <V> void S(int i, j0.a<Long, V> aVar, Map<Long, V> map) throws IOException {
        int size = map.size();
        long[] jArr = new long[size];
        Iterator<Long> it = map.keySet().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            jArr[i2] = it.next().longValue();
            i2++;
        }
        Arrays.sort(jArr);
        for (int i3 = 0; i3 < size; i3++) {
            long j = jArr[i3];
            V v = map.get(Long.valueOf(j));
            this.f9809a.T0(i, 2);
            this.f9809a.V0(j0.b(aVar, Long.valueOf(j), v));
            j0.e(this.f9809a, aVar, Long.valueOf(j), v);
        }
    }

    private <K, V> void T(int i, j0.a<K, V> aVar, Map<K, V> map) throws IOException {
        switch (a.f9810a[aVar.f9800a.ordinal()]) {
            case 1:
                V v = map.get(Boolean.FALSE);
                if (v != null) {
                    Q(i, false, v, aVar);
                }
                V v2 = map.get(Boolean.TRUE);
                if (v2 != null) {
                    Q(i, true, v2, aVar);
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                R(i, aVar, map);
                return;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                S(i, aVar, map);
                return;
            case 12:
                U(i, aVar, map);
                return;
            default:
                throw new IllegalArgumentException("does not support key type: " + aVar.f9800a);
        }
    }

    private <V> void U(int i, j0.a<String, V> aVar, Map<String, V> map) throws IOException {
        int size = map.size();
        String[] strArr = new String[size];
        Iterator<String> it = map.keySet().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            strArr[i2] = it.next();
            i2++;
        }
        Arrays.sort(strArr);
        for (int i3 = 0; i3 < size; i3++) {
            String str = strArr[i3];
            V v = map.get(str);
            this.f9809a.T0(i, 2);
            this.f9809a.V0(j0.b(aVar, str, v));
            j0.e(this.f9809a, aVar, str, v);
        }
    }

    private void V(int i, Object obj) throws IOException {
        if (obj instanceof String) {
            this.f9809a.R0(i, (String) obj);
        } else {
            this.f9809a.l0(i, (h) obj);
        }
    }

    @Override // com.google.protobuf.s1
    public void A(int i, long j) throws IOException {
        this.f9809a.t0(i, j);
    }

    @Override // com.google.protobuf.s1
    public s1.a B() {
        return s1.a.ASCENDING;
    }

    @Override // com.google.protobuf.s1
    public void C(int i, long j) throws IOException {
        this.f9809a.P0(i, j);
    }

    @Override // com.google.protobuf.s1
    public void D(int i, float f2) throws IOException {
        this.f9809a.v0(i, f2);
    }

    @Override // com.google.protobuf.s1
    public void E(int i, List<String> list) throws IOException {
        int i2 = 0;
        if (!(list instanceof f0)) {
            while (i2 < list.size()) {
                this.f9809a.R0(i, list.get(i2));
                i2++;
            }
        } else {
            f0 f0Var = (f0) list;
            while (i2 < list.size()) {
                V(i, f0Var.v(i2));
                i2++;
            }
        }
    }

    @Override // com.google.protobuf.s1
    public void F(int i) throws IOException {
        this.f9809a.T0(i, 4);
    }

    @Override // com.google.protobuf.s1
    public void G(int i, String str) throws IOException {
        this.f9809a.R0(i, str);
    }

    @Override // com.google.protobuf.s1
    public void H(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f9809a.N0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f9809a.T0(i, 2);
        int iP = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iP += CodedOutputStream.P(list.get(i3).intValue());
        }
        this.f9809a.V0(iP);
        while (i2 < list.size()) {
            this.f9809a.O0(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.s1
    public void I(int i, long j) throws IOException {
        this.f9809a.W0(i, j);
    }

    @Override // com.google.protobuf.s1
    public void J(int i, int i2) throws IOException {
        this.f9809a.p0(i, i2);
    }

    @Override // com.google.protobuf.s1
    public void K(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f9809a.D0(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.f9809a.T0(i, 2);
        int iY = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iY += CodedOutputStream.y(list.get(i3).longValue());
        }
        this.f9809a.V0(iY);
        while (i2 < list.size()) {
            this.f9809a.E0(list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.s1
    public void L(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f9809a.p0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f9809a.T0(i, 2);
        int iL = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iL += CodedOutputStream.l(list.get(i3).intValue());
        }
        this.f9809a.V0(iL);
        while (i2 < list.size()) {
            this.f9809a.q0(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.s1
    public void M(int i, List<Double> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f9809a.n0(i, list.get(i2).doubleValue());
                i2++;
            }
            return;
        }
        this.f9809a.T0(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iJ += CodedOutputStream.j(list.get(i3).doubleValue());
        }
        this.f9809a.V0(iJ);
        while (i2 < list.size()) {
            this.f9809a.o0(list.get(i2).doubleValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.s1
    public void N(int i, int i2) throws IOException {
        this.f9809a.N0(i, i2);
    }

    @Override // com.google.protobuf.s1
    public void O(int i, List<h> list) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.f9809a.l0(i, list.get(i2));
        }
    }

    @Override // com.google.protobuf.s1
    public void a(int i, List<?> list, f1 f1Var) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            w(i, list.get(i2), f1Var);
        }
    }

    @Override // com.google.protobuf.s1
    public void b(int i, List<?> list, f1 f1Var) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            i(i, list.get(i2), f1Var);
        }
    }

    @Override // com.google.protobuf.s1
    public void c(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f9809a.B0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f9809a.T0(i, 2);
        int iW = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iW += CodedOutputStream.w(list.get(i3).intValue());
        }
        this.f9809a.V0(iW);
        while (i2 < list.size()) {
            this.f9809a.C0(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.s1
    public void d(int i, List<Float> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f9809a.v0(i, list.get(i2).floatValue());
                i2++;
            }
            return;
        }
        this.f9809a.T0(i, 2);
        int iR = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iR += CodedOutputStream.r(list.get(i3).floatValue());
        }
        this.f9809a.V0(iR);
        while (i2 < list.size()) {
            this.f9809a.w0(list.get(i2).floatValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.s1
    public void e(int i, long j) throws IOException {
        this.f9809a.D0(i, j);
    }

    @Override // com.google.protobuf.s1
    public void f(int i, boolean z) throws IOException {
        this.f9809a.h0(i, z);
    }

    @Override // com.google.protobuf.s1
    public void g(int i, int i2) throws IOException {
        this.f9809a.U0(i, i2);
    }

    @Override // com.google.protobuf.s1
    public final void h(int i, Object obj) throws IOException {
        if (obj instanceof h) {
            this.f9809a.I0(i, (h) obj);
        } else {
            this.f9809a.H0(i, (q0) obj);
        }
    }

    @Override // com.google.protobuf.s1
    public void i(int i, Object obj, f1 f1Var) throws IOException {
        this.f9809a.y0(i, (q0) obj, f1Var);
    }

    @Override // com.google.protobuf.s1
    public void j(int i, int i2) throws IOException {
        this.f9809a.J0(i, i2);
    }

    @Override // com.google.protobuf.s1
    public void k(int i) throws IOException {
        this.f9809a.T0(i, 3);
    }

    @Override // com.google.protobuf.s1
    public void l(int i, h hVar) throws IOException {
        this.f9809a.l0(i, hVar);
    }

    @Override // com.google.protobuf.s1
    public void m(int i, int i2) throws IOException {
        this.f9809a.B0(i, i2);
    }

    @Override // com.google.protobuf.s1
    public void n(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f9809a.t0(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.f9809a.T0(i, 2);
        int iP = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iP += CodedOutputStream.p(list.get(i3).longValue());
        }
        this.f9809a.V0(iP);
        while (i2 < list.size()) {
            this.f9809a.u0(list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.s1
    public void o(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f9809a.J0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f9809a.T0(i, 2);
        int iL = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iL += CodedOutputStream.L(list.get(i3).intValue());
        }
        this.f9809a.V0(iL);
        while (i2 < list.size()) {
            this.f9809a.K0(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.s1
    public void p(int i, int i2) throws IOException {
        this.f9809a.r0(i, i2);
    }

    @Override // com.google.protobuf.s1
    public void q(int i, double d2) throws IOException {
        this.f9809a.n0(i, d2);
    }

    @Override // com.google.protobuf.s1
    public void r(int i, long j) throws IOException {
        this.f9809a.L0(i, j);
    }

    @Override // com.google.protobuf.s1
    public void s(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f9809a.L0(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.f9809a.T0(i, 2);
        int iN = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iN += CodedOutputStream.N(list.get(i3).longValue());
        }
        this.f9809a.V0(iN);
        while (i2 < list.size()) {
            this.f9809a.M0(list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.s1
    public void t(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f9809a.r0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f9809a.T0(i, 2);
        int iN = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iN += CodedOutputStream.n(list.get(i3).intValue());
        }
        this.f9809a.V0(iN);
        while (i2 < list.size()) {
            this.f9809a.s0(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.s1
    public void u(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f9809a.W0(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.f9809a.T0(i, 2);
        int iY = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iY += CodedOutputStream.Y(list.get(i3).longValue());
        }
        this.f9809a.V0(iY);
        while (i2 < list.size()) {
            this.f9809a.X0(list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.s1
    public void v(int i, List<Boolean> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f9809a.h0(i, list.get(i2).booleanValue());
                i2++;
            }
            return;
        }
        this.f9809a.T0(i, 2);
        int iE = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iE += CodedOutputStream.e(list.get(i3).booleanValue());
        }
        this.f9809a.V0(iE);
        while (i2 < list.size()) {
            this.f9809a.i0(list.get(i2).booleanValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.s1
    public void w(int i, Object obj, f1 f1Var) throws IOException {
        this.f9809a.F0(i, (q0) obj, f1Var);
    }

    @Override // com.google.protobuf.s1
    public <K, V> void x(int i, j0.a<K, V> aVar, Map<K, V> map) throws IOException {
        if (this.f9809a.c0()) {
            T(i, aVar, map);
            return;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.f9809a.T0(i, 2);
            this.f9809a.V0(j0.b(aVar, entry.getKey(), entry.getValue()));
            j0.e(this.f9809a, aVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.protobuf.s1
    public void y(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f9809a.U0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f9809a.T0(i, 2);
        int iW = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iW += CodedOutputStream.W(list.get(i3).intValue());
        }
        this.f9809a.V0(iW);
        while (i2 < list.size()) {
            this.f9809a.V0(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.s1
    public void z(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f9809a.P0(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.f9809a.T0(i, 2);
        int iR = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iR += CodedOutputStream.R(list.get(i3).longValue());
        }
        this.f9809a.V0(iR);
        while (i2 < list.size()) {
            this.f9809a.Q0(list.get(i2).longValue());
            i2++;
        }
    }
}
