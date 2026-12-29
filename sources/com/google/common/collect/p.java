package com.google.common.collect;

import com.google.errorprone.annotations.CanIgnoreReturnValue;

/* JADX INFO: compiled from: ObjectArrays.java */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Object[] f7878a = new Object[0];

    static <T> T[] a(T[] tArr, int i) {
        T[] tArr2 = (T[]) e(tArr, i);
        System.arraycopy(tArr, 0, tArr2, 0, Math.min(tArr.length, i));
        return tArr2;
    }

    @CanIgnoreReturnValue
    static Object b(Object obj, int i) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("at index " + i);
    }

    @CanIgnoreReturnValue
    static Object[] c(Object... objArr) {
        d(objArr, objArr.length);
        return objArr;
    }

    @CanIgnoreReturnValue
    static Object[] d(Object[] objArr, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            b(objArr[i2], i2);
        }
        return objArr;
    }

    public static <T> T[] e(T[] tArr, int i) {
        return (T[]) q.a(tArr, i);
    }
}
