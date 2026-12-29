package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: MessageLite.java */
/* JADX INFO: loaded from: classes.dex */
public interface q0 extends r0 {

    /* JADX INFO: compiled from: MessageLite.java */
    public interface a extends r0, Cloneable {
        a R(q0 q0Var);

        q0 b();

        q0 l0();
    }

    int d();

    a g();

    void i(CodedOutputStream codedOutputStream) throws IOException;

    a l();

    h p();

    y0<? extends q0> q();
}
