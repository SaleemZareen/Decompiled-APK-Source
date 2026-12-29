package com.google.android.gms.internal.vision;

import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
public final class h extends c2<h, a> implements l3 {
    private static final h zzf;
    private static volatile w3<h> zzg;
    private int zzc;
    private String zzd = BuildConfig.FLAVOR;
    private String zze = BuildConfig.FLAVOR;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
    public static final class a extends c2.b<h, a> implements l3 {
        private a() {
            super(h.zzf);
        }

        public final a t(String str) {
            if (this.h) {
                q();
                this.h = false;
            }
            ((h) this.g).w(str);
            return this;
        }

        public final a u(String str) {
            if (this.h) {
                q();
                this.h = false;
            }
            ((h) this.g).z(str);
            return this;
        }

        /* synthetic */ a(x xVar) {
            this();
        }
    }

    static {
        h hVar = new h();
        zzf = hVar;
        c2.p(h.class, hVar);
    }

    private h() {
    }

    public static a u() {
        return zzf.r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w(String str) {
        str.getClass();
        this.zzc |= 1;
        this.zzd = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z(String str) {
        str.getClass();
        this.zzc |= 2;
        this.zze = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.vision.c2$a, com.google.android.gms.internal.vision.w3<com.google.android.gms.internal.vision.h>] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    @Override // com.google.android.gms.internal.vision.c2
    protected final Object m(int i, Object obj, Object obj2) {
        ?? r2;
        x xVar = null;
        switch (x.f6655a[i - 1]) {
            case 1:
                return new h();
            case 2:
                return new a(xVar);
            case 3:
                return c2.n(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                w3<h> w3Var = zzg;
                Object obj3 = w3Var;
                if (w3Var == null) {
                    synchronized (h.class) {
                        w3<h> w3Var2 = zzg;
                        r2 = w3Var2;
                        if (w3Var2 == null) {
                            ?? aVar = new c2.a(zzf);
                            zzg = aVar;
                            r2 = aVar;
                        }
                        break;
                    }
                    obj3 = r2;
                }
                return obj3;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
