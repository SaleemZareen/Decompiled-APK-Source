package com.google.firebase.crashlytics;

import com.google.firebase.components.d;
import com.google.firebase.components.e;
import com.google.firebase.components.i;
import com.google.firebase.components.q;
import com.google.firebase.installations.g;
import com.google.firebase.q.h;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class CrashlyticsRegistrar implements i {
    /* JADX INFO: Access modifiers changed from: private */
    public c b(e eVar) {
        return c.a((com.google.firebase.c) eVar.a(com.google.firebase.c.class), (g) eVar.a(g.class), (com.google.firebase.crashlytics.d.a) eVar.a(com.google.firebase.crashlytics.d.a.class), (com.google.firebase.analytics.a.a) eVar.a(com.google.firebase.analytics.a.a.class));
    }

    @Override // com.google.firebase.components.i
    public List<d<?>> getComponents() {
        d.b bVarA = d.a(c.class);
        bVarA.b(q.i(com.google.firebase.c.class));
        bVarA.b(q.i(g.class));
        bVarA.b(q.g(com.google.firebase.analytics.a.a.class));
        bVarA.b(q.g(com.google.firebase.crashlytics.d.a.class));
        bVarA.f(b.b(this));
        bVarA.e();
        return Arrays.asList(bVarA.d(), h.a("fire-cls", "17.3.1"));
    }
}
