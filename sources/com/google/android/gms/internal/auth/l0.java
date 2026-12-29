package com.google.android.gms.internal.auth;

import android.content.Context;
import android.net.Uri;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l0 {
    private static final Object g = new Object();
    private static volatile j0 h;
    private static final AtomicInteger i;
    public static final /* synthetic */ int j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final h0 f5294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f5295b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f5296c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile int f5297d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Object f5298e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f5299f;

    static {
        new AtomicReference();
        new n0(c0.f5245a, null);
        i = new AtomicInteger();
    }

    /* synthetic */ l0(h0 h0Var, String str, Object obj, boolean z, k0 k0Var) {
        if (h0Var.f5270b == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        this.f5294a = h0Var;
        this.f5295b = str;
        this.f5296c = obj;
        this.f5299f = true;
    }

    public static void d() {
        i.incrementAndGet();
    }

    public static void e(final Context context) {
        if (h == null) {
            Object obj = g;
            synchronized (obj) {
                if (h == null) {
                    synchronized (obj) {
                        j0 j0Var = h;
                        Context applicationContext = context.getApplicationContext();
                        if (applicationContext != null) {
                            context = applicationContext;
                        }
                        if (j0Var == null || j0Var.a() != context) {
                            o.d();
                            m0.c();
                            w.e();
                            h = new l(context, w0.a(new s0() { // from class: com.google.android.gms.internal.auth.b0
                                @Override // com.google.android.gms.internal.auth.s0
                                public final Object zza() {
                                    Context context2 = context;
                                    int i2 = l0.j;
                                    return x.a(context2);
                                }
                            }));
                            i.incrementAndGet();
                        }
                    }
                }
            }
        }
    }

    abstract Object a(Object obj);

    /* JADX WARN: Code duplicated, block: B:35:0x009a  */
    public final Object b() {
        t tVarB;
        String str;
        Object objA;
        if (!this.f5299f) {
            Objects.requireNonNull(this.f5295b, "flagName must not be null");
        }
        int i2 = i.get();
        if (this.f5297d < i2) {
            synchronized (this) {
                if (this.f5297d < i2) {
                    j0 j0Var = h;
                    if (j0Var == null) {
                        throw new IllegalStateException("Must call PhenotypeFlag.init() first");
                    }
                    h0 h0Var = this.f5294a;
                    boolean z = h0Var.f5274f;
                    if (h0Var.f5270b == null) {
                        Context contextA = j0Var.a();
                        String str2 = this.f5294a.f5269a;
                        tVarB = m0.b(contextA, null, new Runnable() { // from class: com.google.android.gms.internal.auth.a0
                            @Override // java.lang.Runnable
                            public final void run() {
                                l0.d();
                            }
                        });
                    } else if (y.a(j0Var.a(), this.f5294a.f5270b)) {
                        boolean z2 = this.f5294a.h;
                        tVarB = o.b(j0Var.a().getContentResolver(), this.f5294a.f5270b, new Runnable() { // from class: com.google.android.gms.internal.auth.a0
                            @Override // java.lang.Runnable
                            public final void run() {
                                l0.d();
                            }
                        });
                    } else {
                        tVarB = null;
                    }
                    Object objA2 = (tVarB == null || (objA = tVarB.a(c())) == null) ? null : a(objA);
                    if (objA2 == null) {
                        h0 h0Var2 = this.f5294a;
                        if (h0Var2.f5273e) {
                            objA2 = null;
                        } else {
                            p0 p0Var = h0Var2.i;
                            w wVarB = w.b(j0Var.a());
                            h0 h0Var3 = this.f5294a;
                            if (h0Var3.f5273e) {
                                str = null;
                            } else {
                                String str3 = h0Var3.f5271c;
                                str = this.f5295b;
                            }
                            String strC = wVarB.a(str);
                            if (strC != null) {
                                objA2 = a(strC);
                            } else {
                                objA2 = null;
                            }
                        }
                        if (objA2 == null) {
                            objA2 = this.f5296c;
                        }
                    }
                    q0 q0Var = (q0) j0Var.b().zza();
                    if (q0Var.b()) {
                        q qVar = (q) q0Var.a();
                        h0 h0Var4 = this.f5294a;
                        Uri uri = h0Var4.f5270b;
                        String str4 = h0Var4.f5269a;
                        String strA = qVar.a(uri, null, h0Var4.f5272d, this.f5295b);
                        objA2 = strA == null ? this.f5296c : a(strA);
                    }
                    this.f5298e = objA2;
                    this.f5297d = i2;
                }
            }
        }
        return this.f5298e;
    }

    public final String c() {
        String str = this.f5294a.f5272d;
        return this.f5295b;
    }
}
