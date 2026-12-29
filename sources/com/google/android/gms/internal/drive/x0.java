package com.google.android.gms.internal.drive;

import java.util.Objects;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public final class x0 extends z3<x0, a> implements f5 {
    private static volatile n5<x0> zzhk;
    private static final x0 zzhp;
    private int zzhd;
    private byte zzhi = 2;
    private int zzhe = 1;
    private String zzhm = BuildConfig.FLAVOR;
    private long zzhn = -1;
    private long zzhg = -1;
    private int zzho = -1;

    public static final class a extends z3.a<x0, a> implements f5 {
        private a() {
            super(x0.zzhp);
        }

        public final a r(String str) {
            m();
            ((x0) this.g).z(str);
            return this;
        }

        public final a s(long j) {
            m();
            ((x0) this.g).A(j);
            return this;
        }

        public final a t(long j) {
            m();
            ((x0) this.g).r(j);
            return this;
        }

        public final a u(int i) {
            m();
            ((x0) this.g).B(1);
            return this;
        }

        public final a v(int i) {
            m();
            ((x0) this.g).C(i);
            return this;
        }

        /* synthetic */ a(y0 y0Var) {
            this();
        }
    }

    static {
        x0 x0Var = new x0();
        zzhp = x0Var;
        z3.m(x0.class, x0Var);
    }

    private x0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(long j) {
        this.zzhd |= 4;
        this.zzhn = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B(int i) {
        this.zzhd |= 1;
        this.zzhe = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C(int i) {
        this.zzhd |= 16;
        this.zzho = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r(long j) {
        this.zzhd |= 8;
        this.zzhg = j;
    }

    public static a v() {
        return zzhp.p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z(String str) {
        Objects.requireNonNull(str);
        this.zzhd |= 2;
        this.zzhm = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [com.google.android.gms.internal.drive.n5<com.google.android.gms.internal.drive.x0>, com.google.android.gms.internal.drive.z3$b] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    @Override // com.google.android.gms.internal.drive.z3
    protected final Object j(int i, Object obj, Object obj2) {
        ?? r3;
        y0 y0Var = null;
        switch (y0.f5694a[i - 1]) {
            case 1:
                return new x0();
            case 2:
                return new a(y0Var);
            case 3:
                return z3.k(zzhp, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0004\u0001Ԅ\u0000\u0002Ԉ\u0001\u0003Ԑ\u0002\u0004Ԑ\u0003\u0005\u0004\u0004", new Object[]{"zzhd", "zzhe", "zzhm", "zzhn", "zzhg", "zzho"});
            case 4:
                return zzhp;
            case 5:
                n5<x0> n5Var = zzhk;
                Object obj3 = n5Var;
                if (n5Var == null) {
                    synchronized (x0.class) {
                        n5<x0> n5Var2 = zzhk;
                        r3 = n5Var2;
                        if (n5Var2 == null) {
                            ?? bVar = new z3.b(zzhp);
                            zzhk = bVar;
                            r3 = bVar;
                        }
                        break;
                    }
                    obj3 = r3;
                }
                return obj3;
            case 6:
                return Byte.valueOf(this.zzhi);
            case 7:
                this.zzhi = (byte) (obj == null ? 0 : 1);
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
