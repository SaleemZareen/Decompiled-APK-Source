package org.apache.http.impl.client;

import java.net.URI;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: RedirectLocations.java */
/* JADX INFO: loaded from: classes2.dex */
public class t extends AbstractList<Object> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Set<URI> f12710f = new HashSet();
    private final List<URI> g = new ArrayList();

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, Object obj) {
        URI uri = (URI) obj;
        this.g.add(i, uri);
        this.f12710f.add(uri);
    }

    public void b(URI uri) {
        this.f12710f.add(uri);
        this.g.add(uri);
    }

    public boolean c(URI uri) {
        return this.f12710f.contains(uri);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return this.f12710f.contains(obj);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public URI get(int i) {
        return this.g.get(i);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public URI remove(int i) {
        URI uriRemove = this.g.remove(i);
        this.f12710f.remove(uriRemove);
        if (this.g.size() != this.f12710f.size()) {
            this.f12710f.addAll(this.g);
        }
        return uriRemove;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i, Object obj) {
        URI uri = (URI) obj;
        URI uri2 = this.g.set(i, uri);
        this.f12710f.remove(uri2);
        this.f12710f.add(uri);
        if (this.g.size() != this.f12710f.size()) {
            this.f12710f.addAll(this.g);
        }
        return uri2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.g.size();
    }
}
