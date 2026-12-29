package com.google.android.gms.common.api.internal;

import android.os.Looper;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<j<?>> f4859a = Collections.newSetFromMap(new WeakHashMap());

    public static <L> j<L> a(L l, Looper looper, String str) {
        com.google.android.gms.common.internal.p.l(l, "Listener must not be null");
        com.google.android.gms.common.internal.p.l(looper, "Looper must not be null");
        com.google.android.gms.common.internal.p.l(str, "Listener type must not be null");
        return new j<>(looper, l, str);
    }

    public static <L> j.a<L> b(L l, String str) {
        com.google.android.gms.common.internal.p.l(l, "Listener must not be null");
        com.google.android.gms.common.internal.p.l(str, "Listener type must not be null");
        com.google.android.gms.common.internal.p.h(str, "Listener type must not be empty");
        return new j.a<>(l, str);
    }

    public final <L> j<L> c(L l, Looper looper, String str) {
        j<L> jVarA = a(l, looper, "NO_TYPE");
        this.f4859a.add(jVarA);
        return jVarA;
    }

    public final void d() {
        Iterator<j<?>> it = this.f4859a.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        this.f4859a.clear();
    }
}
