package com.google.protobuf;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Reader.java */
/* JADX INFO: loaded from: classes.dex */
interface e1 {
    @Deprecated
    <T> T A(f1<T> f1Var, o oVar) throws IOException;

    h B() throws IOException;

    void C(List<Float> list) throws IOException;

    int D() throws IOException;

    int E() throws IOException;

    boolean F() throws IOException;

    int G() throws IOException;

    void H(List<h> list) throws IOException;

    void I(List<Double> list) throws IOException;

    void J(List<Long> list) throws IOException;

    void K(List<Long> list) throws IOException;

    long L() throws IOException;

    String M() throws IOException;

    void N(List<Long> list) throws IOException;

    void O(List<Integer> list) throws IOException;

    void P(List<Integer> list) throws IOException;

    int a();

    void b(List<Integer> list) throws IOException;

    int c() throws IOException;

    long d() throws IOException;

    void e(List<Integer> list) throws IOException;

    long f() throws IOException;

    void g(List<Integer> list) throws IOException;

    int h() throws IOException;

    void i(List<Long> list) throws IOException;

    @Deprecated
    <T> void j(List<T> list, f1<T> f1Var, o oVar) throws IOException;

    long k() throws IOException;

    void l(List<Integer> list) throws IOException;

    <T> T m(Class<T> cls, o oVar) throws IOException;

    void n(List<Boolean> list) throws IOException;

    String o() throws IOException;

    int p() throws IOException;

    @Deprecated
    <T> T q(Class<T> cls, o oVar) throws IOException;

    boolean r() throws IOException;

    double readDouble() throws IOException;

    float readFloat() throws IOException;

    <T> void s(List<T> list, f1<T> f1Var, o oVar) throws IOException;

    int t() throws IOException;

    void u(List<String> list) throws IOException;

    long v() throws IOException;

    <T> T w(f1<T> f1Var, o oVar) throws IOException;

    <K, V> void x(Map<K, V> map, j0.a<K, V> aVar, o oVar) throws IOException;

    void y(List<Long> list) throws IOException;

    void z(List<String> list) throws IOException;
}
