package com.google.android.gms.internal.clearcut;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class r4 implements Cloneable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private p4<?, ?> f5475f;
    private Object g;
    private List<Object> h = new ArrayList();

    r4() {
    }

    private final byte[] a() throws IOException {
        byte[] bArr = new byte[d()];
        c(n4.q(bArr));
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final r4 clone() {
        Object objClone;
        r4 r4Var = new r4();
        try {
            List<Object> list = this.h;
            if (list == null) {
                r4Var.h = null;
            } else {
                r4Var.h.addAll(list);
            }
            Object obj = this.g;
            if (obj != null) {
                if (obj instanceof t4) {
                    objClone = (t4) ((t4) obj).clone();
                } else if (obj instanceof byte[]) {
                    objClone = ((byte[]) obj).clone();
                } else {
                    int i = 0;
                    if (obj instanceof byte[][]) {
                        byte[][] bArr = (byte[][]) obj;
                        byte[][] bArr2 = new byte[bArr.length][];
                        r4Var.g = bArr2;
                        while (i < bArr.length) {
                            bArr2[i] = (byte[]) bArr[i].clone();
                            i++;
                        }
                    } else if (obj instanceof boolean[]) {
                        objClone = ((boolean[]) obj).clone();
                    } else if (obj instanceof int[]) {
                        objClone = ((int[]) obj).clone();
                    } else if (obj instanceof long[]) {
                        objClone = ((long[]) obj).clone();
                    } else if (obj instanceof float[]) {
                        objClone = ((float[]) obj).clone();
                    } else if (obj instanceof double[]) {
                        objClone = ((double[]) obj).clone();
                    } else if (obj instanceof t4[]) {
                        t4[] t4VarArr = (t4[]) obj;
                        t4[] t4VarArr2 = new t4[t4VarArr.length];
                        r4Var.g = t4VarArr2;
                        while (i < t4VarArr.length) {
                            t4VarArr2[i] = (t4) t4VarArr[i].clone();
                            i++;
                        }
                    }
                }
                r4Var.g = objClone;
            }
            return r4Var;
        } catch (CloneNotSupportedException e2) {
            throw new AssertionError(e2);
        }
    }

    final void c(n4 n4Var) throws IOException {
        if (this.g != null) {
            throw new NoSuchMethodError();
        }
        Iterator<Object> it = this.h.iterator();
        if (it.hasNext()) {
            it.next();
            throw new NoSuchMethodError();
        }
    }

    final int d() {
        if (this.g != null) {
            throw new NoSuchMethodError();
        }
        Iterator<Object> it = this.h.iterator();
        if (!it.hasNext()) {
            return 0;
        }
        it.next();
        throw new NoSuchMethodError();
    }

    public final boolean equals(Object obj) {
        List<Object> list;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r4)) {
            return false;
        }
        r4 r4Var = (r4) obj;
        if (this.g == null || r4Var.g == null) {
            List<Object> list2 = this.h;
            if (list2 != null && (list = r4Var.h) != null) {
                return list2.equals(list);
            }
            try {
                return Arrays.equals(a(), r4Var.a());
            } catch (IOException e2) {
                throw new IllegalStateException(e2);
            }
        }
        p4<?, ?> p4Var = this.f5475f;
        if (p4Var != r4Var.f5475f) {
            return false;
        }
        if (!p4Var.f5472a.isArray()) {
            return this.g.equals(r4Var.g);
        }
        Object obj2 = this.g;
        if (obj2 instanceof byte[]) {
            return Arrays.equals((byte[]) obj2, (byte[]) r4Var.g);
        }
        if (obj2 instanceof int[]) {
            return Arrays.equals((int[]) obj2, (int[]) r4Var.g);
        }
        if (obj2 instanceof long[]) {
            return Arrays.equals((long[]) obj2, (long[]) r4Var.g);
        }
        if (obj2 instanceof float[]) {
            return Arrays.equals((float[]) obj2, (float[]) r4Var.g);
        }
        if (obj2 instanceof double[]) {
            return Arrays.equals((double[]) obj2, (double[]) r4Var.g);
        }
        return obj2 instanceof boolean[] ? Arrays.equals((boolean[]) obj2, (boolean[]) r4Var.g) : Arrays.deepEquals((Object[]) obj2, (Object[]) r4Var.g);
    }

    public final int hashCode() {
        try {
            return Arrays.hashCode(a()) + 527;
        } catch (IOException e2) {
            throw new IllegalStateException(e2);
        }
    }
}
