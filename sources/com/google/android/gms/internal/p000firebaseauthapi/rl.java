package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class rl extends sl {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6069f = 0;
    private final int g;
    final /* synthetic */ bm h;

    rl(bm bmVar) {
        this.h = bmVar;
        this.g = bmVar.d();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6069f < this.g;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.wl
    public final byte zza() {
        int i = this.f6069f;
        if (i >= this.g) {
            throw new NoSuchElementException();
        }
        this.f6069f = i + 1;
        return this.h.c(i);
    }
}
