package com.google.android.gms.internal.clearcut;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class g3 extends m3 {
    private final /* synthetic */ d3 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private g3(d3 d3Var) {
        super(d3Var, null);
        this.g = d3Var;
    }

    /* synthetic */ g3(d3 d3Var, e3 e3Var) {
        this(d3Var);
    }

    @Override // com.google.android.gms.internal.clearcut.m3, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<Map.Entry<K, V>> iterator() {
        return new f3(this.g, null);
    }
}
