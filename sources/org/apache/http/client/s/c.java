package org.apache.http.client.s;

import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import me.zhanghai.android.materialprogressbar.BuildConfig;
import org.apache.http.j0.i;
import org.apache.http.u;

/* JADX INFO: compiled from: URIBuilder.java */
/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f12500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f12501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f12502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f12503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f12504e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f12505f;
    private int g;
    private String h;
    private String i;
    private String j;
    private List<u> k;
    private String l;
    private Charset m;
    private String n;
    private String o;

    public c(URI uri) {
        d(uri);
    }

    private String c() {
        StringBuilder sb = new StringBuilder();
        String str = this.f12500a;
        if (str != null) {
            sb.append(str);
            sb.append(':');
        }
        String str2 = this.f12501b;
        if (str2 != null) {
            sb.append(str2);
        } else {
            if (this.f12502c != null) {
                sb.append("//");
                sb.append(this.f12502c);
            } else if (this.f12505f != null) {
                sb.append("//");
                String str3 = this.f12504e;
                if (str3 != null) {
                    sb.append(str3);
                    sb.append("@");
                } else {
                    String str4 = this.f12503d;
                    if (str4 != null) {
                        sb.append(h(str4));
                        sb.append("@");
                    }
                }
                if (org.apache.http.conn.t.a.b(this.f12505f)) {
                    sb.append("[");
                    sb.append(this.f12505f);
                    sb.append("]");
                } else {
                    sb.append(this.f12505f);
                }
                if (this.g >= 0) {
                    sb.append(":");
                    sb.append(this.g);
                }
            }
            String str5 = this.i;
            if (str5 != null) {
                sb.append(m(str5, sb.length() == 0));
            } else {
                String str6 = this.h;
                if (str6 != null) {
                    sb.append(e(m(str6, sb.length() == 0)));
                }
            }
            if (this.j != null) {
                sb.append("?");
                sb.append(this.j);
            } else {
                List<u> list = this.k;
                if (list != null && !list.isEmpty()) {
                    sb.append("?");
                    sb.append(g(this.k));
                } else if (this.l != null) {
                    sb.append("?");
                    sb.append(f(this.l));
                }
            }
        }
        if (this.o != null) {
            sb.append("#");
            sb.append(this.o);
        } else if (this.n != null) {
            sb.append("#");
            sb.append(f(this.n));
        }
        return sb.toString();
    }

    private void d(URI uri) {
        this.f12500a = uri.getScheme();
        this.f12501b = uri.getRawSchemeSpecificPart();
        this.f12502c = uri.getRawAuthority();
        this.f12505f = uri.getHost();
        this.g = uri.getPort();
        this.f12504e = uri.getRawUserInfo();
        this.f12503d = uri.getUserInfo();
        this.i = uri.getRawPath();
        this.h = uri.getPath();
        this.j = uri.getRawQuery();
        String rawQuery = uri.getRawQuery();
        Charset charset = this.m;
        if (charset == null) {
            charset = org.apache.http.b.f12436a;
        }
        this.k = n(rawQuery, charset);
        this.o = uri.getRawFragment();
        this.n = uri.getFragment();
    }

    private String e(String str) {
        Charset charset = this.m;
        if (charset == null) {
            charset = org.apache.http.b.f12436a;
        }
        return e.c(str, charset);
    }

    private String f(String str) {
        Charset charset = this.m;
        if (charset == null) {
            charset = org.apache.http.b.f12436a;
        }
        return e.d(str, charset);
    }

    private String g(List<u> list) {
        Charset charset = this.m;
        if (charset == null) {
            charset = org.apache.http.b.f12436a;
        }
        return e.h(list, charset);
    }

    private String h(String str) {
        Charset charset = this.m;
        if (charset == null) {
            charset = org.apache.http.b.f12436a;
        }
        return e.e(str, charset);
    }

    private static String m(String str, boolean z) {
        if (i.b(str)) {
            return BuildConfig.FLAVOR;
        }
        int i = 0;
        while (i < str.length() && str.charAt(i) == '/') {
            i++;
        }
        if (i > 1) {
            str = str.substring(i - 1);
        }
        if (z || str.startsWith("/")) {
            return str;
        }
        return "/" + str;
    }

    private List<u> n(String str, Charset charset) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        return e.i(str, charset);
    }

    public c a(List<u> list) {
        if (this.k == null) {
            this.k = new ArrayList();
        }
        this.k.addAll(list);
        this.j = null;
        this.f12501b = null;
        this.l = null;
        return this;
    }

    public URI b() throws URISyntaxException {
        return new URI(c());
    }

    public String i() {
        return this.f12505f;
    }

    public String j() {
        return this.h;
    }

    public String k() {
        return this.f12500a;
    }

    public String l() {
        return this.f12503d;
    }

    public c o(Charset charset) {
        this.m = charset;
        return this;
    }

    public c p(String str) {
        this.n = str;
        this.o = null;
        return this;
    }

    public c q(String str) {
        this.f12505f = str;
        this.f12501b = null;
        this.f12502c = null;
        return this;
    }

    public c r(String str) {
        this.h = str;
        this.f12501b = null;
        this.i = null;
        return this;
    }

    public c s(int i) {
        if (i < 0) {
            i = -1;
        }
        this.g = i;
        this.f12501b = null;
        this.f12502c = null;
        return this;
    }

    public c t(String str) {
        this.f12500a = str;
        return this;
    }

    public String toString() {
        return c();
    }

    public c u(String str) {
        this.f12503d = str;
        this.f12501b = null;
        this.f12502c = null;
        this.f12504e = null;
        return this;
    }
}
