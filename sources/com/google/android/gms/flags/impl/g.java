package com.google.android.gms.flags.impl;

import android.content.SharedPreferences;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
final class g implements Callable<Long> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final /* synthetic */ SharedPreferences f5232f;
    private final /* synthetic */ String g;
    private final /* synthetic */ Long h;

    g(SharedPreferences sharedPreferences, String str, Long l) {
        this.f5232f = sharedPreferences;
        this.g = str;
        this.h = l;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Long call() throws Exception {
        return Long.valueOf(this.f5232f.getLong(this.g, this.h.longValue()));
    }
}
