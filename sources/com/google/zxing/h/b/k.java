package com.google.zxing.h.b;

import me.zhanghai.android.materialprogressbar.R;

/* JADX INFO: compiled from: SymbolInfo.java */
/* JADX INFO: loaded from: classes.dex */
public class k {
    private static k[] i = {new k(false, 3, 5, 8, 8, 1), new k(false, 5, 7, 10, 10, 1), new k(true, 5, 7, 16, 6, 1), new k(false, 8, 10, 12, 12, 1), new k(true, 10, 11, 14, 6, 2), new k(false, 12, 12, 14, 14, 1), new k(true, 16, 14, 24, 10, 1), new k(false, 18, 14, 16, 16, 1), new k(false, 22, 18, 18, 18, 1), new k(true, 22, 18, 16, 10, 2), new k(false, 30, 20, 20, 20, 1), new k(true, 32, 24, 16, 14, 2), new k(false, 36, 24, 22, 22, 1), new k(false, 44, 28, 24, 24, 1), new k(true, 49, 28, 22, 14, 2), new k(false, 62, 36, 14, 14, 4), new k(false, 86, 42, 16, 16, 4), new k(false, R.styleable.AppCompatTheme_viewInflaterClass, 48, 18, 18, 4), new k(false, 144, 56, 20, 20, 4), new k(false, 174, 68, 22, 22, 4), new k(false, 204, 84, 24, 24, 4, R.styleable.AppCompatTheme_textAppearanceListItemSecondary, 42), new k(false, 280, R.styleable.AppCompatTheme_tooltipForegroundColor, 14, 14, 16, 140, 56), new k(false, 368, 144, 16, 16, 16, 92, 36), new k(false, 456, 192, 18, 18, 16, R.styleable.AppCompatTheme_viewInflaterClass, 48), new k(false, 576, 224, 20, 20, 16, 144, 56), new k(false, 696, 272, 22, 22, 16, 174, 68), new k(false, 816, 336, 24, 24, 16, 136, 56), new k(false, 1050, 408, 18, 18, 36, 175, 68), new k(false, 1304, 496, 20, 20, 36, 163, 62), new d()};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f9931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f9933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9934d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9935e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f9936f;
    private final int g;
    private final int h;

    public k(boolean z, int i2, int i3, int i4, int i5, int i6) {
        this(z, i2, i3, i4, i5, i6, i2, i3);
    }

    private int e() {
        int i2 = this.f9936f;
        int i3 = 1;
        if (i2 != 1) {
            i3 = 2;
            if (i2 != 2 && i2 != 4) {
                if (i2 == 16) {
                    return 4;
                }
                if (i2 == 36) {
                    return 6;
                }
                throw new IllegalStateException("Cannot handle this number of data regions");
            }
        }
        return i3;
    }

    private int k() {
        int i2 = this.f9936f;
        if (i2 == 1 || i2 == 2) {
            return 1;
        }
        if (i2 == 4) {
            return 2;
        }
        if (i2 == 16) {
            return 4;
        }
        if (i2 == 36) {
            return 6;
        }
        throw new IllegalStateException("Cannot handle this number of data regions");
    }

    public static k l(int i2, l lVar, com.google.zxing.b bVar, com.google.zxing.b bVar2, boolean z) {
        for (k kVar : i) {
            if (!(lVar == l.FORCE_SQUARE && kVar.f9931a) && ((lVar != l.FORCE_RECTANGLE || kVar.f9931a) && ((bVar == null || (kVar.j() >= bVar.b() && kVar.i() >= bVar.a())) && ((bVar2 == null || (kVar.j() <= bVar2.b() && kVar.i() <= bVar2.a())) && i2 <= kVar.f9932b)))) {
                return kVar;
            }
        }
        if (z) {
            throw new IllegalArgumentException("Can't find a symbol arrangement that matches the message. Data codewords: ".concat(String.valueOf(i2)));
        }
        return null;
    }

    public final int a() {
        return this.f9932b;
    }

    public int b(int i2) {
        return this.g;
    }

    public final int c() {
        return this.f9933c;
    }

    public final int d(int i2) {
        return this.h;
    }

    public int f() {
        return this.f9932b / this.g;
    }

    public final int g() {
        return k() * this.f9935e;
    }

    public final int h() {
        return e() * this.f9934d;
    }

    public final int i() {
        return g() + (k() << 1);
    }

    public final int j() {
        return h() + (e() << 1);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f9931a ? "Rectangular Symbol:" : "Square Symbol:");
        sb.append(" data region ");
        sb.append(this.f9934d);
        sb.append('x');
        sb.append(this.f9935e);
        sb.append(", symbol size ");
        sb.append(j());
        sb.append('x');
        sb.append(i());
        sb.append(", symbol data size ");
        sb.append(h());
        sb.append('x');
        sb.append(g());
        sb.append(", codewords ");
        sb.append(this.f9932b);
        sb.append('+');
        sb.append(this.f9933c);
        return sb.toString();
    }

    k(boolean z, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.f9931a = z;
        this.f9932b = i2;
        this.f9933c = i3;
        this.f9934d = i4;
        this.f9935e = i5;
        this.f9936f = i6;
        this.g = i7;
        this.h = i8;
    }
}
