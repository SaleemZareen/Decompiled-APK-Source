package com.google.firebase.database.p;

import com.google.firebase.FirebaseApiNotAvailableException;
import com.google.firebase.internal.api.FirebaseNoSignedInUserException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: AndroidAuthTokenProvider.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class e implements com.google.firebase.database.s.a {

    /* JADX INFO: compiled from: AndroidAuthTokenProvider.java */
    class a implements com.google.firebase.database.s.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.firebase.auth.internal.b f8587a;

        a(com.google.firebase.auth.internal.b bVar) {
            this.f8587a = bVar;
        }

        static /* synthetic */ void f(com.google.firebase.database.s.a.InterfaceC0263a interfaceC0263a, Exception exc) {
            if (e.f(exc)) {
                interfaceC0263a.b(null);
            } else {
                interfaceC0263a.a(exc.getMessage());
            }
        }

        @Override // com.google.firebase.database.s.a
        public void a(boolean z, com.google.firebase.database.s.a.InterfaceC0263a interfaceC0263a) {
            this.f8587a.b(z).h(com.google.firebase.database.p.a.a(interfaceC0263a)).e(com.google.firebase.database.p.b.a(interfaceC0263a));
        }

        @Override // com.google.firebase.database.s.a
        public void b(ExecutorService executorService, com.google.firebase.database.s.a.b bVar) {
            this.f8587a.a(c.b(executorService, bVar));
        }
    }

    /* JADX INFO: compiled from: AndroidAuthTokenProvider.java */
    class b implements com.google.firebase.database.s.a {
        b() {
        }

        @Override // com.google.firebase.database.s.a
        public void a(boolean z, com.google.firebase.database.s.a.InterfaceC0263a interfaceC0263a) {
            interfaceC0263a.b(null);
        }

        @Override // com.google.firebase.database.s.a
        public void b(ExecutorService executorService, com.google.firebase.database.s.a.b bVar) {
            executorService.execute(f.a(bVar));
        }
    }

    public static com.google.firebase.database.s.a d(com.google.firebase.auth.internal.b bVar) {
        return new a(bVar);
    }

    public static com.google.firebase.database.s.a e() {
        return new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean f(Exception exc) {
        return (exc instanceof FirebaseApiNotAvailableException) || (exc instanceof FirebaseNoSignedInUserException);
    }
}
