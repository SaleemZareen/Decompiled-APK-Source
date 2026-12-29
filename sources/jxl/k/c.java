package jxl.k;

/* JADX INFO: compiled from: BorderLineStyle.java */
/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static c[] f11953c = new c[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f11954d = new c(0, "none");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f11955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f11956b;

    static {
        new c(1, "thin");
        new c(2, "medium");
        new c(3, "dashed");
        new c(4, "dotted");
        new c(5, "thick");
        new c(6, "double");
        new c(7, "hair");
        new c(8, "medium dashed");
        new c(9, "dash dot");
        new c(10, "medium dash dot");
        new c(11, "Dash dot dot");
        new c(12, "Medium dash dot dot");
        new c(13, "Slanted dash dot");
    }

    protected c(int i, String str) {
        this.f11955a = i;
        this.f11956b = str;
        c[] cVarArr = f11953c;
        c[] cVarArr2 = new c[cVarArr.length + 1];
        f11953c = cVarArr2;
        System.arraycopy(cVarArr, 0, cVarArr2, 0, cVarArr.length);
        f11953c[cVarArr.length] = this;
    }

    public String a() {
        return this.f11956b;
    }

    public int b() {
        return this.f11955a;
    }
}
