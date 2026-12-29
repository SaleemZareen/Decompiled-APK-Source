package org.apache.commons.codec;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: Charsets.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public static final Charset f12385a;

    static {
        Charset.forName("ISO-8859-1");
        Charset.forName("US-ASCII");
        Charset.forName("UTF-16");
        Charset.forName("UTF-16BE");
        Charset.forName("UTF-16LE");
        f12385a = Charset.forName("UTF-8");
    }
}
