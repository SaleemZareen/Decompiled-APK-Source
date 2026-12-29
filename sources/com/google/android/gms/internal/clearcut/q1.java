package com.google.android.gms.internal.clearcut;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class q1 extends t<String> implements r1, RandomAccess {
    private static final q1 h;
    private final List<Object> g;

    static {
        q1 q1Var = new q1();
        h = q1Var;
        q1Var.k();
    }

    public q1() {
        this(10);
    }

    public q1(int i) {
        this((ArrayList<Object>) new ArrayList(i));
    }

    private q1(ArrayList<Object> arrayList) {
        this.g = arrayList;
    }

    private static String c(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return obj instanceof a0 ? ((a0) obj).t() : g1.h((byte[]) obj);
    }

    @Override // com.google.android.gms.internal.clearcut.j1
    public final /* synthetic */ j1 P(int i) {
        if (i < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(this.g);
        return new q1((ArrayList<Object>) arrayList);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        b();
        this.g.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.clearcut.t, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection<? extends String> collection) {
        b();
        if (collection instanceof r1) {
            collection = ((r1) collection).v0();
        }
        boolean zAddAll = this.g.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // com.google.android.gms.internal.clearcut.t, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    @Override // com.google.android.gms.internal.clearcut.t, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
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
        if (obj instanceof a0) {
            a0 a0Var = (a0) obj;
            String strT = a0Var.t();
            if (a0Var.f()) {
                this.g.set(i, strT);
            }
            return strT;
        }
        byte[] bArr = (byte[]) obj;
        String strH = g1.h(bArr);
        if (g1.g(bArr)) {
            this.g.set(i, strH);
        }
        return strH;
    }

    @Override // com.google.android.gms.internal.clearcut.r1
    public final r1 i1() {
        return h() ? new v3(this) : this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        b();
        Object objRemove = this.g.remove(i);
        ((AbstractList) this).modCount++;
        return c(objRemove);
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

    @Override // com.google.android.gms.internal.clearcut.r1
    public final Object v(int i) {
        return this.g.get(i);
    }

    @Override // com.google.android.gms.internal.clearcut.r1
    public final List<?> v0() {
        return Collections.unmodifiableList(this.g);
    }
}
