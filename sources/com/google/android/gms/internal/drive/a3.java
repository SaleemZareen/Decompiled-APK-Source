package com.google.android.gms.internal.drive;

import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public abstract class a3 implements Serializable, Iterable<Byte> {
    public static final a3 g = new h3(b4.f5574b);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f5568f = 0;

    static {
        y2.a();
    }

    a3() {
    }

    static int f(int i, int i2, int i3) {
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

    public static a3 o(String str) {
        return new h3(str.getBytes(b4.f5573a));
    }

    static f3 t(int i) {
        return new f3(i, null);
    }

    protected abstract int b(int i, int i2, int i3);

    public abstract a3 c(int i, int i2);

    protected abstract String d(Charset charset);

    abstract void e(z2 z2Var) throws IOException;

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iB = this.f5568f;
        if (iB == 0) {
            int size = size();
            iB = b(size, 0, size);
            if (iB == 0) {
                iB = 1;
            }
            this.f5568f = iB;
        }
        return iB;
    }

    @Override // java.lang.Iterable
    public /* synthetic */ Iterator<Byte> iterator() {
        return new b3(this);
    }

    public final String j() {
        return size() == 0 ? BuildConfig.FLAVOR : d(b4.f5573a);
    }

    public abstract boolean l();

    protected final int n() {
        return this.f5568f;
    }

    public abstract byte q(int i);

    abstract byte r(int i);

    public abstract int size();

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }
}
