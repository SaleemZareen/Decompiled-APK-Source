package com.google.api.client.http;

import java.io.IOException;
import java.util.Arrays;
import java.util.logging.Logger;

/* JADX INFO: compiled from: HttpTransport.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Logger f7792a = Logger.getLogger(v.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f7793b;

    static {
        String[] strArr = {"DELETE", "GET", "POST", "PUT"};
        f7793b = strArr;
        Arrays.sort(strArr);
    }

    p a() {
        return new p(this, null);
    }

    protected abstract y b(String str, String str2) throws IOException;

    public final q c() {
        return d(null);
    }

    public final q d(r rVar) {
        return new q(this, rVar);
    }

    public boolean e(String str) throws IOException {
        return Arrays.binarySearch(f7793b, str) >= 0;
    }
}
