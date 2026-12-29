package jxl.write.biff;

import me.zhanghai.android.materialprogressbar.R;

/* JADX INFO: compiled from: WriteAccessRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class u2 extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f12157c;

    public u2(String str) {
        super(jxl.biff.i0.D);
        this.f12157c = new byte[R.styleable.AppCompatTheme_tooltipForegroundColor];
        if (str == null) {
            str = "Java Excel API v" + jxl.i.b();
        }
        jxl.biff.h0.a(str, this.f12157c, 0);
        int length = str.length();
        while (true) {
            byte[] bArr = this.f12157c;
            if (length >= bArr.length) {
                return;
            }
            bArr[length] = 32;
            length++;
        }
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        return this.f12157c;
    }
}
