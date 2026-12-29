package com.google.android.gms.internal.drive;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class x5 extends d6 {
    private final /* synthetic */ u5 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private x5(u5 u5Var) {
        super(u5Var, null);
        this.g = u5Var;
    }

    @Override // com.google.android.gms.internal.drive.d6, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<Map.Entry<K, V>> iterator() {
        return new w5(this.g, null);
    }

    /* synthetic */ x5(u5 u5Var, v5 v5Var) {
        this(u5Var);
    }
}
