package com.google.firebase.database.p;

import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: AndroidAuthTokenProvider.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class c implements com.google.firebase.auth.internal.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f8584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.database.s.a.b f8585b;

    private c(ExecutorService executorService, com.google.firebase.database.s.a.b bVar) {
        this.f8584a = executorService;
        this.f8585b = bVar;
    }

    public static com.google.firebase.auth.internal.a b(ExecutorService executorService, com.google.firebase.database.s.a.b bVar) {
        return new c(executorService, bVar);
    }

    @Override // com.google.firebase.auth.internal.a
    public void a(com.google.firebase.p.b bVar) {
        this.f8584a.execute(d.a(this.f8585b, bVar));
    }
}
