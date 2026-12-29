package com.google.firebase.perf.util;

import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: compiled from: URLWrapper.java */
/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final URL f9497a;

    public h(URL url) {
        this.f9497a = url;
    }

    public URLConnection a() throws IOException {
        return this.f9497a.openConnection();
    }

    public String toString() {
        return this.f9497a.toString();
    }
}
