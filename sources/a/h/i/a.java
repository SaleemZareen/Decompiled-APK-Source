package a.h.i;

import a.h.k.h;
import android.util.Base64;
import java.util.List;

/* JADX INFO: compiled from: FontRequest.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<List<byte[]>> f352d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f353e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f354f;

    public a(String str, String str2, String str3, List<List<byte[]>> list) {
        h.c(str);
        String str4 = str;
        this.f349a = str4;
        h.c(str2);
        String str5 = str2;
        this.f350b = str5;
        h.c(str3);
        String str6 = str3;
        this.f351c = str6;
        h.c(list);
        this.f352d = list;
        this.f353e = 0;
        this.f354f = str4 + "-" + str5 + "-" + str6;
    }

    public List<List<byte[]>> a() {
        return this.f352d;
    }

    public int b() {
        return this.f353e;
    }

    public String c() {
        return this.f354f;
    }

    public String d() {
        return this.f349a;
    }

    public String e() {
        return this.f350b;
    }

    public String f() {
        return this.f351c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f349a + ", mProviderPackage: " + this.f350b + ", mQuery: " + this.f351c + ", mCertificates:");
        for (int i = 0; i < this.f352d.size(); i++) {
            sb.append(" [");
            List<byte[]> list = this.f352d.get(i);
            for (int i2 = 0; i2 < list.size(); i2++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString(list.get(i2), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        sb.append("}");
        sb.append("mCertificatesArray: " + this.f353e);
        return sb.toString();
    }
}
