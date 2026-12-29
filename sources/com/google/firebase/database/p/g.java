package com.google.firebase.database.p;

import android.os.Handler;
import android.os.Looper;
import com.google.firebase.database.s.k;

/* JADX INFO: compiled from: AndroidEventTarget.java */
/* JADX INFO: loaded from: classes.dex */
public class g implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f8589a = new Handler(Looper.getMainLooper());

    @Override // com.google.firebase.database.s.k
    public void a() {
    }

    @Override // com.google.firebase.database.s.k
    public void b(Runnable runnable) {
        this.f8589a.post(runnable);
    }
}
