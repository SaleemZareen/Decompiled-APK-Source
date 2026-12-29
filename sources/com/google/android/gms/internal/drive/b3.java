package com.google.android.gms.internal.drive;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
final class b3 extends c3 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f5572f = 0;
    private final int g;
    private final /* synthetic */ a3 h;

    b3(a3 a3Var) {
        this.h = a3Var;
        this.g = a3Var.size();
    }

    @Override // com.google.android.gms.internal.drive.e3
    public final byte a() {
        int i = this.f5572f;
        if (i >= this.g) {
            throw new NoSuchElementException();
        }
        this.f5572f = i + 1;
        return this.h.r(i);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5572f < this.g;
    }
}
