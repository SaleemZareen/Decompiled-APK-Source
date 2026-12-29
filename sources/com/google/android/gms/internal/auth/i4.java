package com.google.android.gms.internal.auth;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
public final class i4 extends AbstractList implements RandomAccess, i2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final i2 f5279f;

    public i4(i2 i2Var) {
        this.f5279f = i2Var;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        return ((h2) this.f5279f).get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new h4(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        return new g4(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f5279f.size();
    }

    @Override // com.google.android.gms.internal.auth.i2
    public final i2 zze() {
        return this;
    }

    @Override // com.google.android.gms.internal.auth.i2
    public final List zzg() {
        return this.f5279f.zzg();
    }
}
