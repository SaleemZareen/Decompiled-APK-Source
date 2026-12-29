package com.google.android.gms.internal.measurement;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class x4 extends y4 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6502f = 0;
    private final int g;
    final /* synthetic */ g5 h;

    x4(g5 g5Var) {
        this.h = g5Var;
        this.g = g5Var.d();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6502f < this.g;
    }

    @Override // com.google.android.gms.internal.measurement.c5
    public final byte zza() {
        int i = this.f6502f;
        if (i >= this.g) {
            throw new NoSuchElementException();
        }
        this.f6502f = i + 1;
        return this.h.c(i);
    }
}
