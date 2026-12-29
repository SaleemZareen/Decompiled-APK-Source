package com.google.protobuf;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: CodedInputStreamReader.java */
/* JADX INFO: loaded from: classes.dex */
final class j implements e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f9792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f9793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f9795d = 0;

    /* JADX INFO: compiled from: CodedInputStreamReader.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9796a;

        static {
            int[] iArr = new int[r1.b.values().length];
            f9796a = iArr;
            try {
                iArr[r1.b.o.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9796a[r1.b.s.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9796a[r1.b.h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9796a[r1.b.u.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9796a[r1.b.n.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9796a[r1.b.m.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f9796a[r1.b.i.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f9796a[r1.b.l.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f9796a[r1.b.j.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f9796a[r1.b.r.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f9796a[r1.b.v.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f9796a[r1.b.w.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f9796a[r1.b.x.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f9796a[r1.b.y.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f9796a[r1.b.p.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f9796a[r1.b.t.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f9796a[r1.b.k.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private j(i iVar) {
        z.b(iVar, "input");
        i iVar2 = iVar;
        this.f9792a = iVar2;
        iVar2.f9778c = this;
    }

    public static j Q(i iVar) {
        j jVar = iVar.f9778c;
        return jVar != null ? jVar : new j(iVar);
    }

    private Object R(r1.b bVar, Class<?> cls, o oVar) throws IOException {
        switch (a.f9796a[bVar.ordinal()]) {
            case 1:
                return Boolean.valueOf(r());
            case 2:
                return B();
            case 3:
                return Double.valueOf(readDouble());
            case 4:
                return Integer.valueOf(c());
            case 5:
                return Integer.valueOf(p());
            case 6:
                return Long.valueOf(f());
            case 7:
                return Float.valueOf(readFloat());
            case 8:
                return Integer.valueOf(E());
            case 9:
                return Long.valueOf(L());
            case 10:
                return m(cls, oVar);
            case 11:
                return Integer.valueOf(G());
            case 12:
                return Long.valueOf(v());
            case 13:
                return Integer.valueOf(h());
            case 14:
                return Long.valueOf(k());
            case 15:
                return M();
            case 16:
                return Integer.valueOf(D());
            case 17:
                return Long.valueOf(d());
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    private <T> T S(f1<T> f1Var, o oVar) throws IOException {
        int i = this.f9794c;
        this.f9794c = r1.c(r1.a(this.f9793b), 4);
        try {
            T tG = f1Var.g();
            f1Var.h(tG, this, oVar);
            f1Var.e(tG);
            if (this.f9793b != this.f9794c) {
                throw InvalidProtocolBufferException.g();
            }
            this.f9794c = i;
            return tG;
        } catch (Throwable th) {
            this.f9794c = i;
            throw th;
        }
    }

    private <T> T T(f1<T> f1Var, o oVar) throws IOException {
        int iA = this.f9792a.A();
        i iVar = this.f9792a;
        if (iVar.f9776a >= iVar.f9777b) {
            throw InvalidProtocolBufferException.h();
        }
        int iJ = iVar.j(iA);
        T tG = f1Var.g();
        this.f9792a.f9776a++;
        f1Var.h(tG, this, oVar);
        f1Var.e(tG);
        this.f9792a.a(0);
        i iVar2 = this.f9792a;
        iVar2.f9776a--;
        iVar2.i(iJ);
        return tG;
    }

    private void V(int i) throws IOException {
        if (this.f9792a.d() != i) {
            throw InvalidProtocolBufferException.j();
        }
    }

    private void W(int i) throws IOException {
        if (r1.b(this.f9793b) != i) {
            throw InvalidProtocolBufferException.d();
        }
    }

    private void X(int i) throws IOException {
        if ((i & 3) != 0) {
            throw InvalidProtocolBufferException.g();
        }
    }

    private void Y(int i) throws IOException {
        if ((i & 7) != 0) {
            throw InvalidProtocolBufferException.g();
        }
    }

    @Override // com.google.protobuf.e1
    public <T> T A(f1<T> f1Var, o oVar) throws IOException {
        W(3);
        return (T) S(f1Var, oVar);
    }

    @Override // com.google.protobuf.e1
    public h B() throws IOException {
        W(2);
        return this.f9792a.l();
    }

    @Override // com.google.protobuf.e1
    public void C(List<Float> list) throws IOException {
        int iZ;
        int iZ2;
        if (!(list instanceof v)) {
            int iB = r1.b(this.f9793b);
            if (iB == 2) {
                int iA = this.f9792a.A();
                X(iA);
                int iD = this.f9792a.d() + iA;
                do {
                    list.add(Float.valueOf(this.f9792a.q()));
                } while (this.f9792a.d() < iD);
                return;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.d();
            }
            do {
                list.add(Float.valueOf(this.f9792a.q()));
                if (this.f9792a.e()) {
                    return;
                } else {
                    iZ = this.f9792a.z();
                }
            } while (iZ == this.f9793b);
            this.f9795d = iZ;
            return;
        }
        v vVar = (v) list;
        int iB2 = r1.b(this.f9793b);
        if (iB2 == 2) {
            int iA2 = this.f9792a.A();
            X(iA2);
            int iD2 = this.f9792a.d() + iA2;
            do {
                vVar.e(this.f9792a.q());
            } while (this.f9792a.d() < iD2);
            return;
        }
        if (iB2 != 5) {
            throw InvalidProtocolBufferException.d();
        }
        do {
            vVar.e(this.f9792a.q());
            if (this.f9792a.e()) {
                return;
            } else {
                iZ2 = this.f9792a.z();
            }
        } while (iZ2 == this.f9793b);
        this.f9795d = iZ2;
    }

    @Override // com.google.protobuf.e1
    public int D() throws IOException {
        W(0);
        return this.f9792a.A();
    }

    @Override // com.google.protobuf.e1
    public int E() throws IOException {
        W(0);
        return this.f9792a.r();
    }

    @Override // com.google.protobuf.e1
    public boolean F() throws IOException {
        int i;
        if (this.f9792a.e() || (i = this.f9793b) == this.f9794c) {
            return false;
        }
        return this.f9792a.C(i);
    }

    @Override // com.google.protobuf.e1
    public int G() throws IOException {
        W(5);
        return this.f9792a.t();
    }

    @Override // com.google.protobuf.e1
    public void H(List<h> list) throws IOException {
        int iZ;
        if (r1.b(this.f9793b) != 2) {
            throw InvalidProtocolBufferException.d();
        }
        do {
            list.add(B());
            if (this.f9792a.e()) {
                return;
            } else {
                iZ = this.f9792a.z();
            }
        } while (iZ == this.f9793b);
        this.f9795d = iZ;
    }

    @Override // com.google.protobuf.e1
    public void I(List<Double> list) throws IOException {
        int iZ;
        int iZ2;
        if (!(list instanceof l)) {
            int iB = r1.b(this.f9793b);
            if (iB == 1) {
                do {
                    list.add(Double.valueOf(this.f9792a.m()));
                    if (this.f9792a.e()) {
                        return;
                    } else {
                        iZ = this.f9792a.z();
                    }
                } while (iZ == this.f9793b);
                this.f9795d = iZ;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.d();
            }
            int iA = this.f9792a.A();
            Y(iA);
            int iD = this.f9792a.d() + iA;
            do {
                list.add(Double.valueOf(this.f9792a.m()));
            } while (this.f9792a.d() < iD);
            return;
        }
        l lVar = (l) list;
        int iB2 = r1.b(this.f9793b);
        if (iB2 == 1) {
            do {
                lVar.e(this.f9792a.m());
                if (this.f9792a.e()) {
                    return;
                } else {
                    iZ2 = this.f9792a.z();
                }
            } while (iZ2 == this.f9793b);
            this.f9795d = iZ2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.d();
        }
        int iA2 = this.f9792a.A();
        Y(iA2);
        int iD2 = this.f9792a.d() + iA2;
        do {
            lVar.e(this.f9792a.m());
        } while (this.f9792a.d() < iD2);
    }

    @Override // com.google.protobuf.e1
    public void J(List<Long> list) throws IOException {
        int iZ;
        int iZ2;
        if (!(list instanceof h0)) {
            int iB = r1.b(this.f9793b);
            if (iB == 0) {
                do {
                    list.add(Long.valueOf(this.f9792a.s()));
                    if (this.f9792a.e()) {
                        return;
                    } else {
                        iZ = this.f9792a.z();
                    }
                } while (iZ == this.f9793b);
                this.f9795d = iZ;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.d();
            }
            int iD = this.f9792a.d() + this.f9792a.A();
            do {
                list.add(Long.valueOf(this.f9792a.s()));
            } while (this.f9792a.d() < iD);
            V(iD);
            return;
        }
        h0 h0Var = (h0) list;
        int iB2 = r1.b(this.f9793b);
        if (iB2 == 0) {
            do {
                h0Var.f(this.f9792a.s());
                if (this.f9792a.e()) {
                    return;
                } else {
                    iZ2 = this.f9792a.z();
                }
            } while (iZ2 == this.f9793b);
            this.f9795d = iZ2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.d();
        }
        int iD2 = this.f9792a.d() + this.f9792a.A();
        do {
            h0Var.f(this.f9792a.s());
        } while (this.f9792a.d() < iD2);
        V(iD2);
    }

    @Override // com.google.protobuf.e1
    public void K(List<Long> list) throws IOException {
        int iZ;
        int iZ2;
        if (!(list instanceof h0)) {
            int iB = r1.b(this.f9793b);
            if (iB == 1) {
                do {
                    list.add(Long.valueOf(this.f9792a.u()));
                    if (this.f9792a.e()) {
                        return;
                    } else {
                        iZ = this.f9792a.z();
                    }
                } while (iZ == this.f9793b);
                this.f9795d = iZ;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.d();
            }
            int iA = this.f9792a.A();
            Y(iA);
            int iD = this.f9792a.d() + iA;
            do {
                list.add(Long.valueOf(this.f9792a.u()));
            } while (this.f9792a.d() < iD);
            return;
        }
        h0 h0Var = (h0) list;
        int iB2 = r1.b(this.f9793b);
        if (iB2 == 1) {
            do {
                h0Var.f(this.f9792a.u());
                if (this.f9792a.e()) {
                    return;
                } else {
                    iZ2 = this.f9792a.z();
                }
            } while (iZ2 == this.f9793b);
            this.f9795d = iZ2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.d();
        }
        int iA2 = this.f9792a.A();
        Y(iA2);
        int iD2 = this.f9792a.d() + iA2;
        do {
            h0Var.f(this.f9792a.u());
        } while (this.f9792a.d() < iD2);
    }

    @Override // com.google.protobuf.e1
    public long L() throws IOException {
        W(0);
        return this.f9792a.s();
    }

    @Override // com.google.protobuf.e1
    public String M() throws IOException {
        W(2);
        return this.f9792a.y();
    }

    @Override // com.google.protobuf.e1
    public void N(List<Long> list) throws IOException {
        int iZ;
        int iZ2;
        if (!(list instanceof h0)) {
            int iB = r1.b(this.f9793b);
            if (iB == 1) {
                do {
                    list.add(Long.valueOf(this.f9792a.p()));
                    if (this.f9792a.e()) {
                        return;
                    } else {
                        iZ = this.f9792a.z();
                    }
                } while (iZ == this.f9793b);
                this.f9795d = iZ;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.d();
            }
            int iA = this.f9792a.A();
            Y(iA);
            int iD = this.f9792a.d() + iA;
            do {
                list.add(Long.valueOf(this.f9792a.p()));
            } while (this.f9792a.d() < iD);
            return;
        }
        h0 h0Var = (h0) list;
        int iB2 = r1.b(this.f9793b);
        if (iB2 == 1) {
            do {
                h0Var.f(this.f9792a.p());
                if (this.f9792a.e()) {
                    return;
                } else {
                    iZ2 = this.f9792a.z();
                }
            } while (iZ2 == this.f9793b);
            this.f9795d = iZ2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.d();
        }
        int iA2 = this.f9792a.A();
        Y(iA2);
        int iD2 = this.f9792a.d() + iA2;
        do {
            h0Var.f(this.f9792a.p());
        } while (this.f9792a.d() < iD2);
    }

    @Override // com.google.protobuf.e1
    public void O(List<Integer> list) throws IOException {
        int iZ;
        int iZ2;
        if (!(list instanceof y)) {
            int iB = r1.b(this.f9793b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.f9792a.r()));
                    if (this.f9792a.e()) {
                        return;
                    } else {
                        iZ = this.f9792a.z();
                    }
                } while (iZ == this.f9793b);
                this.f9795d = iZ;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.d();
            }
            int iD = this.f9792a.d() + this.f9792a.A();
            do {
                list.add(Integer.valueOf(this.f9792a.r()));
            } while (this.f9792a.d() < iD);
            V(iD);
            return;
        }
        y yVar = (y) list;
        int iB2 = r1.b(this.f9793b);
        if (iB2 == 0) {
            do {
                yVar.p0(this.f9792a.r());
                if (this.f9792a.e()) {
                    return;
                } else {
                    iZ2 = this.f9792a.z();
                }
            } while (iZ2 == this.f9793b);
            this.f9795d = iZ2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.d();
        }
        int iD2 = this.f9792a.d() + this.f9792a.A();
        do {
            yVar.p0(this.f9792a.r());
        } while (this.f9792a.d() < iD2);
        V(iD2);
    }

    @Override // com.google.protobuf.e1
    public void P(List<Integer> list) throws IOException {
        int iZ;
        int iZ2;
        if (!(list instanceof y)) {
            int iB = r1.b(this.f9793b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.f9792a.n()));
                    if (this.f9792a.e()) {
                        return;
                    } else {
                        iZ = this.f9792a.z();
                    }
                } while (iZ == this.f9793b);
                this.f9795d = iZ;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.d();
            }
            int iD = this.f9792a.d() + this.f9792a.A();
            do {
                list.add(Integer.valueOf(this.f9792a.n()));
            } while (this.f9792a.d() < iD);
            V(iD);
            return;
        }
        y yVar = (y) list;
        int iB2 = r1.b(this.f9793b);
        if (iB2 == 0) {
            do {
                yVar.p0(this.f9792a.n());
                if (this.f9792a.e()) {
                    return;
                } else {
                    iZ2 = this.f9792a.z();
                }
            } while (iZ2 == this.f9793b);
            this.f9795d = iZ2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.d();
        }
        int iD2 = this.f9792a.d() + this.f9792a.A();
        do {
            yVar.p0(this.f9792a.n());
        } while (this.f9792a.d() < iD2);
        V(iD2);
    }

    public void U(List<String> list, boolean z) throws IOException {
        int iZ;
        int iZ2;
        if (r1.b(this.f9793b) != 2) {
            throw InvalidProtocolBufferException.d();
        }
        if (!(list instanceof f0) || z) {
            do {
                list.add(z ? M() : o());
                if (this.f9792a.e()) {
                    return;
                } else {
                    iZ = this.f9792a.z();
                }
            } while (iZ == this.f9793b);
            this.f9795d = iZ;
            return;
        }
        f0 f0Var = (f0) list;
        do {
            f0Var.h0(B());
            if (this.f9792a.e()) {
                return;
            } else {
                iZ2 = this.f9792a.z();
            }
        } while (iZ2 == this.f9793b);
        this.f9795d = iZ2;
    }

    @Override // com.google.protobuf.e1
    public int a() {
        return this.f9793b;
    }

    @Override // com.google.protobuf.e1
    public void b(List<Integer> list) throws IOException {
        int iZ;
        int iZ2;
        if (!(list instanceof y)) {
            int iB = r1.b(this.f9793b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.f9792a.v()));
                    if (this.f9792a.e()) {
                        return;
                    } else {
                        iZ = this.f9792a.z();
                    }
                } while (iZ == this.f9793b);
                this.f9795d = iZ;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.d();
            }
            int iD = this.f9792a.d() + this.f9792a.A();
            do {
                list.add(Integer.valueOf(this.f9792a.v()));
            } while (this.f9792a.d() < iD);
            V(iD);
            return;
        }
        y yVar = (y) list;
        int iB2 = r1.b(this.f9793b);
        if (iB2 == 0) {
            do {
                yVar.p0(this.f9792a.v());
                if (this.f9792a.e()) {
                    return;
                } else {
                    iZ2 = this.f9792a.z();
                }
            } while (iZ2 == this.f9793b);
            this.f9795d = iZ2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.d();
        }
        int iD2 = this.f9792a.d() + this.f9792a.A();
        do {
            yVar.p0(this.f9792a.v());
        } while (this.f9792a.d() < iD2);
        V(iD2);
    }

    @Override // com.google.protobuf.e1
    public int c() throws IOException {
        W(0);
        return this.f9792a.n();
    }

    @Override // com.google.protobuf.e1
    public long d() throws IOException {
        W(0);
        return this.f9792a.B();
    }

    @Override // com.google.protobuf.e1
    public void e(List<Integer> list) throws IOException {
        int iZ;
        int iZ2;
        if (!(list instanceof y)) {
            int iB = r1.b(this.f9793b);
            if (iB == 2) {
                int iA = this.f9792a.A();
                X(iA);
                int iD = this.f9792a.d() + iA;
                do {
                    list.add(Integer.valueOf(this.f9792a.o()));
                } while (this.f9792a.d() < iD);
                return;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.d();
            }
            do {
                list.add(Integer.valueOf(this.f9792a.o()));
                if (this.f9792a.e()) {
                    return;
                } else {
                    iZ = this.f9792a.z();
                }
            } while (iZ == this.f9793b);
            this.f9795d = iZ;
            return;
        }
        y yVar = (y) list;
        int iB2 = r1.b(this.f9793b);
        if (iB2 == 2) {
            int iA2 = this.f9792a.A();
            X(iA2);
            int iD2 = this.f9792a.d() + iA2;
            do {
                yVar.p0(this.f9792a.o());
            } while (this.f9792a.d() < iD2);
            return;
        }
        if (iB2 != 5) {
            throw InvalidProtocolBufferException.d();
        }
        do {
            yVar.p0(this.f9792a.o());
            if (this.f9792a.e()) {
                return;
            } else {
                iZ2 = this.f9792a.z();
            }
        } while (iZ2 == this.f9793b);
        this.f9795d = iZ2;
    }

    @Override // com.google.protobuf.e1
    public long f() throws IOException {
        W(1);
        return this.f9792a.p();
    }

    @Override // com.google.protobuf.e1
    public void g(List<Integer> list) throws IOException {
        int iZ;
        int iZ2;
        if (!(list instanceof y)) {
            int iB = r1.b(this.f9793b);
            if (iB == 2) {
                int iA = this.f9792a.A();
                X(iA);
                int iD = this.f9792a.d() + iA;
                do {
                    list.add(Integer.valueOf(this.f9792a.t()));
                } while (this.f9792a.d() < iD);
                return;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.d();
            }
            do {
                list.add(Integer.valueOf(this.f9792a.t()));
                if (this.f9792a.e()) {
                    return;
                } else {
                    iZ = this.f9792a.z();
                }
            } while (iZ == this.f9793b);
            this.f9795d = iZ;
            return;
        }
        y yVar = (y) list;
        int iB2 = r1.b(this.f9793b);
        if (iB2 == 2) {
            int iA2 = this.f9792a.A();
            X(iA2);
            int iD2 = this.f9792a.d() + iA2;
            do {
                yVar.p0(this.f9792a.t());
            } while (this.f9792a.d() < iD2);
            return;
        }
        if (iB2 != 5) {
            throw InvalidProtocolBufferException.d();
        }
        do {
            yVar.p0(this.f9792a.t());
            if (this.f9792a.e()) {
                return;
            } else {
                iZ2 = this.f9792a.z();
            }
        } while (iZ2 == this.f9793b);
        this.f9795d = iZ2;
    }

    @Override // com.google.protobuf.e1
    public int h() throws IOException {
        W(0);
        return this.f9792a.v();
    }

    @Override // com.google.protobuf.e1
    public void i(List<Long> list) throws IOException {
        int iZ;
        int iZ2;
        if (!(list instanceof h0)) {
            int iB = r1.b(this.f9793b);
            if (iB == 0) {
                do {
                    list.add(Long.valueOf(this.f9792a.w()));
                    if (this.f9792a.e()) {
                        return;
                    } else {
                        iZ = this.f9792a.z();
                    }
                } while (iZ == this.f9793b);
                this.f9795d = iZ;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.d();
            }
            int iD = this.f9792a.d() + this.f9792a.A();
            do {
                list.add(Long.valueOf(this.f9792a.w()));
            } while (this.f9792a.d() < iD);
            V(iD);
            return;
        }
        h0 h0Var = (h0) list;
        int iB2 = r1.b(this.f9793b);
        if (iB2 == 0) {
            do {
                h0Var.f(this.f9792a.w());
                if (this.f9792a.e()) {
                    return;
                } else {
                    iZ2 = this.f9792a.z();
                }
            } while (iZ2 == this.f9793b);
            this.f9795d = iZ2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.d();
        }
        int iD2 = this.f9792a.d() + this.f9792a.A();
        do {
            h0Var.f(this.f9792a.w());
        } while (this.f9792a.d() < iD2);
        V(iD2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.e1
    public <T> void j(List<T> list, f1<T> f1Var, o oVar) throws IOException {
        int iZ;
        if (r1.b(this.f9793b) != 3) {
            throw InvalidProtocolBufferException.d();
        }
        int i = this.f9793b;
        do {
            list.add(S(f1Var, oVar));
            if (this.f9792a.e() || this.f9795d != 0) {
                return;
            } else {
                iZ = this.f9792a.z();
            }
        } while (iZ == i);
        this.f9795d = iZ;
    }

    @Override // com.google.protobuf.e1
    public long k() throws IOException {
        W(0);
        return this.f9792a.w();
    }

    @Override // com.google.protobuf.e1
    public void l(List<Integer> list) throws IOException {
        int iZ;
        int iZ2;
        if (!(list instanceof y)) {
            int iB = r1.b(this.f9793b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.f9792a.A()));
                    if (this.f9792a.e()) {
                        return;
                    } else {
                        iZ = this.f9792a.z();
                    }
                } while (iZ == this.f9793b);
                this.f9795d = iZ;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.d();
            }
            int iD = this.f9792a.d() + this.f9792a.A();
            do {
                list.add(Integer.valueOf(this.f9792a.A()));
            } while (this.f9792a.d() < iD);
            V(iD);
            return;
        }
        y yVar = (y) list;
        int iB2 = r1.b(this.f9793b);
        if (iB2 == 0) {
            do {
                yVar.p0(this.f9792a.A());
                if (this.f9792a.e()) {
                    return;
                } else {
                    iZ2 = this.f9792a.z();
                }
            } while (iZ2 == this.f9793b);
            this.f9795d = iZ2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.d();
        }
        int iD2 = this.f9792a.d() + this.f9792a.A();
        do {
            yVar.p0(this.f9792a.A());
        } while (this.f9792a.d() < iD2);
        V(iD2);
    }

    @Override // com.google.protobuf.e1
    public <T> T m(Class<T> cls, o oVar) throws IOException {
        W(2);
        return (T) T(b1.a().d(cls), oVar);
    }

    @Override // com.google.protobuf.e1
    public void n(List<Boolean> list) throws IOException {
        int iZ;
        int iZ2;
        if (!(list instanceof f)) {
            int iB = r1.b(this.f9793b);
            if (iB == 0) {
                do {
                    list.add(Boolean.valueOf(this.f9792a.k()));
                    if (this.f9792a.e()) {
                        return;
                    } else {
                        iZ = this.f9792a.z();
                    }
                } while (iZ == this.f9793b);
                this.f9795d = iZ;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.d();
            }
            int iD = this.f9792a.d() + this.f9792a.A();
            do {
                list.add(Boolean.valueOf(this.f9792a.k()));
            } while (this.f9792a.d() < iD);
            V(iD);
            return;
        }
        f fVar = (f) list;
        int iB2 = r1.b(this.f9793b);
        if (iB2 == 0) {
            do {
                fVar.f(this.f9792a.k());
                if (this.f9792a.e()) {
                    return;
                } else {
                    iZ2 = this.f9792a.z();
                }
            } while (iZ2 == this.f9793b);
            this.f9795d = iZ2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.d();
        }
        int iD2 = this.f9792a.d() + this.f9792a.A();
        do {
            fVar.f(this.f9792a.k());
        } while (this.f9792a.d() < iD2);
        V(iD2);
    }

    @Override // com.google.protobuf.e1
    public String o() throws IOException {
        W(2);
        return this.f9792a.x();
    }

    @Override // com.google.protobuf.e1
    public int p() throws IOException {
        W(5);
        return this.f9792a.o();
    }

    @Override // com.google.protobuf.e1
    public <T> T q(Class<T> cls, o oVar) throws IOException {
        W(3);
        return (T) S(b1.a().d(cls), oVar);
    }

    @Override // com.google.protobuf.e1
    public boolean r() throws IOException {
        W(0);
        return this.f9792a.k();
    }

    @Override // com.google.protobuf.e1
    public double readDouble() throws IOException {
        W(1);
        return this.f9792a.m();
    }

    @Override // com.google.protobuf.e1
    public float readFloat() throws IOException {
        W(5);
        return this.f9792a.q();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.e1
    public <T> void s(List<T> list, f1<T> f1Var, o oVar) throws IOException {
        int iZ;
        if (r1.b(this.f9793b) != 2) {
            throw InvalidProtocolBufferException.d();
        }
        int i = this.f9793b;
        do {
            list.add(T(f1Var, oVar));
            if (this.f9792a.e() || this.f9795d != 0) {
                return;
            } else {
                iZ = this.f9792a.z();
            }
        } while (iZ == i);
        this.f9795d = iZ;
    }

    @Override // com.google.protobuf.e1
    public int t() throws IOException {
        int i = this.f9795d;
        if (i != 0) {
            this.f9793b = i;
            this.f9795d = 0;
        } else {
            this.f9793b = this.f9792a.z();
        }
        int i2 = this.f9793b;
        if (i2 == 0 || i2 == this.f9794c) {
            return Integer.MAX_VALUE;
        }
        return r1.a(i2);
    }

    @Override // com.google.protobuf.e1
    public void u(List<String> list) throws IOException {
        U(list, false);
    }

    @Override // com.google.protobuf.e1
    public long v() throws IOException {
        W(1);
        return this.f9792a.u();
    }

    @Override // com.google.protobuf.e1
    public <T> T w(f1<T> f1Var, o oVar) throws IOException {
        W(2);
        return (T) T(f1Var, oVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.e1
    public <K, V> void x(Map<K, V> map, j0.a<K, V> aVar, o oVar) throws IOException {
        W(2);
        int iJ = this.f9792a.j(this.f9792a.A());
        Object objR = aVar.f9801b;
        Object objR2 = aVar.f9803d;
        while (true) {
            try {
                int iT = t();
                if (iT == Integer.MAX_VALUE || this.f9792a.e()) {
                    break;
                }
                if (iT == 1) {
                    objR = R(aVar.f9800a, null, null);
                } else if (iT != 2) {
                    try {
                        if (!F()) {
                            throw new InvalidProtocolBufferException("Unable to parse map entry.");
                        }
                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                        if (!F()) {
                            throw new InvalidProtocolBufferException("Unable to parse map entry.");
                        }
                    }
                } else {
                    objR2 = R(aVar.f9802c, aVar.f9803d.getClass(), oVar);
                }
            } catch (Throwable th) {
                this.f9792a.i(iJ);
                throw th;
            }
        }
        map.put(objR, objR2);
        this.f9792a.i(iJ);
    }

    @Override // com.google.protobuf.e1
    public void y(List<Long> list) throws IOException {
        int iZ;
        int iZ2;
        if (!(list instanceof h0)) {
            int iB = r1.b(this.f9793b);
            if (iB == 0) {
                do {
                    list.add(Long.valueOf(this.f9792a.B()));
                    if (this.f9792a.e()) {
                        return;
                    } else {
                        iZ = this.f9792a.z();
                    }
                } while (iZ == this.f9793b);
                this.f9795d = iZ;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.d();
            }
            int iD = this.f9792a.d() + this.f9792a.A();
            do {
                list.add(Long.valueOf(this.f9792a.B()));
            } while (this.f9792a.d() < iD);
            V(iD);
            return;
        }
        h0 h0Var = (h0) list;
        int iB2 = r1.b(this.f9793b);
        if (iB2 == 0) {
            do {
                h0Var.f(this.f9792a.B());
                if (this.f9792a.e()) {
                    return;
                } else {
                    iZ2 = this.f9792a.z();
                }
            } while (iZ2 == this.f9793b);
            this.f9795d = iZ2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.d();
        }
        int iD2 = this.f9792a.d() + this.f9792a.A();
        do {
            h0Var.f(this.f9792a.B());
        } while (this.f9792a.d() < iD2);
        V(iD2);
    }

    @Override // com.google.protobuf.e1
    public void z(List<String> list) throws IOException {
        U(list, true);
    }
}
