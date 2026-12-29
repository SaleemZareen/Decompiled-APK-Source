package com.google.android.gms.internal.clearcut;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
final class b0 implements Iterator {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f5384f = 0;
    private final int g;
    private final /* synthetic */ a0 h;

    b0(a0 a0Var) {
        this.h = a0Var;
        this.g = a0Var.size();
    }

    private final byte a() {
        try {
            a0 a0Var = this.h;
            int i = this.f5384f;
            this.f5384f = i + 1;
            return a0Var.q(i);
        } catch (IndexOutOfBoundsException e2) {
            throw new NoSuchElementException(e2.getMessage());
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5384f < this.g;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        return Byte.valueOf(a());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
