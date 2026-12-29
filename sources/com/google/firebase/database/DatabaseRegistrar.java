package com.google.firebase.database;

import androidx.annotation.Keep;
import com.google.firebase.components.q;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class DatabaseRegistrar implements com.google.firebase.components.i {
    static /* synthetic */ g lambda$getComponents$0(com.google.firebase.components.e eVar) {
        return new g((com.google.firebase.c) eVar.a(com.google.firebase.c.class), (com.google.firebase.auth.internal.b) eVar.a(com.google.firebase.auth.internal.b.class));
    }

    @Override // com.google.firebase.components.i
    public List<com.google.firebase.components.d<?>> getComponents() {
        com.google.firebase.components.d.b bVarA = com.google.firebase.components.d.a(g.class);
        bVarA.b(q.i(com.google.firebase.c.class));
        bVarA.b(q.g(com.google.firebase.auth.internal.b.class));
        bVarA.f(d.b());
        return Arrays.asList(bVarA.d(), com.google.firebase.q.h.a("fire-rtdb", "19.6.0"));
    }
}
