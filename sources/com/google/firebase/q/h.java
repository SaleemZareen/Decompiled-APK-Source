package com.google.firebase.q;

import android.content.Context;
import com.google.firebase.components.q;

/* JADX INFO: compiled from: LibraryVersionComponent.java */
/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: compiled from: LibraryVersionComponent.java */
    public interface a<T> {
        String a(T t);
    }

    public static com.google.firebase.components.d<?> a(String str, String str2) {
        return com.google.firebase.components.d.g(f.a(str, str2), f.class);
    }

    public static com.google.firebase.components.d<?> b(String str, a<Context> aVar) {
        com.google.firebase.components.d.b bVarH = com.google.firebase.components.d.h(f.class);
        bVarH.b(q.i(Context.class));
        bVarH.f(g.b(str, aVar));
        return bVarH.d();
    }
}
