package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class s5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile s5 f6444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile s5 f6445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final s5 f6446d = new s5(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<r5, e6<?, ?>> f6447a;

    s5() {
        this.f6447a = new HashMap();
    }

    public static s5 a() {
        s5 s5Var = f6444b;
        if (s5Var == null) {
            synchronized (s5.class) {
                s5Var = f6444b;
                if (s5Var == null) {
                    s5Var = f6446d;
                    f6444b = s5Var;
                }
            }
        }
        return s5Var;
    }

    public static s5 b() {
        s5 s5Var = f6445c;
        if (s5Var != null) {
            return s5Var;
        }
        synchronized (s5.class) {
            s5 s5Var2 = f6445c;
            if (s5Var2 != null) {
                return s5Var2;
            }
            s5 s5VarB = a6.b(s5.class);
            f6445c = s5VarB;
            return s5VarB;
        }
    }

    public final <ContainingType extends h7> e6<ContainingType, ?> c(ContainingType containingtype, int i) {
        return (e6) this.f6447a.get(new r5(containingtype, i));
    }

    s5(boolean z) {
        this.f6447a = Collections.emptyMap();
    }
}
