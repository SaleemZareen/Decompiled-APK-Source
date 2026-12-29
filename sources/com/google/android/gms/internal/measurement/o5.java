package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class o5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m5 f6406a;

    private o5(m5 m5Var) {
        n6.b(m5Var, "output");
        this.f6406a = m5Var;
        m5Var.f6386a = this;
    }

    public static o5 l(m5 m5Var) {
        o5 o5Var = m5Var.f6386a;
        return o5Var != null ? o5Var : new o5(m5Var);
    }

    public final void A(int i, int i2) throws IOException {
        this.f6406a.i(i, (i2 >> 31) ^ (i2 + i2));
    }

    public final void B(int i, long j) throws IOException {
        this.f6406a.k(i, (j >> 63) ^ (j + j));
    }

    public final void C(int i, Object obj, t7 t7Var) throws IOException {
        h7 h7Var = (h7) obj;
        l5 l5Var = (l5) this.f6406a;
        l5Var.r((i << 3) | 2);
        q4 q4Var = (q4) h7Var;
        int iF = q4Var.f();
        if (iF == -1) {
            iF = t7Var.a(q4Var);
            q4Var.h(iF);
        }
        l5Var.r(iF);
        t7Var.d(h7Var, l5Var.f6386a);
    }

    public final void D(int i, Object obj, t7 t7Var) throws IOException {
        m5 m5Var = this.f6406a;
        m5Var.g(i, 3);
        t7Var.d((h7) obj, m5Var.f6386a);
        m5Var.g(i, 4);
    }

    public final void E(int i) throws IOException {
        this.f6406a.g(i, 3);
    }

    public final void F(int i) throws IOException {
        this.f6406a.g(i, 4);
    }

    public final void G(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f6406a.h(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f6406a.g(i, 2);
        int iZ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZ += m5.z(list.get(i3).intValue());
        }
        this.f6406a.r(iZ);
        while (i2 < list.size()) {
            this.f6406a.q(list.get(i2).intValue());
            i2++;
        }
    }

    public final void H(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f6406a.j(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f6406a.g(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).intValue();
            i3 += 4;
        }
        this.f6406a.r(i3);
        while (i2 < list.size()) {
            this.f6406a.s(list.get(i2).intValue());
            i2++;
        }
    }

    public final void I(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f6406a.k(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.f6406a.g(i, 2);
        int iB = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iB += m5.B(list.get(i3).longValue());
        }
        this.f6406a.r(iB);
        while (i2 < list.size()) {
            this.f6406a.t(list.get(i2).longValue());
            i2++;
        }
    }

    public final void J(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f6406a.k(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.f6406a.g(i, 2);
        int iB = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iB += m5.B(list.get(i3).longValue());
        }
        this.f6406a.r(iB);
        while (i2 < list.size()) {
            this.f6406a.t(list.get(i2).longValue());
            i2++;
        }
    }

    public final void K(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f6406a.l(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.f6406a.g(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).longValue();
            i3 += 8;
        }
        this.f6406a.r(i3);
        while (i2 < list.size()) {
            this.f6406a.u(list.get(i2).longValue());
            i2++;
        }
    }

    public final void a(int i, List<Float> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f6406a.j(i, Float.floatToRawIntBits(list.get(i2).floatValue()));
                i2++;
            }
            return;
        }
        this.f6406a.g(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).floatValue();
            i3 += 4;
        }
        this.f6406a.r(i3);
        while (i2 < list.size()) {
            this.f6406a.s(Float.floatToRawIntBits(list.get(i2).floatValue()));
            i2++;
        }
    }

    public final void b(int i, List<Double> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f6406a.l(i, Double.doubleToRawLongBits(list.get(i2).doubleValue()));
                i2++;
            }
            return;
        }
        this.f6406a.g(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).doubleValue();
            i3 += 8;
        }
        this.f6406a.r(i3);
        while (i2 < list.size()) {
            this.f6406a.u(Double.doubleToRawLongBits(list.get(i2).doubleValue()));
            i2++;
        }
    }

    public final void c(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f6406a.h(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f6406a.g(i, 2);
        int iZ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZ += m5.z(list.get(i3).intValue());
        }
        this.f6406a.r(iZ);
        while (i2 < list.size()) {
            this.f6406a.q(list.get(i2).intValue());
            i2++;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void d(int i, List<Boolean> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f6406a.m(i, list.get(i2).booleanValue());
                i2++;
            }
            return;
        }
        this.f6406a.g(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).booleanValue();
            i3++;
        }
        this.f6406a.r(i3);
        while (i2 < list.size()) {
            this.f6406a.p(list.get(i2).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public final void e(int i, List<String> list) throws IOException {
        int i2 = 0;
        if (!(list instanceof r6)) {
            while (i2 < list.size()) {
                this.f6406a.n(i, list.get(i2));
                i2++;
            }
            return;
        }
        r6 r6Var = (r6) list;
        while (i2 < list.size()) {
            Object objU = r6Var.u(i2);
            if (objU instanceof String) {
                this.f6406a.n(i, (String) objU);
            } else {
                this.f6406a.o(i, (g5) objU);
            }
            i2++;
        }
    }

    public final void f(int i, List<g5> list) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.f6406a.o(i, list.get(i2));
        }
    }

    public final void g(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f6406a.i(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f6406a.g(i, 2);
        int iA = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iA += m5.A(list.get(i3).intValue());
        }
        this.f6406a.r(iA);
        while (i2 < list.size()) {
            this.f6406a.r(list.get(i2).intValue());
            i2++;
        }
    }

    public final void h(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f6406a.j(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f6406a.g(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).intValue();
            i3 += 4;
        }
        this.f6406a.r(i3);
        while (i2 < list.size()) {
            this.f6406a.s(list.get(i2).intValue());
            i2++;
        }
    }

    public final void i(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f6406a.l(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.f6406a.g(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).longValue();
            i3 += 8;
        }
        this.f6406a.r(i3);
        while (i2 < list.size()) {
            this.f6406a.u(list.get(i2).longValue());
            i2++;
        }
    }

    public final void j(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                m5 m5Var = this.f6406a;
                int iIntValue = list.get(i2).intValue();
                m5Var.i(i, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                i2++;
            }
            return;
        }
        this.f6406a.g(i, 2);
        int iA = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            int iIntValue2 = list.get(i3).intValue();
            iA += m5.A((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
        }
        this.f6406a.r(iA);
        while (i2 < list.size()) {
            m5 m5Var2 = this.f6406a;
            int iIntValue3 = list.get(i2).intValue();
            m5Var2.r((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
            i2++;
        }
    }

    public final void k(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                m5 m5Var = this.f6406a;
                long jLongValue = list.get(i2).longValue();
                m5Var.k(i, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                i2++;
            }
            return;
        }
        this.f6406a.g(i, 2);
        int iB = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            long jLongValue2 = list.get(i3).longValue();
            iB += m5.B((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
        }
        this.f6406a.r(iB);
        while (i2 < list.size()) {
            m5 m5Var2 = this.f6406a;
            long jLongValue3 = list.get(i2).longValue();
            m5Var2.t((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
            i2++;
        }
    }

    public final void m(int i, int i2) throws IOException {
        this.f6406a.j(i, i2);
    }

    public final void n(int i, long j) throws IOException {
        this.f6406a.k(i, j);
    }

    public final void o(int i, long j) throws IOException {
        this.f6406a.l(i, j);
    }

    public final void p(int i, float f2) throws IOException {
        this.f6406a.j(i, Float.floatToRawIntBits(f2));
    }

    public final void q(int i, double d2) throws IOException {
        this.f6406a.l(i, Double.doubleToRawLongBits(d2));
    }

    public final void r(int i, int i2) throws IOException {
        this.f6406a.h(i, i2);
    }

    public final void s(int i, long j) throws IOException {
        this.f6406a.k(i, j);
    }

    public final void t(int i, int i2) throws IOException {
        this.f6406a.h(i, i2);
    }

    public final void u(int i, long j) throws IOException {
        this.f6406a.l(i, j);
    }

    public final void v(int i, int i2) throws IOException {
        this.f6406a.j(i, i2);
    }

    public final void w(int i, boolean z) throws IOException {
        this.f6406a.m(i, z);
    }

    public final void x(int i, String str) throws IOException {
        this.f6406a.n(i, str);
    }

    public final void y(int i, g5 g5Var) throws IOException {
        this.f6406a.o(i, g5Var);
    }

    public final void z(int i, int i2) throws IOException {
        this.f6406a.i(i, i2);
    }
}
