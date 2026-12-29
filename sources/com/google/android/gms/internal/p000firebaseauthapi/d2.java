package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.internal.p000firebaseauthapi.t;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d2<KeyProtoT extends t> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<KeyProtoT> f5791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, c2<?, KeyProtoT>> f5792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Class<?> f5793c;

    @SafeVarargs
    protected d2(Class<KeyProtoT> cls, c2<?, KeyProtoT>... c2VarArr) {
        this.f5791a = cls;
        HashMap map = new HashMap();
        for (int i = 0; i <= 0; i++) {
            c2<?, KeyProtoT> c2Var = c2VarArr[i];
            if (map.containsKey(c2Var.a())) {
                String strValueOf = String.valueOf(c2Var.a().getCanonicalName());
                throw new IllegalArgumentException(strValueOf.length() != 0 ? "KeyTypeManager constructed with duplicate factories for primitive ".concat(strValueOf) : new String("KeyTypeManager constructed with duplicate factories for primitive "));
            }
            map.put(c2Var.a(), c2Var);
        }
        this.f5793c = c2VarArr[0].a();
        this.f5792b = Collections.unmodifiableMap(map);
    }

    public final Class<KeyProtoT> a() {
        return this.f5791a;
    }

    public abstract String b();

    public abstract b9 c();

    public abstract KeyProtoT d(bm bmVar) throws zzzw;

    public abstract void e(KeyProtoT keyprotot) throws GeneralSecurityException;

    public final <P> P f(KeyProtoT keyprotot, Class<P> cls) throws GeneralSecurityException {
        c2<?, KeyProtoT> c2Var = this.f5792b.get(cls);
        if (c2Var != null) {
            return (P) c2Var.b(keyprotot);
        }
        String canonicalName = cls.getCanonicalName();
        StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 41);
        sb.append("Requested primitive class ");
        sb.append(canonicalName);
        sb.append(" not supported.");
        throw new IllegalArgumentException(sb.toString());
    }

    public final Set<Class<?>> g() {
        return this.f5792b.keySet();
    }

    final Class<?> h() {
        return this.f5793c;
    }

    public b2<?, KeyProtoT> i() {
        throw new UnsupportedOperationException("Creating keys is not supported.");
    }
}
