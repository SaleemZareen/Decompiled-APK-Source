package com.google.android.gms.internal.clearcut;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class t4 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected volatile int f5496f = -1;

    public static final void c(t4 t4Var, byte[] bArr, int i, int i2) {
        try {
            n4 n4VarT = n4.t(bArr, 0, i2);
            t4Var.a(n4VarT);
            n4VarT.p();
        } catch (IOException e2) {
            throw new RuntimeException("Serializing to a byte array threw an IOException (should never happen).", e2);
        }
    }

    public void a(n4 n4Var) throws IOException {
    }

    public final int d() {
        int iE = e();
        this.f5496f = iE;
        return iE;
    }

    protected int e() {
        return 0;
    }

    @Override // 
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public t4 clone() throws CloneNotSupportedException {
        return (t4) super.clone();
    }

    public String toString() {
        return v4.a(this);
    }
}
