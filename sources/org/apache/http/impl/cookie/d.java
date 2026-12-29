package org.apache.http.impl.cookie;

import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: BasicClientCookie.java */
/* JADX INFO: loaded from: classes2.dex */
public class d implements org.apache.http.cookie.m, org.apache.http.cookie.a, Cloneable, Serializable {
    private static final long serialVersionUID = -3869795591041535538L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f12776f;
    private Map<String, String> g;
    private String h;
    private String i;
    private Date j;
    private String k;
    private boolean l;
    private int m;

    public d(String str, String str2) {
        org.apache.http.j0.a.i(str, "Name");
        this.f12776f = str;
        this.g = new HashMap();
        this.h = str2;
    }

    @Override // org.apache.http.cookie.a
    public String a(String str) {
        return this.g.get(str);
    }

    @Override // org.apache.http.cookie.c
    public boolean c() {
        return this.l;
    }

    public Object clone() throws CloneNotSupportedException {
        d dVar = (d) super.clone();
        dVar.g = new HashMap(this.g);
        return dVar;
    }

    @Override // org.apache.http.cookie.c
    public int d() {
        return this.m;
    }

    @Override // org.apache.http.cookie.m
    public void e(String str) {
        if (str != null) {
            this.i = str.toLowerCase(Locale.ROOT);
        } else {
            this.i = null;
        }
    }

    @Override // org.apache.http.cookie.m
    public void g(int i) {
        this.m = i;
    }

    @Override // org.apache.http.cookie.c
    public String getName() {
        return this.f12776f;
    }

    @Override // org.apache.http.cookie.c
    public String getValue() {
        return this.h;
    }

    @Override // org.apache.http.cookie.m
    public void h(boolean z) {
        this.l = z;
    }

    @Override // org.apache.http.cookie.m
    public void i(String str) {
        this.k = str;
    }

    @Override // org.apache.http.cookie.a
    public boolean k(String str) {
        return this.g.containsKey(str);
    }

    @Override // org.apache.http.cookie.c
    public boolean l(Date date) {
        org.apache.http.j0.a.i(date, "Date");
        Date date2 = this.j;
        return date2 != null && date2.getTime() <= date.getTime();
    }

    @Override // org.apache.http.cookie.c
    public String m() {
        return this.k;
    }

    @Override // org.apache.http.cookie.c
    public String p() {
        return this.i;
    }

    @Override // org.apache.http.cookie.c
    public int[] r() {
        return null;
    }

    @Override // org.apache.http.cookie.m
    public void s(Date date) {
        this.j = date;
    }

    @Override // org.apache.http.cookie.c
    public Date t() {
        return this.j;
    }

    public String toString() {
        return "[version: " + Integer.toString(this.m) + "][name: " + this.f12776f + "][value: " + this.h + "][domain: " + this.i + "][path: " + this.k + "][expiry: " + this.j + "]";
    }

    @Override // org.apache.http.cookie.m
    public void u(String str) {
    }

    public void y(String str, String str2) {
        this.g.put(str, str2);
    }
}
