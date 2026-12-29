package jxl.biff.formula;

import java.util.HashMap;
import me.zhanghai.android.materialprogressbar.R;

/* JADX INFO: compiled from: Token.java */
/* JADX INFO: loaded from: classes2.dex */
class g1 {
    public static final g1 I;
    public static final g1 J;
    public static final g1 K;
    public static final g1 L;
    public static final g1 M;
    public static final g1 N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f11788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static HashMap f11783b = new HashMap(20);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g1 f11784c = new g1(68, 36, 100);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g1 f11785d = new g1(90, 58, R.styleable.AppCompatTheme_windowMinWidthMajor);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final g1 f11786e = new g1(22);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g1 f11787f = new g1(23);
    public static final g1 g = new g1(28);
    public static final g1 h = new g1(29);
    public static final g1 i = new g1(30);
    public static final g1 j = new g1(31);
    public static final g1 k = new g1(42, 74, R.styleable.AppCompatTheme_textAppearanceSearchResultTitle);
    public static final g1 l = new g1(44, 76, R.styleable.AppCompatTheme_textColorAlertDialogListItem);
    public static final g1 m = new g1(45, 77, R.styleable.AppCompatTheme_textColorSearchUrl);
    public static final g1 n = new g1(38, 70, R.styleable.AppCompatTheme_textAppearanceListItemSecondary);
    public static final g1 o = new g1(37, R.styleable.AppCompatTheme_textAppearanceListItem, 69);
    public static final g1 p = new g1(35, 67, 99);
    public static final g1 q = new g1(57, 89);
    public static final g1 r = new g1(59, 91);
    public static final g1 s = new g1(18);
    public static final g1 t = new g1(19);
    public static final g1 u = new g1(20);
    public static final g1 v = new g1(21);
    public static final g1 w = new g1(3);
    public static final g1 x = new g1(4);
    public static final g1 y = new g1(5);
    public static final g1 z = new g1(6);
    public static final g1 A = new g1(7);
    public static final g1 B = new g1(8);
    public static final g1 C = new g1(9);
    public static final g1 D = new g1(10);
    public static final g1 E = new g1(11);
    public static final g1 F = new g1(12);
    public static final g1 G = new g1(13);
    public static final g1 H = new g1(14);

    static {
        new g1(16);
        I = new g1(17);
        J = new g1(65, 33, 97);
        K = new g1(66, 34, 98);
        L = new g1(25);
        M = new g1(41, 73, R.styleable.AppCompatTheme_textAppearanceSearchResultSubtitle);
        N = new g1(65535);
    }

    private g1(int i2) {
        this.f11788a = new int[]{i2};
        f11783b.put(new Integer(i2), this);
    }

    public static g1 d(int i2) {
        g1 g1Var = (g1) f11783b.get(new Integer(i2));
        return g1Var != null ? g1Var : N;
    }

    public byte a() {
        return (byte) this.f11788a[0];
    }

    public byte b() {
        int[] iArr = this.f11788a;
        return (byte) (iArr.length > 0 ? iArr[1] : iArr[0]);
    }

    public byte c() {
        return (byte) this.f11788a[0];
    }

    public byte e() {
        int[] iArr = this.f11788a;
        return (byte) (iArr.length > 0 ? iArr[1] : iArr[0]);
    }

    private g1(int i2, int i3) {
        this.f11788a = new int[]{i2, i3};
        f11783b.put(new Integer(i2), this);
        f11783b.put(new Integer(i3), this);
    }

    private g1(int i2, int i3, int i4) {
        this.f11788a = new int[]{i2, i3, i4};
        f11783b.put(new Integer(i2), this);
        f11783b.put(new Integer(i3), this);
        f11783b.put(new Integer(i4), this);
    }
}
