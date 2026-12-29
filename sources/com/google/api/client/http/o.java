package com.google.api.client.http;

import java.nio.charset.Charset;
import java.util.Locale;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: HttpMediaType.java */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Pattern f7772e = Pattern.compile("[\\w!#$&.+\\-\\^_]+|[*]");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Pattern f7773f = Pattern.compile("[\\p{ASCII}&&[^\\p{Cntrl} ;/=\\[\\]\\(\\)\\<\\>\\@\\,\\:\\\"\\?\\=]]+");
    private static final Pattern g = Pattern.compile("\\s*([^\\s/=;\"]+)/([^\\s/=;\"]+)\\s*(;.*)?", 32);
    private static final Pattern h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f7774a = "application";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f7775b = "octet-stream";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SortedMap<String, String> f7776c = new TreeMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f7777d;

    static {
        StringBuilder sb = new StringBuilder();
        sb.append("\"([^\"]*)\"");
        sb.append("|");
        sb.append("[^\\s;\"]*");
        h = Pattern.compile("\\s*;\\s*([^\\s/=;\"]+)=(" + sb.toString() + ")");
    }

    public o(String str) {
        d(str);
    }

    public static boolean c(String str, String str2) {
        return (str == null && str2 == null) || !(str == null || str2 == null || !new o(str).b(new o(str2)));
    }

    private o d(String str) {
        Matcher matcher = g.matcher(str);
        b.d.b.a.d.x.b(matcher.matches(), "Type must be in the 'maintype/subtype; parameter=value' format");
        o(matcher.group(1));
        n(matcher.group(2));
        String strGroup = matcher.group(3);
        if (strGroup != null) {
            Matcher matcher2 = h.matcher(strGroup);
            while (matcher2.find()) {
                String strGroup2 = matcher2.group(1);
                String strGroup3 = matcher2.group(3);
                if (strGroup3 == null) {
                    strGroup3 = matcher2.group(2);
                }
                m(strGroup2, strGroup3);
            }
        }
        return this;
    }

    static boolean i(String str) {
        return f7773f.matcher(str).matches();
    }

    private static String j(String str) {
        return "\"" + str.replace("\\", "\\\\").replace("\"", "\\\"") + "\"";
    }

    public String a() {
        String str = this.f7777d;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f7774a);
        sb.append('/');
        sb.append(this.f7775b);
        SortedMap<String, String> sortedMap = this.f7776c;
        if (sortedMap != null) {
            for (Map.Entry<String, String> entry : sortedMap.entrySet()) {
                String value = entry.getValue();
                sb.append("; ");
                sb.append(entry.getKey());
                sb.append("=");
                if (!i(value)) {
                    value = j(value);
                }
                sb.append(value);
            }
        }
        String string = sb.toString();
        this.f7777d = string;
        return string;
    }

    public boolean b(o oVar) {
        return oVar != null && h().equalsIgnoreCase(oVar.h()) && g().equalsIgnoreCase(oVar.g());
    }

    public Charset e() {
        String strF = f("charset");
        if (strF == null) {
            return null;
        }
        return Charset.forName(strF);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return b(oVar) && this.f7776c.equals(oVar.f7776c);
    }

    public String f(String str) {
        return this.f7776c.get(str.toLowerCase(Locale.US));
    }

    public String g() {
        return this.f7775b;
    }

    public String h() {
        return this.f7774a;
    }

    public int hashCode() {
        return a().hashCode();
    }

    public o k(String str) {
        this.f7777d = null;
        this.f7776c.remove(str.toLowerCase(Locale.US));
        return this;
    }

    public o l(Charset charset) {
        m("charset", charset == null ? null : charset.name());
        return this;
    }

    public o m(String str, String str2) {
        if (str2 == null) {
            k(str);
            return this;
        }
        b.d.b.a.d.x.b(f7773f.matcher(str).matches(), "Name contains reserved characters");
        this.f7777d = null;
        this.f7776c.put(str.toLowerCase(Locale.US), str2);
        return this;
    }

    public o n(String str) {
        b.d.b.a.d.x.b(f7772e.matcher(str).matches(), "Subtype contains reserved characters");
        this.f7775b = str;
        this.f7777d = null;
        return this;
    }

    public o o(String str) {
        b.d.b.a.d.x.b(f7772e.matcher(str).matches(), "Type contains reserved characters");
        this.f7774a = str;
        this.f7777d = null;
        return this;
    }

    public String toString() {
        return a();
    }
}
