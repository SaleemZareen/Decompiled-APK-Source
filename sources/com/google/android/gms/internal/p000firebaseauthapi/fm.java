package com.google.android.gms.internal.p000firebaseauthapi;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class fm implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final em f5865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5867c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f5868d = 0;

    private fm(em emVar) {
        hn.b(emVar, "input");
        this.f5865a = emVar;
        emVar.f5844b = this;
    }

    private final <T> T H(g0<T> g0Var, qm qmVar) throws IOException {
        int iO = ((dm) this.f5865a).o();
        em emVar = this.f5865a;
        if (emVar.f5843a >= 100) {
            throw new zzzw("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int iH = emVar.h(iO);
        T tZza = g0Var.zza();
        this.f5865a.f5843a++;
        g0Var.h(tZza, this, qmVar);
        g0Var.c(tZza);
        this.f5865a.b(0);
        em emVar2 = this.f5865a;
        emVar2.f5843a--;
        emVar2.i(iH);
        return tZza;
    }

    private final <T> T I(g0<T> g0Var, qm qmVar) throws IOException {
        int i = this.f5867c;
        this.f5867c = ((this.f5866b >>> 3) << 3) | 4;
        try {
            T tZza = g0Var.zza();
            g0Var.h(tZza, this, qmVar);
            g0Var.c(tZza);
            if (this.f5866b != this.f5867c) {
                throw zzzw.h();
            }
            this.f5867c = i;
            return tZza;
        } catch (Throwable th) {
            this.f5867c = i;
            throw th;
        }
    }

    private final void J(int i) throws IOException {
        if (this.f5865a.k() != i) {
            throw zzzw.b();
        }
    }

    private static final void K(int i) throws IOException {
        if ((i & 3) != 0) {
            throw zzzw.h();
        }
    }

    private static final void L(int i) throws IOException {
        if ((i & 7) != 0) {
            throw zzzw.h();
        }
    }

    public static fm M(em emVar) {
        fm fmVar = emVar.f5844b;
        return fmVar != null ? fmVar : new fm(emVar);
    }

    private final void m(int i) throws IOException {
        if ((this.f5866b & 7) != i) {
            throw zzzw.g();
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f0
    public final void A(List<Long> list) throws IOException {
        int iA;
        int iA2;
        if (!(list instanceof i)) {
            int i = this.f5866b & 7;
            if (i == 1) {
                do {
                    list.add(Long.valueOf(((dm) this.f5865a).s()));
                    if (this.f5865a.j()) {
                        return;
                    } else {
                        iA = this.f5865a.a();
                    }
                } while (iA == this.f5866b);
                this.f5868d = iA;
                return;
            }
            if (i != 2) {
                throw zzzw.g();
            }
            int iO = ((dm) this.f5865a).o();
            L(iO);
            int iK = this.f5865a.k() + iO;
            do {
                list.add(Long.valueOf(((dm) this.f5865a).s()));
            } while (this.f5865a.k() < iK);
            return;
        }
        i iVar = (i) list;
        int i2 = this.f5866b & 7;
        if (i2 == 1) {
            do {
                iVar.d(((dm) this.f5865a).s());
                if (this.f5865a.j()) {
                    return;
                } else {
                    iA2 = this.f5865a.a();
                }
            } while (iA2 == this.f5866b);
            this.f5868d = iA2;
            return;
        }
        if (i2 != 2) {
            throw zzzw.g();
        }
        int iO2 = ((dm) this.f5865a).o();
        L(iO2);
        int iK2 = this.f5865a.k() + iO2;
        do {
            iVar.d(((dm) this.f5865a).s());
        } while (this.f5865a.k() < iK2);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f0
    public final void B(List<Long> list) throws IOException {
        int iA;
        int iA2;
        if (!(list instanceof i)) {
            int i = this.f5866b & 7;
            if (i == 0) {
                do {
                    list.add(Long.valueOf(em.n(((dm) this.f5865a).p())));
                    if (this.f5865a.j()) {
                        return;
                    } else {
                        iA = this.f5865a.a();
                    }
                } while (iA == this.f5866b);
                this.f5868d = iA;
                return;
            }
            if (i != 2) {
                throw zzzw.g();
            }
            int iK = this.f5865a.k() + ((dm) this.f5865a).o();
            do {
                list.add(Long.valueOf(em.n(((dm) this.f5865a).p())));
            } while (this.f5865a.k() < iK);
            J(iK);
            return;
        }
        i iVar = (i) list;
        int i2 = this.f5866b & 7;
        if (i2 == 0) {
            do {
                iVar.d(em.n(((dm) this.f5865a).p()));
                if (this.f5865a.j()) {
                    return;
                } else {
                    iA2 = this.f5865a.a();
                }
            } while (iA2 == this.f5866b);
            this.f5868d = iA2;
            return;
        }
        if (i2 != 2) {
            throw zzzw.g();
        }
        int iK2 = this.f5865a.k() + ((dm) this.f5865a).o();
        do {
            iVar.d(em.n(((dm) this.f5865a).p()));
        } while (this.f5865a.k() < iK2);
        J(iK2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.p000firebaseauthapi.f0
    public final <T> void C(List<T> list, g0<T> g0Var, qm qmVar) throws IOException {
        int iA;
        int i = this.f5866b;
        if ((i & 7) != 3) {
            throw zzzw.g();
        }
        do {
            list.add(I(g0Var, qmVar));
            if (this.f5865a.j() || this.f5868d != 0) {
                return;
            } else {
                iA = this.f5865a.a();
            }
        } while (iA == i);
        this.f5868d = iA;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f0
    public final void D(List<Integer> list) throws IOException {
        int iA;
        int iA2;
        if (!(list instanceof dn)) {
            int i = this.f5866b & 7;
            if (i == 0) {
                do {
                    list.add(Integer.valueOf(((dm) this.f5865a).o()));
                    if (this.f5865a.j()) {
                        return;
                    } else {
                        iA = this.f5865a.a();
                    }
                } while (iA == this.f5866b);
                this.f5868d = iA;
                return;
            }
            if (i != 2) {
                throw zzzw.g();
            }
            int iK = this.f5865a.k() + ((dm) this.f5865a).o();
            do {
                list.add(Integer.valueOf(((dm) this.f5865a).o()));
            } while (this.f5865a.k() < iK);
            J(iK);
            return;
        }
        dn dnVar = (dn) list;
        int i2 = this.f5866b & 7;
        if (i2 == 0) {
            do {
                dnVar.d(((dm) this.f5865a).o());
                if (this.f5865a.j()) {
                    return;
                } else {
                    iA2 = this.f5865a.a();
                }
            } while (iA2 == this.f5866b);
            this.f5868d = iA2;
            return;
        }
        if (i2 != 2) {
            throw zzzw.g();
        }
        int iK2 = this.f5865a.k() + ((dm) this.f5865a).o();
        do {
            dnVar.d(((dm) this.f5865a).o());
        } while (this.f5865a.k() < iK2);
        J(iK2);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f0
    public final void E(List<Long> list) throws IOException {
        int iA;
        int iA2;
        if (!(list instanceof i)) {
            int i = this.f5866b & 7;
            if (i == 0) {
                do {
                    list.add(Long.valueOf(((dm) this.f5865a).p()));
                    if (this.f5865a.j()) {
                        return;
                    } else {
                        iA = this.f5865a.a();
                    }
                } while (iA == this.f5866b);
                this.f5868d = iA;
                return;
            }
            if (i != 2) {
                throw zzzw.g();
            }
            int iK = this.f5865a.k() + ((dm) this.f5865a).o();
            do {
                list.add(Long.valueOf(((dm) this.f5865a).p()));
            } while (this.f5865a.k() < iK);
            J(iK);
            return;
        }
        i iVar = (i) list;
        int i2 = this.f5866b & 7;
        if (i2 == 0) {
            do {
                iVar.d(((dm) this.f5865a).p());
                if (this.f5865a.j()) {
                    return;
                } else {
                    iA2 = this.f5865a.a();
                }
            } while (iA2 == this.f5866b);
            this.f5868d = iA2;
            return;
        }
        if (i2 != 2) {
            throw zzzw.g();
        }
        int iK2 = this.f5865a.k() + ((dm) this.f5865a).o();
        do {
            iVar.d(((dm) this.f5865a).p());
        } while (this.f5865a.k() < iK2);
        J(iK2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.p000firebaseauthapi.f0
    public final <T> void F(List<T> list, g0<T> g0Var, qm qmVar) throws IOException {
        int iA;
        int i = this.f5866b;
        if ((i & 7) != 2) {
            throw zzzw.g();
        }
        do {
            list.add(H(g0Var, qmVar));
            if (this.f5865a.j() || this.f5868d != 0) {
                return;
            } else {
                iA = this.f5865a.a();
            }
        } while (iA == i);
        this.f5868d = iA;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f0
    public final void G(List<Integer> list) throws IOException {
        int iA;
        int iA2;
        if (!(list instanceof dn)) {
            int i = this.f5866b & 7;
            if (i == 0) {
                do {
                    list.add(Integer.valueOf(((dm) this.f5865a).o()));
                    if (this.f5865a.j()) {
                        return;
                    } else {
                        iA = this.f5865a.a();
                    }
                } while (iA == this.f5866b);
                this.f5868d = iA;
                return;
            }
            if (i != 2) {
                throw zzzw.g();
            }
            int iK = this.f5865a.k() + ((dm) this.f5865a).o();
            do {
                list.add(Integer.valueOf(((dm) this.f5865a).o()));
            } while (this.f5865a.k() < iK);
            J(iK);
            return;
        }
        dn dnVar = (dn) list;
        int i2 = this.f5866b & 7;
        if (i2 == 0) {
            do {
                dnVar.d(((dm) this.f5865a).o());
                if (this.f5865a.j()) {
                    return;
                } else {
                    iA2 = this.f5865a.a();
                }
            } while (iA2 == this.f5866b);
            this.f5868d = iA2;
            return;
        }
        if (i2 != 2) {
            throw zzzw.g();
        }
        int iK2 = this.f5865a.k() + ((dm) this.f5865a).o();
        do {
            dnVar.d(((dm) this.f5865a).o());
        } while (this.f5865a.k() < iK2);
        J(iK2);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f0
    public final int a() throws IOException {
        m(0);
        return ((dm) this.f5865a).o();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f0
    public final long b() throws IOException {
        m(1);
        return ((dm) this.f5865a).s();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f0
    public final int c() throws IOException {
        m(5);
        return ((dm) this.f5865a).r();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f0
    public final int d() throws IOException {
        m(0);
        return ((dm) this.f5865a).o();
    }

    public final void e(List<String> list, boolean z) throws IOException {
        int iA;
        int iA2;
        if ((this.f5866b & 7) != 2) {
            throw zzzw.g();
        }
        if (!(list instanceof d) || z) {
            do {
                list.add(z ? f() : g());
                if (this.f5865a.j()) {
                    return;
                } else {
                    iA = this.f5865a.a();
                }
            } while (iA == this.f5866b);
            this.f5868d = iA;
            return;
        }
        d dVar = (d) list;
        do {
            dVar.K0(i());
            if (this.f5865a.j()) {
                return;
            } else {
                iA2 = this.f5865a.a();
            }
        } while (iA2 == this.f5866b);
        this.f5868d = iA2;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f0
    public final String f() throws IOException {
        m(2);
        return this.f5865a.f();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f0
    public final String g() throws IOException {
        m(2);
        return this.f5865a.e();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f0
    public final long h() throws IOException {
        m(1);
        return ((dm) this.f5865a).s();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f0
    public final bm i() throws IOException {
        m(2);
        return this.f5865a.g();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f0
    public final int j() throws IOException {
        m(0);
        return ((dm) this.f5865a).o();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f0
    public final int k() throws IOException {
        m(0);
        return em.m(((dm) this.f5865a).o());
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f0
    public final long l() throws IOException {
        m(0);
        return em.n(((dm) this.f5865a).p());
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f0
    public final int n() throws IOException {
        m(5);
        return ((dm) this.f5865a).r();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f0
    public final void o(List<Integer> list) throws IOException {
        int iA;
        int iA2;
        if (!(list instanceof dn)) {
            int i = this.f5866b & 7;
            if (i == 0) {
                do {
                    list.add(Integer.valueOf(em.m(((dm) this.f5865a).o())));
                    if (this.f5865a.j()) {
                        return;
                    } else {
                        iA = this.f5865a.a();
                    }
                } while (iA == this.f5866b);
                this.f5868d = iA;
                return;
            }
            if (i != 2) {
                throw zzzw.g();
            }
            int iK = this.f5865a.k() + ((dm) this.f5865a).o();
            do {
                list.add(Integer.valueOf(em.m(((dm) this.f5865a).o())));
            } while (this.f5865a.k() < iK);
            J(iK);
            return;
        }
        dn dnVar = (dn) list;
        int i2 = this.f5866b & 7;
        if (i2 == 0) {
            do {
                dnVar.d(em.m(((dm) this.f5865a).o()));
                if (this.f5865a.j()) {
                    return;
                } else {
                    iA2 = this.f5865a.a();
                }
            } while (iA2 == this.f5866b);
            this.f5868d = iA2;
            return;
        }
        if (i2 != 2) {
            throw zzzw.g();
        }
        int iK2 = this.f5865a.k() + ((dm) this.f5865a).o();
        do {
            dnVar.d(em.m(((dm) this.f5865a).o()));
        } while (this.f5865a.k() < iK2);
        J(iK2);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f0
    public final <T> T p(g0<T> g0Var, qm qmVar) throws IOException {
        m(3);
        return (T) I(g0Var, qmVar);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f0
    public final void q(List<Integer> list) throws IOException {
        int iA;
        int iA2;
        if (!(list instanceof dn)) {
            int i = this.f5866b & 7;
            if (i == 0) {
                do {
                    list.add(Integer.valueOf(((dm) this.f5865a).o()));
                    if (this.f5865a.j()) {
                        return;
                    } else {
                        iA = this.f5865a.a();
                    }
                } while (iA == this.f5866b);
                this.f5868d = iA;
                return;
            }
            if (i != 2) {
                throw zzzw.g();
            }
            int iK = this.f5865a.k() + ((dm) this.f5865a).o();
            do {
                list.add(Integer.valueOf(((dm) this.f5865a).o()));
            } while (this.f5865a.k() < iK);
            J(iK);
            return;
        }
        dn dnVar = (dn) list;
        int i2 = this.f5866b & 7;
        if (i2 == 0) {
            do {
                dnVar.d(((dm) this.f5865a).o());
                if (this.f5865a.j()) {
                    return;
                } else {
                    iA2 = this.f5865a.a();
                }
            } while (iA2 == this.f5866b);
            this.f5868d = iA2;
            return;
        }
        if (i2 != 2) {
            throw zzzw.g();
        }
        int iK2 = this.f5865a.k() + ((dm) this.f5865a).o();
        do {
            dnVar.d(((dm) this.f5865a).o());
        } while (this.f5865a.k() < iK2);
        J(iK2);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f0
    public final void r(List<Float> list) throws IOException {
        int iA;
        int iA2;
        if (!(list instanceof xm)) {
            int i = this.f5866b & 7;
            if (i == 2) {
                int iO = ((dm) this.f5865a).o();
                K(iO);
                int iK = this.f5865a.k() + iO;
                do {
                    list.add(Float.valueOf(Float.intBitsToFloat(((dm) this.f5865a).r())));
                } while (this.f5865a.k() < iK);
                return;
            }
            if (i != 5) {
                throw zzzw.g();
            }
            do {
                list.add(Float.valueOf(Float.intBitsToFloat(((dm) this.f5865a).r())));
                if (this.f5865a.j()) {
                    return;
                } else {
                    iA = this.f5865a.a();
                }
            } while (iA == this.f5866b);
            this.f5868d = iA;
            return;
        }
        xm xmVar = (xm) list;
        int i2 = this.f5866b & 7;
        if (i2 == 2) {
            int iO2 = ((dm) this.f5865a).o();
            K(iO2);
            int iK2 = this.f5865a.k() + iO2;
            do {
                xmVar.c(Float.intBitsToFloat(((dm) this.f5865a).r()));
            } while (this.f5865a.k() < iK2);
            return;
        }
        if (i2 != 5) {
            throw zzzw.g();
        }
        do {
            xmVar.c(Float.intBitsToFloat(((dm) this.f5865a).r()));
            if (this.f5865a.j()) {
                return;
            } else {
                iA2 = this.f5865a.a();
            }
        } while (iA2 == this.f5866b);
        this.f5868d = iA2;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f0
    public final void s(List<Boolean> list) throws IOException {
        int iA;
        int iA2;
        if (!(list instanceof ol)) {
            int i = this.f5866b & 7;
            if (i == 0) {
                do {
                    list.add(Boolean.valueOf(this.f5865a.d()));
                    if (this.f5865a.j()) {
                        return;
                    } else {
                        iA = this.f5865a.a();
                    }
                } while (iA == this.f5866b);
                this.f5868d = iA;
                return;
            }
            if (i != 2) {
                throw zzzw.g();
            }
            int iK = this.f5865a.k() + ((dm) this.f5865a).o();
            do {
                list.add(Boolean.valueOf(this.f5865a.d()));
            } while (this.f5865a.k() < iK);
            J(iK);
            return;
        }
        ol olVar = (ol) list;
        int i2 = this.f5866b & 7;
        if (i2 == 0) {
            do {
                olVar.c(this.f5865a.d());
                if (this.f5865a.j()) {
                    return;
                } else {
                    iA2 = this.f5865a.a();
                }
            } while (iA2 == this.f5866b);
            this.f5868d = iA2;
            return;
        }
        if (i2 != 2) {
            throw zzzw.g();
        }
        int iK2 = this.f5865a.k() + ((dm) this.f5865a).o();
        do {
            olVar.c(this.f5865a.d());
        } while (this.f5865a.k() < iK2);
        J(iK2);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f0
    public final void t(List<Long> list) throws IOException {
        int iA;
        int iA2;
        if (!(list instanceof i)) {
            int i = this.f5866b & 7;
            if (i == 0) {
                do {
                    list.add(Long.valueOf(((dm) this.f5865a).p()));
                    if (this.f5865a.j()) {
                        return;
                    } else {
                        iA = this.f5865a.a();
                    }
                } while (iA == this.f5866b);
                this.f5868d = iA;
                return;
            }
            if (i != 2) {
                throw zzzw.g();
            }
            int iK = this.f5865a.k() + ((dm) this.f5865a).o();
            do {
                list.add(Long.valueOf(((dm) this.f5865a).p()));
            } while (this.f5865a.k() < iK);
            J(iK);
            return;
        }
        i iVar = (i) list;
        int i2 = this.f5866b & 7;
        if (i2 == 0) {
            do {
                iVar.d(((dm) this.f5865a).p());
                if (this.f5865a.j()) {
                    return;
                } else {
                    iA2 = this.f5865a.a();
                }
            } while (iA2 == this.f5866b);
            this.f5868d = iA2;
            return;
        }
        if (i2 != 2) {
            throw zzzw.g();
        }
        int iK2 = this.f5865a.k() + ((dm) this.f5865a).o();
        do {
            iVar.d(((dm) this.f5865a).p());
        } while (this.f5865a.k() < iK2);
        J(iK2);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f0
    public final <T> T u(g0<T> g0Var, qm qmVar) throws IOException {
        m(2);
        return (T) H(g0Var, qmVar);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f0
    public final void v(List<Long> list) throws IOException {
        int iA;
        int iA2;
        if (!(list instanceof i)) {
            int i = this.f5866b & 7;
            if (i == 1) {
                do {
                    list.add(Long.valueOf(((dm) this.f5865a).s()));
                    if (this.f5865a.j()) {
                        return;
                    } else {
                        iA = this.f5865a.a();
                    }
                } while (iA == this.f5866b);
                this.f5868d = iA;
                return;
            }
            if (i != 2) {
                throw zzzw.g();
            }
            int iO = ((dm) this.f5865a).o();
            L(iO);
            int iK = this.f5865a.k() + iO;
            do {
                list.add(Long.valueOf(((dm) this.f5865a).s()));
            } while (this.f5865a.k() < iK);
            return;
        }
        i iVar = (i) list;
        int i2 = this.f5866b & 7;
        if (i2 == 1) {
            do {
                iVar.d(((dm) this.f5865a).s());
                if (this.f5865a.j()) {
                    return;
                } else {
                    iA2 = this.f5865a.a();
                }
            } while (iA2 == this.f5866b);
            this.f5868d = iA2;
            return;
        }
        if (i2 != 2) {
            throw zzzw.g();
        }
        int iO2 = ((dm) this.f5865a).o();
        L(iO2);
        int iK2 = this.f5865a.k() + iO2;
        do {
            iVar.d(((dm) this.f5865a).s());
        } while (this.f5865a.k() < iK2);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f0
    public final void w(List<Double> list) throws IOException {
        int iA;
        int iA2;
        if (!(list instanceof mm)) {
            int i = this.f5866b & 7;
            if (i == 1) {
                do {
                    list.add(Double.valueOf(Double.longBitsToDouble(((dm) this.f5865a).s())));
                    if (this.f5865a.j()) {
                        return;
                    } else {
                        iA = this.f5865a.a();
                    }
                } while (iA == this.f5866b);
                this.f5868d = iA;
                return;
            }
            if (i != 2) {
                throw zzzw.g();
            }
            int iO = ((dm) this.f5865a).o();
            L(iO);
            int iK = this.f5865a.k() + iO;
            do {
                list.add(Double.valueOf(Double.longBitsToDouble(((dm) this.f5865a).s())));
            } while (this.f5865a.k() < iK);
            return;
        }
        mm mmVar = (mm) list;
        int i2 = this.f5866b & 7;
        if (i2 == 1) {
            do {
                mmVar.c(Double.longBitsToDouble(((dm) this.f5865a).s()));
                if (this.f5865a.j()) {
                    return;
                } else {
                    iA2 = this.f5865a.a();
                }
            } while (iA2 == this.f5866b);
            this.f5868d = iA2;
            return;
        }
        if (i2 != 2) {
            throw zzzw.g();
        }
        int iO2 = ((dm) this.f5865a).o();
        L(iO2);
        int iK2 = this.f5865a.k() + iO2;
        do {
            mmVar.c(Double.longBitsToDouble(((dm) this.f5865a).s()));
        } while (this.f5865a.k() < iK2);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f0
    public final void x(List<bm> list) throws IOException {
        int iA;
        if ((this.f5866b & 7) != 2) {
            throw zzzw.g();
        }
        do {
            list.add(i());
            if (this.f5865a.j()) {
                return;
            } else {
                iA = this.f5865a.a();
            }
        } while (iA == this.f5866b);
        this.f5868d = iA;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f0
    public final void y(List<Integer> list) throws IOException {
        int iA;
        int iA2;
        if (!(list instanceof dn)) {
            int i = this.f5866b & 7;
            if (i == 2) {
                int iO = ((dm) this.f5865a).o();
                K(iO);
                int iK = this.f5865a.k() + iO;
                do {
                    list.add(Integer.valueOf(((dm) this.f5865a).r()));
                } while (this.f5865a.k() < iK);
                return;
            }
            if (i != 5) {
                throw zzzw.g();
            }
            do {
                list.add(Integer.valueOf(((dm) this.f5865a).r()));
                if (this.f5865a.j()) {
                    return;
                } else {
                    iA = this.f5865a.a();
                }
            } while (iA == this.f5866b);
            this.f5868d = iA;
            return;
        }
        dn dnVar = (dn) list;
        int i2 = this.f5866b & 7;
        if (i2 == 2) {
            int iO2 = ((dm) this.f5865a).o();
            K(iO2);
            int iK2 = this.f5865a.k() + iO2;
            do {
                dnVar.d(((dm) this.f5865a).r());
            } while (this.f5865a.k() < iK2);
            return;
        }
        if (i2 != 5) {
            throw zzzw.g();
        }
        do {
            dnVar.d(((dm) this.f5865a).r());
            if (this.f5865a.j()) {
                return;
            } else {
                iA2 = this.f5865a.a();
            }
        } while (iA2 == this.f5866b);
        this.f5868d = iA2;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f0
    public final void z(List<Integer> list) throws IOException {
        int iA;
        int iA2;
        if (!(list instanceof dn)) {
            int i = this.f5866b & 7;
            if (i == 2) {
                int iO = ((dm) this.f5865a).o();
                K(iO);
                int iK = this.f5865a.k() + iO;
                do {
                    list.add(Integer.valueOf(((dm) this.f5865a).r()));
                } while (this.f5865a.k() < iK);
                return;
            }
            if (i != 5) {
                throw zzzw.g();
            }
            do {
                list.add(Integer.valueOf(((dm) this.f5865a).r()));
                if (this.f5865a.j()) {
                    return;
                } else {
                    iA = this.f5865a.a();
                }
            } while (iA == this.f5866b);
            this.f5868d = iA;
            return;
        }
        dn dnVar = (dn) list;
        int i2 = this.f5866b & 7;
        if (i2 == 2) {
            int iO2 = ((dm) this.f5865a).o();
            K(iO2);
            int iK2 = this.f5865a.k() + iO2;
            do {
                dnVar.d(((dm) this.f5865a).r());
            } while (this.f5865a.k() < iK2);
            return;
        }
        if (i2 != 5) {
            throw zzzw.g();
        }
        do {
            dnVar.d(((dm) this.f5865a).r());
            if (this.f5865a.j()) {
                return;
            } else {
                iA2 = this.f5865a.a();
            }
        } while (iA2 == this.f5866b);
        this.f5868d = iA2;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f0
    public final int zzb() throws IOException {
        int iA = this.f5868d;
        if (iA != 0) {
            this.f5866b = iA;
            this.f5868d = 0;
        } else {
            iA = this.f5865a.a();
            this.f5866b = iA;
        }
        if (iA == 0 || iA == this.f5867c) {
            return Integer.MAX_VALUE;
        }
        return iA >>> 3;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f0
    public final int zzc() {
        return this.f5866b;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f0
    public final boolean zzd() throws IOException {
        int i;
        if (this.f5865a.j() || (i = this.f5866b) == this.f5867c) {
            return false;
        }
        return this.f5865a.c(i);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f0
    public final double zze() throws IOException {
        m(1);
        return Double.longBitsToDouble(((dm) this.f5865a).s());
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f0
    public final float zzf() throws IOException {
        m(5);
        return Float.intBitsToFloat(((dm) this.f5865a).r());
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f0
    public final long zzg() throws IOException {
        m(0);
        return ((dm) this.f5865a).p();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f0
    public final long zzh() throws IOException {
        m(0);
        return ((dm) this.f5865a).p();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f0
    public final boolean zzl() throws IOException {
        m(0);
        return this.f5865a.d();
    }
}
