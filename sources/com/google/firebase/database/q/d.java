package com.google.firebase.database.q;

import java.util.AbstractMap;
import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.EmptyStackException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.firebase:firebase-database-collection@@17.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class d<K, V> implements Iterator<Map.Entry<K, V>> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ArrayDeque<j<K, V>> f8611f = new ArrayDeque<>();
    private final boolean g;

    d(h<K, V> hVar, K k, Comparator<K> comparator, boolean z) {
        this.g = z;
        while (!hVar.isEmpty()) {
            int iCompare = k != null ? z ? comparator.compare(k, hVar.getKey()) : comparator.compare(hVar.getKey(), k) : 1;
            if (iCompare < 0) {
                hVar = z ? hVar.a() : hVar.d();
            } else if (iCompare == 0) {
                this.f8611f.push((j) hVar);
                return;
            } else {
                this.f8611f.push((j) hVar);
                hVar = z ? hVar.d() : hVar.a();
            }
        }
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Map.Entry<K, V> next() {
        try {
            j<K, V> jVarPop = this.f8611f.pop();
            AbstractMap.SimpleEntry simpleEntry = new AbstractMap.SimpleEntry(jVarPop.getKey(), jVarPop.getValue());
            if (this.g) {
                for (h<K, V> hVarA = jVarPop.a(); !hVarA.isEmpty(); hVarA = hVarA.d()) {
                    this.f8611f.push((j) hVarA);
                }
            } else {
                for (h<K, V> hVarD = jVarPop.d(); !hVarD.isEmpty(); hVarD = hVarD.a()) {
                    this.f8611f.push((j) hVarD);
                }
            }
            return simpleEntry;
        } catch (EmptyStackException unused) {
            throw new NoSuchElementException();
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f8611f.size() > 0;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("remove called on immutable collection");
    }
}
