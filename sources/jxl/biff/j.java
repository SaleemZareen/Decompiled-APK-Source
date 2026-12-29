package jxl.biff;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: ConditionalFormat.java */
/* JADX INFO: loaded from: classes2.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private k f11860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList f11861b;

    public void a(jxl.write.biff.d0 d0Var) throws IOException {
        d0Var.e(this.f11860a);
        Iterator it = this.f11861b.iterator();
        while (it.hasNext()) {
            d0Var.e((l) it.next());
        }
    }
}
