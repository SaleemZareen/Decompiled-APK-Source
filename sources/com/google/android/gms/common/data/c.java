package com.google.android.gms.common.data;

import com.google.android.gms.common.internal.p;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class c<T> implements Iterator<T> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final b<T> f4975f;
    protected int g;

    public c(b<T> bVar) {
        p.k(bVar);
        this.f4975f = bVar;
        this.g = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.g < this.f4975f.getCount() + (-1);
    }

    @Override // java.util.Iterator
    public T next() {
        if (hasNext()) {
            b<T> bVar = this.f4975f;
            int i = this.g + 1;
            this.g = i;
            return bVar.get(i);
        }
        int i2 = this.g;
        StringBuilder sb = new StringBuilder(46);
        sb.append("Cannot advance the iterator beyond ");
        sb.append(i2);
        throw new NoSuchElementException(sb.toString());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Cannot remove elements from a DataBufferIterator");
    }
}
