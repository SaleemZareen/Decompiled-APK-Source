package com.google.firebase.analytics.a;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.internal.measurement.g0;
import com.google.firebase.analytics.connector.internal.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public class b implements com.google.firebase.analytics.a.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.firebase.analytics.a.a f7905c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final com.google.android.gms.measurement.a.a f7906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Map<String, Object> f7907b;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@18.0.2 */
    class a implements com.google.firebase.analytics.a.a.InterfaceC0234a {
        a(b bVar, String str) {
        }
    }

    b(com.google.android.gms.measurement.a.a aVar) {
        p.k(aVar);
        this.f7906a = aVar;
        this.f7907b = new ConcurrentHashMap();
    }

    @RecentlyNonNull
    public static com.google.firebase.analytics.a.a h(@RecentlyNonNull com.google.firebase.c cVar, @RecentlyNonNull Context context, @RecentlyNonNull com.google.firebase.m.d dVar) {
        p.k(cVar);
        p.k(context);
        p.k(dVar);
        p.k(context.getApplicationContext());
        if (f7905c == null) {
            synchronized (b.class) {
                if (f7905c == null) {
                    Bundle bundle = new Bundle(1);
                    if (cVar.t()) {
                        dVar.b(com.google.firebase.a.class, c.f7908a, d.f7909a);
                        bundle.putBoolean("dataCollectionDefaultEnabled", cVar.s());
                    }
                    f7905c = new b(g0.t(context, null, null, null, bundle).u());
                }
            }
        }
        return f7905c;
    }

    static final /* synthetic */ void i(com.google.firebase.m.a aVar) {
        boolean z = ((com.google.firebase.a) aVar.a()).f7883a;
        synchronized (b.class) {
            com.google.firebase.analytics.a.a aVar2 = f7905c;
            p.k(aVar2);
            ((b) aVar2).f7906a.i(z);
        }
    }

    private final boolean j(String str) {
        return (str.isEmpty() || !this.f7907b.containsKey(str) || this.f7907b.get(str) == null) ? false : true;
    }

    @Override // com.google.firebase.analytics.a.a
    @RecentlyNonNull
    public Map<String, Object> a(boolean z) {
        return this.f7906a.d(null, null, z);
    }

    @Override // com.google.firebase.analytics.a.a
    public void b(@RecentlyNonNull com.google.firebase.analytics.a.a.c cVar) {
        if (com.google.firebase.analytics.connector.internal.b.e(cVar)) {
            this.f7906a.g(com.google.firebase.analytics.connector.internal.b.g(cVar));
        }
    }

    @Override // com.google.firebase.analytics.a.a
    @RecentlyNonNull
    public List<com.google.firebase.analytics.a.a.c> c(@RecentlyNonNull String str, @RecentlyNonNull String str2) {
        ArrayList arrayList = new ArrayList();
        Iterator<Bundle> it = this.f7906a.b(str, str2).iterator();
        while (it.hasNext()) {
            arrayList.add(com.google.firebase.analytics.connector.internal.b.h(it.next()));
        }
        return arrayList;
    }

    @Override // com.google.firebase.analytics.a.a
    public void clearConditionalUserProperty(@RecentlyNonNull String str, @RecentlyNonNull String str2, @RecentlyNonNull Bundle bundle) {
        if (str2 == null || com.google.firebase.analytics.connector.internal.b.b(str2, bundle)) {
            this.f7906a.a(str, str2, bundle);
        }
    }

    @Override // com.google.firebase.analytics.a.a
    public void d(@RecentlyNonNull String str, @RecentlyNonNull String str2, @RecentlyNonNull Object obj) {
        if (com.google.firebase.analytics.connector.internal.b.a(str) && com.google.firebase.analytics.connector.internal.b.d(str, str2)) {
            this.f7906a.h(str, str2, obj);
        }
    }

    @Override // com.google.firebase.analytics.a.a
    @RecentlyNonNull
    public com.google.firebase.analytics.a.a.InterfaceC0234a e(@RecentlyNonNull String str, @RecentlyNonNull com.google.firebase.analytics.a.a.b bVar) {
        Object fVar;
        p.k(bVar);
        if (!com.google.firebase.analytics.connector.internal.b.a(str) || j(str)) {
            return null;
        }
        com.google.android.gms.measurement.a.a aVar = this.f7906a;
        if ("fiam".equals(str)) {
            fVar = new com.google.firebase.analytics.connector.internal.d(aVar, bVar);
        } else {
            fVar = ("crash".equals(str) || "clx".equals(str)) ? new f(aVar, bVar) : null;
        }
        if (fVar == null) {
            return null;
        }
        this.f7907b.put(str, fVar);
        return new a(this, str);
    }

    @Override // com.google.firebase.analytics.a.a
    public void f(@RecentlyNonNull String str, @RecentlyNonNull String str2, @RecentlyNonNull Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (com.google.firebase.analytics.connector.internal.b.a(str) && com.google.firebase.analytics.connector.internal.b.b(str2, bundle) && com.google.firebase.analytics.connector.internal.b.f(str, str2, bundle)) {
            com.google.firebase.analytics.connector.internal.b.j(str, str2, bundle);
            this.f7906a.e(str, str2, bundle);
        }
    }

    @Override // com.google.firebase.analytics.a.a
    public int g(@RecentlyNonNull String str) {
        return this.f7906a.c(str);
    }
}
