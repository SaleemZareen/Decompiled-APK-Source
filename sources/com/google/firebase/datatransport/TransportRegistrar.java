package com.google.firebase.datatransport;

import android.content.Context;
import androidx.annotation.Keep;
import b.d.a.a.g;
import b.d.a.a.i.r;
import com.google.firebase.components.d;
import com.google.firebase.components.e;
import com.google.firebase.components.i;
import com.google.firebase.components.q;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class TransportRegistrar implements i {
    static /* synthetic */ g lambda$getComponents$0(e eVar) {
        r.f((Context) eVar.a(Context.class));
        return r.c().g(com.google.android.datatransport.cct.a.g);
    }

    @Override // com.google.firebase.components.i
    public List<d<?>> getComponents() {
        d.b bVarA = d.a(g.class);
        bVarA.b(q.i(Context.class));
        bVarA.f(a.b());
        return Collections.singletonList(bVarA.d());
    }
}
