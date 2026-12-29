package org.apache.http;

import java.io.Serializable;

/* JADX INFO: compiled from: HttpVersion.java */
/* JADX INFO: loaded from: classes2.dex */
public final class t extends v implements Serializable {
    public static final t i = new t(0, 9);
    public static final t j = new t(1, 0);
    public static final t k = new t(1, 1);
    private static final long serialVersionUID = -5856653513894415344L;

    public t(int i2, int i3) {
        super("HTTP", i2, i3);
    }

    @Override // org.apache.http.v
    public v c(int i2, int i3) {
        if (i2 == this.g && i3 == this.h) {
            return this;
        }
        if (i2 == 1) {
            if (i3 == 0) {
                return j;
            }
            if (i3 == 1) {
                return k;
            }
        }
        return (i2 == 0 && i3 == 9) ? i : new t(i2, i3);
    }
}
