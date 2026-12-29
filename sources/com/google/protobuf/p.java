package com.google.protobuf;

import com.google.protobuf.t.b;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: ExtensionSchema.java */
/* JADX INFO: loaded from: classes.dex */
abstract class p<T extends t.b<T>> {
    p() {
    }

    abstract int a(Map.Entry<?, ?> entry);

    abstract Object b(o oVar, q0 q0Var, int i);

    abstract t<T> c(Object obj);

    abstract t<T> d(Object obj);

    abstract boolean e(q0 q0Var);

    abstract void f(Object obj);

    abstract <UT, UB> UB g(e1 e1Var, Object obj, o oVar, t<T> tVar, UB ub, l1<UT, UB> l1Var) throws IOException;

    abstract void h(e1 e1Var, Object obj, o oVar, t<T> tVar) throws IOException;

    abstract void i(h hVar, Object obj, o oVar, t<T> tVar) throws IOException;

    abstract void j(s1 s1Var, Map.Entry<?, ?> entry) throws IOException;
}
