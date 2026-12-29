package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: UnknownFieldSetLiteSchema.java */
/* JADX INFO: loaded from: classes.dex */
class n1 extends l1<m1, m1> {
    n1() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.l1
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public m1 g(Object obj) {
        return ((x) obj).unknownFields;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.l1
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public int h(m1 m1Var) {
        return m1Var.d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.l1
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public int i(m1 m1Var) {
        return m1Var.e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.l1
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public m1 k(m1 m1Var, m1 m1Var2) {
        return m1Var2.equals(m1.c()) ? m1Var : m1.i(m1Var, m1Var2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.l1
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public m1 n() {
        return m1.j();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.l1
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void o(Object obj, m1 m1Var) {
        p(obj, m1Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.l1
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public void p(Object obj, m1 m1Var) {
        ((x) obj).unknownFields = m1Var;
    }

    m1 H(m1 m1Var) {
        m1Var.h();
        return m1Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.l1
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public void s(m1 m1Var, s1 s1Var) throws IOException {
        m1Var.o(s1Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.l1
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public void t(m1 m1Var, s1 s1Var) throws IOException {
        m1Var.q(s1Var);
    }

    @Override // com.google.protobuf.l1
    void j(Object obj) {
        g(obj).h();
    }

    @Override // com.google.protobuf.l1
    boolean q(e1 e1Var) {
        return false;
    }

    @Override // com.google.protobuf.l1
    /* bridge */ /* synthetic */ m1 r(m1 m1Var) {
        m1 m1Var2 = m1Var;
        H(m1Var2);
        return m1Var2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.l1
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void a(m1 m1Var, int i, int i2) {
        m1Var.m(r1.c(i, 5), Integer.valueOf(i2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.l1
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void b(m1 m1Var, int i, long j) {
        m1Var.m(r1.c(i, 1), Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.l1
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void c(m1 m1Var, int i, m1 m1Var2) {
        m1Var.m(r1.c(i, 3), m1Var2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.l1
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void d(m1 m1Var, int i, h hVar) {
        m1Var.m(r1.c(i, 2), hVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.l1
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void e(m1 m1Var, int i, long j) {
        m1Var.m(r1.c(i, 0), Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.l1
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public m1 f(Object obj) {
        m1 m1VarG = g(obj);
        if (m1VarG != m1.c()) {
            return m1VarG;
        }
        m1 m1VarJ = m1.j();
        p(obj, m1VarJ);
        return m1VarJ;
    }
}
