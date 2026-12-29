package jxl.biff;

import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: HeaderFooter.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f11634a = a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f11635b = a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f11636c = a();

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: compiled from: HeaderFooter.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private StringBuffer f11637a = new StringBuffer();

        protected a() {
        }

        protected boolean a() {
            StringBuffer stringBuffer = this.f11637a;
            return stringBuffer == null || stringBuffer.length() == 0;
        }

        protected String b() {
            StringBuffer stringBuffer = this.f11637a;
            return stringBuffer != null ? stringBuffer.toString() : BuildConfig.FLAVOR;
        }
    }

    static {
        jxl.common.b.a(b0.class);
    }

    protected b0() {
    }

    protected abstract a a();

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        if (!this.f11634a.a()) {
            stringBuffer.append("&L");
            stringBuffer.append(this.f11634a.b());
        }
        if (!this.f11636c.a()) {
            stringBuffer.append("&C");
            stringBuffer.append(this.f11636c.b());
        }
        if (!this.f11635b.a()) {
            stringBuffer.append("&R");
            stringBuffer.append(this.f11635b.b());
        }
        return stringBuffer.toString();
    }
}
