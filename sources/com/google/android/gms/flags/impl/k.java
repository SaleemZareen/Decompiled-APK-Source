package com.google.android.gms.flags.impl;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
final class k implements Callable<SharedPreferences> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final /* synthetic */ Context f5235f;

    k(Context context) {
        this.f5235f = context;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ SharedPreferences call() throws Exception {
        return this.f5235f.getSharedPreferences("google_sdk_flags", 0);
    }
}
