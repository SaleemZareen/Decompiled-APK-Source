package jxl.biff.formula;

import java.util.Stack;

/* JADX INFO: compiled from: Operator.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class o0 extends r0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private r0[] f11809e = new r0[0];

    protected void j(r0 r0Var) {
        r0Var.f(this);
        r0[] r0VarArr = this.f11809e;
        r0[] r0VarArr2 = new r0[r0VarArr.length + 1];
        System.arraycopy(r0VarArr, 0, r0VarArr2, 0, r0VarArr.length);
        r0VarArr2[this.f11809e.length] = r0Var;
        this.f11809e = r0VarArr2;
    }

    public abstract void k(Stack stack);

    protected r0[] l() {
        return this.f11809e;
    }

    abstract int m();

    protected void n() {
        int i = 0;
        while (true) {
            r0[] r0VarArr = this.f11809e;
            if (i >= r0VarArr.length) {
                return;
            }
            r0VarArr[i].e();
            i++;
        }
    }
}
