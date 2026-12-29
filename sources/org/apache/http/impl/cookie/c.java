package org.apache.http.impl.cookie;

import java.util.Date;

/* JADX INFO: compiled from: BasicClientCookie2.java */
/* JADX INFO: loaded from: classes2.dex */
public class c extends d implements org.apache.http.cookie.l {
    private static final long serialVersionUID = -7744598295706617057L;
    private int[] n;
    private boolean o;

    public c(String str, String str2) {
        super(str, str2);
    }

    @Override // org.apache.http.impl.cookie.d
    public Object clone() throws CloneNotSupportedException {
        c cVar = (c) super.clone();
        int[] iArr = this.n;
        if (iArr != null) {
            cVar.n = (int[]) iArr.clone();
        }
        return cVar;
    }

    @Override // org.apache.http.impl.cookie.d, org.apache.http.cookie.c
    public boolean l(Date date) {
        return this.o || super.l(date);
    }

    @Override // org.apache.http.cookie.l
    public void q(boolean z) {
        this.o = z;
    }

    @Override // org.apache.http.impl.cookie.d, org.apache.http.cookie.c
    public int[] r() {
        return this.n;
    }

    @Override // org.apache.http.cookie.l
    public void v(String str) {
    }

    @Override // org.apache.http.cookie.l
    public void w(int[] iArr) {
        this.n = iArr;
    }
}
