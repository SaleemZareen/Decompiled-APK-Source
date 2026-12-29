package com.google.firebase.analytics.connector.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.RecentlyNonNull;
import com.google.firebase.components.i;
import com.google.firebase.components.q;
import com.google.firebase.q.h;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
@Keep
public class AnalyticsConnectorRegistrar implements i {
    public static final /* synthetic */ int zza = 0;

    @Override // com.google.firebase.components.i
    @RecentlyNonNull
    @Keep
    @SuppressLint({"MissingPermission"})
    public List<com.google.firebase.components.d<?>> getComponents() {
        com.google.firebase.components.d.b bVarA = com.google.firebase.components.d.a(com.google.firebase.analytics.a.a.class);
        bVarA.b(q.i(com.google.firebase.c.class));
        bVarA.b(q.i(Context.class));
        bVarA.b(q.i(com.google.firebase.m.d.class));
        bVarA.f(a.f7911a);
        bVarA.e();
        return Arrays.asList(bVarA.d(), h.a("fire-analytics", "18.0.2"));
    }
}
