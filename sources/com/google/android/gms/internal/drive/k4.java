package com.google.android.gms.internal.drive;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class k4 extends x2<String> implements l4, RandomAccess {
    private static final k4 h;
    private final List<Object> g;

    static {
        k4 k4Var = new k4();
        h = k4Var;
        k4Var.n0();
    }

    public k4() {
        this(10);
    }

    private static String c(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return obj instanceof a3 ? ((a3) obj).j() : b4.h((byte[]) obj);
    }

    @Override // com.google.android.gms.internal.drive.l4
    public final Object N0(int i) {
        return this.g.get(i);
    }

    @Override // com.google.android.gms.internal.drive.l4
    public final l4 T0() {
        return i() ? new l6(this) : this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        b();
        this.g.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.drive.x2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    @Override // com.google.android.gms.internal.drive.x2, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        b();
        this.g.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.drive.d4
    public final /* synthetic */ d4 e0(int i) {
        if (i < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(this.g);
        return new k4((ArrayList<Object>) arrayList);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        Object obj = this.g.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof a3) {
            a3 a3Var = (a3) obj;
            String strJ = a3Var.j();
            if (a3Var.l()) {
                this.g.set(i, strJ);
            }
            return strJ;
        }
        byte[] bArr = (byte[]) obj;
        String strH = b4.h(bArr);
        if (b4.f(bArr)) {
            this.g.set(i, strH);
        }
        return strH;
    }

    @Override // com.google.android.gms.internal.drive.l4
    public final List<?> i0() {
        return Collections.unmodifiableList(this.g);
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

    public k4(int i) {
        this((ArrayList<Object>) new ArrayList(i));
    }

    @Override // com.google.android.gms.internal.drive.x2, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection<? extends String> collection) {
        b();
        if (collection instanceof l4) {
            collection = ((l4) collection).i0();
        }
        boolean zAddAll = this.g.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        b();
        Object objRemove = this.g.remove(i);
        ((AbstractList) this).modCount++;
        return c(objRemove);
    }

    private k4(ArrayList<Object> arrayList) {
        this.g = arrayList;
    }
}
