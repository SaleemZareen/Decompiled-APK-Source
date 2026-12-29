package com.google.android.gms.flags.impl;

import android.content.SharedPreferences;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
final class c implements Callable<Boolean> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final /* synthetic */ SharedPreferences f5230f;
    private final /* synthetic */ String g;
    private final /* synthetic */ Boolean h;

    c(SharedPreferences sharedPreferences, String str, Boolean bool) {
        this.f5230f = sharedPreferences;
        this.g = str;
        this.h = bool;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Boolean call() throws Exception {
        return Boolean.valueOf(this.f5230f.getBoolean(this.g, this.h.booleanValue()));
    }
}
