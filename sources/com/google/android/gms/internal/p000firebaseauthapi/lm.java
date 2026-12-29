package com.google.android.gms.internal.p000firebaseauthapi;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class lm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final km f5968a;

    private lm(km kmVar) {
        hn.b(kmVar, "output");
        this.f5968a = kmVar;
        kmVar.f5951a = this;
    }

    public static lm l(km kmVar) {
        lm lmVar = kmVar.f5951a;
        return lmVar != null ? lmVar : new lm(kmVar);
    }

    public final void A(int i, int i2) throws IOException {
        this.f5968a.p(i, km.h(i2));
    }

    public final void B(int i, long j) throws IOException {
        this.f5968a.r(i, km.i(j));
    }

    public final void C(int i, Object obj, g0 g0Var) throws IOException {
        this.f5968a.x(i, (t) obj, g0Var);
    }

    public final void D(int i, Object obj, g0 g0Var) throws IOException {
        km kmVar = this.f5968a;
        kmVar.n(i, 3);
        g0Var.g((t) obj, kmVar.f5951a);
        kmVar.n(i, 4);
    }

    public final void E(int i) throws IOException {
        this.f5968a.n(i, 3);
    }

    public final void F(int i) throws IOException {
        this.f5968a.n(i, 4);
    }

    public final void G(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5968a.o(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f5968a.n(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iJ += km.J(list.get(i3).intValue());
        }
        this.f5968a.A(iJ);
        while (i2 < list.size()) {
            this.f5968a.z(list.get(i2).intValue());
            i2++;
        }
    }

    public final void H(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5968a.q(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f5968a.n(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).intValue();
            i3 += 4;
        }
        this.f5968a.A(i3);
        while (i2 < list.size()) {
            this.f5968a.B(list.get(i2).intValue());
            i2++;
        }
    }

    public final void I(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5968a.r(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.f5968a.n(i, 2);
        int iC = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iC += km.c(list.get(i3).longValue());
        }
        this.f5968a.A(iC);
        while (i2 < list.size()) {
            this.f5968a.C(list.get(i2).longValue());
            i2++;
        }
    }

    public final void J(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5968a.r(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.f5968a.n(i, 2);
        int iC = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iC += km.c(list.get(i3).longValue());
        }
        this.f5968a.A(iC);
        while (i2 < list.size()) {
            this.f5968a.C(list.get(i2).longValue());
            i2++;
        }
    }

    public final void K(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5968a.t(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.f5968a.n(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).longValue();
            i3 += 8;
        }
        this.f5968a.A(i3);
        while (i2 < list.size()) {
            this.f5968a.D(list.get(i2).longValue());
            i2++;
        }
    }

    public final void a(int i, List<Float> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5968a.q(i, Float.floatToRawIntBits(list.get(i2).floatValue()));
                i2++;
            }
            return;
        }
        this.f5968a.n(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).floatValue();
            i3 += 4;
        }
        this.f5968a.A(i3);
        while (i2 < list.size()) {
            this.f5968a.B(Float.floatToRawIntBits(list.get(i2).floatValue()));
            i2++;
        }
    }

    public final void b(int i, List<Double> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5968a.t(i, Double.doubleToRawLongBits(list.get(i2).doubleValue()));
                i2++;
            }
            return;
        }
        this.f5968a.n(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).doubleValue();
            i3 += 8;
        }
        this.f5968a.A(i3);
        while (i2 < list.size()) {
            this.f5968a.D(Double.doubleToRawLongBits(list.get(i2).doubleValue()));
            i2++;
        }
    }

    public final void c(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5968a.o(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f5968a.n(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iJ += km.J(list.get(i3).intValue());
        }
        this.f5968a.A(iJ);
        while (i2 < list.size()) {
            this.f5968a.z(list.get(i2).intValue());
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
                this.f5968a.u(i, list.get(i2).booleanValue());
                i2++;
            }
            return;
        }
        this.f5968a.n(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).booleanValue();
            i3++;
        }
        this.f5968a.A(i3);
        while (i2 < list.size()) {
            this.f5968a.y(list.get(i2).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public final void e(int i, List<String> list) throws IOException {
        int i2 = 0;
        if (!(list instanceof d)) {
            while (i2 < list.size()) {
                this.f5968a.v(i, list.get(i2));
                i2++;
            }
            return;
        }
        d dVar = (d) list;
        while (i2 < list.size()) {
            Object objU = dVar.u(i2);
            if (objU instanceof String) {
                this.f5968a.v(i, (String) objU);
            } else {
                this.f5968a.w(i, (bm) objU);
            }
            i2++;
        }
    }

    public final void f(int i, List<bm> list) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.f5968a.w(i, list.get(i2));
        }
    }

    public final void g(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5968a.p(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f5968a.n(i, 2);
        int iB = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iB += km.b(list.get(i3).intValue());
        }
        this.f5968a.A(iB);
        while (i2 < list.size()) {
            this.f5968a.A(list.get(i2).intValue());
            i2++;
        }
    }

    public final void h(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5968a.q(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f5968a.n(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).intValue();
            i3 += 4;
        }
        this.f5968a.A(i3);
        while (i2 < list.size()) {
            this.f5968a.B(list.get(i2).intValue());
            i2++;
        }
    }

    public final void i(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5968a.t(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.f5968a.n(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).longValue();
            i3 += 8;
        }
        this.f5968a.A(i3);
        while (i2 < list.size()) {
            this.f5968a.D(list.get(i2).longValue());
            i2++;
        }
    }

    public final void j(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5968a.p(i, km.h(list.get(i2).intValue()));
                i2++;
            }
            return;
        }
        this.f5968a.n(i, 2);
        int iB = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iB += km.b(km.h(list.get(i3).intValue()));
        }
        this.f5968a.A(iB);
        while (i2 < list.size()) {
            this.f5968a.A(km.h(list.get(i2).intValue()));
            i2++;
        }
    }

    public final void k(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5968a.r(i, km.i(list.get(i2).longValue()));
                i2++;
            }
            return;
        }
        this.f5968a.n(i, 2);
        int iC = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iC += km.c(km.i(list.get(i3).longValue()));
        }
        this.f5968a.A(iC);
        while (i2 < list.size()) {
            this.f5968a.C(km.i(list.get(i2).longValue()));
            i2++;
        }
    }

    public final void m(int i, int i2) throws IOException {
        this.f5968a.q(i, i2);
    }

    public final void n(int i, long j) throws IOException {
        this.f5968a.r(i, j);
    }

    public final void o(int i, long j) throws IOException {
        this.f5968a.t(i, j);
    }

    public final void p(int i, float f2) throws IOException {
        this.f5968a.q(i, Float.floatToRawIntBits(f2));
    }

    public final void q(int i, double d2) throws IOException {
        this.f5968a.t(i, Double.doubleToRawLongBits(d2));
    }

    public final void r(int i, int i2) throws IOException {
        this.f5968a.o(i, i2);
    }

    public final void s(int i, long j) throws IOException {
        this.f5968a.r(i, j);
    }

    public final void t(int i, int i2) throws IOException {
        this.f5968a.o(i, i2);
    }

    public final void u(int i, long j) throws IOException {
        this.f5968a.t(i, j);
    }

    public final void v(int i, int i2) throws IOException {
        this.f5968a.q(i, i2);
    }

    public final void w(int i, boolean z) throws IOException {
        this.f5968a.u(i, z);
    }

    public final void x(int i, String str) throws IOException {
        this.f5968a.v(i, str);
    }

    public final void y(int i, bm bmVar) throws IOException {
        this.f5968a.w(i, bmVar);
    }

    public final void z(int i, int i2) throws IOException {
        this.f5968a.p(i, i2);
    }
}
