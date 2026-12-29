package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l9 f5852a;

    private f2(l9 l9Var) {
        this.f5852a = l9Var;
    }

    public static f2 a(e2 e2Var) {
        return new f2(e2Var.b().u());
    }

    public static f2 b() {
        return new f2(p9.D());
    }

    private final synchronized o9 g(g9 g9Var) throws GeneralSecurityException {
        m9 m9VarD;
        c9 c9VarE = w2.e(g9Var);
        int i = i();
        ha haVarA = g9Var.A();
        if (haVarA == ha.UNKNOWN_PREFIX) {
            throw new GeneralSecurityException("unknown output prefix type");
        }
        m9VarD = o9.D();
        m9VarD.k(c9VarE);
        m9VarD.t(i);
        m9VarD.s(d9.ENABLED);
        m9VarD.u(haVarA);
        return m9VarD.h();
    }

    private final synchronized boolean h(int i) {
        boolean z;
        Iterator<o9> it = this.f5852a.s().iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            if (it.next().B() == i) {
                z = true;
                break;
            }
        }
        return z;
    }

    private final synchronized int i() {
        int iJ;
        iJ = j();
        while (h(iJ)) {
            iJ = j();
        }
        return iJ;
    }

    private static int j() {
        SecureRandom secureRandom = new SecureRandom();
        byte[] bArr = new byte[4];
        int i = 0;
        while (i == 0) {
            secureRandom.nextBytes(bArr);
            i = ((bArr[0] & 127) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        }
        return i;
    }

    public final synchronized e2 c() throws GeneralSecurityException {
        return e2.a(this.f5852a.h());
    }

    public final synchronized f2 d(a2 a2Var) throws GeneralSecurityException {
        e(a2Var.a(), false);
        return this;
    }

    @Deprecated
    public final synchronized int e(g9 g9Var, boolean z) throws GeneralSecurityException {
        o9 o9VarG;
        o9VarG = g(g9Var);
        this.f5852a.v(o9VarG);
        return o9VarG.B();
    }

    public final synchronized f2 f(int i) throws GeneralSecurityException {
        for (int i2 = 0; i2 < this.f5852a.t(); i2++) {
            o9 o9VarU = this.f5852a.u(i2);
            if (o9VarU.B() == i) {
                if (!o9VarU.A().equals(d9.ENABLED)) {
                    StringBuilder sb = new StringBuilder(63);
                    sb.append("cannot set key as primary because it's not enabled: ");
                    sb.append(i);
                    throw new GeneralSecurityException(sb.toString());
                }
                this.f5852a.k(i);
            }
        }
        StringBuilder sb2 = new StringBuilder(26);
        sb2.append("key not found: ");
        sb2.append(i);
        throw new GeneralSecurityException(sb2.toString());
        return this;
    }
}
