package com.google.zxing.k.b;

/* JADX INFO: compiled from: Mode.java */
/* JADX INFO: loaded from: classes.dex */
public enum b {
    TERMINATOR(new int[]{0, 0, 0}, 0),
    NUMERIC(new int[]{10, 12, 14}, 1),
    ALPHANUMERIC(new int[]{9, 11, 13}, 2),
    STRUCTURED_APPEND(new int[]{0, 0, 0}, 3),
    BYTE(new int[]{8, 16, 16}, 4),
    ECI(new int[]{0, 0, 0}, 7),
    KANJI(new int[]{8, 10, 12}, 8),
    FNC1_FIRST_POSITION(new int[]{0, 0, 0}, 5),
    FNC1_SECOND_POSITION(new int[]{0, 0, 0}, 9),
    HANZI(new int[]{8, 10, 12}, 13);


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int[] f9984f;
    private final int g;

    b(int[] iArr, int i) {
        this.f9984f = iArr;
        this.g = i;
    }

    public int a() {
        return this.g;
    }

    public int g(c cVar) {
        char c2;
        int iF = cVar.f();
        if (iF <= 9) {
            c2 = 0;
        } else {
            c2 = iF <= 26 ? (char) 1 : (char) 2;
        }
        return this.f9984f[c2];
    }
}
