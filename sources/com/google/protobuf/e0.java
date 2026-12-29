package com.google.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: LazyStringArrayList.java */
/* JADX INFO: loaded from: classes.dex */
public class e0 extends c<String> implements f0, RandomAccess {
    private static final e0 h;
    private final List<Object> g;

    static {
        e0 e0Var = new e0();
        h = e0Var;
        e0Var.T();
    }

    public e0() {
        this(10);
    }

    private static String d(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return obj instanceof h ? ((h) obj).C() : z.j((byte[]) obj);
    }

    @Override // com.google.protobuf.f0
    public f0 L0() {
        return M1() ? new o1(this) : this;
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void add(int i, String str) {
        b();
        this.g.add(i, str);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        b();
        this.g.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public String get(int i) {
        Object obj = this.g.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            String strC = hVar.C();
            if (hVar.n()) {
                this.g.set(i, strC);
            }
            return strC;
        }
        byte[] bArr = (byte[]) obj;
        String strJ = z.j(bArr);
        if (z.g(bArr)) {
            this.g.set(i, strJ);
        }
        return strJ;
    }

    @Override // com.google.protobuf.z.i
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public e0 p2(int i) {
        if (i < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(this.g);
        return new e0((ArrayList<Object>) arrayList);
    }

    @Override // com.google.protobuf.f0
    public void h0(h hVar) {
        b();
        this.g.add(hVar);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public String remove(int i) {
        b();
        Object objRemove = this.g.remove(i);
        ((AbstractList) this).modCount++;
        return d(objRemove);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public String set(int i, String str) {
        b();
        return d(this.g.set(i, str));
    }

    @Override // com.google.protobuf.f0
    public List<?> s1() {
        return Collections.unmodifiableList(this.g);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.g.size();
    }

    @Override // com.google.protobuf.f0
    public Object v(int i) {
        return this.g.get(i);
    }

    public e0(int i) {
        this((ArrayList<Object>) new ArrayList(i));
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    public boolean addAll(int i, Collection<? extends String> collection) {
        b();
        if (collection instanceof f0) {
            collection = ((f0) collection).s1();
        }
        boolean zAddAll = this.g.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    private e0(ArrayList<Object> arrayList) {
        this.g = arrayList;
    }
}
