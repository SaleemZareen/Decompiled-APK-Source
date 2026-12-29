package org.apache.http.client.s;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.Locale;
import java.util.Stack;
import org.apache.http.j0.i;
import org.apache.http.l;

/* JADX INFO: compiled from: URIUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {
    public static l a(URI uri) {
        int iIndexOf;
        if (uri == null || !uri.isAbsolute()) {
            return null;
        }
        int port = uri.getPort();
        String host = uri.getHost();
        if (host == null && (host = uri.getAuthority()) != null) {
            int iIndexOf2 = host.indexOf(64);
            if (iIndexOf2 >= 0) {
                int i = iIndexOf2 + 1;
                host = host.length() > i ? host.substring(i) : null;
            }
            if (host != null && (iIndexOf = host.indexOf(58)) >= 0) {
                int i2 = iIndexOf + 1;
                int i3 = 0;
                for (int i4 = i2; i4 < host.length() && Character.isDigit(host.charAt(i4)); i4++) {
                    i3++;
                }
                if (i3 > 0) {
                    try {
                        port = Integer.parseInt(host.substring(i2, i3 + i2));
                    } catch (NumberFormatException unused) {
                    }
                }
                host = host.substring(0, iIndexOf);
            }
        }
        String scheme = uri.getScheme();
        if (i.b(host)) {
            return null;
        }
        try {
            return new l(host, port, scheme);
        } catch (IllegalArgumentException unused2) {
            return null;
        }
    }

    static URI b(URI uri) throws URISyntaxException {
        if (uri.isOpaque() || uri.getAuthority() == null) {
            return uri;
        }
        org.apache.http.j0.a.a(uri.isAbsolute(), "Base URI must be absolute");
        c cVar = new c(uri);
        String strJ = cVar.j();
        if (strJ != null && !strJ.equals("/")) {
            String[] strArrSplit = strJ.split("/");
            Stack<String> stack = new Stack();
            for (String str : strArrSplit) {
                if (!str.isEmpty() && !".".equals(str)) {
                    if (!"..".equals(str)) {
                        stack.push(str);
                    } else if (!stack.isEmpty()) {
                        stack.pop();
                    }
                }
            }
            StringBuilder sb = new StringBuilder();
            for (String str2 : stack) {
                sb.append('/');
                sb.append(str2);
            }
            if (strJ.lastIndexOf(47) == strJ.length() - 1) {
                sb.append('/');
            }
            cVar.r(sb.toString());
        }
        if (cVar.k() != null) {
            cVar.t(cVar.k().toLowerCase(Locale.ROOT));
        }
        if (cVar.i() != null) {
            cVar.q(cVar.i().toLowerCase(Locale.ROOT));
        }
        return cVar.b();
    }

    public static URI c(URI uri, URI uri2) {
        URI uriResolve;
        org.apache.http.j0.a.i(uri, "Base URI");
        org.apache.http.j0.a.i(uri2, "Reference URI");
        String aSCIIString = uri2.toASCIIString();
        if (!aSCIIString.startsWith("?")) {
            if (aSCIIString.isEmpty()) {
                String aSCIIString2 = uri.resolve(URI.create("#")).toASCIIString();
                uriResolve = URI.create(aSCIIString2.substring(0, aSCIIString2.indexOf(35)));
            } else {
                uriResolve = uri.resolve(uri2);
            }
            try {
                return b(uriResolve);
            } catch (URISyntaxException e2) {
                throw new IllegalArgumentException(e2);
            }
        }
        String aSCIIString3 = uri.toASCIIString();
        int iIndexOf = aSCIIString3.indexOf(63);
        if (iIndexOf > -1) {
            aSCIIString3 = aSCIIString3.substring(0, iIndexOf);
        }
        return URI.create(aSCIIString3 + aSCIIString);
    }

    public static URI d(URI uri) throws URISyntaxException {
        org.apache.http.j0.a.i(uri, "URI");
        if (uri.isOpaque()) {
            return uri;
        }
        c cVar = new c(uri);
        if (cVar.l() != null) {
            cVar.u(null);
        }
        if (i.c(cVar.j())) {
            cVar.r("/");
        }
        if (cVar.i() != null) {
            cVar.q(cVar.i().toLowerCase(Locale.ROOT));
        }
        cVar.p(null);
        return cVar.b();
    }

    public static URI e(URI uri, l lVar, boolean z) throws URISyntaxException {
        org.apache.http.j0.a.i(uri, "URI");
        if (uri.isOpaque()) {
            return uri;
        }
        c cVar = new c(uri);
        if (lVar != null) {
            cVar.t(lVar.e());
            cVar.q(lVar.c());
            cVar.s(lVar.d());
        } else {
            cVar.t(null);
            cVar.q(null);
            cVar.s(-1);
        }
        if (z) {
            cVar.p(null);
        }
        if (i.c(cVar.j())) {
            cVar.r("/");
        }
        return cVar.b();
    }
}
