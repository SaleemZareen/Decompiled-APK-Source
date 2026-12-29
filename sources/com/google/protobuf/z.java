package com.google.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Objects;
import java.util.RandomAccess;

/* JADX INFO: compiled from: Internal.java */
/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Charset f9878a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f9879b;

    /* JADX INFO: compiled from: Internal.java */
    public interface a extends i<Boolean> {
    }

    /* JADX INFO: compiled from: Internal.java */
    public interface b extends i<Double> {
    }

    /* JADX INFO: compiled from: Internal.java */
    public interface c {
        int c();
    }

    /* JADX INFO: compiled from: Internal.java */
    public interface d<T extends c> {
        T a(int i);
    }

    /* JADX INFO: compiled from: Internal.java */
    public interface e {
        boolean a(int i);
    }

    /* JADX INFO: compiled from: Internal.java */
    public interface f extends i<Float> {
    }

    /* JADX INFO: compiled from: Internal.java */
    public interface g extends i<Integer> {
        int getInt(int i);

        @Override // com.google.protobuf.z.i
        i<Integer> p(int i);

        void p0(int i);
    }

    /* JADX INFO: compiled from: Internal.java */
    public interface h extends i<Long> {
    }

    /* JADX INFO: compiled from: Internal.java */
    public interface i<E> extends List<E>, RandomAccess {
        boolean M1();

        void T();

        i<E> p(int i);
    }

    static {
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f9879b = bArr;
        ByteBuffer.wrap(bArr);
        com.google.protobuf.i.f(bArr);
    }

    static <T> T a(T t) {
        Objects.requireNonNull(t);
        return t;
    }

    static <T> T b(T t, String str) {
        Objects.requireNonNull(t, str);
        return t;
    }

    public static int c(boolean z) {
        return z ? 1231 : 1237;
    }

    public static int d(byte[] bArr) {
        return e(bArr, 0, bArr.length);
    }

    static int e(byte[] bArr, int i2, int i3) {
        int i4 = i(i3, bArr, i2, i3);
        if (i4 == 0) {
            return 1;
        }
        return i4;
    }

    public static int f(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static boolean g(byte[] bArr) {
        return q1.m(bArr);
    }

    static Object h(Object obj, Object obj2) {
        q0.a aVarG = ((q0) obj).g();
        aVarG.R((q0) obj2);
        return aVarG.l0();
    }

    static int i(int i2, byte[] bArr, int i3, int i4) {
        for (int i5 = i3; i5 < i3 + i4; i5++) {
            i2 = (i2 * 31) + bArr[i5];
        }
        return i2;
    }

    public static String j(byte[] bArr) {
        return new String(bArr, f9878a);
    }
}
