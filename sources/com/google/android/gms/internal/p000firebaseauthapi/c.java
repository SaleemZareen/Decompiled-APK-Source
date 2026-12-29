package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class c extends kl<String> implements RandomAccess, d {
    private static final c h;
    private final List<Object> g;

    static {
        c cVar = new c(10);
        h = cVar;
        cVar.zzb();
    }

    public c() {
        this(10);
    }

    private static String d(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return obj instanceof bm ? ((bm) obj).A(hn.f5899a) : hn.d((byte[]) obj);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d
    public final void K0(bm bmVar) {
        b();
        this.g.add(bmVar);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d
    public final d a() {
        return zza() ? new y0(this) : this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i, Object obj) {
        b();
        this.g.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.kl, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection<? extends String> collection) {
        b();
        if (collection instanceof d) {
            collection = ((d) collection).zzh();
        }
        boolean zAddAll = this.g.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final String get(int i) {
        Object obj = this.g.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof bm) {
            bm bmVar = (bm) obj;
            String strA = bmVar.A(hn.f5899a);
            if (bmVar.n()) {
                this.g.set(i, strA);
            }
            return strA;
        }
        byte[] bArr = (byte[]) obj;
        String strD = hn.d(bArr);
        if (hn.c(bArr)) {
            this.g.set(i, strD);
        }
        return strD;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.kl, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        b();
        this.g.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.gn
    public final /* bridge */ /* synthetic */ gn m(int i) {
        if (i < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(this.g);
        return new c((ArrayList<Object>) arrayList);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.kl, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        b();
        Object objRemove = this.g.remove(i);
        ((AbstractList) this).modCount++;
        return d(objRemove);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        b();
        return d(this.g.set(i, (String) obj));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.g.size();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d
    public final Object u(int i) {
        return this.g.get(i);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d
    public final List<?> zzh() {
        return Collections.unmodifiableList(this.g);
    }

    public c(int i) {
        this.g = new ArrayList(i);
    }

    private c(ArrayList<Object> arrayList) {
        this.g = arrayList;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.kl, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }
}
