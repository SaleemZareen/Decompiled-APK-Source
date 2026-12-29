package b.c.a.a.d;

import b.c.a.a.i.j;
import com.github.mikephil.charting.data.Entry;
import java.text.DecimalFormat;

/* JADX INFO: compiled from: DefaultValueFormatter.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected DecimalFormat f2202a;

    public b(int i) {
        b(i);
    }

    @Override // b.c.a.a.d.d
    public String a(float f2, Entry entry, int i, j jVar) {
        return this.f2202a.format(f2);
    }

    public void b(int i) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 == 0) {
                stringBuffer.append(".");
            }
            stringBuffer.append("0");
        }
        this.f2202a = new DecimalFormat("###,###,###,##0" + stringBuffer.toString());
    }
}
