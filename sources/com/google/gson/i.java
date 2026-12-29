package com.google.gson;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: JsonArray.java */
/* JADX INFO: loaded from: classes.dex */
public final class i extends l implements Iterable<l> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<l> f9621f = new ArrayList();

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof i) && ((i) obj).f9621f.equals(this.f9621f));
    }

    public int hashCode() {
        return this.f9621f.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator<l> iterator() {
        return this.f9621f.iterator();
    }

    public void n(l lVar) {
        if (lVar == null) {
            lVar = m.f9622a;
        }
        this.f9621f.add(lVar);
    }
}
