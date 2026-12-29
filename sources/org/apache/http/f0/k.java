package org.apache.http.f0;

import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: BasicListHeaderIterator.java */
/* JADX INFO: loaded from: classes2.dex */
public class k implements org.apache.http.g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final List<org.apache.http.d> f12606f;
    protected int g;
    protected int h;
    protected String i;

    public k(List<org.apache.http.d> list, String str) {
        org.apache.http.j0.a.i(list, "Header list");
        this.f12606f = list;
        this.i = str;
        this.g = f(-1);
        this.h = -1;
    }

    @Override // org.apache.http.g
    public org.apache.http.d c() throws NoSuchElementException {
        int i = this.g;
        if (i < 0) {
            throw new NoSuchElementException("Iteration already finished.");
        }
        this.h = i;
        this.g = f(i);
        return this.f12606f.get(i);
    }

    protected boolean e(int i) {
        if (this.i == null) {
            return true;
        }
        return this.i.equalsIgnoreCase(this.f12606f.get(i).getName());
    }

    protected int f(int i) {
        if (i < -1) {
            return -1;
        }
        int size = this.f12606f.size() - 1;
        boolean zE = false;
        while (!zE && i < size) {
            i++;
            zE = e(i);
        }
        if (zE) {
            return i;
        }
        return -1;
    }

    @Override // org.apache.http.g, java.util.Iterator
    public boolean hasNext() {
        return this.g >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() throws NoSuchElementException {
        return c();
    }

    @Override // java.util.Iterator
    public void remove() throws UnsupportedOperationException {
        org.apache.http.j0.b.a(this.h >= 0, "No header to remove");
        this.f12606f.remove(this.h);
        this.h = -1;
        this.g--;
    }
}
