package com.google.android.gms.internal.clearcut;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Binder;
import android.os.Build;
import android.os.UserManager;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public abstract class f<T> {
    private static final Object g = new Object();

    @SuppressLint({"StaticFieldLeak"})
    private static Context h;
    private static volatile Boolean i;
    private static volatile Boolean j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f5413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f5414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f5415c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final T f5416d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile c f5417e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile SharedPreferences f5418f;

    private f(p pVar, String str, T t) {
        this.f5417e = null;
        this.f5418f = null;
        if (pVar.f5462a == null && pVar.f5463b == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        if (pVar.f5462a != null && pVar.f5463b != null) {
            throw new IllegalArgumentException("Must pass one of SharedPreferences file name or ContentProvider URI");
        }
        this.f5413a = pVar;
        String strValueOf = String.valueOf(pVar.f5464c);
        String strValueOf2 = String.valueOf(str);
        this.f5415c = strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
        String strValueOf3 = String.valueOf(pVar.f5465d);
        String strValueOf4 = String.valueOf(str);
        this.f5414b = strValueOf4.length() != 0 ? strValueOf3.concat(strValueOf4) : new String(strValueOf3);
        this.f5416d = t;
    }

    /* synthetic */ f(p pVar, String str, Object obj, j jVar) {
        this(pVar, str, obj);
    }

    public static void b(Context context) {
        Context applicationContext;
        if (h == null) {
            synchronized (g) {
                if ((Build.VERSION.SDK_INT < 24 || !context.isDeviceProtectedStorage()) && (applicationContext = context.getApplicationContext()) != null) {
                    context = applicationContext;
                }
                if (h != context) {
                    i = null;
                }
                h = context;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> f<T> c(p pVar, String str, T t, o<T> oVar) {
        return new m(pVar, str, t, oVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static f<String> d(p pVar, String str, String str2) {
        return new l(pVar, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static f<Boolean> e(p pVar, String str, boolean z) {
        return new k(pVar, str, Boolean.valueOf(z));
    }

    private static <V> V g(n<V> nVar) {
        try {
            return nVar.e();
        } catch (SecurityException unused) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                return nVar.e();
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }
    }

    static boolean h(final String str, boolean z) {
        final boolean z2 = false;
        if (p()) {
            return ((Boolean) g(new n(str, z2) { // from class: com.google.android.gms.internal.clearcut.i

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final String f5432a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private final boolean f5433b = false;

                {
                    this.f5432a = str;
                }

                @Override // com.google.android.gms.internal.clearcut.n
                public final Object e() {
                    return Boolean.valueOf(u5.h(f.h.getContentResolver(), this.f5432a, this.f5433b));
                }
            })).booleanValue();
        }
        return false;
    }

    @TargetApi(24)
    private final T n() {
        boolean zBooleanValue;
        if (h("gms:phenotype:phenotype_flag:debug_bypass_phenotype", false)) {
            String strValueOf = String.valueOf(this.f5414b);
            Log.w("PhenotypeFlag", strValueOf.length() != 0 ? "Bypass reading Phenotype values for flag: ".concat(strValueOf) : new String("Bypass reading Phenotype values for flag: "));
        } else if (this.f5413a.f5463b != null) {
            if (this.f5417e == null) {
                this.f5417e = c.a(h.getContentResolver(), this.f5413a.f5463b);
            }
            final c cVar = this.f5417e;
            String str = (String) g(new n(this, cVar) { // from class: com.google.android.gms.internal.clearcut.g

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final f f5424a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private final c f5425b;

                {
                    this.f5424a = this;
                    this.f5425b = cVar;
                }

                @Override // com.google.android.gms.internal.clearcut.n
                public final Object e() {
                    return this.f5425b.c().get(this.f5424a.f5414b);
                }
            });
            if (str != null) {
                return m(str);
            }
        } else if (this.f5413a.f5462a != null) {
            if (Build.VERSION.SDK_INT < 24 || h.isDeviceProtectedStorage()) {
                zBooleanValue = true;
            } else {
                if (j == null || !j.booleanValue()) {
                    j = Boolean.valueOf(((UserManager) h.getSystemService(UserManager.class)).isUserUnlocked());
                }
                zBooleanValue = j.booleanValue();
            }
            if (!zBooleanValue) {
                return null;
            }
            if (this.f5418f == null) {
                this.f5418f = h.getSharedPreferences(this.f5413a.f5462a, 0);
            }
            SharedPreferences sharedPreferences = this.f5418f;
            if (sharedPreferences.contains(this.f5414b)) {
                return f(sharedPreferences);
            }
        }
        return null;
    }

    private final T o() {
        String str;
        if (this.f5413a.f5466e || !p() || (str = (String) g(new n(this) { // from class: com.google.android.gms.internal.clearcut.h

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final f f5429a;

            {
                this.f5429a = this;
            }

            @Override // com.google.android.gms.internal.clearcut.n
            public final Object e() {
                return this.f5429a.q();
            }
        })) == null) {
            return null;
        }
        return m(str);
    }

    private static boolean p() {
        if (i == null) {
            Context context = h;
            if (context == null) {
                return false;
            }
            i = Boolean.valueOf(androidx.core.content.b.a(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0);
        }
        return i.booleanValue();
    }

    public final T a() {
        if (h == null) {
            throw new IllegalStateException("Must call PhenotypeFlag.init() first");
        }
        if (this.f5413a.f5467f) {
            T tO = o();
            if (tO != null) {
                return tO;
            }
            T tN = n();
            if (tN != null) {
                return tN;
            }
        } else {
            T tN2 = n();
            if (tN2 != null) {
                return tN2;
            }
            T tO2 = o();
            if (tO2 != null) {
                return tO2;
            }
        }
        return this.f5416d;
    }

    protected abstract T f(SharedPreferences sharedPreferences);

    protected abstract T m(String str);

    final /* synthetic */ String q() {
        return u5.c(h.getContentResolver(), this.f5415c, null);
    }
}
