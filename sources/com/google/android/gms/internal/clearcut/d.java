package com.google.android.gms.internal.clearcut;

import android.database.ContentObserver;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
final class d extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ c f5401a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    d(c cVar, Handler handler) {
        super(null);
        this.f5401a = cVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.f5401a.d();
        this.f5401a.f();
    }
}
