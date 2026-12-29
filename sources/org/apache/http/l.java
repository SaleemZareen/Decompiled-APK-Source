package org.apache.http;

import java.io.Serializable;
import java.net.InetAddress;
import java.util.Locale;

/* JADX INFO: compiled from: HttpHost.java */
/* JADX INFO: loaded from: classes2.dex */
public final class l implements Cloneable, Serializable {
    private static final long serialVersionUID = -7529410654042457626L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final String f12802f;
    protected final String g;
    protected final int h;
    protected final String i;
    protected final InetAddress j;

    public l(String str, int i, String str2) {
        org.apache.http.j0.a.c(str, "Host name");
        this.f12802f = str;
        Locale locale = Locale.ROOT;
        this.g = str.toLowerCase(locale);
        if (str2 != null) {
            this.i = str2.toLowerCase(locale);
        } else {
            this.i = "http";
        }
        this.h = i;
        this.j = null;
    }

    public InetAddress a() {
        return this.j;
    }

    public String c() {
        return this.f12802f;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public int d() {
        return this.h;
    }

    public String e() {
        return this.i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (this.g.equals(lVar.g) && this.h == lVar.h && this.i.equals(lVar.i)) {
            InetAddress inetAddress = this.j;
            InetAddress inetAddress2 = lVar.j;
            if (inetAddress == null) {
                if (inetAddress2 == null) {
                    return true;
                }
            } else if (inetAddress.equals(inetAddress2)) {
                return true;
            }
        }
        return false;
    }

    public String g() {
        if (this.h == -1) {
            return this.f12802f;
        }
        StringBuilder sb = new StringBuilder(this.f12802f.length() + 6);
        sb.append(this.f12802f);
        sb.append(":");
        sb.append(Integer.toString(this.h));
        return sb.toString();
    }

    public String h() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.i);
        sb.append("://");
        sb.append(this.f12802f);
        if (this.h != -1) {
            sb.append(':');
            sb.append(Integer.toString(this.h));
        }
        return sb.toString();
    }

    public int hashCode() {
        int iD = org.apache.http.j0.h.d(org.apache.http.j0.h.c(org.apache.http.j0.h.d(17, this.g), this.h), this.i);
        InetAddress inetAddress = this.j;
        return inetAddress != null ? org.apache.http.j0.h.d(iD, inetAddress) : iD;
    }

    public String toString() {
        return h();
    }

    public l(String str, int i) {
        this(str, i, (String) null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public l(InetAddress inetAddress, int i, String str) {
        this(inetAddress, inetAddress.getHostName(), i, str);
        org.apache.http.j0.a.i(inetAddress, "Inet address");
    }

    public l(InetAddress inetAddress, String str, int i, String str2) {
        org.apache.http.j0.a.i(inetAddress, "Inet address");
        this.j = inetAddress;
        org.apache.http.j0.a.i(str, "Hostname");
        String str3 = str;
        this.f12802f = str3;
        Locale locale = Locale.ROOT;
        this.g = str3.toLowerCase(locale);
        if (str2 != null) {
            this.i = str2.toLowerCase(locale);
        } else {
            this.i = "http";
        }
        this.h = i;
    }
}
