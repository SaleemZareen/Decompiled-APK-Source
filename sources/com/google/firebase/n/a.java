package com.google.firebase.n;

import android.content.Context;

/* JADX INFO: compiled from: DefaultHeartBeatInfo.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class a implements com.google.firebase.o.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f9325a;

    private a(Context context) {
        this.f9325a = context;
    }

    public static com.google.firebase.o.b a(Context context) {
        return new a(context);
    }

    @Override // com.google.firebase.o.b
    public Object get() {
        return g.a(this.f9325a);
    }
}
