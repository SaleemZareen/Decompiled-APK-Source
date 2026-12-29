package com.google.android.gms.internal.auth;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
final class e1 extends f1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f5257f = 0;
    private final int g;
    final /* synthetic */ l1 h;

    e1(l1 l1Var) {
        this.h = l1Var;
        this.g = l1Var.d();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5257f < this.g;
    }

    @Override // com.google.android.gms.internal.auth.h1
    public final byte zza() {
        int i = this.f5257f;
        if (i >= this.g) {
            throw new NoSuchElementException();
        }
        this.f5257f = i + 1;
        return this.h.c(i);
    }
}
