package com.fasterxml.jackson.core.o;

import java.io.IOException;

/* JADX INFO: compiled from: DefaultIndenter.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends e.c {
    public static final String i;
    public static final d j;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final char[] f4327f;
    private final int g;
    private final String h;

    static {
        String property;
        try {
            property = System.getProperty("line.separator");
        } catch (Throwable unused) {
            property = "\n";
        }
        i = property;
        j = new d("  ", property);
    }

    public d(String str, String str2) {
        this.g = str.length();
        this.f4327f = new char[str.length() * 16];
        int length = 0;
        for (int i2 = 0; i2 < 16; i2++) {
            str.getChars(0, str.length(), this.f4327f, length);
            length += str.length();
        }
        this.h = str2;
    }

    @Override // com.fasterxml.jackson.core.o.e.b
    public void a(com.fasterxml.jackson.core.c cVar, int i2) throws IOException {
        cVar.D(this.h);
        if (i2 <= 0) {
            return;
        }
        int length = i2 * this.g;
        while (true) {
            char[] cArr = this.f4327f;
            if (length <= cArr.length) {
                cVar.E(cArr, 0, length);
                return;
            } else {
                cVar.E(cArr, 0, cArr.length);
                length -= this.f4327f.length;
            }
        }
    }

    @Override // com.fasterxml.jackson.core.o.e.b
    public boolean b() {
        return false;
    }
}
