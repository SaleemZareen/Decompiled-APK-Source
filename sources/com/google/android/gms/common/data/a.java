package com.google.android.gms.common.data;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<T> implements b<T> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final DataHolder f4974f;

    protected a(DataHolder dataHolder) {
        this.f4974f = dataHolder;
    }

    @Override // com.google.android.gms.common.api.g
    public void b() {
        DataHolder dataHolder = this.f4974f;
        if (dataHolder != null) {
            dataHolder.close();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        b();
    }

    @Override // com.google.android.gms.common.data.b
    public int getCount() {
        DataHolder dataHolder = this.f4974f;
        if (dataHolder == null) {
            return 0;
        }
        return dataHolder.getCount();
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        return new c(this);
    }
}
