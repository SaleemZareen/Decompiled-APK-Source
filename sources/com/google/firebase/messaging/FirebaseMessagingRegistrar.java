package com.google.firebase.messaging;

import androidx.annotation.Keep;
import com.google.firebase.iid.FirebaseInstanceId;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-messaging@@21.0.1 */
/* JADX INFO: loaded from: classes.dex */
@Keep
public class FirebaseMessagingRegistrar implements com.google.firebase.components.i {

    /* JADX INFO: compiled from: com.google.firebase:firebase-messaging@@21.0.1 */
    private static class b<T> implements b.d.a.a.f<T> {
        private b() {
        }

        @Override // b.d.a.a.f
        public void a(b.d.a.a.c<T> cVar) {
        }

        @Override // b.d.a.a.f
        public void b(b.d.a.a.c<T> cVar, b.d.a.a.h hVar) {
            hVar.a(null);
        }
    }

    /* JADX INFO: compiled from: com.google.firebase:firebase-messaging@@21.0.1 */
    public static class c implements b.d.a.a.g {
        @Override // b.d.a.a.g
        public <T> b.d.a.a.f<T> a(String str, Class<T> cls, b.d.a.a.e<T, byte[]> eVar) {
            return new b();
        }

        @Override // b.d.a.a.g
        public <T> b.d.a.a.f<T> b(String str, Class<T> cls, b.d.a.a.b bVar, b.d.a.a.e<T, byte[]> eVar) {
            return new b();
        }
    }

    static b.d.a.a.g determineFactory(b.d.a.a.g gVar) {
        if (gVar == null) {
            return new c();
        }
        try {
            gVar.b("test", String.class, b.d.a.a.b.b("json"), n.f9300a);
            return gVar;
        } catch (IllegalArgumentException unused) {
            return new c();
        }
    }

    static final /* synthetic */ FirebaseMessaging lambda$getComponents$0$FirebaseMessagingRegistrar(com.google.firebase.components.e eVar) {
        return new FirebaseMessaging((com.google.firebase.c) eVar.a(com.google.firebase.c.class), (FirebaseInstanceId) eVar.a(FirebaseInstanceId.class), eVar.c(com.google.firebase.q.i.class), eVar.c(com.google.firebase.n.f.class), (com.google.firebase.installations.g) eVar.a(com.google.firebase.installations.g.class), determineFactory((b.d.a.a.g) eVar.a(b.d.a.a.g.class)), (com.google.firebase.m.d) eVar.a(com.google.firebase.m.d.class));
    }

    @Override // com.google.firebase.components.i
    @Keep
    public List<com.google.firebase.components.d<?>> getComponents() {
        com.google.firebase.components.d.b bVarA = com.google.firebase.components.d.a(FirebaseMessaging.class);
        bVarA.b(com.google.firebase.components.q.i(com.google.firebase.c.class));
        bVarA.b(com.google.firebase.components.q.i(FirebaseInstanceId.class));
        bVarA.b(com.google.firebase.components.q.h(com.google.firebase.q.i.class));
        bVarA.b(com.google.firebase.components.q.h(com.google.firebase.n.f.class));
        bVarA.b(com.google.firebase.components.q.g(b.d.a.a.g.class));
        bVarA.b(com.google.firebase.components.q.i(com.google.firebase.installations.g.class));
        bVarA.b(com.google.firebase.components.q.i(com.google.firebase.m.d.class));
        bVarA.f(m.f9299a);
        bVarA.c();
        return Arrays.asList(bVarA.d(), com.google.firebase.q.h.a("fire-fcm", "20.1.7_1p"));
    }
}
