package com.google.android.gms.internal.vision;

import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Locale;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x0 implements Serializable, Iterable<Byte> {
    public static final x0 g = new h1(g2.f6572b);
    private static final c1 h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6656f = 0;

    static {
        w0 w0Var = null;
        h = p0.b() ? new g1(w0Var) : new a1(w0Var);
    }

    x0() {
    }

    public static x0 f(String str) {
        return new h1(str.getBytes(g2.f6571a));
    }

    public static x0 j(byte[] bArr, int i, int i2) {
        q(i, i + i2, bArr.length);
        return new h1(h.a(bArr, i, i2));
    }

    static int q(int i, int i2, int i3) {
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

    static f1 t(int i) {
        return new f1(i, null);
    }

    public abstract byte b(int i);

    public abstract int c();

    protected abstract int d(int i, int i2, int i3);

    public abstract x0 e(int i, int i2);

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iD = this.f6656f;
        if (iD == 0) {
            int iC = c();
            iD = d(iC, 0, iC);
            if (iD == 0) {
                iD = 1;
            }
            this.f6656f = iD;
        }
        return iD;
    }

    @Override // java.lang.Iterable
    public /* synthetic */ Iterator<Byte> iterator() {
        return new w0(this);
    }

    protected abstract String l(Charset charset);

    abstract void n(u0 u0Var) throws IOException;

    abstract byte o(int i);

    public final String r() {
        return c() == 0 ? BuildConfig.FLAVOR : l(g2.f6571a);
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        Object[] objArr = new Object[3];
        objArr[0] = Integer.toHexString(System.identityHashCode(this));
        objArr[1] = Integer.valueOf(c());
        objArr[2] = c() <= 50 ? o4.a(this) : String.valueOf(o4.a(e(0, 47))).concat("...");
        return String.format(locale, "<ByteString@%s size=%d contents=\"%s\">", objArr);
    }

    protected final int w() {
        return this.f6656f;
    }

    public abstract boolean zzc();
}
