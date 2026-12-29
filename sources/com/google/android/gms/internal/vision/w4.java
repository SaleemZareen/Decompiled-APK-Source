package com.google.android.gms.internal.vision;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
public final class w4 extends AbstractList<String> implements u2, RandomAccess {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final u2 f6654f;

    public w4(u2 u2Var) {
        this.f6654f = u2Var;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.f6654f.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<String> iterator() {
        return new y4(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<String> listIterator(int i) {
        return new v4(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6654f.size();
    }

    @Override // com.google.android.gms.internal.vision.u2
    public final void z0(x0 x0Var) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.vision.u2
    public final Object zzb(int i) {
        return this.f6654f.zzb(i);
    }

    @Override // com.google.android.gms.internal.vision.u2
    public final List<?> zzd() {
        return this.f6654f.zzd();
    }

    @Override // com.google.android.gms.internal.vision.u2
    public final u2 zze() {
        return this;
    }
}
