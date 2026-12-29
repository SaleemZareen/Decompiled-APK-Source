package com.google.android.gms.internal.clearcut;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class v3 extends AbstractList<String> implements r1, RandomAccess {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final r1 f5515f;

    public v3(r1 r1Var) {
        this.f5515f = r1Var;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.f5515f.get(i);
    }

    @Override // com.google.android.gms.internal.clearcut.r1
    public final r1 i1() {
        return this;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<String> iterator() {
        return new x3(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<String> listIterator(int i) {
        return new w3(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f5515f.size();
    }

    @Override // com.google.android.gms.internal.clearcut.r1
    public final Object v(int i) {
        return this.f5515f.v(i);
    }

    @Override // com.google.android.gms.internal.clearcut.r1
    public final List<?> v0() {
        return this.f5515f.v0();
    }
}
