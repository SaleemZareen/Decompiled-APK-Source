package com.google.android.gms.dynamic;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ a f5201a;

    f(a aVar) {
        this.f5201a = aVar;
    }

    @Override // com.google.android.gms.dynamic.e
    public final void a(c cVar) {
        this.f5201a.f5196a = cVar;
        Iterator it = this.f5201a.f5198c.iterator();
        while (it.hasNext()) {
            ((m) it.next()).c(this.f5201a.f5196a);
        }
        this.f5201a.f5198c.clear();
        this.f5201a.f5197b = null;
    }
}
