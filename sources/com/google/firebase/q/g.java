package com.google.firebase.q;

import android.content.Context;

/* JADX INFO: compiled from: LibraryVersionComponent.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class g implements com.google.firebase.components.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h.a f9507b;

    private g(String str, h.a aVar) {
        this.f9506a = str;
        this.f9507b = aVar;
    }

    public static com.google.firebase.components.h b(String str, h.a aVar) {
        return new g(str, aVar);
    }

    @Override // com.google.firebase.components.h
    public Object a(com.google.firebase.components.e eVar) {
        return f.a(this.f9506a, this.f9507b.a((Context) eVar.a(Context.class)));
    }
}
