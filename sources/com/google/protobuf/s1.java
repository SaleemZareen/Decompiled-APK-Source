package com.google.protobuf;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Writer.java */
/* JADX INFO: loaded from: classes.dex */
interface s1 {

    /* JADX INFO: compiled from: Writer.java */
    public enum a {
        ASCENDING,
        DESCENDING
    }

    void A(int i, long j) throws IOException;

    a B();

    void C(int i, long j) throws IOException;

    void D(int i, float f2) throws IOException;

    void E(int i, List<String> list) throws IOException;

    @Deprecated
    void F(int i) throws IOException;

    void G(int i, String str) throws IOException;

    void H(int i, List<Integer> list, boolean z) throws IOException;

    void I(int i, long j) throws IOException;

    void J(int i, int i2) throws IOException;

    void K(int i, List<Long> list, boolean z) throws IOException;

    void L(int i, List<Integer> list, boolean z) throws IOException;

    void M(int i, List<Double> list, boolean z) throws IOException;

    void N(int i, int i2) throws IOException;

    void O(int i, List<h> list) throws IOException;

    void a(int i, List<?> list, f1 f1Var) throws IOException;

    @Deprecated
    void b(int i, List<?> list, f1 f1Var) throws IOException;

    void c(int i, List<Integer> list, boolean z) throws IOException;

    void d(int i, List<Float> list, boolean z) throws IOException;

    void e(int i, long j) throws IOException;

    void f(int i, boolean z) throws IOException;

    void g(int i, int i2) throws IOException;

    void h(int i, Object obj) throws IOException;

    @Deprecated
    void i(int i, Object obj, f1 f1Var) throws IOException;

    void j(int i, int i2) throws IOException;

    @Deprecated
    void k(int i) throws IOException;

    void l(int i, h hVar) throws IOException;

    void m(int i, int i2) throws IOException;

    void n(int i, List<Long> list, boolean z) throws IOException;

    void o(int i, List<Integer> list, boolean z) throws IOException;

    void p(int i, int i2) throws IOException;

    void q(int i, double d2) throws IOException;

    void r(int i, long j) throws IOException;

    void s(int i, List<Long> list, boolean z) throws IOException;

    void t(int i, List<Integer> list, boolean z) throws IOException;

    void u(int i, List<Long> list, boolean z) throws IOException;

    void v(int i, List<Boolean> list, boolean z) throws IOException;

    void w(int i, Object obj, f1 f1Var) throws IOException;

    <K, V> void x(int i, j0.a<K, V> aVar, Map<K, V> map) throws IOException;

    void y(int i, List<Integer> list, boolean z) throws IOException;

    void z(int i, List<Long> list, boolean z) throws IOException;
}
