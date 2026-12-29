package com.google.android.gms.internal.p000firebaseauthapi;

import java.io.IOException;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class e2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p9 f5823a;

    private e2(p9 p9Var) {
        this.f5823a = p9Var;
    }

    static final e2 a(p9 p9Var) throws GeneralSecurityException {
        g(p9Var);
        return new e2(p9Var);
    }

    public static void g(p9 p9Var) throws GeneralSecurityException {
        if (p9Var == null || p9Var.A() <= 0) {
            throw new GeneralSecurityException("empty keyset");
        }
    }

    public static final e2 i(c5 c5Var, r1 r1Var) throws GeneralSecurityException, IOException {
        n8 n8VarB = c5Var.b();
        if (n8VarB == null || n8VarB.y().d() == 0) {
            throw new GeneralSecurityException("empty keyset");
        }
        try {
            p9 p9VarC = p9.C(r1Var.b(n8VarB.y().z(), new byte[0]), qm.a());
            g(p9VarC);
            return new e2(p9VarC);
        } catch (zzzw unused) {
            throw new GeneralSecurityException("invalid keyset, corrupted key material");
        }
    }

    final p9 b() {
        return this.f5823a;
    }

    public final u9 c() {
        return x2.a(this.f5823a);
    }

    public final void d(g2 g2Var, r1 r1Var) throws GeneralSecurityException, IOException {
        p9 p9Var = this.f5823a;
        byte[] bArrA = r1Var.a(p9Var.a(), new byte[0]);
        try {
            if (!p9.C(r1Var.b(bArrA, new byte[0]), qm.a()).equals(p9Var)) {
                throw new GeneralSecurityException("cannot encrypt keyset");
            }
            m8 m8VarA = n8.A();
            m8VarA.k(bm.t(bArrA));
            m8VarA.s(x2.a(p9Var));
            g2Var.b(m8VarA.h());
        } catch (zzzw unused) {
            throw new GeneralSecurityException("invalid keyset, corrupted key material");
        }
    }

    public final void e(g2 g2Var) throws GeneralSecurityException, IOException {
        for (o9 o9Var : this.f5823a.z()) {
            if (o9Var.z().A() == b9.UNKNOWN_KEYMATERIAL || o9Var.z().A() == b9.SYMMETRIC || o9Var.z().A() == b9.ASYMMETRIC_PRIVATE) {
                throw new GeneralSecurityException(String.format("keyset contains key material of type %s for type url %s", o9Var.z().A(), o9Var.z().y()));
            }
        }
        g2Var.a(this.f5823a);
    }

    public final e2 f() throws GeneralSecurityException {
        if (this.f5823a == null) {
            throw new GeneralSecurityException("cleartext keyset is not available");
        }
        l9 l9VarD = p9.D();
        for (o9 o9Var : this.f5823a.z()) {
            c9 c9VarZ = o9Var.z();
            if (c9VarZ.A() != b9.ASYMMETRIC_PRIVATE) {
                throw new GeneralSecurityException("The keyset contains a non-private key");
            }
            c9 c9VarG = w2.g(c9VarZ.y(), c9VarZ.z());
            w2.j(c9VarG);
            m9 m9VarD = o9.D();
            m9VarD.i(o9Var);
            m9VarD.k(c9VarG);
            l9VarD.v(m9VarD.h());
        }
        l9VarD.k(this.f5823a.y());
        return new e2(l9VarD.h());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <P> P h(Class<P> cls) throws GeneralSecurityException {
        Class<?> clsM = w2.m(cls);
        if (clsM == null) {
            String strValueOf = String.valueOf(cls.getName());
            throw new GeneralSecurityException(strValueOf.length() != 0 ? "No wrapper found for ".concat(strValueOf) : new String("No wrapper found for "));
        }
        x2.b(this.f5823a);
        o2 o2VarB = o2.b(clsM);
        for (o9 o9Var : this.f5823a.z()) {
            if (o9Var.A() == d9.ENABLED) {
                m2 m2VarD = o2VarB.d(w2.k(o9Var.z(), clsM), o9Var);
                if (o9Var.B() == this.f5823a.y()) {
                    o2VarB.c(m2VarD);
                }
            }
        }
        return (P) w2.l(o2VarB, cls);
    }

    public final String toString() {
        return x2.a(this.f5823a).toString();
    }
}
