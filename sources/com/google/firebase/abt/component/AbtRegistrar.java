package com.google.firebase.abt.component;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.components.d;
import com.google.firebase.components.e;
import com.google.firebase.components.i;
import com.google.firebase.components.q;
import com.google.firebase.q.h;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class AbtRegistrar implements i {
    static /* synthetic */ a lambda$getComponents$0(e eVar) {
        return new a((Context) eVar.a(Context.class), (com.google.firebase.analytics.a.a) eVar.a(com.google.firebase.analytics.a.a.class));
    }

    @Override // com.google.firebase.components.i
    public List<d<?>> getComponents() {
        d.b bVarA = d.a(a.class);
        bVarA.b(q.i(Context.class));
        bVarA.b(q.g(com.google.firebase.analytics.a.a.class));
        bVarA.f(b.b());
        return Arrays.asList(bVarA.d(), h.a("fire-abt", "20.0.0"));
    }
}
