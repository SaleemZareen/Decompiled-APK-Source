package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class q6 extends r4<String> implements RandomAccess, r6 {
    private static final q6 h;
    private final List<Object> g;

    static {
        q6 q6Var = new q6(10);
        h = q6Var;
        q6Var.zzb();
    }

    public q6() {
        this(10);
    }

    private static String d(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return obj instanceof g5 ? ((g5) obj).r(n6.f6394a) : n6.d((byte[]) obj);
    }

    @Override // com.google.android.gms.internal.measurement.r6
    public final void F0(g5 g5Var) {
        b();
        this.g.add(g5Var);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.r6
    public final r6 a() {
        return zza() ? new m8(this) : this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i, Object obj) {
        b();
        this.g.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.r4, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection<? extends String> collection) {
        b();
        if (collection instanceof r6) {
            collection = ((r6) collection).zzh();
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
        if (obj instanceof g5) {
            g5 g5Var = (g5) obj;
            String strR = g5Var.r(n6.f6394a);
            if (g5Var.l()) {
                this.g.set(i, strR);
            }
            return strR;
        }
        byte[] bArr = (byte[]) obj;
        String strD = n6.d(bArr);
        if (n6.c(bArr)) {
            this.g.set(i, strD);
        }
        return strD;
    }

    @Override // com.google.android.gms.internal.measurement.r4, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        b();
        this.g.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.l6
    public final /* bridge */ /* synthetic */ l6 m(int i) {
        if (i < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(this.g);
        return new q6((ArrayList<Object>) arrayList);
    }

    @Override // com.google.android.gms.internal.measurement.r4, java.util.AbstractList, java.util.List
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

    @Override // com.google.android.gms.internal.measurement.r6
    public final Object u(int i) {
        return this.g.get(i);
    }

    @Override // com.google.android.gms.internal.measurement.r6
    public final List<?> zzh() {
        return Collections.unmodifiableList(this.g);
    }

    public q6(int i) {
        this.g = new ArrayList(i);
    }

    private q6(ArrayList<Object> arrayList) {
        this.g = arrayList;
    }

    @Override // com.google.android.gms.internal.measurement.r4, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }
}
