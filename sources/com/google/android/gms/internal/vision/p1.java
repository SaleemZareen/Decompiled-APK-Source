package com.google.android.gms.internal.vision;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
public class p1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile p1 f6608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile p1 f6609c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final p1 f6610d = new p1(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<a, c2.d<?, ?>> f6611a;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f6612a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f6613b;

        a(Object obj, int i) {
            this.f6612a = obj;
            this.f6613b = i;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f6612a == aVar.f6612a && this.f6613b == aVar.f6613b;
        }

        public final int hashCode() {
            return (System.identityHashCode(this.f6612a) * 65535) + this.f6613b;
        }
    }

    p1() {
        this.f6611a = new HashMap();
    }

    public static p1 b() {
        p1 p1Var = f6608b;
        if (p1Var == null) {
            synchronized (p1.class) {
                p1Var = f6608b;
                if (p1Var == null) {
                    p1Var = f6610d;
                    f6608b = p1Var;
                }
            }
        }
        return p1Var;
    }

    public static p1 c() {
        p1 p1Var = f6609c;
        if (p1Var != null) {
            return p1Var;
        }
        synchronized (p1.class) {
            p1 p1Var2 = f6609c;
            if (p1Var2 != null) {
                return p1Var2;
            }
            p1 p1VarB = a2.b(p1.class);
            f6609c = p1VarB;
            return p1VarB;
        }
    }

    public final <ContainingType extends j3> c2.d<ContainingType, ?> a(ContainingType containingtype, int i) {
        return (c2.d) this.f6611a.get(new a(containingtype, i));
    }

    private p1(boolean z) {
        this.f6611a = Collections.emptyMap();
    }
}
