package com.google.firebase.dynamiclinks.internal;

import androidx.annotation.Keep;
import com.google.firebase.components.q;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class FirebaseDynamicLinkRegistrar implements com.google.firebase.components.i {
    @Override // com.google.firebase.components.i
    @Keep
    public final List<com.google.firebase.components.d<?>> getComponents() {
        com.google.firebase.components.d.b bVarA = com.google.firebase.components.d.a(com.google.firebase.j.b.class);
        bVarA.b(q.i(com.google.firebase.c.class));
        bVarA.b(q.g(com.google.firebase.analytics.a.a.class));
        bVarA.f(f.f9057a);
        return Arrays.asList(bVarA.d());
    }
}
