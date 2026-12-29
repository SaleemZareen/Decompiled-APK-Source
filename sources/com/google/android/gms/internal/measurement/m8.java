package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class m8 extends AbstractList<String> implements RandomAccess, r6 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final r6 f6391f;

    public m8(r6 r6Var) {
        this.f6391f = r6Var;
    }

    @Override // com.google.android.gms.internal.measurement.r6
    public final void F0(g5 g5Var) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.measurement.r6
    public final r6 a() {
        return this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        return ((q6) this.f6391f).get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<String> iterator() {
        return new l8(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<String> listIterator(int i) {
        return new j8(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6391f.size();
    }

    @Override // com.google.android.gms.internal.measurement.r6
    public final Object u(int i) {
        return this.f6391f.u(i);
    }

    @Override // com.google.android.gms.internal.measurement.r6
    public final List<?> zzh() {
        return this.f6391f.zzh();
    }
}
