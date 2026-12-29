package com.google.firebase.remoteconfig;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.components.q;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class RemoteConfigRegistrar implements com.google.firebase.components.i {
    static /* synthetic */ k lambda$getComponents$0(com.google.firebase.components.e eVar) {
        return new k((Context) eVar.a(Context.class), (com.google.firebase.c) eVar.a(com.google.firebase.c.class), (com.google.firebase.installations.g) eVar.a(com.google.firebase.installations.g.class), ((com.google.firebase.abt.component.a) eVar.a(com.google.firebase.abt.component.a.class)).b("frc"), (com.google.firebase.analytics.a.a) eVar.a(com.google.firebase.analytics.a.a.class));
    }

    @Override // com.google.firebase.components.i
    public List<com.google.firebase.components.d<?>> getComponents() {
        com.google.firebase.components.d.b bVarA = com.google.firebase.components.d.a(k.class);
        bVarA.b(q.i(Context.class));
        bVarA.b(q.i(com.google.firebase.c.class));
        bVarA.b(q.i(com.google.firebase.installations.g.class));
        bVarA.b(q.i(com.google.firebase.abt.component.a.class));
        bVarA.b(q.g(com.google.firebase.analytics.a.a.class));
        bVarA.f(l.b());
        bVarA.e();
        return Arrays.asList(bVarA.d(), com.google.firebase.q.h.a("fire-rc", "20.0.4"));
    }
}
