package com.google.android.gms.internal.drive;

/* JADX INFO: loaded from: classes.dex */
abstract class c3 implements e3 {
    c3() {
    }

    @Override // java.util.Iterator
    public /* synthetic */ Byte next() {
        return Byte.valueOf(a());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
