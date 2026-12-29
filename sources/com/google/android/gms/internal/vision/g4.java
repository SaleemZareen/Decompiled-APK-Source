package com.google.android.gms.internal.vision;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
final class g4 extends m4 {
    private final /* synthetic */ f4 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private g4(f4 f4Var) {
        super(f4Var, null);
        this.g = f4Var;
    }

    @Override // com.google.android.gms.internal.vision.m4, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<Map.Entry<K, V>> iterator() {
        return new h4(this.g, null);
    }

    /* synthetic */ g4(f4 f4Var, e4 e4Var) {
        this(f4Var);
    }
}
