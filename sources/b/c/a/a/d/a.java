package b.c.a.a.d;

import java.text.DecimalFormat;

/* JADX INFO: compiled from: DefaultAxisValueFormatter.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected DecimalFormat f2200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f2201b;

    public a(int i) {
        this.f2201b = 0;
        this.f2201b = i;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 == 0) {
                stringBuffer.append(".");
            }
            stringBuffer.append("0");
        }
        this.f2200a = new DecimalFormat("###,###,###,##0" + stringBuffer.toString());
    }

    @Override // b.c.a.a.d.c
    public String a(float f2, b.c.a.a.c.a aVar) {
        return this.f2200a.format(f2);
    }

    public int b() {
        return this.f2201b;
    }
}
