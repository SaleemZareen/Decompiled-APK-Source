package com.google.firebase.database.s;

import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: AuthTokenProvider.java */
/* JADX INFO: loaded from: classes.dex */
public interface a {

    /* JADX INFO: renamed from: com.google.firebase.database.s.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AuthTokenProvider.java */
    public interface InterfaceC0263a {
        void a(String str);

        void b(String str);
    }

    /* JADX INFO: compiled from: AuthTokenProvider.java */
    public interface b {
        void a(String str);
    }

    void a(boolean z, InterfaceC0263a interfaceC0263a);

    void b(ExecutorService executorService, b bVar);
}
