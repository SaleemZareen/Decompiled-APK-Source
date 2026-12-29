package com.google.android.gms.internal.vision;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
final class y4 implements Iterator<String> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Iterator<String> f6670f;
    private final /* synthetic */ w4 g;

    y4(w4 w4Var) {
        this.g = w4Var;
        this.f6670f = w4Var.f6654f.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6670f.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ String next() {
        return this.f6670f.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
