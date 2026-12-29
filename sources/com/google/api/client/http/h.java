package com.google.api.client.http;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: GenericUrl.java */
/* JADX INFO: loaded from: classes.dex */
public class h extends b.d.b.a.d.m {
    private static final b.d.b.a.d.g0.b n = new b.d.b.a.d.g0.c("=&-_.!~*'()@:$,;/?:", false);
    private String h;
    private String i;
    private String j;
    private int k;
    private List<String> l;
    private String m;

    public h() {
        this.k = -1;
    }

    static void g(Set<Map.Entry<String, Object>> set, StringBuilder sb) {
        boolean zH = true;
        for (Map.Entry<String, Object> entry : set) {
            Object value = entry.getValue();
            if (value != null) {
                String strE = b.d.b.a.d.g0.a.e(entry.getKey());
                if (value instanceof Collection) {
                    Iterator it = ((Collection) value).iterator();
                    while (it.hasNext()) {
                        zH = h(zH, sb, strE, it.next());
                    }
                } else {
                    zH = h(zH, sb, strE, value);
                }
            }
        }
    }

    private static boolean h(boolean z, StringBuilder sb, String str, Object obj) {
        if (z) {
            z = false;
            sb.append('?');
        } else {
            sb.append('&');
        }
        sb.append(str);
        String strE = b.d.b.a.d.g0.a.e(obj.toString());
        if (strE.length() != 0) {
            sb.append('=');
            sb.append(strE);
        }
        return z;
    }

    private void i(StringBuilder sb) {
        int size = this.l.size();
        for (int i = 0; i < size; i++) {
            String str = this.l.get(i);
            if (i != 0) {
                sb.append('/');
            }
            if (str.length() != 0) {
                sb.append(b.d.b.a.d.g0.a.c(str));
            }
        }
    }

    private static URL q(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public static List<String> t(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        boolean z = true;
        int i = 0;
        while (z) {
            int iIndexOf = str.indexOf(47, i);
            boolean z2 = iIndexOf != -1;
            arrayList.add(b.d.b.a.d.g0.a.a(z2 ? str.substring(i, iIndexOf) : str.substring(i)));
            i = iIndexOf + 1;
            z = z2;
        }
        return arrayList;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (super.equals(obj) && (obj instanceof h)) {
            return k().equals(((h) obj).k());
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        return k().hashCode();
    }

    public final String k() {
        return l() + m();
    }

    public final String l() {
        StringBuilder sb = new StringBuilder();
        String str = this.h;
        b.d.b.a.d.x.d(str);
        sb.append(str);
        sb.append("://");
        String str2 = this.j;
        if (str2 != null) {
            sb.append(b.d.b.a.d.g0.a.f(str2));
            sb.append('@');
        }
        String str3 = this.i;
        b.d.b.a.d.x.d(str3);
        sb.append(str3);
        int i = this.k;
        if (i != -1) {
            sb.append(':');
            sb.append(i);
        }
        return sb.toString();
    }

    public final String m() {
        StringBuilder sb = new StringBuilder();
        if (this.l != null) {
            i(sb);
        }
        g(entrySet(), sb);
        String str = this.m;
        if (str != null) {
            sb.append('#');
            sb.append(n.a(str));
        }
        return sb.toString();
    }

    @Override // b.d.b.a.d.m, java.util.AbstractMap
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public h clone() {
        h hVar = (h) super.clone();
        if (this.l != null) {
            hVar.l = new ArrayList(this.l);
        }
        return hVar;
    }

    @Override // b.d.b.a.d.m
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public h e(String str, Object obj) {
        super.e(str, obj);
        return this;
    }

    public void s(String str) {
        this.l = t(str);
    }

    @Override // java.util.AbstractMap
    public String toString() {
        return k();
    }

    public final URL u() {
        return q(k());
    }

    public final URL v(String str) {
        try {
            return new URL(u(), str);
        } catch (MalformedURLException e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public h(String str) {
        this(q(str));
    }

    public h(URL url) {
        this(url.getProtocol(), url.getHost(), url.getPort(), url.getPath(), url.getRef(), url.getQuery(), url.getUserInfo());
    }

    private h(String str, String str2, int i, String str3, String str4, String str5, String str6) {
        this.k = -1;
        this.h = str.toLowerCase(Locale.US);
        this.i = str2;
        this.k = i;
        this.l = t(str3);
        this.m = str4 != null ? b.d.b.a.d.g0.a.a(str4) : null;
        if (str5 != null) {
            d0.c(str5, this);
        }
        this.j = str6 != null ? b.d.b.a.d.g0.a.a(str6) : null;
    }
}
