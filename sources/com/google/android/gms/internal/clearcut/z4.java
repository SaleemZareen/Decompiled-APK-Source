package com.google.android.gms.internal.clearcut;

/* JADX INFO: loaded from: classes.dex */
public enum z4 implements h1 {
    DEFAULT(0),
    UNMETERED_ONLY(1),
    UNMETERED_OR_DAILY(2),
    FAST_IF_RADIO_AWAKE(3),
    NEVER(4);


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f5551f;

    z4(int i) {
        this.f5551f = i;
    }

    @Override // com.google.android.gms.internal.clearcut.h1
    public final int zzc() {
        return this.f5551f;
    }
}
