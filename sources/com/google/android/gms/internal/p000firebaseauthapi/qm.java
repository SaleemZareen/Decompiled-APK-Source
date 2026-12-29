package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class qm {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile qm f6059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final qm f6060c = new qm(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<pm, bn<?, ?>> f6061a;

    qm() {
        this.f6061a = new HashMap();
    }

    public static qm a() {
        qm qmVar = f6059b;
        if (qmVar == null) {
            synchronized (qm.class) {
                qmVar = f6059b;
                if (qmVar == null) {
                    qmVar = f6060c;
                    f6059b = qmVar;
                }
            }
        }
        return qmVar;
    }

    public final <ContainingType extends t> bn<ContainingType, ?> b(ContainingType containingtype, int i) {
        return (bn) this.f6061a.get(new pm(containingtype, i));
    }

    qm(boolean z) {
        this.f6061a = Collections.emptyMap();
    }
}
