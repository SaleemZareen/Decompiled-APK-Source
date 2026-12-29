package com.google.firebase.installations;

import androidx.annotation.Keep;
import com.google.firebase.components.q;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class FirebaseInstallationsRegistrar implements com.google.firebase.components.i {
    static /* synthetic */ g lambda$getComponents$0(com.google.firebase.components.e eVar) {
        return new f((com.google.firebase.c) eVar.a(com.google.firebase.c.class), eVar.c(com.google.firebase.q.i.class), eVar.c(com.google.firebase.n.f.class));
    }

    @Override // com.google.firebase.components.i
    public List<com.google.firebase.components.d<?>> getComponents() {
        com.google.firebase.components.d.b bVarA = com.google.firebase.components.d.a(g.class);
        bVarA.b(q.i(com.google.firebase.c.class));
        bVarA.b(q.h(com.google.firebase.n.f.class));
        bVarA.b(q.h(com.google.firebase.q.i.class));
        bVarA.f(h.b());
        return Arrays.asList(bVarA.d(), com.google.firebase.q.h.a("fire-installations", "16.3.5"));
    }
}
