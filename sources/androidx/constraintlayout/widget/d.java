package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import me.zhanghai.android.materialprogressbar.R;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: ConstraintSet.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f1371d = {0, 4, 8};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static SparseIntArray f1372e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashMap<String, androidx.constraintlayout.widget.a> f1373a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f1374b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HashMap<Integer, a> f1375c = new HashMap<>();

    /* JADX INFO: compiled from: ConstraintSet.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1376a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C0054d f1377b = new C0054d();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final c f1378c = new c();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final b f1379d = new b();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final e f1380e = new e();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public HashMap<String, androidx.constraintlayout.widget.a> f1381f = new HashMap<>();

        /* JADX INFO: Access modifiers changed from: private */
        public void f(int i, ConstraintLayout.b bVar) {
            this.f1376a = i;
            b bVar2 = this.f1379d;
            bVar2.h = bVar.f1340d;
            bVar2.i = bVar.f1341e;
            bVar2.j = bVar.f1342f;
            bVar2.k = bVar.g;
            bVar2.l = bVar.h;
            bVar2.m = bVar.i;
            bVar2.n = bVar.j;
            bVar2.o = bVar.k;
            bVar2.p = bVar.l;
            bVar2.q = bVar.p;
            bVar2.r = bVar.q;
            bVar2.s = bVar.r;
            bVar2.t = bVar.s;
            bVar2.u = bVar.z;
            bVar2.v = bVar.A;
            bVar2.w = bVar.B;
            bVar2.x = bVar.m;
            bVar2.y = bVar.n;
            bVar2.z = bVar.o;
            bVar2.A = bVar.P;
            bVar2.B = bVar.Q;
            bVar2.C = bVar.R;
            bVar2.g = bVar.f1339c;
            bVar2.f1386e = bVar.f1337a;
            bVar2.f1387f = bVar.f1338b;
            b bVar3 = this.f1379d;
            bVar3.f1384c = ((ViewGroup.MarginLayoutParams) bVar).width;
            bVar3.f1385d = ((ViewGroup.MarginLayoutParams) bVar).height;
            bVar3.D = ((ViewGroup.MarginLayoutParams) bVar).leftMargin;
            bVar3.E = ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
            bVar3.F = ((ViewGroup.MarginLayoutParams) bVar).topMargin;
            bVar3.G = ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
            bVar3.P = bVar.E;
            bVar3.Q = bVar.D;
            bVar3.S = bVar.G;
            bVar3.R = bVar.F;
            bVar3.h0 = bVar.S;
            bVar3.i0 = bVar.T;
            bVar3.T = bVar.H;
            bVar3.U = bVar.I;
            bVar3.V = bVar.L;
            bVar3.W = bVar.M;
            bVar3.X = bVar.J;
            bVar3.Y = bVar.K;
            bVar3.Z = bVar.N;
            bVar3.a0 = bVar.O;
            bVar3.g0 = bVar.U;
            bVar3.K = bVar.u;
            bVar3.M = bVar.w;
            bVar3.J = bVar.t;
            bVar3.L = bVar.v;
            b bVar4 = this.f1379d;
            bVar4.O = bVar.x;
            bVar4.N = bVar.y;
            if (Build.VERSION.SDK_INT >= 17) {
                bVar4.H = bVar.getMarginEnd();
                this.f1379d.I = bVar.getMarginStart();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g(int i, androidx.constraintlayout.widget.e.a aVar) {
            f(i, aVar);
            this.f1377b.f1397d = aVar.o0;
            e eVar = this.f1380e;
            eVar.f1400b = aVar.r0;
            eVar.f1401c = aVar.s0;
            eVar.f1402d = aVar.t0;
            eVar.f1403e = aVar.u0;
            eVar.f1404f = aVar.v0;
            eVar.g = aVar.w0;
            eVar.h = aVar.x0;
            eVar.i = aVar.y0;
            eVar.j = aVar.z0;
            eVar.k = aVar.A0;
            eVar.m = aVar.q0;
            eVar.l = aVar.p0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void h(androidx.constraintlayout.widget.b bVar, int i, androidx.constraintlayout.widget.e.a aVar) {
            g(i, aVar);
            if (bVar instanceof Barrier) {
                b bVar2 = this.f1379d;
                bVar2.d0 = 1;
                Barrier barrier = (Barrier) bVar;
                bVar2.b0 = barrier.getType();
                this.f1379d.e0 = barrier.getReferencedIds();
                this.f1379d.c0 = barrier.getMargin();
            }
        }

        public void d(ConstraintLayout.b bVar) {
            b bVar2 = this.f1379d;
            bVar.f1340d = bVar2.h;
            bVar.f1341e = bVar2.i;
            bVar.f1342f = bVar2.j;
            bVar.g = bVar2.k;
            bVar.h = bVar2.l;
            bVar.i = bVar2.m;
            bVar.j = bVar2.n;
            bVar.k = bVar2.o;
            bVar.l = bVar2.p;
            bVar.p = bVar2.q;
            bVar.q = bVar2.r;
            bVar.r = bVar2.s;
            bVar.s = bVar2.t;
            ((ViewGroup.MarginLayoutParams) bVar).leftMargin = bVar2.D;
            ((ViewGroup.MarginLayoutParams) bVar).rightMargin = bVar2.E;
            ((ViewGroup.MarginLayoutParams) bVar).topMargin = bVar2.F;
            ((ViewGroup.MarginLayoutParams) bVar).bottomMargin = bVar2.G;
            bVar.x = bVar2.O;
            bVar.y = bVar2.N;
            bVar.u = bVar2.K;
            bVar.w = bVar2.M;
            bVar.z = bVar2.u;
            bVar.A = bVar2.v;
            bVar.m = bVar2.x;
            bVar.n = bVar2.y;
            b bVar3 = this.f1379d;
            bVar.o = bVar3.z;
            bVar.B = bVar3.w;
            bVar.P = bVar3.A;
            bVar.Q = bVar3.B;
            bVar.E = bVar3.P;
            bVar.D = bVar3.Q;
            bVar.G = bVar3.S;
            bVar.F = bVar3.R;
            bVar.S = bVar3.h0;
            bVar.T = bVar3.i0;
            bVar.H = bVar3.T;
            bVar.I = bVar3.U;
            bVar.L = bVar3.V;
            bVar.M = bVar3.W;
            bVar.J = bVar3.X;
            bVar.K = bVar3.Y;
            bVar.N = bVar3.Z;
            bVar.O = bVar3.a0;
            bVar.R = bVar3.C;
            bVar.f1339c = bVar3.g;
            bVar.f1337a = bVar3.f1386e;
            bVar.f1338b = bVar3.f1387f;
            ((ViewGroup.MarginLayoutParams) bVar).width = bVar3.f1384c;
            ((ViewGroup.MarginLayoutParams) bVar).height = bVar3.f1385d;
            String str = bVar3.g0;
            if (str != null) {
                bVar.U = str;
            }
            if (Build.VERSION.SDK_INT >= 17) {
                bVar.setMarginStart(this.f1379d.I);
                bVar.setMarginEnd(this.f1379d.H);
            }
            bVar.a();
        }

        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public a clone() {
            a aVar = new a();
            aVar.f1379d.a(this.f1379d);
            aVar.f1378c.a(this.f1378c);
            aVar.f1377b.a(this.f1377b);
            aVar.f1380e.a(this.f1380e);
            aVar.f1376a = this.f1376a;
            return aVar;
        }
    }

    /* JADX INFO: compiled from: ConstraintSet.java */
    public static class b {
        private static SparseIntArray k0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1384c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1385d;
        public int[] e0;
        public String f0;
        public String g0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f1382a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f1383b = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1386e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f1387f = -1;
        public float g = -1.0f;
        public int h = -1;
        public int i = -1;
        public int j = -1;
        public int k = -1;
        public int l = -1;
        public int m = -1;
        public int n = -1;
        public int o = -1;
        public int p = -1;
        public int q = -1;
        public int r = -1;
        public int s = -1;
        public int t = -1;
        public float u = 0.5f;
        public float v = 0.5f;
        public String w = null;
        public int x = -1;
        public int y = 0;
        public float z = 0.0f;
        public int A = -1;
        public int B = -1;
        public int C = -1;
        public int D = -1;
        public int E = -1;
        public int F = -1;
        public int G = -1;
        public int H = -1;
        public int I = -1;
        public int J = -1;
        public int K = -1;
        public int L = -1;
        public int M = -1;
        public int N = -1;
        public int O = -1;
        public float P = -1.0f;
        public float Q = -1.0f;
        public int R = 0;
        public int S = 0;
        public int T = 0;
        public int U = 0;
        public int V = -1;
        public int W = -1;
        public int X = -1;
        public int Y = -1;
        public float Z = 1.0f;
        public float a0 = 1.0f;
        public int b0 = -1;
        public int c0 = 0;
        public int d0 = -1;
        public boolean h0 = false;
        public boolean i0 = false;
        public boolean j0 = true;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            k0 = sparseIntArray;
            sparseIntArray.append(i.c3, 24);
            k0.append(i.d3, 25);
            k0.append(i.f3, 28);
            k0.append(i.g3, 29);
            k0.append(i.l3, 35);
            k0.append(i.k3, 34);
            k0.append(i.N2, 4);
            k0.append(i.M2, 3);
            k0.append(i.K2, 1);
            k0.append(i.q3, 6);
            k0.append(i.r3, 7);
            k0.append(i.U2, 17);
            k0.append(i.V2, 18);
            k0.append(i.W2, 19);
            k0.append(i.v2, 26);
            k0.append(i.h3, 31);
            k0.append(i.i3, 32);
            k0.append(i.T2, 10);
            k0.append(i.S2, 9);
            k0.append(i.u3, 13);
            k0.append(i.x3, 16);
            k0.append(i.v3, 14);
            k0.append(i.s3, 11);
            k0.append(i.w3, 15);
            k0.append(i.t3, 12);
            k0.append(i.o3, 38);
            k0.append(i.a3, 37);
            k0.append(i.Z2, 39);
            k0.append(i.n3, 40);
            k0.append(i.Y2, 20);
            k0.append(i.m3, 36);
            k0.append(i.R2, 5);
            k0.append(i.b3, 76);
            k0.append(i.j3, 76);
            k0.append(i.e3, 76);
            k0.append(i.L2, 76);
            k0.append(i.J2, 76);
            k0.append(i.y2, 23);
            k0.append(i.A2, 27);
            k0.append(i.C2, 30);
            k0.append(i.D2, 8);
            k0.append(i.z2, 33);
            k0.append(i.B2, 2);
            k0.append(i.w2, 22);
            k0.append(i.x2, 21);
            k0.append(i.O2, 61);
            k0.append(i.Q2, 62);
            k0.append(i.P2, 63);
            k0.append(i.p3, 69);
            k0.append(i.X2, 70);
            k0.append(i.H2, 71);
            k0.append(i.F2, 72);
            k0.append(i.G2, 73);
            k0.append(i.I2, 74);
            k0.append(i.E2, 75);
        }

        public void a(b bVar) {
            this.f1382a = bVar.f1382a;
            this.f1384c = bVar.f1384c;
            this.f1383b = bVar.f1383b;
            this.f1385d = bVar.f1385d;
            this.f1386e = bVar.f1386e;
            this.f1387f = bVar.f1387f;
            this.g = bVar.g;
            this.h = bVar.h;
            this.i = bVar.i;
            this.j = bVar.j;
            this.k = bVar.k;
            this.l = bVar.l;
            this.m = bVar.m;
            this.n = bVar.n;
            this.o = bVar.o;
            this.p = bVar.p;
            this.q = bVar.q;
            this.r = bVar.r;
            this.s = bVar.s;
            this.t = bVar.t;
            this.u = bVar.u;
            this.v = bVar.v;
            this.w = bVar.w;
            this.x = bVar.x;
            this.y = bVar.y;
            this.z = bVar.z;
            this.A = bVar.A;
            this.B = bVar.B;
            this.C = bVar.C;
            this.D = bVar.D;
            this.E = bVar.E;
            this.F = bVar.F;
            this.G = bVar.G;
            this.H = bVar.H;
            this.I = bVar.I;
            this.J = bVar.J;
            this.K = bVar.K;
            this.L = bVar.L;
            this.M = bVar.M;
            this.N = bVar.N;
            this.O = bVar.O;
            this.P = bVar.P;
            this.Q = bVar.Q;
            this.R = bVar.R;
            this.S = bVar.S;
            this.T = bVar.T;
            this.U = bVar.U;
            this.V = bVar.V;
            this.W = bVar.W;
            this.X = bVar.X;
            this.Y = bVar.Y;
            this.Z = bVar.Z;
            this.a0 = bVar.a0;
            this.b0 = bVar.b0;
            this.c0 = bVar.c0;
            this.d0 = bVar.d0;
            this.g0 = bVar.g0;
            int[] iArr = bVar.e0;
            if (iArr != null) {
                this.e0 = Arrays.copyOf(iArr, iArr.length);
            } else {
                this.e0 = null;
            }
            this.f0 = bVar.f0;
            this.h0 = bVar.h0;
            this.i0 = bVar.i0;
            this.j0 = bVar.j0;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.u2);
            this.f1383b = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                int i2 = k0.get(index);
                if (i2 == 80) {
                    this.h0 = typedArrayObtainStyledAttributes.getBoolean(index, this.h0);
                } else if (i2 != 81) {
                    switch (i2) {
                        case 1:
                            this.p = d.o(typedArrayObtainStyledAttributes, index, this.p);
                            break;
                        case 2:
                            this.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.G);
                            break;
                        case 3:
                            this.o = d.o(typedArrayObtainStyledAttributes, index, this.o);
                            break;
                        case 4:
                            this.n = d.o(typedArrayObtainStyledAttributes, index, this.n);
                            break;
                        case 5:
                            this.w = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 6:
                            this.A = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.A);
                            break;
                        case 7:
                            this.B = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.B);
                            break;
                        case 8:
                            if (Build.VERSION.SDK_INT >= 17) {
                                this.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.H);
                            }
                            break;
                        case 9:
                            this.t = d.o(typedArrayObtainStyledAttributes, index, this.t);
                            break;
                        case 10:
                            this.s = d.o(typedArrayObtainStyledAttributes, index, this.s);
                            break;
                        case 11:
                            this.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.M);
                            break;
                        case 12:
                            this.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.N);
                            break;
                        case 13:
                            this.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.J);
                            break;
                        case 14:
                            this.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.L);
                            break;
                        case 15:
                            this.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.O);
                            break;
                        case 16:
                            this.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.K);
                            break;
                        case 17:
                            this.f1386e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1386e);
                            break;
                        case 18:
                            this.f1387f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1387f);
                            break;
                        case 19:
                            this.g = typedArrayObtainStyledAttributes.getFloat(index, this.g);
                            break;
                        case 20:
                            this.u = typedArrayObtainStyledAttributes.getFloat(index, this.u);
                            break;
                        case 21:
                            this.f1385d = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f1385d);
                            break;
                        case 22:
                            this.f1384c = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f1384c);
                            break;
                        case 23:
                            this.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.D);
                            break;
                        case 24:
                            this.h = d.o(typedArrayObtainStyledAttributes, index, this.h);
                            break;
                        case 25:
                            this.i = d.o(typedArrayObtainStyledAttributes, index, this.i);
                            break;
                        case 26:
                            this.C = typedArrayObtainStyledAttributes.getInt(index, this.C);
                            break;
                        case 27:
                            this.E = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.E);
                            break;
                        case 28:
                            this.j = d.o(typedArrayObtainStyledAttributes, index, this.j);
                            break;
                        case 29:
                            this.k = d.o(typedArrayObtainStyledAttributes, index, this.k);
                            break;
                        case R.styleable.AppCompatTheme_actionOverflowButtonStyle /* 30 */:
                            if (Build.VERSION.SDK_INT >= 17) {
                                this.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.I);
                            }
                            break;
                        case R.styleable.AppCompatTheme_actionOverflowMenuStyle /* 31 */:
                            this.q = d.o(typedArrayObtainStyledAttributes, index, this.q);
                            break;
                        case R.styleable.AppCompatTheme_activityChooserViewStyle /* 32 */:
                            this.r = d.o(typedArrayObtainStyledAttributes, index, this.r);
                            break;
                        case R.styleable.AppCompatTheme_alertDialogButtonGroupStyle /* 33 */:
                            this.F = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.F);
                            break;
                        case R.styleable.AppCompatTheme_alertDialogCenterButtons /* 34 */:
                            this.m = d.o(typedArrayObtainStyledAttributes, index, this.m);
                            break;
                        case R.styleable.AppCompatTheme_alertDialogStyle /* 35 */:
                            this.l = d.o(typedArrayObtainStyledAttributes, index, this.l);
                            break;
                        case R.styleable.AppCompatTheme_alertDialogTheme /* 36 */:
                            this.v = typedArrayObtainStyledAttributes.getFloat(index, this.v);
                            break;
                        case R.styleable.AppCompatTheme_autoCompleteTextViewStyle /* 37 */:
                            this.Q = typedArrayObtainStyledAttributes.getFloat(index, this.Q);
                            break;
                        case R.styleable.AppCompatTheme_borderlessButtonStyle /* 38 */:
                            this.P = typedArrayObtainStyledAttributes.getFloat(index, this.P);
                            break;
                        case R.styleable.AppCompatTheme_buttonBarButtonStyle /* 39 */:
                            this.R = typedArrayObtainStyledAttributes.getInt(index, this.R);
                            break;
                        case R.styleable.AppCompatTheme_buttonBarNegativeButtonStyle /* 40 */:
                            this.S = typedArrayObtainStyledAttributes.getInt(index, this.S);
                            break;
                        default:
                            switch (i2) {
                                case R.styleable.AppCompatTheme_colorError /* 54 */:
                                    this.T = typedArrayObtainStyledAttributes.getInt(index, this.T);
                                    break;
                                case R.styleable.AppCompatTheme_colorPrimary /* 55 */:
                                    this.U = typedArrayObtainStyledAttributes.getInt(index, this.U);
                                    break;
                                case R.styleable.AppCompatTheme_colorPrimaryDark /* 56 */:
                                    this.V = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.V);
                                    break;
                                case R.styleable.AppCompatTheme_colorSwitchThumbNormal /* 57 */:
                                    this.W = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.W);
                                    break;
                                case R.styleable.AppCompatTheme_controlBackground /* 58 */:
                                    this.X = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.X);
                                    break;
                                case R.styleable.AppCompatTheme_dialogCornerRadius /* 59 */:
                                    this.Y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.Y);
                                    break;
                                default:
                                    switch (i2) {
                                        case R.styleable.AppCompatTheme_dialogTheme /* 61 */:
                                            this.x = d.o(typedArrayObtainStyledAttributes, index, this.x);
                                            break;
                                        case R.styleable.AppCompatTheme_dividerHorizontal /* 62 */:
                                            this.y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.y);
                                            break;
                                        case R.styleable.AppCompatTheme_dividerVertical /* 63 */:
                                            this.z = typedArrayObtainStyledAttributes.getFloat(index, this.z);
                                            break;
                                        default:
                                            switch (i2) {
                                                case R.styleable.AppCompatTheme_homeAsUpIndicator /* 69 */:
                                                    this.Z = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                                    break;
                                                case R.styleable.AppCompatTheme_imageButtonStyle /* 70 */:
                                                    this.a0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                                    break;
                                                case R.styleable.AppCompatTheme_listChoiceBackgroundIndicator /* 71 */:
                                                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                                    break;
                                                case R.styleable.AppCompatTheme_listChoiceIndicatorMultipleAnimated /* 72 */:
                                                    this.b0 = typedArrayObtainStyledAttributes.getInt(index, this.b0);
                                                    break;
                                                case R.styleable.AppCompatTheme_listChoiceIndicatorSingleAnimated /* 73 */:
                                                    this.c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.c0);
                                                    break;
                                                case R.styleable.AppCompatTheme_listDividerAlertDialog /* 74 */:
                                                    this.f0 = typedArrayObtainStyledAttributes.getString(index);
                                                    break;
                                                case R.styleable.AppCompatTheme_listMenuViewStyle /* 75 */:
                                                    this.j0 = typedArrayObtainStyledAttributes.getBoolean(index, this.j0);
                                                    break;
                                                case R.styleable.AppCompatTheme_listPopupWindowStyle /* 76 */:
                                                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + k0.get(index));
                                                    break;
                                                case R.styleable.AppCompatTheme_listPreferredItemHeight /* 77 */:
                                                    this.g0 = typedArrayObtainStyledAttributes.getString(index);
                                                    break;
                                                default:
                                                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + k0.get(index));
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                } else {
                    this.i0 = typedArrayObtainStyledAttributes.getBoolean(index, this.i0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: compiled from: ConstraintSet.java */
    public static class c {
        private static SparseIntArray h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f1388a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1389b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f1390c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1391d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1392e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f1393f = Float.NaN;
        public float g = Float.NaN;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            h = sparseIntArray;
            sparseIntArray.append(i.B3, 1);
            h.append(i.D3, 2);
            h.append(i.E3, 3);
            h.append(i.A3, 4);
            h.append(i.z3, 5);
            h.append(i.C3, 6);
        }

        public void a(c cVar) {
            this.f1388a = cVar.f1388a;
            this.f1389b = cVar.f1389b;
            this.f1390c = cVar.f1390c;
            this.f1391d = cVar.f1391d;
            this.f1392e = cVar.f1392e;
            this.g = cVar.g;
            this.f1393f = cVar.f1393f;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.y3);
            this.f1388a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                switch (h.get(index)) {
                    case 1:
                        this.g = typedArrayObtainStyledAttributes.getFloat(index, this.g);
                        break;
                    case 2:
                        this.f1391d = typedArrayObtainStyledAttributes.getInt(index, this.f1391d);
                        break;
                    case 3:
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            this.f1390c = typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            this.f1390c = a.f.a.a.a.f185a[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        this.f1392e = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f1389b = d.o(typedArrayObtainStyledAttributes, index, this.f1389b);
                        break;
                    case 6:
                        this.f1393f = typedArrayObtainStyledAttributes.getFloat(index, this.f1393f);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ConstraintSet.java */
    public static class C0054d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f1394a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1395b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1396c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f1397d = 1.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f1398e = Float.NaN;

        public void a(C0054d c0054d) {
            this.f1394a = c0054d.f1394a;
            this.f1395b = c0054d.f1395b;
            this.f1397d = c0054d.f1397d;
            this.f1398e = c0054d.f1398e;
            this.f1396c = c0054d.f1396c;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.F3);
            this.f1394a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == i.H3) {
                    this.f1397d = typedArrayObtainStyledAttributes.getFloat(index, this.f1397d);
                } else if (index == i.G3) {
                    this.f1395b = typedArrayObtainStyledAttributes.getInt(index, this.f1395b);
                    this.f1395b = d.f1371d[this.f1395b];
                } else if (index == i.J3) {
                    this.f1396c = typedArrayObtainStyledAttributes.getInt(index, this.f1396c);
                } else if (index == i.I3) {
                    this.f1398e = typedArrayObtainStyledAttributes.getFloat(index, this.f1398e);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: compiled from: ConstraintSet.java */
    public static class e {
        private static SparseIntArray n;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f1399a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f1400b = 0.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f1401c = 0.0f;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f1402d = 0.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f1403e = 1.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f1404f = 1.0f;
        public float g = Float.NaN;
        public float h = Float.NaN;
        public float i = 0.0f;
        public float j = 0.0f;
        public float k = 0.0f;
        public boolean l = false;
        public float m = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            n = sparseIntArray;
            sparseIntArray.append(i.U3, 1);
            n.append(i.V3, 2);
            n.append(i.W3, 3);
            n.append(i.S3, 4);
            n.append(i.T3, 5);
            n.append(i.O3, 6);
            n.append(i.P3, 7);
            n.append(i.Q3, 8);
            n.append(i.R3, 9);
            n.append(i.X3, 10);
            n.append(i.Y3, 11);
        }

        public void a(e eVar) {
            this.f1399a = eVar.f1399a;
            this.f1400b = eVar.f1400b;
            this.f1401c = eVar.f1401c;
            this.f1402d = eVar.f1402d;
            this.f1403e = eVar.f1403e;
            this.f1404f = eVar.f1404f;
            this.g = eVar.g;
            this.h = eVar.h;
            this.i = eVar.i;
            this.j = eVar.j;
            this.k = eVar.k;
            this.l = eVar.l;
            this.m = eVar.m;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.N3);
            this.f1399a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                switch (n.get(index)) {
                    case 1:
                        this.f1400b = typedArrayObtainStyledAttributes.getFloat(index, this.f1400b);
                        break;
                    case 2:
                        this.f1401c = typedArrayObtainStyledAttributes.getFloat(index, this.f1401c);
                        break;
                    case 3:
                        this.f1402d = typedArrayObtainStyledAttributes.getFloat(index, this.f1402d);
                        break;
                    case 4:
                        this.f1403e = typedArrayObtainStyledAttributes.getFloat(index, this.f1403e);
                        break;
                    case 5:
                        this.f1404f = typedArrayObtainStyledAttributes.getFloat(index, this.f1404f);
                        break;
                    case 6:
                        this.g = typedArrayObtainStyledAttributes.getDimension(index, this.g);
                        break;
                    case 7:
                        this.h = typedArrayObtainStyledAttributes.getDimension(index, this.h);
                        break;
                    case 8:
                        this.i = typedArrayObtainStyledAttributes.getDimension(index, this.i);
                        break;
                    case 9:
                        this.j = typedArrayObtainStyledAttributes.getDimension(index, this.j);
                        break;
                    case 10:
                        if (Build.VERSION.SDK_INT >= 21) {
                            this.k = typedArrayObtainStyledAttributes.getDimension(index, this.k);
                        }
                        break;
                    case 11:
                        if (Build.VERSION.SDK_INT >= 21) {
                            this.l = true;
                            this.m = typedArrayObtainStyledAttributes.getDimension(index, this.m);
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f1372e = sparseIntArray;
        sparseIntArray.append(i.d0, 25);
        f1372e.append(i.e0, 26);
        f1372e.append(i.g0, 29);
        f1372e.append(i.h0, 30);
        f1372e.append(i.n0, 36);
        f1372e.append(i.m0, 35);
        f1372e.append(i.L, 4);
        f1372e.append(i.K, 3);
        f1372e.append(i.I, 1);
        f1372e.append(i.v0, 6);
        f1372e.append(i.w0, 7);
        f1372e.append(i.S, 17);
        f1372e.append(i.T, 18);
        f1372e.append(i.U, 19);
        f1372e.append(i.f1408b, 27);
        f1372e.append(i.i0, 32);
        f1372e.append(i.j0, 33);
        f1372e.append(i.R, 10);
        f1372e.append(i.Q, 9);
        f1372e.append(i.z0, 13);
        f1372e.append(i.C0, 16);
        f1372e.append(i.A0, 14);
        f1372e.append(i.x0, 11);
        f1372e.append(i.B0, 15);
        f1372e.append(i.y0, 12);
        f1372e.append(i.q0, 40);
        f1372e.append(i.b0, 39);
        f1372e.append(i.a0, 41);
        f1372e.append(i.p0, 42);
        f1372e.append(i.Z, 20);
        f1372e.append(i.o0, 37);
        f1372e.append(i.P, 5);
        f1372e.append(i.c0, 82);
        f1372e.append(i.l0, 82);
        f1372e.append(i.f0, 82);
        f1372e.append(i.J, 82);
        f1372e.append(i.H, 82);
        f1372e.append(i.g, 24);
        f1372e.append(i.i, 28);
        f1372e.append(i.u, 31);
        f1372e.append(i.v, 8);
        f1372e.append(i.h, 34);
        f1372e.append(i.j, 2);
        f1372e.append(i.f1411e, 23);
        f1372e.append(i.f1412f, 21);
        f1372e.append(i.f1410d, 22);
        f1372e.append(i.k, 43);
        f1372e.append(i.x, 44);
        f1372e.append(i.s, 45);
        f1372e.append(i.t, 46);
        f1372e.append(i.r, 60);
        f1372e.append(i.p, 47);
        f1372e.append(i.q, 48);
        f1372e.append(i.l, 49);
        f1372e.append(i.m, 50);
        f1372e.append(i.n, 51);
        f1372e.append(i.o, 52);
        f1372e.append(i.w, 53);
        f1372e.append(i.r0, 54);
        f1372e.append(i.V, 55);
        f1372e.append(i.s0, 56);
        f1372e.append(i.W, 57);
        f1372e.append(i.t0, 58);
        f1372e.append(i.X, 59);
        f1372e.append(i.M, 61);
        f1372e.append(i.O, 62);
        f1372e.append(i.N, 63);
        f1372e.append(i.y, 64);
        f1372e.append(i.G0, 65);
        f1372e.append(i.E, 66);
        f1372e.append(i.H0, 67);
        f1372e.append(i.E0, 79);
        f1372e.append(i.f1409c, 38);
        f1372e.append(i.D0, 68);
        f1372e.append(i.u0, 69);
        f1372e.append(i.Y, 70);
        f1372e.append(i.C, 71);
        f1372e.append(i.A, 72);
        f1372e.append(i.B, 73);
        f1372e.append(i.D, 74);
        f1372e.append(i.z, 75);
        f1372e.append(i.F0, 76);
        f1372e.append(i.k0, 77);
        f1372e.append(i.I0, 78);
        f1372e.append(i.G, 80);
        f1372e.append(i.F, 81);
    }

    private int[] j(View view, String str) {
        int iIntValue;
        Object objG;
        String[] strArrSplit = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i = 0;
        int i2 = 0;
        while (i < strArrSplit.length) {
            String strTrim = strArrSplit[i].trim();
            try {
                iIntValue = h.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (objG = ((ConstraintLayout) view.getParent()).g(0, strTrim)) != null && (objG instanceof Integer)) {
                iIntValue = ((Integer) objG).intValue();
            }
            iArr[i2] = iIntValue;
            i++;
            i2++;
        }
        return i2 != strArrSplit.length ? Arrays.copyOf(iArr, i2) : iArr;
    }

    private a k(Context context, AttributeSet attributeSet) {
        a aVar = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f1407a);
        p(context, aVar, typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    private a l(int i) {
        if (!this.f1375c.containsKey(Integer.valueOf(i))) {
            this.f1375c.put(Integer.valueOf(i), new a());
        }
        return this.f1375c.get(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int o(TypedArray typedArray, int i, int i2) {
        int resourceId = typedArray.getResourceId(i, i2);
        return resourceId == -1 ? typedArray.getInt(i, -1) : resourceId;
    }

    private void p(Context context, a aVar, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArray.getIndex(i);
            if (index != i.f1409c && i.u != index && i.v != index) {
                aVar.f1378c.f1388a = true;
                aVar.f1379d.f1383b = true;
                aVar.f1377b.f1394a = true;
                aVar.f1380e.f1399a = true;
            }
            switch (f1372e.get(index)) {
                case 1:
                    b bVar = aVar.f1379d;
                    bVar.p = o(typedArray, index, bVar.p);
                    break;
                case 2:
                    b bVar2 = aVar.f1379d;
                    bVar2.G = typedArray.getDimensionPixelSize(index, bVar2.G);
                    break;
                case 3:
                    b bVar3 = aVar.f1379d;
                    bVar3.o = o(typedArray, index, bVar3.o);
                    break;
                case 4:
                    b bVar4 = aVar.f1379d;
                    bVar4.n = o(typedArray, index, bVar4.n);
                    break;
                case 5:
                    aVar.f1379d.w = typedArray.getString(index);
                    break;
                case 6:
                    b bVar5 = aVar.f1379d;
                    bVar5.A = typedArray.getDimensionPixelOffset(index, bVar5.A);
                    break;
                case 7:
                    b bVar6 = aVar.f1379d;
                    bVar6.B = typedArray.getDimensionPixelOffset(index, bVar6.B);
                    break;
                case 8:
                    if (Build.VERSION.SDK_INT >= 17) {
                        b bVar7 = aVar.f1379d;
                        bVar7.H = typedArray.getDimensionPixelSize(index, bVar7.H);
                    }
                    break;
                case 9:
                    b bVar8 = aVar.f1379d;
                    bVar8.t = o(typedArray, index, bVar8.t);
                    break;
                case 10:
                    b bVar9 = aVar.f1379d;
                    bVar9.s = o(typedArray, index, bVar9.s);
                    break;
                case 11:
                    b bVar10 = aVar.f1379d;
                    bVar10.M = typedArray.getDimensionPixelSize(index, bVar10.M);
                    break;
                case 12:
                    b bVar11 = aVar.f1379d;
                    bVar11.N = typedArray.getDimensionPixelSize(index, bVar11.N);
                    break;
                case 13:
                    b bVar12 = aVar.f1379d;
                    bVar12.J = typedArray.getDimensionPixelSize(index, bVar12.J);
                    break;
                case 14:
                    b bVar13 = aVar.f1379d;
                    bVar13.L = typedArray.getDimensionPixelSize(index, bVar13.L);
                    break;
                case 15:
                    b bVar14 = aVar.f1379d;
                    bVar14.O = typedArray.getDimensionPixelSize(index, bVar14.O);
                    break;
                case 16:
                    b bVar15 = aVar.f1379d;
                    bVar15.K = typedArray.getDimensionPixelSize(index, bVar15.K);
                    break;
                case 17:
                    b bVar16 = aVar.f1379d;
                    bVar16.f1386e = typedArray.getDimensionPixelOffset(index, bVar16.f1386e);
                    break;
                case 18:
                    b bVar17 = aVar.f1379d;
                    bVar17.f1387f = typedArray.getDimensionPixelOffset(index, bVar17.f1387f);
                    break;
                case 19:
                    b bVar18 = aVar.f1379d;
                    bVar18.g = typedArray.getFloat(index, bVar18.g);
                    break;
                case 20:
                    b bVar19 = aVar.f1379d;
                    bVar19.u = typedArray.getFloat(index, bVar19.u);
                    break;
                case 21:
                    b bVar20 = aVar.f1379d;
                    bVar20.f1385d = typedArray.getLayoutDimension(index, bVar20.f1385d);
                    break;
                case 22:
                    C0054d c0054d = aVar.f1377b;
                    c0054d.f1395b = typedArray.getInt(index, c0054d.f1395b);
                    C0054d c0054d2 = aVar.f1377b;
                    c0054d2.f1395b = f1371d[c0054d2.f1395b];
                    break;
                case 23:
                    b bVar21 = aVar.f1379d;
                    bVar21.f1384c = typedArray.getLayoutDimension(index, bVar21.f1384c);
                    break;
                case 24:
                    b bVar22 = aVar.f1379d;
                    bVar22.D = typedArray.getDimensionPixelSize(index, bVar22.D);
                    break;
                case 25:
                    b bVar23 = aVar.f1379d;
                    bVar23.h = o(typedArray, index, bVar23.h);
                    break;
                case 26:
                    b bVar24 = aVar.f1379d;
                    bVar24.i = o(typedArray, index, bVar24.i);
                    break;
                case 27:
                    b bVar25 = aVar.f1379d;
                    bVar25.C = typedArray.getInt(index, bVar25.C);
                    break;
                case 28:
                    b bVar26 = aVar.f1379d;
                    bVar26.E = typedArray.getDimensionPixelSize(index, bVar26.E);
                    break;
                case 29:
                    b bVar27 = aVar.f1379d;
                    bVar27.j = o(typedArray, index, bVar27.j);
                    break;
                case R.styleable.AppCompatTheme_actionOverflowButtonStyle /* 30 */:
                    b bVar28 = aVar.f1379d;
                    bVar28.k = o(typedArray, index, bVar28.k);
                    break;
                case R.styleable.AppCompatTheme_actionOverflowMenuStyle /* 31 */:
                    if (Build.VERSION.SDK_INT >= 17) {
                        b bVar29 = aVar.f1379d;
                        bVar29.I = typedArray.getDimensionPixelSize(index, bVar29.I);
                    }
                    break;
                case R.styleable.AppCompatTheme_activityChooserViewStyle /* 32 */:
                    b bVar30 = aVar.f1379d;
                    bVar30.q = o(typedArray, index, bVar30.q);
                    break;
                case R.styleable.AppCompatTheme_alertDialogButtonGroupStyle /* 33 */:
                    b bVar31 = aVar.f1379d;
                    bVar31.r = o(typedArray, index, bVar31.r);
                    break;
                case R.styleable.AppCompatTheme_alertDialogCenterButtons /* 34 */:
                    b bVar32 = aVar.f1379d;
                    bVar32.F = typedArray.getDimensionPixelSize(index, bVar32.F);
                    break;
                case R.styleable.AppCompatTheme_alertDialogStyle /* 35 */:
                    b bVar33 = aVar.f1379d;
                    bVar33.m = o(typedArray, index, bVar33.m);
                    break;
                case R.styleable.AppCompatTheme_alertDialogTheme /* 36 */:
                    b bVar34 = aVar.f1379d;
                    bVar34.l = o(typedArray, index, bVar34.l);
                    break;
                case R.styleable.AppCompatTheme_autoCompleteTextViewStyle /* 37 */:
                    b bVar35 = aVar.f1379d;
                    bVar35.v = typedArray.getFloat(index, bVar35.v);
                    break;
                case R.styleable.AppCompatTheme_borderlessButtonStyle /* 38 */:
                    aVar.f1376a = typedArray.getResourceId(index, aVar.f1376a);
                    break;
                case R.styleable.AppCompatTheme_buttonBarButtonStyle /* 39 */:
                    b bVar36 = aVar.f1379d;
                    bVar36.Q = typedArray.getFloat(index, bVar36.Q);
                    break;
                case R.styleable.AppCompatTheme_buttonBarNegativeButtonStyle /* 40 */:
                    b bVar37 = aVar.f1379d;
                    bVar37.P = typedArray.getFloat(index, bVar37.P);
                    break;
                case R.styleable.AppCompatTheme_buttonBarNeutralButtonStyle /* 41 */:
                    b bVar38 = aVar.f1379d;
                    bVar38.R = typedArray.getInt(index, bVar38.R);
                    break;
                case R.styleable.AppCompatTheme_buttonBarPositiveButtonStyle /* 42 */:
                    b bVar39 = aVar.f1379d;
                    bVar39.S = typedArray.getInt(index, bVar39.S);
                    break;
                case R.styleable.AppCompatTheme_buttonBarStyle /* 43 */:
                    C0054d c0054d3 = aVar.f1377b;
                    c0054d3.f1397d = typedArray.getFloat(index, c0054d3.f1397d);
                    break;
                case R.styleable.AppCompatTheme_buttonStyle /* 44 */:
                    if (Build.VERSION.SDK_INT >= 21) {
                        e eVar = aVar.f1380e;
                        eVar.l = true;
                        eVar.m = typedArray.getDimension(index, eVar.m);
                    }
                    break;
                case R.styleable.AppCompatTheme_buttonStyleSmall /* 45 */:
                    e eVar2 = aVar.f1380e;
                    eVar2.f1401c = typedArray.getFloat(index, eVar2.f1401c);
                    break;
                case 46:
                    e eVar3 = aVar.f1380e;
                    eVar3.f1402d = typedArray.getFloat(index, eVar3.f1402d);
                    break;
                case R.styleable.AppCompatTheme_checkedTextViewStyle /* 47 */:
                    e eVar4 = aVar.f1380e;
                    eVar4.f1403e = typedArray.getFloat(index, eVar4.f1403e);
                    break;
                case R.styleable.AppCompatTheme_colorAccent /* 48 */:
                    e eVar5 = aVar.f1380e;
                    eVar5.f1404f = typedArray.getFloat(index, eVar5.f1404f);
                    break;
                case R.styleable.AppCompatTheme_colorBackgroundFloating /* 49 */:
                    e eVar6 = aVar.f1380e;
                    eVar6.g = typedArray.getDimension(index, eVar6.g);
                    break;
                case R.styleable.AppCompatTheme_colorButtonNormal /* 50 */:
                    e eVar7 = aVar.f1380e;
                    eVar7.h = typedArray.getDimension(index, eVar7.h);
                    break;
                case R.styleable.AppCompatTheme_colorControlActivated /* 51 */:
                    e eVar8 = aVar.f1380e;
                    eVar8.i = typedArray.getDimension(index, eVar8.i);
                    break;
                case R.styleable.AppCompatTheme_colorControlHighlight /* 52 */:
                    e eVar9 = aVar.f1380e;
                    eVar9.j = typedArray.getDimension(index, eVar9.j);
                    break;
                case R.styleable.AppCompatTheme_colorControlNormal /* 53 */:
                    if (Build.VERSION.SDK_INT >= 21) {
                        e eVar10 = aVar.f1380e;
                        eVar10.k = typedArray.getDimension(index, eVar10.k);
                    }
                    break;
                case R.styleable.AppCompatTheme_colorError /* 54 */:
                    b bVar40 = aVar.f1379d;
                    bVar40.T = typedArray.getInt(index, bVar40.T);
                    break;
                case R.styleable.AppCompatTheme_colorPrimary /* 55 */:
                    b bVar41 = aVar.f1379d;
                    bVar41.U = typedArray.getInt(index, bVar41.U);
                    break;
                case R.styleable.AppCompatTheme_colorPrimaryDark /* 56 */:
                    b bVar42 = aVar.f1379d;
                    bVar42.V = typedArray.getDimensionPixelSize(index, bVar42.V);
                    break;
                case R.styleable.AppCompatTheme_colorSwitchThumbNormal /* 57 */:
                    b bVar43 = aVar.f1379d;
                    bVar43.W = typedArray.getDimensionPixelSize(index, bVar43.W);
                    break;
                case R.styleable.AppCompatTheme_controlBackground /* 58 */:
                    b bVar44 = aVar.f1379d;
                    bVar44.X = typedArray.getDimensionPixelSize(index, bVar44.X);
                    break;
                case R.styleable.AppCompatTheme_dialogCornerRadius /* 59 */:
                    b bVar45 = aVar.f1379d;
                    bVar45.Y = typedArray.getDimensionPixelSize(index, bVar45.Y);
                    break;
                case R.styleable.AppCompatTheme_dialogPreferredPadding /* 60 */:
                    e eVar11 = aVar.f1380e;
                    eVar11.f1400b = typedArray.getFloat(index, eVar11.f1400b);
                    break;
                case R.styleable.AppCompatTheme_dialogTheme /* 61 */:
                    b bVar46 = aVar.f1379d;
                    bVar46.x = o(typedArray, index, bVar46.x);
                    break;
                case R.styleable.AppCompatTheme_dividerHorizontal /* 62 */:
                    b bVar47 = aVar.f1379d;
                    bVar47.y = typedArray.getDimensionPixelSize(index, bVar47.y);
                    break;
                case R.styleable.AppCompatTheme_dividerVertical /* 63 */:
                    b bVar48 = aVar.f1379d;
                    bVar48.z = typedArray.getFloat(index, bVar48.z);
                    break;
                case R.styleable.AppCompatTheme_dropDownListViewStyle /* 64 */:
                    c cVar = aVar.f1378c;
                    cVar.f1389b = o(typedArray, index, cVar.f1389b);
                    break;
                case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight /* 65 */:
                    if (typedArray.peekValue(index).type == 3) {
                        aVar.f1378c.f1390c = typedArray.getString(index);
                    } else {
                        aVar.f1378c.f1390c = a.f.a.a.a.f185a[typedArray.getInteger(index, 0)];
                    }
                    break;
                case R.styleable.AppCompatTheme_editTextBackground /* 66 */:
                    aVar.f1378c.f1392e = typedArray.getInt(index, 0);
                    break;
                case R.styleable.AppCompatTheme_editTextColor /* 67 */:
                    c cVar2 = aVar.f1378c;
                    cVar2.g = typedArray.getFloat(index, cVar2.g);
                    break;
                case R.styleable.AppCompatTheme_editTextStyle /* 68 */:
                    C0054d c0054d4 = aVar.f1377b;
                    c0054d4.f1398e = typedArray.getFloat(index, c0054d4.f1398e);
                    break;
                case R.styleable.AppCompatTheme_homeAsUpIndicator /* 69 */:
                    aVar.f1379d.Z = typedArray.getFloat(index, 1.0f);
                    break;
                case R.styleable.AppCompatTheme_imageButtonStyle /* 70 */:
                    aVar.f1379d.a0 = typedArray.getFloat(index, 1.0f);
                    break;
                case R.styleable.AppCompatTheme_listChoiceBackgroundIndicator /* 71 */:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case R.styleable.AppCompatTheme_listChoiceIndicatorMultipleAnimated /* 72 */:
                    b bVar49 = aVar.f1379d;
                    bVar49.b0 = typedArray.getInt(index, bVar49.b0);
                    break;
                case R.styleable.AppCompatTheme_listChoiceIndicatorSingleAnimated /* 73 */:
                    b bVar50 = aVar.f1379d;
                    bVar50.c0 = typedArray.getDimensionPixelSize(index, bVar50.c0);
                    break;
                case R.styleable.AppCompatTheme_listDividerAlertDialog /* 74 */:
                    aVar.f1379d.f0 = typedArray.getString(index);
                    break;
                case R.styleable.AppCompatTheme_listMenuViewStyle /* 75 */:
                    b bVar51 = aVar.f1379d;
                    bVar51.j0 = typedArray.getBoolean(index, bVar51.j0);
                    break;
                case R.styleable.AppCompatTheme_listPopupWindowStyle /* 76 */:
                    c cVar3 = aVar.f1378c;
                    cVar3.f1391d = typedArray.getInt(index, cVar3.f1391d);
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemHeight /* 77 */:
                    aVar.f1379d.g0 = typedArray.getString(index);
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemHeightLarge /* 78 */:
                    C0054d c0054d5 = aVar.f1377b;
                    c0054d5.f1396c = typedArray.getInt(index, c0054d5.f1396c);
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemHeightSmall /* 79 */:
                    c cVar4 = aVar.f1378c;
                    cVar4.f1393f = typedArray.getFloat(index, cVar4.f1393f);
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemPaddingEnd /* 80 */:
                    b bVar52 = aVar.f1379d;
                    bVar52.h0 = typedArray.getBoolean(index, bVar52.h0);
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemPaddingLeft /* 81 */:
                    b bVar53 = aVar.f1379d;
                    bVar53.i0 = typedArray.getBoolean(index, bVar53.i0);
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemPaddingRight /* 82 */:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f1372e.get(index));
                    break;
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f1372e.get(index));
                    break;
            }
        }
    }

    public void c(ConstraintLayout constraintLayout) {
        d(constraintLayout, true);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    void d(ConstraintLayout constraintLayout, boolean z) {
        int childCount = constraintLayout.getChildCount();
        HashSet<Integer> hashSet = new HashSet(this.f1375c.keySet());
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            int id = childAt.getId();
            if (!this.f1375c.containsKey(Integer.valueOf(id))) {
                Log.w("ConstraintSet", "id unknown " + a.f.a.b.a.a(childAt));
            } else {
                if (this.f1374b && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1) {
                    if (this.f1375c.containsKey(Integer.valueOf(id))) {
                        hashSet.remove(Integer.valueOf(id));
                        a aVar = this.f1375c.get(Integer.valueOf(id));
                        if (childAt instanceof Barrier) {
                            aVar.f1379d.d0 = 1;
                        }
                        int i2 = aVar.f1379d.d0;
                        if (i2 != -1 && i2 == 1) {
                            Barrier barrier = (Barrier) childAt;
                            barrier.setId(id);
                            barrier.setType(aVar.f1379d.b0);
                            barrier.setMargin(aVar.f1379d.c0);
                            barrier.setAllowsGoneWidget(aVar.f1379d.j0);
                            b bVar = aVar.f1379d;
                            int[] iArr = bVar.e0;
                            if (iArr != null) {
                                barrier.setReferencedIds(iArr);
                            } else {
                                String str = bVar.f0;
                                if (str != null) {
                                    bVar.e0 = j(barrier, str);
                                    barrier.setReferencedIds(aVar.f1379d.e0);
                                }
                            }
                        }
                        ConstraintLayout.b bVar2 = (ConstraintLayout.b) childAt.getLayoutParams();
                        bVar2.a();
                        aVar.d(bVar2);
                        if (z) {
                            androidx.constraintlayout.widget.a.c(childAt, aVar.f1381f);
                        }
                        childAt.setLayoutParams(bVar2);
                        C0054d c0054d = aVar.f1377b;
                        if (c0054d.f1396c == 0) {
                            childAt.setVisibility(c0054d.f1395b);
                        }
                        int i3 = Build.VERSION.SDK_INT;
                        if (i3 >= 17) {
                            childAt.setAlpha(aVar.f1377b.f1397d);
                            childAt.setRotation(aVar.f1380e.f1400b);
                            childAt.setRotationX(aVar.f1380e.f1401c);
                            childAt.setRotationY(aVar.f1380e.f1402d);
                            childAt.setScaleX(aVar.f1380e.f1403e);
                            childAt.setScaleY(aVar.f1380e.f1404f);
                            if (!Float.isNaN(aVar.f1380e.g)) {
                                childAt.setPivotX(aVar.f1380e.g);
                            }
                            if (!Float.isNaN(aVar.f1380e.h)) {
                                childAt.setPivotY(aVar.f1380e.h);
                            }
                            childAt.setTranslationX(aVar.f1380e.i);
                            childAt.setTranslationY(aVar.f1380e.j);
                            if (i3 >= 21) {
                                childAt.setTranslationZ(aVar.f1380e.k);
                                e eVar = aVar.f1380e;
                                if (eVar.l) {
                                    childAt.setElevation(eVar.m);
                                }
                            }
                        }
                    } else {
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id);
                    }
                }
            }
        }
        for (Integer num : hashSet) {
            a aVar2 = this.f1375c.get(num);
            int i4 = aVar2.f1379d.d0;
            if (i4 != -1 && i4 == 1) {
                Barrier barrier2 = new Barrier(constraintLayout.getContext());
                barrier2.setId(num.intValue());
                b bVar3 = aVar2.f1379d;
                int[] iArr2 = bVar3.e0;
                if (iArr2 != null) {
                    barrier2.setReferencedIds(iArr2);
                } else {
                    String str2 = bVar3.f0;
                    if (str2 != null) {
                        bVar3.e0 = j(barrier2, str2);
                        barrier2.setReferencedIds(aVar2.f1379d.e0);
                    }
                }
                barrier2.setType(aVar2.f1379d.b0);
                barrier2.setMargin(aVar2.f1379d.c0);
                ConstraintLayout.b bVarGenerateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                barrier2.n();
                aVar2.d(bVarGenerateDefaultLayoutParams);
                constraintLayout.addView(barrier2, bVarGenerateDefaultLayoutParams);
            }
            if (aVar2.f1379d.f1382a) {
                View guideline = new Guideline(constraintLayout.getContext());
                guideline.setId(num.intValue());
                ConstraintLayout.b bVarGenerateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                aVar2.d(bVarGenerateDefaultLayoutParams2);
                constraintLayout.addView(guideline, bVarGenerateDefaultLayoutParams2);
            }
        }
    }

    public void e(int i, int i2) {
        if (this.f1375c.containsKey(Integer.valueOf(i))) {
            a aVar = this.f1375c.get(Integer.valueOf(i));
            switch (i2) {
                case 1:
                    b bVar = aVar.f1379d;
                    bVar.i = -1;
                    bVar.h = -1;
                    bVar.D = -1;
                    bVar.J = -1;
                    return;
                case 2:
                    b bVar2 = aVar.f1379d;
                    bVar2.k = -1;
                    bVar2.j = -1;
                    bVar2.E = -1;
                    bVar2.L = -1;
                    return;
                case 3:
                    b bVar3 = aVar.f1379d;
                    bVar3.m = -1;
                    bVar3.l = -1;
                    bVar3.F = -1;
                    bVar3.K = -1;
                    return;
                case 4:
                    b bVar4 = aVar.f1379d;
                    bVar4.n = -1;
                    bVar4.o = -1;
                    bVar4.G = -1;
                    bVar4.M = -1;
                    return;
                case 5:
                    aVar.f1379d.p = -1;
                    return;
                case 6:
                    b bVar5 = aVar.f1379d;
                    bVar5.q = -1;
                    bVar5.r = -1;
                    bVar5.I = -1;
                    bVar5.O = -1;
                    return;
                case 7:
                    b bVar6 = aVar.f1379d;
                    bVar6.s = -1;
                    bVar6.t = -1;
                    bVar6.H = -1;
                    bVar6.N = -1;
                    return;
                default:
                    throw new IllegalArgumentException("unknown constraint");
            }
        }
    }

    public void f(Context context, int i) {
        g((ConstraintLayout) LayoutInflater.from(context).inflate(i, (ViewGroup) null));
    }

    public void g(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.f1375c.clear();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            ConstraintLayout.b bVar = (ConstraintLayout.b) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f1374b && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f1375c.containsKey(Integer.valueOf(id))) {
                this.f1375c.put(Integer.valueOf(id), new a());
            }
            a aVar = this.f1375c.get(Integer.valueOf(id));
            aVar.f1381f = androidx.constraintlayout.widget.a.a(this.f1373a, childAt);
            aVar.f(id, bVar);
            aVar.f1377b.f1395b = childAt.getVisibility();
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 17) {
                aVar.f1377b.f1397d = childAt.getAlpha();
                aVar.f1380e.f1400b = childAt.getRotation();
                aVar.f1380e.f1401c = childAt.getRotationX();
                aVar.f1380e.f1402d = childAt.getRotationY();
                aVar.f1380e.f1403e = childAt.getScaleX();
                aVar.f1380e.f1404f = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    e eVar = aVar.f1380e;
                    eVar.g = pivotX;
                    eVar.h = pivotY;
                }
                aVar.f1380e.i = childAt.getTranslationX();
                aVar.f1380e.j = childAt.getTranslationY();
                if (i2 >= 21) {
                    aVar.f1380e.k = childAt.getTranslationZ();
                    e eVar2 = aVar.f1380e;
                    if (eVar2.l) {
                        eVar2.m = childAt.getElevation();
                    }
                }
            }
            if (childAt instanceof Barrier) {
                Barrier barrier = (Barrier) childAt;
                aVar.f1379d.j0 = barrier.o();
                aVar.f1379d.e0 = barrier.getReferencedIds();
                aVar.f1379d.b0 = barrier.getType();
                aVar.f1379d.c0 = barrier.getMargin();
            }
        }
    }

    public void h(androidx.constraintlayout.widget.e eVar) {
        int childCount = eVar.getChildCount();
        this.f1375c.clear();
        for (int i = 0; i < childCount; i++) {
            View childAt = eVar.getChildAt(i);
            androidx.constraintlayout.widget.e.a aVar = (androidx.constraintlayout.widget.e.a) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f1374b && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f1375c.containsKey(Integer.valueOf(id))) {
                this.f1375c.put(Integer.valueOf(id), new a());
            }
            a aVar2 = this.f1375c.get(Integer.valueOf(id));
            if (childAt instanceof androidx.constraintlayout.widget.b) {
                aVar2.h((androidx.constraintlayout.widget.b) childAt, id, aVar);
            }
            aVar2.g(id, aVar);
        }
    }

    public void i(int i, int i2, int i3, float f2) {
        b bVar = l(i).f1379d;
        bVar.x = i2;
        bVar.y = i3;
        bVar.z = f2;
    }

    public void m(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    a aVarK = k(context, Xml.asAttributeSet(xml));
                    if (name.equalsIgnoreCase("Guideline")) {
                        aVarK.f1379d.f1382a = true;
                    }
                    this.f1375c.put(Integer.valueOf(aVarK.f1376a), aVarK);
                }
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        } catch (XmlPullParserException e3) {
            e3.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0090  */
    public void n(Context context, XmlPullParser xmlPullParser) {
        a aVarK;
        try {
            int eventType = xmlPullParser.getEventType();
            a aVar = null;
            while (eventType != 1) {
                if (eventType != 0) {
                    if (eventType == 2) {
                        switch (xmlPullParser.getName()) {
                            case "Constraint":
                                aVarK = k(context, Xml.asAttributeSet(xmlPullParser));
                                break;
                            case "Guideline":
                                aVarK = k(context, Xml.asAttributeSet(xmlPullParser));
                                b bVar = aVarK.f1379d;
                                bVar.f1382a = true;
                                bVar.f1383b = true;
                                break;
                            case "Barrier":
                                aVarK = k(context, Xml.asAttributeSet(xmlPullParser));
                                aVarK.f1379d.d0 = 1;
                                break;
                            case "PropertySet":
                                if (aVar == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVar.f1377b.b(context, Xml.asAttributeSet(xmlPullParser));
                                continue;
                                break;
                                break;
                            case "Transform":
                                if (aVar == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVar.f1380e.b(context, Xml.asAttributeSet(xmlPullParser));
                                continue;
                                break;
                                break;
                            case "Layout":
                                if (aVar == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVar.f1379d.b(context, Xml.asAttributeSet(xmlPullParser));
                                continue;
                                break;
                                break;
                            case "Motion":
                                if (aVar == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVar.f1378c.b(context, Xml.asAttributeSet(xmlPullParser));
                                continue;
                                break;
                                break;
                            case "CustomAttribute":
                                if (aVar == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                androidx.constraintlayout.widget.a.b(context, xmlPullParser, aVar.f1381f);
                                continue;
                                break;
                                break;
                            default:
                                continue;
                                break;
                        }
                        aVar = aVarK;
                    } else if (eventType != 3) {
                        continue;
                    } else {
                        String name = xmlPullParser.getName();
                        if ("ConstraintSet".equals(name)) {
                            return;
                        }
                        if (name.equalsIgnoreCase("Constraint")) {
                            this.f1375c.put(Integer.valueOf(aVar.f1376a), aVar);
                            aVar = null;
                        }
                    }
                } else {
                    xmlPullParser.getName();
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        } catch (XmlPullParserException e3) {
            e3.printStackTrace();
        }
    }
}
