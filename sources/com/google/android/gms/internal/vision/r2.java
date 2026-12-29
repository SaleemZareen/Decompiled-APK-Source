package com.google.android.gms.internal.vision;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
public final class r2 extends q0<String> implements u2, RandomAccess {
    private static final r2 h;
    private final List<Object> g;

    static {
        r2 r2Var = new r2();
        h = r2Var;
        r2Var.zzb();
    }

    public r2() {
        this(10);
    }

    private static String c(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return obj instanceof x0 ? ((x0) obj).r() : g2.i((byte[]) obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        b();
        this.g.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.vision.q0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    @Override // com.google.android.gms.internal.vision.q0, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        b();
        this.g.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        Object obj = this.g.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof x0) {
            x0 x0Var = (x0) obj;
            String strR = x0Var.r();
            if (x0Var.zzc()) {
                this.g.set(i, strR);
            }
            return strR;
        }
        byte[] bArr = (byte[]) obj;
        String strI = g2.i(bArr);
        if (g2.h(bArr)) {
            this.g.set(i, strI);
        }
        return strI;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        b();
        return c(this.g.set(i, (String) obj));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.g.size();
    }

    @Override // com.google.android.gms.internal.vision.u2
    public final void z0(x0 x0Var) {
        b();
        this.g.add(x0Var);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.vision.u2
    public final Object zzb(int i) {
        return this.g.get(i);
    }

    @Override // com.google.android.gms.internal.vision.u2
    public final List<?> zzd() {
        return Collections.unmodifiableList(this.g);
    }

    @Override // com.google.android.gms.internal.vision.u2
    public final u2 zze() {
        return zza() ? new w4(this) : this;
    }

    public r2(int i) {
        this((ArrayList<Object>) new ArrayList(i));
    }

    @Override // com.google.android.gms.internal.vision.q0, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection<? extends String> collection) {
        b();
        if (collection instanceof u2) {
            collection = ((u2) collection).zzd();
        }
        boolean zAddAll = this.g.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // com.google.android.gms.internal.vision.q0, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        b();
        Object objRemove = this.g.remove(i);
        ((AbstractList) this).modCount++;
        return c(objRemove);
    }

    @Override // com.google.android.gms.internal.vision.l2
    public final /* synthetic */ l2 zza(int i) {
        if (i < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(this.g);
        return new r2((ArrayList<Object>) arrayList);
    }

    private r2(ArrayList<Object> arrayList) {
        this.g = arrayList;
    }
}
