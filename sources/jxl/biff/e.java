package jxl.biff;

/* JADX INFO: compiled from: BuiltInName.java */
/* JADX INFO: loaded from: classes2.dex */
public class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static e[] f11759b = new e[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f11760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f11761d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f11762a;

    static {
        new e("Consolidate_Area", 0);
        new e("Auto_Open", 1);
        new e("Auto_Open", 2);
        new e("Extract", 3);
        new e("Database", 4);
        new e("Criteria", 5);
        f11760c = new e("Print_Area", 6);
        f11761d = new e("Print_Titles", 7);
        new e("Recorder", 8);
        new e("Data_Form", 9);
        new e("Auto_Activate", 10);
        new e("Auto_Deactivate", 11);
        new e("Sheet_Title", 11);
        new e("_FilterDatabase", 13);
    }

    private e(String str, int i) {
        this.f11762a = i;
        e[] eVarArr = f11759b;
        e[] eVarArr2 = new e[eVarArr.length + 1];
        f11759b = eVarArr2;
        System.arraycopy(eVarArr, 0, eVarArr2, 0, eVarArr.length);
        f11759b[eVarArr.length] = this;
    }

    public int a() {
        return this.f11762a;
    }
}
