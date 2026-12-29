package jxl.biff;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: DataValidation.java */
/* JADX INFO: loaded from: classes2.dex */
public class q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static jxl.common.b f11896e = jxl.common.b.a(q.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private r f11897a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11899c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList f11898b = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f11900d = false;

    public q(int i, jxl.biff.formula.t tVar, j0 j0Var, jxl.j jVar) {
        this.f11899c = i;
    }

    public void a(s sVar) {
        this.f11898b.add(sVar);
        sVar.G(this);
        if (this.f11900d) {
            jxl.common.a.a(this.f11897a != null);
            this.f11897a.A();
        }
    }

    public void b(int i, int i2) {
        Iterator it = this.f11898b.iterator();
        while (it.hasNext()) {
            s sVar = (s) it.next();
            if (sVar.B() == i && sVar.D() == i && sVar.C() == i2 && sVar.E() == i2) {
                it.remove();
                this.f11897a.B();
                return;
            }
        }
    }

    public void c(jxl.write.biff.d0 d0Var) throws IOException {
        if (this.f11898b.size() > 65533) {
            f11896e.e("Maximum number of data validations exceeded - truncating...");
            ArrayList arrayList = new ArrayList(this.f11898b.subList(0, 65532));
            this.f11898b = arrayList;
            jxl.common.a.a(arrayList.size() <= 65533);
        }
        if (this.f11897a == null) {
            this.f11897a = new r(new p(this.f11899c, this.f11898b.size()));
        }
        if (this.f11897a.C()) {
            d0Var.e(this.f11897a);
            Iterator it = this.f11898b.iterator();
            while (it.hasNext()) {
                d0Var.e((s) it.next());
            }
        }
    }
}
