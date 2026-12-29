package jxl.biff;

import me.zhanghai.android.materialprogressbar.R;

/* JADX INFO: compiled from: BaseCompoundFile.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final byte[] f11638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f11639b;

    /* JADX INFO: compiled from: BaseCompoundFile.java */
    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f11640a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f11641b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f11642c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f11643d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f11644e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f11645f;
        public int g;
        public byte[] h = new byte[128];

        public a(c cVar, String str) {
            jxl.common.a.a(str.length() < 32);
            d0.f((str.length() + 1) * 2, this.h, 64);
            for (int i = 0; i < str.length(); i++) {
                this.h[i * 2] = (byte) str.charAt(i);
            }
        }

        public void a(int i) {
            this.g = i;
            d0.a(i, this.h, 76);
        }

        public void b(int i) {
            int i2 = i == 0 ? 0 : 1;
            this.f11642c = i2;
            this.h[67] = (byte) i2;
        }

        public void c(int i) {
            this.f11645f = i;
            d0.a(i, this.h, 72);
        }

        public void d(int i) {
            this.f11644e = i;
            d0.a(i, this.h, 68);
        }

        public void e(int i) {
            this.f11643d = i;
            d0.a(i, this.h, R.styleable.AppCompatTheme_windowFixedWidthMajor);
        }

        public void f(int i) {
            d0.a(i, this.h, R.styleable.AppCompatTheme_windowActionBarOverlay);
        }

        public void g(int i) {
            this.f11641b = i;
            this.h[66] = (byte) i;
        }
    }

    static {
        jxl.common.b.a(c.class);
        f11638a = new byte[]{-48, -49, 17, -32, -95, -79, 26, -31};
        f11639b = new String[]{"Root Entry", "Workbook", "\u0005SummaryInformation", "\u0005DocumentSummaryInformation"};
    }

    protected c() {
    }
}
