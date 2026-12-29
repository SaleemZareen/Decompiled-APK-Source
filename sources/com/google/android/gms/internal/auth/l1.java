package com.google.android.gms.internal.auth;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Locale;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l1 implements Iterable, Serializable {
    public static final l1 g = new k1(f2.f5259b);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f5300f = 0;

    static {
        int i = a1.f5238a;
    }

    l1() {
    }

    static int n(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i + " < 0");
        }
        if (i2 < i) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i + ", " + i2);
        }
        throw new IndexOutOfBoundsException("End index: " + i2 + " >= " + i3);
    }

    public static l1 q(byte[] bArr, int i, int i2) {
        n(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new k1(bArr2);
    }

    public static l1 r(String str) {
        return new k1(str.getBytes(f2.f5258a));
    }

    public abstract byte b(int i);

    abstract byte c(int i);

    public abstract int d();

    protected abstract int e(int i, int i2, int i3);

    public abstract boolean equals(Object obj);

    public abstract l1 f(int i, int i2);

    public final int hashCode() {
        int iE = this.f5300f;
        if (iE == 0) {
            int iD = d();
            iE = e(iD, 0, iD);
            if (iE == 0) {
                iE = 1;
            }
            this.f5300f = iE;
        }
        return iE;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new e1(this);
    }

    protected abstract String j(Charset charset);

    public abstract boolean l();

    protected final int o() {
        return this.f5300f;
    }

    public final String t(Charset charset) {
        return d() == 0 ? BuildConfig.FLAVOR : j(charset);
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        Object[] objArr = new Object[3];
        objArr[0] = Integer.toHexString(System.identityHashCode(this));
        objArr[1] = Integer.valueOf(d());
        objArr[2] = d() <= 50 ? b4.a(this) : b4.a(f(0, 47)).concat("...");
        return String.format(locale, "<ByteString@%s size=%d contents=\"%s\">", objArr);
    }
}
