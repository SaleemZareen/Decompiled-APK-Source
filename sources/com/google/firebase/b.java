package com.google.firebase;

import android.content.Context;

/* JADX INFO: compiled from: FirebaseApp.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class b implements com.google.firebase.o.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f8032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f8033b;

    private b(c cVar, Context context) {
        this.f8032a = cVar;
        this.f8033b = context;
    }

    public static com.google.firebase.o.b a(c cVar, Context context) {
        return new b(cVar, context);
    }

    @Override // com.google.firebase.o.b
    public Object get() {
        return c.u(this.f8032a, this.f8033b);
    }
}
