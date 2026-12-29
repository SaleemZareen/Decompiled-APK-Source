package com.google.api.client.http;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class HttpResponseException extends IOException {
    private static final long serialVersionUID = -1875819453475890043L;

    public HttpResponseException(s sVar) {
        this(new a(sVar));
    }

    public static StringBuilder a(s sVar) {
        StringBuilder sb = new StringBuilder();
        int iG = sVar.g();
        if (iG != 0) {
            sb.append(iG);
        }
        String strH = sVar.h();
        if (strH != null) {
            if (iG != 0) {
                sb.append(' ');
            }
            sb.append(strH);
        }
        return sb;
    }

    protected HttpResponseException(a aVar) {
        super(aVar.f7726e);
        int i = aVar.f7722a;
        String str = aVar.f7723b;
        m mVar = aVar.f7724c;
        String str2 = aVar.f7725d;
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f7722a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f7723b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        m f7724c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        String f7725d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        String f7726e;

        public a(int i, String str, m mVar) {
            d(i);
            e(str);
            b(mVar);
        }

        public a a(String str) {
            this.f7725d = str;
            return this;
        }

        public a b(m mVar) {
            b.d.b.a.d.x.d(mVar);
            this.f7724c = mVar;
            return this;
        }

        public a c(String str) {
            this.f7726e = str;
            return this;
        }

        public a d(int i) {
            b.d.b.a.d.x.a(i >= 0);
            this.f7722a = i;
            return this;
        }

        public a e(String str) {
            this.f7723b = str;
            return this;
        }

        public a(s sVar) {
            this(sVar.g(), sVar.h(), sVar.e());
            try {
                String strM = sVar.m();
                this.f7725d = strM;
                if (strM.length() == 0) {
                    this.f7725d = null;
                }
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            StringBuilder sbA = HttpResponseException.a(sVar);
            if (this.f7725d != null) {
                sbA.append(b.d.b.a.d.b0.f2752a);
                sbA.append(this.f7725d);
            }
            this.f7726e = sbA.toString();
        }
    }
}
