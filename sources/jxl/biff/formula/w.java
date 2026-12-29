package jxl.biff.formula;

import me.zhanghai.android.materialprogressbar.BuildConfig;
import me.zhanghai.android.materialprogressbar.R;

/* JADX INFO: compiled from: Function.java */
/* JADX INFO: loaded from: classes2.dex */
final class w {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static w[] f11825d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final w f11826e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final w f11827f;
    public static final w g;
    public static final w h;
    public static final w i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f11829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f11830c;

    static {
        jxl.common.b.a(w.class);
        f11825d = new w[0];
        new w(0, "count", 255);
        f11826e = new w(1, BuildConfig.FLAVOR, 255);
        new w(2, "isna", 1);
        new w(3, "iserror", 1);
        f11827f = new w(4, "sum", 255);
        new w(5, "average", 255);
        new w(6, "min", 255);
        new w(7, "max", 255);
        new w(8, "row", 255);
        new w(9, "column", 255);
        new w(10, "na", 0);
        new w(11, "npv", 255);
        new w(12, "stdev", 255);
        new w(13, "dollar", 2);
        new w(14, "fixed", 255);
        new w(15, "sin", 1);
        new w(16, "cos", 1);
        new w(17, "tan", 1);
        new w(18, "atan", 1);
        new w(19, "pi", 0);
        new w(20, "sqrt", 1);
        new w(21, "exp", 1);
        new w(22, "ln", 1);
        new w(23, "log10", 1);
        new w(24, "abs", 1);
        new w(25, "int", 1);
        new w(26, "sign", 1);
        new w(27, "round", 2);
        new w(28, "lookup", 2);
        new w(29, "index", 3);
        new w(30, "rept", 2);
        new w(31, "mid", 3);
        new w(32, "len", 1);
        new w(33, "value", 1);
        new w(34, "true", 0);
        new w(35, "false", 0);
        new w(36, "and", 255);
        new w(37, "or", 255);
        new w(38, "not", 1);
        new w(39, "mod", 2);
        new w(40, "dcount", 3);
        new w(41, "dsum", 3);
        new w(42, "daverage", 3);
        new w(43, "dmin", 3);
        new w(44, "dmax", 3);
        new w(45, "dstdev", 3);
        new w(46, "var", 255);
        new w(47, "dvar", 3);
        new w(48, "text", 2);
        new w(49, "linest", 255);
        new w(50, "trend", 255);
        new w(51, "logest", 255);
        new w(52, "growth", 255);
        new w(56, "pv", 255);
        new w(57, "fv", 255);
        new w(58, "nper", 255);
        new w(59, "pmt", 255);
        new w(60, "rate", 255);
        new w(63, "rand", 0);
        new w(64, "match", 3);
        new w(65, "date", 3);
        new w(66, "time", 3);
        new w(67, "day", 1);
        new w(68, "month", 1);
        new w(69, "year", 1);
        new w(70, "weekday", 2);
        new w(71, "hour", 1);
        new w(72, "minute", 1);
        new w(73, "second", 1);
        new w(74, "now", 0);
        new w(75, "areas", 255);
        new w(76, "rows", 1);
        new w(77, "columns", 255);
        new w(78, "offset", 255);
        new w(82, "search", 255);
        new w(83, "transpose", 255);
        new w(84, "error", 1);
        new w(86, "type", 1);
        new w(97, "atan2", 1);
        new w(98, "asin", 1);
        new w(99, "acos", 1);
        new w(100, "choose", 255);
        new w(R.styleable.AppCompatTheme_textAppearanceListItem, "hlookup", 255);
        new w(R.styleable.AppCompatTheme_textAppearanceListItemSecondary, "vlookup", 255);
        new w(R.styleable.AppCompatTheme_textAppearanceSearchResultSubtitle, "isref", 1);
        new w(R.styleable.AppCompatTheme_textColorSearchUrl, "log", 255);
        new w(R.styleable.AppCompatTheme_toolbarStyle, "char", 1);
        new w(R.styleable.AppCompatTheme_tooltipForegroundColor, "lower", 1);
        new w(R.styleable.AppCompatTheme_tooltipFrameBackground, "upper", 1);
        new w(R.styleable.AppCompatTheme_viewInflaterClass, "proper", 1);
        new w(R.styleable.AppCompatTheme_windowActionBar, "left", 255);
        new w(R.styleable.AppCompatTheme_windowActionBarOverlay, "right", 255);
        new w(R.styleable.AppCompatTheme_windowActionModeOverlay, "exact", 2);
        new w(R.styleable.AppCompatTheme_windowFixedHeightMajor, "trim", 1);
        new w(R.styleable.AppCompatTheme_windowFixedHeightMinor, "replace", 4);
        new w(R.styleable.AppCompatTheme_windowFixedWidthMajor, "substitute", 255);
        new w(R.styleable.AppCompatTheme_windowFixedWidthMinor, "code", 1);
        new w(R.styleable.AppCompatTheme_windowNoTitle, "find", 255);
        new w(125, "cell", 2);
        new w(126, "iserr", 1);
        new w(127, "istext", 1);
        new w(128, "isnumber", 1);
        new w(129, "isblank", 1);
        new w(130, "t", 1);
        new w(131, "n", 1);
        new w(140, "datevalue", 1);
        new w(141, "timevalue", 1);
        new w(142, "sln", 3);
        new w(143, "syd", 3);
        new w(144, "ddb", 255);
        new w(148, "indirect", 255);
        new w(162, "clean", 1);
        new w(163, "mdeterm", 255);
        new w(164, "minverse", 255);
        new w(165, "mmult", 255);
        new w(167, "ipmt", 255);
        new w(168, "ppmt", 255);
        new w(169, "counta", 255);
        new w(183, "product", 255);
        new w(184, "fact", 1);
        new w(189, "dproduct", 3);
        new w(190, "isnontext", 1);
        new w(193, "stdevp", 255);
        new w(194, "varp", 255);
        new w(195, "dstdevp", 255);
        new w(196, "dvarp", 255);
        new w(197, "trunc", 255);
        new w(198, "islogical", 1);
        new w(199, "dcounta", 255);
        new w(205, "findb", 255);
        new w(206, "searchb", 3);
        new w(207, "replaceb", 4);
        new w(208, "leftb", 255);
        new w(209, "rightb", 255);
        new w(210, "midb", 3);
        new w(211, "lenb", 1);
        new w(212, "roundup", 2);
        new w(213, "rounddown", 2);
        new w(216, "rank", 255);
        new w(219, "address", 255);
        new w(220, "days360", 255);
        new w(221, "today", 0);
        new w(222, "vdb", 255);
        new w(227, "median", 255);
        g = new w(228, "sumproduct", 255);
        new w(229, "sinh", 1);
        new w(230, "cosh", 1);
        new w(231, "tanh", 1);
        new w(232, "asinh", 1);
        new w(233, "acosh", 1);
        new w(234, "atanh", 1);
        new w(244, "info", 1);
        new w(269, "avedev", 255);
        new w(270, "betadist", 255);
        new w(271, "gammaln", 1);
        new w(272, "betainv", 255);
        new w(273, "binomdist", 4);
        new w(274, "chidist", 2);
        new w(275, "chiinv", 2);
        new w(276, "combin", 2);
        new w(277, "confidence", 3);
        new w(278, "critbinom", 3);
        new w(279, "even", 1);
        new w(280, "expondist", 3);
        new w(281, "fdist", 3);
        new w(282, "finv", 3);
        new w(283, "fisher", 1);
        new w(284, "fisherinv", 1);
        new w(285, "floor", 2);
        new w(286, "gammadist", 4);
        new w(287, "gammainv", 3);
        new w(288, "ceiling", 2);
        new w(289, "hypgeomdist", 4);
        new w(290, "lognormdist", 3);
        new w(291, "loginv", 3);
        new w(292, "negbinomdist", 3);
        new w(293, "normdist", 4);
        new w(294, "normsdist", 1);
        new w(295, "norminv", 3);
        new w(296, "normsinv", 1);
        new w(297, "standardize", 3);
        new w(298, "odd", 1);
        new w(299, "permut", 2);
        new w(300, "poisson", 3);
        new w(301, "tdist", 3);
        new w(302, "weibull", 4);
        new w(303, "sumxmy2", 255);
        new w(304, "sumx2my2", 255);
        new w(305, "sumx2py2", 255);
        new w(306, "chitest", 255);
        new w(307, "correl", 255);
        new w(308, "covar", 255);
        new w(309, "forecast", 255);
        new w(310, "ftest", 255);
        new w(311, "intercept", 255);
        new w(312, "pearson", 255);
        new w(313, "rsq", 255);
        new w(314, "steyx", 255);
        new w(315, "slope", 2);
        new w(316, "ttest", 255);
        new w(317, "prob", 255);
        new w(318, "devsq", 255);
        new w(319, "geomean", 255);
        new w(320, "harmean", 255);
        new w(321, "sumsq", 255);
        new w(322, "kurt", 255);
        new w(323, "skew", 255);
        new w(324, "ztest", 255);
        new w(325, "large", 255);
        new w(326, "small", 255);
        new w(327, "quartile", 255);
        new w(328, "percentile", 255);
        new w(329, "percentrank", 255);
        new w(330, "mode", 255);
        new w(331, "trimmean", 255);
        new w(332, "tinv", 2);
        new w(336, "concatenate", 255);
        new w(337, "power", 2);
        new w(342, "radians", 1);
        new w(343, "degrees", 1);
        new w(344, "subtotal", 255);
        new w(345, "sumif", 255);
        new w(346, "countif", 2);
        new w(347, "countblank", 1);
        new w(359, "hyperlink", 2);
        new w(361, "averagea", 255);
        new w(362, "maxa", 255);
        new w(363, "mina", 255);
        new w(364, "stdevpa", 255);
        new w(365, "varpa", 255);
        new w(366, "stdeva", 255);
        new w(367, "vara", 255);
        h = new w(65534, "if", 255);
        i = new w(65535, BuildConfig.FLAVOR, 0);
    }

    private w(int i2, String str, int i3) {
        this.f11828a = i2;
        this.f11829b = str;
        this.f11830c = i3;
        w[] wVarArr = f11825d;
        w[] wVarArr2 = new w[wVarArr.length + 1];
        System.arraycopy(wVarArr, 0, wVarArr2, 0, wVarArr.length);
        wVarArr2[f11825d.length] = this;
        f11825d = wVarArr2;
    }

    public static w b(int i2) {
        w wVar;
        int i3 = 0;
        while (true) {
            w[] wVarArr = f11825d;
            if (i3 >= wVarArr.length) {
                wVar = null;
                break;
            }
            if (wVarArr[i3].f11828a == i2) {
                wVar = wVarArr[i3];
                break;
            }
            i3++;
        }
        return wVar != null ? wVar : i;
    }

    public static w c(String str, jxl.j jVar) {
        w wVarA = jVar.g().a(str);
        return wVarA != null ? wVarA : i;
    }

    static w[] d() {
        return f11825d;
    }

    int a() {
        return this.f11828a;
    }

    String e(jxl.j jVar) {
        return jVar.g().b(this);
    }

    int f() {
        return this.f11830c;
    }

    String g() {
        return this.f11829b;
    }

    public int hashCode() {
        return this.f11828a;
    }
}
