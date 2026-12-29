package com.fasterxml.jackson.core;

/* JADX INFO: compiled from: JsonToken.java */
/* JADX INFO: loaded from: classes.dex */
public enum g {
    NOT_AVAILABLE(null, -1),
    START_OBJECT("{", 1),
    END_OBJECT("}", 2),
    START_ARRAY("[", 3),
    END_ARRAY("]", 4),
    FIELD_NAME(null, 5),
    VALUE_EMBEDDED_OBJECT(null, 12),
    VALUE_STRING(null, 6),
    VALUE_NUMBER_INT(null, 7),
    VALUE_NUMBER_FLOAT(null, 8),
    VALUE_TRUE("true", 9),
    VALUE_FALSE("false", 10),
    VALUE_NULL("null", 11);


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final String f4248f;
    final char[] g;
    final byte[] h;
    final int i;
    final boolean j;
    final boolean k;

    g(String str, int i) {
        if (str == null) {
            this.f4248f = null;
            this.g = null;
            this.h = null;
        } else {
            this.f4248f = str;
            char[] charArray = str.toCharArray();
            this.g = charArray;
            int length = charArray.length;
            this.h = new byte[length];
            for (int i2 = 0; i2 < length; i2++) {
                this.h[i2] = (byte) this.g[i2];
            }
        }
        this.i = i;
        if (i != 10) {
        }
        if (i != 7) {
        }
        boolean z = i == 1 || i == 3;
        this.j = z;
        boolean z2 = i == 2 || i == 4;
        this.k = z2;
        if (z || z2 || i != 5) {
        }
    }

    public final String a() {
        return this.f4248f;
    }

    public final int g() {
        return this.i;
    }

    public final boolean h() {
        return this.k;
    }

    public final boolean i() {
        return this.j;
    }
}
