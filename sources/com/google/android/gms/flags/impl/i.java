package com.google.android.gms.flags.impl;

import android.content.SharedPreferences;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
final class i implements Callable<String> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final /* synthetic */ SharedPreferences f5233f;
    private final /* synthetic */ String g;
    private final /* synthetic */ String h;

    i(SharedPreferences sharedPreferences, String str, String str2) {
        this.f5233f = sharedPreferences;
        this.g = str;
        this.h = str2;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ String call() throws Exception {
        return this.f5233f.getString(this.g, this.h);
    }
}
