package com.google.firebase.perf;

import androidx.annotation.Keep;
import com.google.firebase.components.d;
import com.google.firebase.components.e;
import com.google.firebase.components.i;
import com.google.firebase.components.q;
import com.google.firebase.installations.g;
import com.google.firebase.q.h;
import com.google.firebase.remoteconfig.k;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class FirebasePerfRegistrar implements i {
    static /* synthetic */ c lambda$getComponents$0(e eVar) {
        return new c((com.google.firebase.c) eVar.a(com.google.firebase.c.class), eVar.c(k.class), (g) eVar.a(g.class), eVar.c(b.d.a.a.g.class));
    }

    @Override // com.google.firebase.components.i
    @Keep
    public List<d<?>> getComponents() {
        d.b bVarA = d.a(c.class);
        bVarA.b(q.i(com.google.firebase.c.class));
        bVarA.b(q.j(k.class));
        bVarA.b(q.i(g.class));
        bVarA.b(q.j(b.d.a.a.g.class));
        bVarA.f(b.b());
        bVarA.e();
        return Arrays.asList(bVarA.d(), h.a("fire-perf", "19.1.1"));
    }
}
