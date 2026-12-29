package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: compiled from: ImmutableAsList.java */
/* JADX INFO: loaded from: classes.dex */
abstract class h<E> extends j<E> {

    /* JADX INFO: compiled from: ImmutableAsList.java */
    static class a implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final i<?> f7841f;

        a(i<?> iVar) {
            this.f7841f = iVar;
        }

        Object readResolve() {
            return this.f7841f.b();
        }
    }

    h() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // com.google.common.collect.j, com.google.common.collect.i, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return w().contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return w().isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return w().size();
    }

    abstract i<E> w();

    @Override // com.google.common.collect.j, com.google.common.collect.i
    Object writeReplace() {
        return new a(w());
    }
}
