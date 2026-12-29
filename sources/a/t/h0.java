package a.t;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: compiled from: ViewUtilsApi29.java */
/* JADX INFO: loaded from: classes.dex */
class h0 extends g0 {
    h0() {
    }

    @Override // a.t.d0, a.t.i0
    public float c(View view) {
        return view.getTransitionAlpha();
    }

    @Override // a.t.f0, a.t.i0
    public void e(View view, int i, int i2, int i3, int i4) {
        view.setLeftTopRightBottom(i, i2, i3, i4);
    }

    @Override // a.t.d0, a.t.i0
    public void f(View view, float f2) {
        view.setTransitionAlpha(f2);
    }

    @Override // a.t.g0, a.t.i0
    public void g(View view, int i) {
        view.setTransitionVisibility(i);
    }

    @Override // a.t.e0, a.t.i0
    public void h(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // a.t.e0, a.t.i0
    public void i(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
