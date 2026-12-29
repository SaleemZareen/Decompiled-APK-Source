package com.google.android.gms.tasks;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class o implements c<Void, j<List<j<?>>>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Collection f7225a;

    o(Collection collection) {
        this.f7225a = collection;
    }

    @Override // com.google.android.gms.tasks.c
    public final /* bridge */ /* synthetic */ j<List<j<?>>> then(j<Void> jVar) throws Exception {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f7225a);
        return m.f(arrayList);
    }
}
