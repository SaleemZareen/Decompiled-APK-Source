package com.google.android.datatransport.cct.f;

import java.util.List;

/* JADX INFO: compiled from: BatchedLogRequest.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class j {
    public static j a(List<m> list) {
        return new d(list);
    }

    public static com.google.firebase.encoders.a b() {
        com.google.firebase.encoders.h.d dVar = new com.google.firebase.encoders.h.d();
        dVar.g(b.f4476a);
        dVar.h(true);
        return dVar.f();
    }

    public abstract List<m> c();
}
