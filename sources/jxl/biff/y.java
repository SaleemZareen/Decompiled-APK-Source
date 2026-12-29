package jxl.biff;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: Fonts.java */
/* JADX INFO: loaded from: classes2.dex */
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList f11918a = new ArrayList();

    public void a(x xVar) {
        if (xVar.a()) {
            return;
        }
        int size = this.f11918a.size();
        if (size >= 4) {
            size++;
        }
        xVar.g(size);
        this.f11918a.add(xVar);
    }

    public x b(int i) {
        if (i > 4) {
            i--;
        }
        return (x) this.f11918a.get(i);
    }

    c0 c() {
        c0 c0Var = new c0(this.f11918a.size() + 1);
        ArrayList<x> arrayList = new ArrayList();
        for (int i = 0; i < 4; i++) {
            x xVar = (x) this.f11918a.get(i);
            arrayList.add(xVar);
            c0Var.b(xVar.A(), xVar.A());
        }
        int i2 = 0;
        for (int i3 = 4; i3 < this.f11918a.size(); i3++) {
            x xVar2 = (x) this.f11918a.get(i3);
            Iterator it = arrayList.iterator();
            boolean z = false;
            while (it.hasNext() && !z) {
                x xVar3 = (x) it.next();
                if (xVar2.equals(xVar3)) {
                    c0Var.b(xVar2.A(), c0Var.a(xVar3.A()));
                    i2++;
                    z = true;
                }
            }
            if (!z) {
                arrayList.add(xVar2);
                int iA = xVar2.A() - i2;
                jxl.common.a.a(iA > 4);
                c0Var.b(xVar2.A(), iA);
            }
        }
        for (x xVar4 : arrayList) {
            xVar4.g(c0Var.a(xVar4.A()));
        }
        this.f11918a = arrayList;
        return c0Var;
    }

    public void d(jxl.write.biff.d0 d0Var) throws IOException {
        Iterator it = this.f11918a.iterator();
        while (it.hasNext()) {
            d0Var.e((x) it.next());
        }
    }
}
