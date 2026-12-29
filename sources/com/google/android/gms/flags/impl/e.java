package com.google.android.gms.flags.impl;

import android.content.SharedPreferences;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
final class e implements Callable<Integer> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final /* synthetic */ SharedPreferences f5231f;
    private final /* synthetic */ String g;
    private final /* synthetic */ Integer h;

    e(SharedPreferences sharedPreferences, String str, Integer num) {
        this.f5231f = sharedPreferences;
        this.g = str;
        this.h = num;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Integer call() throws Exception {
        return Integer.valueOf(this.f5231f.getInt(this.g, this.h.intValue()));
    }
}
