package com.google.android.gms.internal.p000firebaseauthapi;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class o2<P> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentMap<n2, List<m2<P>>> f6015a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<P> f6016b;

    private o2(Class<P> cls) {
        this.f6016b = cls;
    }

    public static <P> o2<P> b(Class<P> cls) {
        return new o2<>(cls);
    }

    public final List<m2<P>> a(byte[] bArr) {
        List<m2<P>> list = this.f6015a.get(new n2(bArr, null));
        return list != null ? list : Collections.emptyList();
    }

    public final void c(m2<P> m2Var) {
        if (m2Var.b() != d9.ENABLED) {
            throw new IllegalArgumentException("the primary entry has to be ENABLED");
        }
        if (a(m2Var.d()).isEmpty()) {
            throw new IllegalArgumentException("the primary entry cannot be set to an entry which is not held by this primitive set");
        }
    }

    public final m2<P> d(P p, o9 o9Var) throws GeneralSecurityException {
        byte[] bArrArray;
        if (o9Var.A() != d9.ENABLED) {
            throw new GeneralSecurityException("only ENABLED key is allowed");
        }
        ha haVar = ha.UNKNOWN_PREFIX;
        int iOrdinal = o9Var.C().ordinal();
        if (iOrdinal == 1) {
            bArrArray = ByteBuffer.allocate(5).put((byte) 1).putInt(o9Var.B()).array();
        } else if (iOrdinal == 2) {
            bArrArray = ByteBuffer.allocate(5).put((byte) 0).putInt(o9Var.B()).array();
        } else if (iOrdinal != 3) {
            if (iOrdinal != 4) {
                throw new GeneralSecurityException("unknown output prefix type");
            }
            bArrArray = ByteBuffer.allocate(5).put((byte) 0).putInt(o9Var.B()).array();
        } else {
            bArrArray = u1.f6100a;
        }
        m2<P> m2Var = new m2<>(p, bArrArray, o9Var.A(), o9Var.C(), o9Var.B());
        ArrayList arrayList = new ArrayList();
        arrayList.add(m2Var);
        n2 n2Var = new n2(m2Var.d(), null);
        List<m2<P>> listPut = this.f6015a.put(n2Var, Collections.unmodifiableList(arrayList));
        if (listPut != null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(listPut);
            arrayList2.add(m2Var);
            this.f6015a.put(n2Var, Collections.unmodifiableList(arrayList2));
        }
        return m2Var;
    }

    public final Class<P> e() {
        return this.f6016b;
    }
}
