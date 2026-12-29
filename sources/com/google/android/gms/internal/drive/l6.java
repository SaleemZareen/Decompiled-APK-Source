package com.google.android.gms.internal.drive;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class l6 extends AbstractList<String> implements l4, RandomAccess {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final l4 f5623f;

    public l6(l4 l4Var) {
        this.f5623f = l4Var;
    }

    @Override // com.google.android.gms.internal.drive.l4
    public final Object N0(int i) {
        return this.f5623f.N0(i);
    }

    @Override // com.google.android.gms.internal.drive.l4
    public final l4 T0() {
        return this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.f5623f.get(i);
    }

    @Override // com.google.android.gms.internal.drive.l4
    public final List<?> i0() {
        return this.f5623f.i0();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<String> iterator() {
        return new n6(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<String> listIterator(int i) {
        return new m6(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f5623f.size();
    }
}
