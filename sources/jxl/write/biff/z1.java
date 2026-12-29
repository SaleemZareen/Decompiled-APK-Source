package jxl.write.biff;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: SharedStrings.java */
/* JADX INFO: loaded from: classes2.dex */
class z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashMap f12188a = new HashMap(100);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList f12189b = new ArrayList(100);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f12190c = 0;

    private t1 a(String str, int i, d0 d0Var) throws IOException {
        t1 t1Var = null;
        while (i != 0) {
            t1Var = new t1();
            i = (i == str.length() || str.length() == 0) ? t1Var.C(str, true) : t1Var.C(str.substring(str.length() - i), false);
            if (i != 0) {
                d0Var.e(t1Var);
                t1Var = new t1();
            }
        }
        return t1Var;
    }

    public String b(int i) {
        return (String) this.f12189b.get(i);
    }

    public int c(String str) {
        Integer num = (Integer) this.f12188a.get(str);
        if (num == null) {
            num = new Integer(this.f12188a.size());
            this.f12188a.put(str, num);
            this.f12189b.add(str);
        }
        this.f12190c++;
        return num.intValue();
    }

    public void d(d0 d0Var) throws IOException {
        u1 u1Var = new u1(this.f12190c, this.f12189b.size());
        a0 a0Var = new a0(this.f12189b.size());
        int iC = a0Var.C();
        Iterator it = this.f12189b.iterator();
        int i = 0;
        String str = null;
        int i2 = 0;
        while (it.hasNext() && i == 0) {
            str = (String) it.next();
            int iB = u1Var.B() + 4;
            int iA = u1Var.A(str);
            if (i2 % iC == 0) {
                a0Var.A(d0Var.c(), iB);
            }
            i2++;
            i = iA;
        }
        d0Var.e(u1Var);
        if (i != 0 || it.hasNext()) {
            t1 t1VarA = a(str, i, d0Var);
            while (it.hasNext()) {
                String str2 = (String) it.next();
                int iB2 = t1VarA.B() + 4;
                int iA2 = t1VarA.A(str2);
                if (i2 % iC == 0) {
                    a0Var.A(d0Var.c(), iB2);
                }
                i2++;
                if (iA2 != 0) {
                    d0Var.e(t1VarA);
                    t1VarA = a(str2, iA2, d0Var);
                }
            }
            d0Var.e(t1VarA);
        }
        d0Var.e(a0Var);
    }
}
