package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class p9 extends cn<p9, l9> implements u {
    private static final p9 zzf;
    private int zzb;
    private gn<o9> zze = cn.g();

    static {
        p9 p9Var = new p9();
        zzf = p9Var;
        cn.w(p9.class, p9Var);
    }

    private p9() {
    }

    public static p9 C(byte[] bArr, qm qmVar) throws zzzw {
        return (p9) cn.k(zzf, bArr, qmVar);
    }

    public static l9 D() {
        return zzf.s();
    }

    static /* synthetic */ void G(p9 p9Var, o9 o9Var) {
        o9Var.getClass();
        gn<o9> gnVar = p9Var.zze;
        if (!gnVar.zza()) {
            p9Var.zze = cn.h(gnVar);
        }
        p9Var.zze.add(o9Var);
    }

    public final int A() {
        return this.zze.size();
    }

    public final o9 B(int i) {
        return this.zze.get(i);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.cn
    protected final Object o(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return cn.x(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zzb", "zze", o9.class});
        }
        if (i2 == 3) {
            return new p9();
        }
        k9 k9Var = null;
        if (i2 == 4) {
            return new l9(k9Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }

    public final int y() {
        return this.zzb;
    }

    public final List<o9> z() {
        return this.zze;
    }
}
