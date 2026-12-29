package com.google.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: ExtensionRegistryLite.java */
/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f9822b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile o f9823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final o f9824d = new o(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<a, x.e<?, ?>> f9825a;

    /* JADX INFO: compiled from: ExtensionRegistryLite.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f9826a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f9827b;

        a(Object obj, int i) {
            this.f9826a = obj;
            this.f9827b = i;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f9826a == aVar.f9826a && this.f9827b == aVar.f9827b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f9826a) * 65535) + this.f9827b;
        }
    }

    o() {
        this.f9825a = new HashMap();
    }

    public static o b() {
        o oVarA = f9823c;
        if (oVarA == null) {
            synchronized (o.class) {
                oVarA = f9823c;
                if (oVarA == null) {
                    oVarA = f9822b ? n.a() : f9824d;
                    f9823c = oVarA;
                }
            }
        }
        return oVarA;
    }

    public <ContainingType extends q0> x.e<ContainingType, ?> a(ContainingType containingtype, int i) {
        return (x.e) this.f9825a.get(new a(containingtype, i));
    }

    o(boolean z) {
        this.f9825a = Collections.emptyMap();
    }
}
