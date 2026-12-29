package jxl.biff.formula;

/* JADX INFO: compiled from: NumberValue.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class l0 extends n0 {
    protected l0() {
    }

    @Override // jxl.biff.formula.r0
    public void c(StringBuffer stringBuffer) {
        stringBuffer.append(Double.toString(j()));
    }

    public abstract double j();
}
