package com.google.protobuf;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ExtensionSchemaLite.java */
/* JADX INFO: loaded from: classes.dex */
final class q extends p<x.d> {

    /* JADX INFO: compiled from: ExtensionSchemaLite.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9838a;

        static {
            int[] iArr = new int[r1.b.values().length];
            f9838a = iArr;
            try {
                iArr[r1.b.h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9838a[r1.b.i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9838a[r1.b.j.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9838a[r1.b.k.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9838a[r1.b.l.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9838a[r1.b.m.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f9838a[r1.b.n.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f9838a[r1.b.o.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f9838a[r1.b.t.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f9838a[r1.b.v.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f9838a[r1.b.w.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f9838a[r1.b.x.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f9838a[r1.b.y.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f9838a[r1.b.u.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f9838a[r1.b.s.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f9838a[r1.b.p.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f9838a[r1.b.q.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f9838a[r1.b.r.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    q() {
    }

    @Override // com.google.protobuf.p
    int a(Map.Entry<?, ?> entry) {
        return ((x.d) entry.getKey()).c();
    }

    @Override // com.google.protobuf.p
    Object b(o oVar, q0 q0Var, int i) {
        return oVar.a(q0Var, i);
    }

    @Override // com.google.protobuf.p
    t<x.d> c(Object obj) {
        return ((x.c) obj).extensions;
    }

    @Override // com.google.protobuf.p
    t<x.d> d(Object obj) {
        return ((x.c) obj).P();
    }

    @Override // com.google.protobuf.p
    boolean e(q0 q0Var) {
        return q0Var instanceof x.c;
    }

    @Override // com.google.protobuf.p
    void f(Object obj) {
        c(obj).t();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.protobuf.p
    <UT, UB> UB g(e1 e1Var, Object obj, o oVar, t<x.d> tVar, UB ub, l1<UT, UB> l1Var) throws IOException {
        Object objI;
        ArrayList arrayList;
        x.e eVar = (x.e) obj;
        int iC = eVar.c();
        if (eVar.f9874b.o() && eVar.f9874b.E()) {
            switch (a.f9838a[eVar.a().ordinal()]) {
                case 1:
                    arrayList = new ArrayList();
                    e1Var.I(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    e1Var.C(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    e1Var.J(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    e1Var.y(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    e1Var.O(arrayList);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    e1Var.N(arrayList);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    e1Var.e(arrayList);
                    break;
                case 8:
                    arrayList = new ArrayList();
                    e1Var.n(arrayList);
                    break;
                case 9:
                    arrayList = new ArrayList();
                    e1Var.l(arrayList);
                    break;
                case 10:
                    arrayList = new ArrayList();
                    e1Var.g(arrayList);
                    break;
                case 11:
                    arrayList = new ArrayList();
                    e1Var.K(arrayList);
                    break;
                case 12:
                    arrayList = new ArrayList();
                    e1Var.b(arrayList);
                    break;
                case 13:
                    arrayList = new ArrayList();
                    e1Var.i(arrayList);
                    break;
                case 14:
                    arrayList = new ArrayList();
                    e1Var.P(arrayList);
                    ub = (UB) h1.z(iC, arrayList, eVar.f9874b.g(), ub, l1Var);
                    break;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + eVar.f9874b.r());
            }
            tVar.x(eVar.f9874b, arrayList);
        } else {
            Object objValueOf = null;
            if (eVar.a() != r1.b.u) {
                switch (a.f9838a[eVar.a().ordinal()]) {
                    case 1:
                        objValueOf = Double.valueOf(e1Var.readDouble());
                        break;
                    case 2:
                        objValueOf = Float.valueOf(e1Var.readFloat());
                        break;
                    case 3:
                        objValueOf = Long.valueOf(e1Var.L());
                        break;
                    case 4:
                        objValueOf = Long.valueOf(e1Var.d());
                        break;
                    case 5:
                        objValueOf = Integer.valueOf(e1Var.E());
                        break;
                    case 6:
                        objValueOf = Long.valueOf(e1Var.f());
                        break;
                    case 7:
                        objValueOf = Integer.valueOf(e1Var.p());
                        break;
                    case 8:
                        objValueOf = Boolean.valueOf(e1Var.r());
                        break;
                    case 9:
                        objValueOf = Integer.valueOf(e1Var.D());
                        break;
                    case 10:
                        objValueOf = Integer.valueOf(e1Var.G());
                        break;
                    case 11:
                        objValueOf = Long.valueOf(e1Var.v());
                        break;
                    case 12:
                        objValueOf = Integer.valueOf(e1Var.h());
                        break;
                    case 13:
                        objValueOf = Long.valueOf(e1Var.k());
                        break;
                    case 14:
                        throw new IllegalStateException("Shouldn't reach here.");
                    case 15:
                        objValueOf = e1Var.B();
                        break;
                    case 16:
                        objValueOf = e1Var.o();
                        break;
                    case 17:
                        objValueOf = e1Var.q(eVar.b().getClass(), oVar);
                        break;
                    case 18:
                        objValueOf = e1Var.m(eVar.b().getClass(), oVar);
                        break;
                }
            } else {
                int iE = e1Var.E();
                if (eVar.f9874b.g().a(iE) == null) {
                    return (UB) h1.L(iC, iE, ub, l1Var);
                }
                objValueOf = Integer.valueOf(iE);
            }
            if (eVar.d()) {
                tVar.a(eVar.f9874b, objValueOf);
            } else {
                int i = a.f9838a[eVar.a().ordinal()];
                if ((i == 17 || i == 18) && (objI = tVar.i(eVar.f9874b)) != null) {
                    objValueOf = z.h(objI, objValueOf);
                }
                tVar.x(eVar.f9874b, objValueOf);
            }
        }
        return ub;
    }

    @Override // com.google.protobuf.p
    void h(e1 e1Var, Object obj, o oVar, t<x.d> tVar) throws IOException {
        x.e eVar = (x.e) obj;
        tVar.x(eVar.f9874b, e1Var.m(eVar.b().getClass(), oVar));
    }

    @Override // com.google.protobuf.p
    void i(h hVar, Object obj, o oVar, t<x.d> tVar) throws IOException {
        x.e eVar = (x.e) obj;
        q0 q0VarL0 = eVar.b().l().l0();
        e eVarQ = e.Q(ByteBuffer.wrap(hVar.z()), true);
        b1.a().b(q0VarL0, eVarQ, oVar);
        tVar.x(eVar.f9874b, q0VarL0);
        if (eVarQ.t() != Integer.MAX_VALUE) {
            throw InvalidProtocolBufferException.a();
        }
    }

    @Override // com.google.protobuf.p
    void j(s1 s1Var, Map.Entry<?, ?> entry) throws IOException {
        x.d dVar = (x.d) entry.getKey();
        if (!dVar.o()) {
            switch (a.f9838a[dVar.r().ordinal()]) {
                case 1:
                    s1Var.q(dVar.c(), ((Double) entry.getValue()).doubleValue());
                    break;
                case 2:
                    s1Var.D(dVar.c(), ((Float) entry.getValue()).floatValue());
                    break;
                case 3:
                    s1Var.e(dVar.c(), ((Long) entry.getValue()).longValue());
                    break;
                case 4:
                    s1Var.I(dVar.c(), ((Long) entry.getValue()).longValue());
                    break;
                case 5:
                    s1Var.m(dVar.c(), ((Integer) entry.getValue()).intValue());
                    break;
                case 6:
                    s1Var.A(dVar.c(), ((Long) entry.getValue()).longValue());
                    break;
                case 7:
                    s1Var.p(dVar.c(), ((Integer) entry.getValue()).intValue());
                    break;
                case 8:
                    s1Var.f(dVar.c(), ((Boolean) entry.getValue()).booleanValue());
                    break;
                case 9:
                    s1Var.g(dVar.c(), ((Integer) entry.getValue()).intValue());
                    break;
                case 10:
                    s1Var.j(dVar.c(), ((Integer) entry.getValue()).intValue());
                    break;
                case 11:
                    s1Var.r(dVar.c(), ((Long) entry.getValue()).longValue());
                    break;
                case 12:
                    s1Var.N(dVar.c(), ((Integer) entry.getValue()).intValue());
                    break;
                case 13:
                    s1Var.C(dVar.c(), ((Long) entry.getValue()).longValue());
                    break;
                case 14:
                    s1Var.m(dVar.c(), ((Integer) entry.getValue()).intValue());
                    break;
                case 15:
                    s1Var.l(dVar.c(), (h) entry.getValue());
                    break;
                case 16:
                    s1Var.G(dVar.c(), (String) entry.getValue());
                    break;
                case 17:
                    s1Var.i(dVar.c(), entry.getValue(), b1.a().d(entry.getValue().getClass()));
                    break;
                case 18:
                    s1Var.w(dVar.c(), entry.getValue(), b1.a().d(entry.getValue().getClass()));
                    break;
            }
        }
        switch (a.f9838a[dVar.r().ordinal()]) {
            case 1:
                h1.P(dVar.c(), (List) entry.getValue(), s1Var, dVar.E());
                break;
            case 2:
                h1.T(dVar.c(), (List) entry.getValue(), s1Var, dVar.E());
                break;
            case 3:
                h1.W(dVar.c(), (List) entry.getValue(), s1Var, dVar.E());
                break;
            case 4:
                h1.e0(dVar.c(), (List) entry.getValue(), s1Var, dVar.E());
                break;
            case 5:
                h1.V(dVar.c(), (List) entry.getValue(), s1Var, dVar.E());
                break;
            case 6:
                h1.S(dVar.c(), (List) entry.getValue(), s1Var, dVar.E());
                break;
            case 7:
                h1.R(dVar.c(), (List) entry.getValue(), s1Var, dVar.E());
                break;
            case 8:
                h1.N(dVar.c(), (List) entry.getValue(), s1Var, dVar.E());
                break;
            case 9:
                h1.d0(dVar.c(), (List) entry.getValue(), s1Var, dVar.E());
                break;
            case 10:
                h1.Y(dVar.c(), (List) entry.getValue(), s1Var, dVar.E());
                break;
            case 11:
                h1.Z(dVar.c(), (List) entry.getValue(), s1Var, dVar.E());
                break;
            case 12:
                h1.a0(dVar.c(), (List) entry.getValue(), s1Var, dVar.E());
                break;
            case 13:
                h1.b0(dVar.c(), (List) entry.getValue(), s1Var, dVar.E());
                break;
            case 14:
                h1.V(dVar.c(), (List) entry.getValue(), s1Var, dVar.E());
                break;
            case 15:
                h1.O(dVar.c(), (List) entry.getValue(), s1Var);
                break;
            case 16:
                h1.c0(dVar.c(), (List) entry.getValue(), s1Var);
                break;
            case 17:
                List list = (List) entry.getValue();
                if (list != null && !list.isEmpty()) {
                    h1.U(dVar.c(), (List) entry.getValue(), s1Var, b1.a().d(list.get(0).getClass()));
                    break;
                }
                break;
            case 18:
                List list2 = (List) entry.getValue();
                if (list2 != null && !list2.isEmpty()) {
                    h1.X(dVar.c(), (List) entry.getValue(), s1Var, b1.a().d(list2.get(0).getClass()));
                    break;
                }
                break;
        }
    }
}
