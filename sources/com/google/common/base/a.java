package com.google.common.base;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: AbstractIterator.java */
/* JADX INFO: loaded from: classes.dex */
abstract class a<T> implements Iterator<T> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f7801f = b.NOT_READY;
    private T g;

    /* JADX INFO: renamed from: com.google.common.base.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractIterator.java */
    static /* synthetic */ class C0229a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f7802a;

        static {
            int[] iArr = new int[b.values().length];
            f7802a = iArr;
            try {
                iArr[b.READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7802a[b.DONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: AbstractIterator.java */
    private enum b {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    protected a() {
    }

    private boolean g() {
        this.f7801f = b.FAILED;
        this.g = e();
        if (this.f7801f == b.DONE) {
            return false;
        }
        this.f7801f = b.READY;
        return true;
    }

    protected abstract T e();

    @CanIgnoreReturnValue
    protected final T f() {
        this.f7801f = b.DONE;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        k.o(this.f7801f != b.FAILED);
        int i = C0229a.f7802a[this.f7801f.ordinal()];
        if (i == 1) {
            return true;
        }
        if (i != 2) {
            return g();
        }
        return false;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f7801f = b.NOT_READY;
        T t = this.g;
        this.g = null;
        return t;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
