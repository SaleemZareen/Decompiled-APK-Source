package b.c.a.a.i;

import android.graphics.Color;
import java.util.ArrayList;
import java.util.List;
import me.zhanghai.android.materialprogressbar.BuildConfig;
import me.zhanghai.android.materialprogressbar.R;

/* JADX INFO: compiled from: ColorTemplate.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f2241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f2242b;

    static {
        Color.rgb(207, 248, 246);
        Color.rgb(148, 212, 212);
        Color.rgb(136, 180, 187);
        Color.rgb(R.styleable.AppCompatTheme_windowFixedHeightMajor, 174, 175);
        Color.rgb(42, R.styleable.AppCompatTheme_textColorSearchUrl, 130);
        Color.rgb(217, 80, 138);
        Color.rgb(254, 149, 7);
        Color.rgb(254, 247, R.styleable.AppCompatTheme_windowFixedWidthMajor);
        Color.rgb(R.styleable.AppCompatTheme_textAppearanceSearchResultTitle, 167, 134);
        Color.rgb(53, 194, 209);
        Color.rgb(64, 89, 128);
        Color.rgb(149, 165, R.styleable.AppCompatTheme_windowNoTitle);
        Color.rgb(217, 184, 162);
        Color.rgb(191, 134, 134);
        Color.rgb(179, 48, 80);
        f2241a = new int[]{Color.rgb(193, 37, 82), Color.rgb(255, R.styleable.AppCompatTheme_textAppearanceListItemSecondary, 0), Color.rgb(245, 199, 0), Color.rgb(R.styleable.AppCompatTheme_textAppearanceSearchResultTitle, 150, 31), Color.rgb(179, 100, 53)};
        Color.rgb(192, 255, 140);
        Color.rgb(255, 247, 140);
        Color.rgb(255, 208, 140);
        Color.rgb(140, 234, 255);
        Color.rgb(255, 140, 157);
        f2242b = new int[]{c("#2ecc71"), c("#f1c40f"), c("#e74c3c"), c("#3498db")};
    }

    public static int a(int i, int i2) {
        return (i & 16777215) | ((i2 & 255) << 24);
    }

    public static List<Integer> b(int[] iArr) {
        ArrayList arrayList = new ArrayList();
        for (int i : iArr) {
            arrayList.add(Integer.valueOf(i));
        }
        return arrayList;
    }

    public static int c(String str) {
        int i = (int) Long.parseLong(str.replace("#", BuildConfig.FLAVOR), 16);
        return Color.rgb((i >> 16) & 255, (i >> 8) & 255, (i >> 0) & 255);
    }
}
