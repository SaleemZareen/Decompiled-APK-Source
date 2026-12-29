package com.google.firebase.iid;

import androidx.annotation.Keep;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-iid@@21.0.1 */
/* JADX INFO: loaded from: classes.dex */
@Keep
public final class Registrar implements com.google.firebase.components.i {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: com.google.firebase:firebase-iid@@21.0.1 */
    static class a implements com.google.firebase.iid.f0.a {
        public a(FirebaseInstanceId firebaseInstanceId) {
        }
    }

    static final /* synthetic */ FirebaseInstanceId lambda$getComponents$0$Registrar(com.google.firebase.components.e eVar) {
        return new FirebaseInstanceId((com.google.firebase.c) eVar.a(com.google.firebase.c.class), eVar.c(com.google.firebase.q.i.class), eVar.c(com.google.firebase.n.f.class), (com.google.firebase.installations.g) eVar.a(com.google.firebase.installations.g.class));
    }

    static final /* synthetic */ com.google.firebase.iid.f0.a lambda$getComponents$1$Registrar(com.google.firebase.components.e eVar) {
        return new a((FirebaseInstanceId) eVar.a(FirebaseInstanceId.class));
    }

    @Override // com.google.firebase.components.i
    @Keep
    public List<com.google.firebase.components.d<?>> getComponents() {
        com.google.firebase.components.d.b bVarA = com.google.firebase.components.d.a(FirebaseInstanceId.class);
        bVarA.b(com.google.firebase.components.q.i(com.google.firebase.c.class));
        bVarA.b(com.google.firebase.components.q.h(com.google.firebase.q.i.class));
        bVarA.b(com.google.firebase.components.q.h(com.google.firebase.n.f.class));
        bVarA.b(com.google.firebase.components.q.i(com.google.firebase.installations.g.class));
        bVarA.f(s.f9148a);
        bVarA.c();
        com.google.firebase.components.d dVarD = bVarA.d();
        com.google.firebase.components.d.b bVarA2 = com.google.firebase.components.d.a(com.google.firebase.iid.f0.a.class);
        bVarA2.b(com.google.firebase.components.q.i(FirebaseInstanceId.class));
        bVarA2.f(t.f9149a);
        return Arrays.asList(dVarD, bVarA2.d(), com.google.firebase.q.h.a("fire-iid", "21.0.1"));
    }
}
