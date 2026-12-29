package com.google.android.datatransport.cct;

import b.d.a.a.i.f;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: CCTDestination.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String f4456c = e.a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final String f4457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f4458e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Set<b.d.a.a.b> f4459f;
    public static final a g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4461b;

    static {
        String strA = e.a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        f4457d = strA;
        String strA2 = e.a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f4458e = strA2;
        f4459f = Collections.unmodifiableSet(new HashSet(Arrays.asList(b.d.a.a.b.b("proto"), b.d.a.a.b.b("json"))));
        g = new a(strA, strA2);
    }

    public a(String str, String str2) {
        this.f4460a = str;
        this.f4461b = str2;
    }

    public static a c(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            throw new IllegalArgumentException("Version marker missing from extras");
        }
        String[] strArrSplit = str.substring(2).split(Pattern.quote("\\"), 2);
        if (strArrSplit.length != 2) {
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        String str2 = strArrSplit[0];
        if (str2.isEmpty()) {
            throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            str3 = null;
        }
        return new a(str2, str3);
    }

    @Override // b.d.a.a.i.f
    public Set<b.d.a.a.b> a() {
        return f4459f;
    }

    public byte[] b() {
        String str = this.f4461b;
        if (str == null && this.f4460a == null) {
            return null;
        }
        Object[] objArr = new Object[4];
        objArr[0] = "1$";
        objArr[1] = this.f4460a;
        objArr[2] = "\\";
        if (str == null) {
            str = BuildConfig.FLAVOR;
        }
        objArr[3] = str;
        return String.format("%s%s%s%s", objArr).getBytes(Charset.forName("UTF-8"));
    }

    public String d() {
        return this.f4461b;
    }

    public String e() {
        return this.f4460a;
    }

    @Override // b.d.a.a.i.e
    public byte[] getExtras() {
        return b();
    }

    @Override // b.d.a.a.i.e
    public String getName() {
        return "cct";
    }
}
