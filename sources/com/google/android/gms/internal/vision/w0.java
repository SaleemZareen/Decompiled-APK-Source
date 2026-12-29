package com.google.android.gms.internal.vision;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
final class w0 extends y0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6652f = 0;
    private final int g;
    private final /* synthetic */ x0 h;

    w0(x0 x0Var) {
        this.h = x0Var;
        this.g = x0Var.c();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6652f < this.g;
    }

    @Override // com.google.android.gms.internal.vision.b1
    public final byte zza() {
        int i = this.f6652f;
        if (i >= this.g) {
            throw new NoSuchElementException();
        }
        this.f6652f = i + 1;
        return this.h.o(i);
    }
}
