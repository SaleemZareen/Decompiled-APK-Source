package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class y0 extends AbstractList<String> implements RandomAccess, d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d f6165f;

    public y0(d dVar) {
        this.f6165f = dVar;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d
    public final void K0(bm bmVar) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d
    public final d a() {
        return this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        return ((c) this.f6165f).get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<String> iterator() {
        return new x0(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<String> listIterator(int i) {
        return new w0(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6165f.size();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d
    public final Object u(int i) {
        return this.f6165f.u(i);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d
    public final List<?> zzh() {
        return this.f6165f.zzh();
    }
}
