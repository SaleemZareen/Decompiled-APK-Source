package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Locale;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g5 implements Iterable<Byte>, Serializable {
    public static final g5 g = new e5(n6.f6395b);
    private static final b5 h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6327f = 0;

    static {
        x4 x4Var = null;
        h = s4.a() ? new f5(x4Var) : new z4(x4Var);
    }

    g5() {
    }

    public static g5 o(byte[] bArr, int i, int i2) {
        w(i, i + i2, bArr.length);
        return new e5(h.a(bArr, i, i2));
    }

    public static g5 q(String str) {
        return new e5(str.getBytes(n6.f6394a));
    }

    static int w(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            StringBuilder sb = new StringBuilder(32);
            sb.append("Beginning index: ");
            sb.append(i);
            sb.append(" < 0");
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (i2 < i) {
            StringBuilder sb2 = new StringBuilder(66);
            sb2.append("Beginning index larger than ending index: ");
            sb2.append(i);
            sb2.append(", ");
            sb2.append(i2);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        StringBuilder sb3 = new StringBuilder(37);
        sb3.append("End index: ");
        sb3.append(i2);
        sb3.append(" >= ");
        sb3.append(i3);
        throw new IndexOutOfBoundsException(sb3.toString());
    }

    public abstract byte b(int i);

    abstract byte c(int i);

    public abstract int d();

    public abstract g5 e(int i, int i2);

    public abstract boolean equals(Object obj);

    abstract void f(w4 w4Var) throws IOException;

    public final int hashCode() {
        int iN = this.f6327f;
        if (iN == 0) {
            int iD = d();
            iN = n(iD, 0, iD);
            if (iN == 0) {
                iN = 1;
            }
            this.f6327f = iN;
        }
        return iN;
    }

    @Override // java.lang.Iterable
    public final /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
        return new x4(this);
    }

    protected abstract String j(Charset charset);

    public abstract boolean l();

    protected abstract int n(int i, int i2, int i3);

    public final String r(Charset charset) {
        return d() == 0 ? BuildConfig.FLAVOR : j(charset);
    }

    protected final int t() {
        return this.f6327f;
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        Object[] objArr = new Object[3];
        objArr[0] = Integer.toHexString(System.identityHashCode(this));
        objArr[1] = Integer.valueOf(d());
        objArr[2] = d() <= 50 ? f8.a(this) : String.valueOf(f8.a(e(0, 47))).concat("...");
        return String.format(locale, "<ByteString@%s size=%d contents=\"%s\">", objArr);
    }
}
