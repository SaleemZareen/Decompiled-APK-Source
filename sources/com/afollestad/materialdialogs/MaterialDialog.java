package com.afollestad.materialdialogs;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.internal.MDButton;
import com.afollestad.materialdialogs.internal.MDRootLayout;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class MaterialDialog extends com.afollestad.materialdialogs.c implements View.OnClickListener, com.afollestad.materialdialogs.a.c {
    protected final d h;
    protected RecyclerView i;
    protected ImageView j;
    protected TextView k;
    protected View l;
    protected FrameLayout m;
    protected ProgressBar n;
    protected TextView o;
    protected TextView p;
    protected TextView q;
    protected EditText r;
    protected TextView s;
    protected CheckBox t;
    protected MDButton u;
    protected MDButton v;
    protected MDButton w;
    protected j x;
    protected List<Integer> y;

    public static class DialogException extends WindowManager.BadTokenException {
        public DialogException(String str) {
            super(str);
        }
    }

    class a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: com.afollestad.materialdialogs.MaterialDialog$a$a, reason: collision with other inner class name */
        class RunnableC0107a implements Runnable {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ int f2941f;

            RunnableC0107a(int i) {
                this.f2941f = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                MaterialDialog.this.i.requestFocus();
                MaterialDialog.this.i.g1(this.f2941f);
            }
        }

        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            int iIntValue;
            int iC2;
            int iZ1;
            if (Build.VERSION.SDK_INT < 16) {
                MaterialDialog.this.i.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            } else {
                MaterialDialog.this.i.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
            MaterialDialog materialDialog = MaterialDialog.this;
            j jVar = materialDialog.x;
            j jVar2 = j.SINGLE;
            if (jVar == jVar2 || jVar == j.MULTI) {
                if (jVar == jVar2) {
                    iIntValue = materialDialog.h.J;
                    if (iIntValue < 0) {
                        return;
                    }
                } else {
                    List<Integer> list = materialDialog.y;
                    if (list == null || list.size() == 0) {
                        return;
                    }
                    Collections.sort(MaterialDialog.this.y);
                    iIntValue = MaterialDialog.this.y.get(0).intValue();
                }
                RecyclerView.o oVar = MaterialDialog.this.h.T;
                if (oVar instanceof LinearLayoutManager) {
                    iC2 = ((LinearLayoutManager) oVar).c2();
                    iZ1 = ((LinearLayoutManager) MaterialDialog.this.h.T).Z1();
                } else {
                    if (!(oVar instanceof GridLayoutManager)) {
                        throw new IllegalStateException("Unsupported layout manager type: " + MaterialDialog.this.h.T.getClass().getName());
                    }
                    iC2 = ((GridLayoutManager) oVar).c2();
                    iZ1 = ((GridLayoutManager) MaterialDialog.this.h.T).Z1();
                }
                if (iC2 < iIntValue) {
                    int i = iIntValue - ((iC2 - iZ1) / 2);
                    MaterialDialog.this.i.post(new RunnableC0107a(i >= 0 ? i : 0));
                }
            }
        }
    }

    class b implements TextWatcher {
        b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            int length = charSequence.toString().length();
            MaterialDialog materialDialog = MaterialDialog.this;
            boolean z = false;
            if (!materialDialog.h.k0) {
                z = length == 0;
                materialDialog.e(com.afollestad.materialdialogs.b.POSITIVE).setEnabled(!z);
            }
            MaterialDialog.this.m(length, z);
            MaterialDialog materialDialog2 = MaterialDialog.this;
            d dVar = materialDialog2.h;
            if (dVar.m0) {
                dVar.j0.a(materialDialog2, charSequence);
            }
        }
    }

    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2943a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f2944b;

        static {
            int[] iArr = new int[j.values().length];
            f2944b = iArr;
            try {
                iArr[j.REGULAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2944b[j.SINGLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2944b[j.MULTI.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[com.afollestad.materialdialogs.b.values().length];
            f2943a = iArr2;
            try {
                iArr2[com.afollestad.materialdialogs.b.NEUTRAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2943a[com.afollestad.materialdialogs.b.NEGATIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2943a[com.afollestad.materialdialogs.b.POSITIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static class d {
        protected g A;
        protected boolean A0;
        protected i B;
        protected boolean B0;
        protected h C;
        protected boolean C0;
        protected boolean D;
        protected boolean D0;
        protected boolean E;
        protected boolean E0;
        protected o F;
        protected int F0;
        protected boolean G;
        protected int G0;
        protected boolean H;
        protected int H0;
        protected float I;
        protected int I0;
        protected int J;
        protected int J0;
        protected Integer[] K;
        protected Integer[] L;
        protected boolean M;
        protected Typeface N;
        protected Typeface O;
        protected Drawable P;
        protected boolean Q;
        protected int R;
        protected RecyclerView.g<?> S;
        protected RecyclerView.o T;
        protected DialogInterface.OnDismissListener U;
        protected DialogInterface.OnCancelListener V;
        protected DialogInterface.OnKeyListener W;
        protected DialogInterface.OnShowListener X;
        protected n Y;
        protected boolean Z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final Context f2945a;
        protected int a0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected CharSequence f2946b;
        protected int b0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected com.afollestad.materialdialogs.e f2947c;
        protected int c0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected com.afollestad.materialdialogs.e f2948d;
        protected boolean d0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected com.afollestad.materialdialogs.e f2949e;
        protected boolean e0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected com.afollestad.materialdialogs.e f2950f;
        protected int f0;
        protected com.afollestad.materialdialogs.e g;
        protected int g0;
        protected int h;
        protected CharSequence h0;
        protected int i;
        protected CharSequence i0;
        protected int j;
        protected f j0;
        protected CharSequence k;
        protected boolean k0;
        protected CharSequence[] l;
        protected int l0;
        protected CharSequence m;
        protected boolean m0;
        protected CharSequence n;
        protected int n0;
        protected CharSequence o;
        protected int o0;
        protected View p;
        protected int p0;
        protected int q;
        protected int[] q0;
        protected ColorStateList r;
        protected CharSequence r0;
        protected ColorStateList s;
        protected boolean s0;
        protected ColorStateList t;
        protected CompoundButton.OnCheckedChangeListener t0;
        protected ColorStateList u;
        protected String u0;
        protected e v;
        protected NumberFormat v0;
        protected l w;
        protected boolean w0;
        protected l x;
        protected boolean x0;
        protected l y;
        protected boolean y0;
        protected l z;
        protected boolean z0;

        public d(Context context) {
            com.afollestad.materialdialogs.e eVar = com.afollestad.materialdialogs.e.START;
            this.f2947c = eVar;
            this.f2948d = eVar;
            this.f2949e = com.afollestad.materialdialogs.e.END;
            this.f2950f = eVar;
            this.g = eVar;
            this.h = 0;
            this.i = -1;
            this.j = -1;
            this.D = false;
            this.E = false;
            o oVar = o.LIGHT;
            this.F = oVar;
            this.G = true;
            this.H = true;
            this.I = 1.2f;
            this.J = -1;
            this.K = null;
            this.L = null;
            this.M = true;
            this.R = -1;
            this.f0 = -2;
            this.g0 = 0;
            this.l0 = -1;
            this.n0 = -1;
            this.o0 = -1;
            this.p0 = 0;
            this.x0 = false;
            this.y0 = false;
            this.z0 = false;
            this.A0 = false;
            this.B0 = false;
            this.C0 = false;
            this.D0 = false;
            this.E0 = false;
            this.f2945a = context;
            int iM = com.afollestad.materialdialogs.p.a.m(context, com.afollestad.materialdialogs.f.f2962a, com.afollestad.materialdialogs.p.a.c(context, com.afollestad.materialdialogs.g.f2968a));
            this.q = iM;
            int i = Build.VERSION.SDK_INT;
            if (i >= 21) {
                this.q = com.afollestad.materialdialogs.p.a.m(context, R.attr.colorAccent, iM);
            }
            this.r = com.afollestad.materialdialogs.p.a.b(context, this.q);
            this.s = com.afollestad.materialdialogs.p.a.b(context, this.q);
            this.t = com.afollestad.materialdialogs.p.a.b(context, this.q);
            this.u = com.afollestad.materialdialogs.p.a.b(context, com.afollestad.materialdialogs.p.a.m(context, com.afollestad.materialdialogs.f.w, this.q));
            this.h = com.afollestad.materialdialogs.p.a.m(context, com.afollestad.materialdialogs.f.i, com.afollestad.materialdialogs.p.a.m(context, com.afollestad.materialdialogs.f.f2964c, i >= 21 ? com.afollestad.materialdialogs.p.a.l(context, R.attr.colorControlHighlight) : 0));
            this.v0 = NumberFormat.getPercentInstance();
            this.u0 = "%1d/%2d";
            this.F = com.afollestad.materialdialogs.p.a.g(com.afollestad.materialdialogs.p.a.l(context, R.attr.textColorPrimary)) ? oVar : o.DARK;
            c();
            this.f2947c = com.afollestad.materialdialogs.p.a.r(context, com.afollestad.materialdialogs.f.E, this.f2947c);
            this.f2948d = com.afollestad.materialdialogs.p.a.r(context, com.afollestad.materialdialogs.f.n, this.f2948d);
            this.f2949e = com.afollestad.materialdialogs.p.a.r(context, com.afollestad.materialdialogs.f.k, this.f2949e);
            this.f2950f = com.afollestad.materialdialogs.p.a.r(context, com.afollestad.materialdialogs.f.v, this.f2950f);
            this.g = com.afollestad.materialdialogs.p.a.r(context, com.afollestad.materialdialogs.f.l, this.g);
            x(com.afollestad.materialdialogs.p.a.s(context, com.afollestad.materialdialogs.f.y), com.afollestad.materialdialogs.p.a.s(context, com.afollestad.materialdialogs.f.C));
            if (this.O == null) {
                try {
                    if (i >= 21) {
                        this.O = Typeface.create("sans-serif-medium", 0);
                    } else {
                        this.O = Typeface.create("sans-serif", 1);
                    }
                } catch (Exception unused) {
                }
            }
            if (this.N == null) {
                try {
                    this.N = Typeface.create("sans-serif", 0);
                } catch (Exception unused2) {
                }
            }
        }

        private void c() {
            if (com.afollestad.materialdialogs.internal.c.b(false) == null) {
                return;
            }
            com.afollestad.materialdialogs.internal.c cVarA = com.afollestad.materialdialogs.internal.c.a();
            if (cVarA.f2982a) {
                this.F = o.DARK;
            }
            int i = cVarA.f2983b;
            if (i != 0) {
                this.i = i;
            }
            int i2 = cVarA.f2984c;
            if (i2 != 0) {
                this.j = i2;
            }
            ColorStateList colorStateList = cVarA.f2985d;
            if (colorStateList != null) {
                this.r = colorStateList;
            }
            ColorStateList colorStateList2 = cVarA.f2986e;
            if (colorStateList2 != null) {
                this.t = colorStateList2;
            }
            ColorStateList colorStateList3 = cVarA.f2987f;
            if (colorStateList3 != null) {
                this.s = colorStateList3;
            }
            int i3 = cVarA.h;
            if (i3 != 0) {
                this.c0 = i3;
            }
            Drawable drawable = cVarA.i;
            if (drawable != null) {
                this.P = drawable;
            }
            int i4 = cVarA.j;
            if (i4 != 0) {
                this.b0 = i4;
            }
            int i5 = cVarA.k;
            if (i5 != 0) {
                this.a0 = i5;
            }
            int i6 = cVarA.n;
            if (i6 != 0) {
                this.G0 = i6;
            }
            int i7 = cVarA.m;
            if (i7 != 0) {
                this.F0 = i7;
            }
            int i8 = cVarA.o;
            if (i8 != 0) {
                this.H0 = i8;
            }
            int i9 = cVarA.p;
            if (i9 != 0) {
                this.I0 = i9;
            }
            int i10 = cVarA.q;
            if (i10 != 0) {
                this.J0 = i10;
            }
            int i11 = cVarA.g;
            if (i11 != 0) {
                this.q = i11;
            }
            ColorStateList colorStateList4 = cVarA.l;
            if (colorStateList4 != null) {
                this.u = colorStateList4;
            }
            this.f2947c = cVarA.r;
            this.f2948d = cVarA.s;
            this.f2949e = cVarA.t;
            this.f2950f = cVarA.u;
            this.g = cVarA.v;
        }

        public d a(RecyclerView.g<?> gVar, RecyclerView.o oVar) {
            if (this.p != null) {
                throw new IllegalStateException("You cannot set adapter() when you're using a custom view.");
            }
            if (oVar != null && !(oVar instanceof LinearLayoutManager) && !(oVar instanceof GridLayoutManager)) {
                throw new IllegalStateException("You can currently only use LinearLayoutManager and GridLayoutManager with this library.");
            }
            this.S = gVar;
            this.T = oVar;
            return this;
        }

        public MaterialDialog b() {
            return new MaterialDialog(this);
        }

        public d d(CharSequence charSequence) {
            if (this.p != null) {
                throw new IllegalStateException("You cannot set content() when you're using a custom view.");
            }
            this.k = charSequence;
            return this;
        }

        public d e(int i, boolean z) {
            f(LayoutInflater.from(this.f2945a).inflate(i, (ViewGroup) null), z);
            return this;
        }

        public d f(View view, boolean z) {
            if (this.k != null) {
                throw new IllegalStateException("You cannot use customView() when you have content set.");
            }
            if (this.l != null) {
                throw new IllegalStateException("You cannot use customView() when you have items set.");
            }
            if (this.j0 != null) {
                throw new IllegalStateException("You cannot use customView() with an input dialog");
            }
            if (this.f0 > -2 || this.d0) {
                throw new IllegalStateException("You cannot use customView() with a progress dialog");
            }
            if (view.getParent() != null && (view.getParent() instanceof ViewGroup)) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            this.p = view;
            this.Z = z;
            return this;
        }

        public final Context g() {
            return this.f2945a;
        }

        public d h(Collection collection) {
            if (collection.size() > 0) {
                String[] strArr = new String[collection.size()];
                int i = 0;
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    strArr[i] = it.next().toString();
                    i++;
                }
                i(strArr);
            }
            return this;
        }

        public d i(CharSequence... charSequenceArr) {
            if (this.p != null) {
                throw new IllegalStateException("You cannot set items() when you're using a custom view.");
            }
            this.l = charSequenceArr;
            return this;
        }

        public d j(int i, i iVar) {
            this.J = i;
            this.A = null;
            this.B = iVar;
            this.C = null;
            return this;
        }

        public d k(int[] iArr) {
            this.q0 = iArr;
            return this;
        }

        public d l(int i) {
            if (i == 0) {
                return this;
            }
            m(this.f2945a.getText(i));
            return this;
        }

        public d m(CharSequence charSequence) {
            this.o = charSequence;
            return this;
        }

        public d n(int i) {
            o(com.afollestad.materialdialogs.p.a.b(this.f2945a, i));
            return this;
        }

        public d o(ColorStateList colorStateList) {
            this.t = colorStateList;
            this.B0 = true;
            return this;
        }

        public d p(CharSequence charSequence) {
            this.n = charSequence;
            return this;
        }

        public d q(l lVar) {
            this.x = lVar;
            return this;
        }

        public d r(l lVar) {
            this.y = lVar;
            return this;
        }

        public d s(l lVar) {
            this.w = lVar;
            return this;
        }

        public d t(CharSequence charSequence) {
            this.m = charSequence;
            return this;
        }

        public MaterialDialog u() {
            MaterialDialog materialDialogB = b();
            materialDialogB.show();
            return materialDialogB;
        }

        public d v(CharSequence charSequence) {
            this.f2946b = charSequence;
            return this;
        }

        public d w(Typeface typeface, Typeface typeface2) {
            this.O = typeface;
            this.N = typeface2;
            return this;
        }

        public d x(String str, String str2) {
            if (str != null) {
                Typeface typefaceA = com.afollestad.materialdialogs.p.c.a(this.f2945a, str);
                this.O = typefaceA;
                if (typefaceA == null) {
                    throw new IllegalArgumentException("No font asset found for " + str);
                }
            }
            if (str2 != null) {
                Typeface typefaceA2 = com.afollestad.materialdialogs.p.c.a(this.f2945a, str2);
                this.N = typefaceA2;
                if (typefaceA2 == null) {
                    throw new IllegalArgumentException("No font asset found for " + str2);
                }
            }
            return this;
        }
    }

    @Deprecated
    public static abstract class e {
        @Deprecated
        public abstract void a(MaterialDialog materialDialog);

        @Deprecated
        public abstract void b(MaterialDialog materialDialog);

        @Deprecated
        public abstract void c(MaterialDialog materialDialog);

        @Deprecated
        public abstract void d(MaterialDialog materialDialog);
    }

    public interface f {
        void a(MaterialDialog materialDialog, CharSequence charSequence);
    }

    public interface g {
        void a(MaterialDialog materialDialog, View view, int i, CharSequence charSequence);
    }

    public interface h {
        boolean a(MaterialDialog materialDialog, Integer[] numArr, CharSequence[] charSequenceArr);
    }

    public interface i {
        boolean a(MaterialDialog materialDialog, View view, int i, CharSequence charSequence);
    }

    protected enum j {
        REGULAR,
        SINGLE,
        MULTI;

        public static int a(j jVar) {
            int i2 = c.f2944b[jVar.ordinal()];
            if (i2 == 1) {
                return com.afollestad.materialdialogs.k.i;
            }
            if (i2 == 2) {
                return com.afollestad.materialdialogs.k.k;
            }
            if (i2 == 3) {
                return com.afollestad.materialdialogs.k.j;
            }
            throw new IllegalArgumentException("Not a valid list type");
        }
    }

    public static class k extends Error {
        public k(String str) {
            super(str);
        }
    }

    public interface l {
        void a(MaterialDialog materialDialog, com.afollestad.materialdialogs.b bVar);
    }

    @SuppressLint({"InflateParams"})
    protected MaterialDialog(d dVar) {
        super(dVar.f2945a, com.afollestad.materialdialogs.d.c(dVar));
        new Handler();
        this.h = dVar;
        this.f2959f = (MDRootLayout) LayoutInflater.from(dVar.f2945a).inflate(com.afollestad.materialdialogs.d.b(dVar), (ViewGroup) null);
        com.afollestad.materialdialogs.d.d(this);
    }

    private boolean o() {
        if (this.h.C == null) {
            return false;
        }
        Collections.sort(this.y);
        ArrayList arrayList = new ArrayList();
        for (Integer num : this.y) {
            if (num.intValue() >= 0) {
                int iIntValue = num.intValue();
                CharSequence[] charSequenceArr = this.h.l;
                if (iIntValue <= charSequenceArr.length - 1) {
                    arrayList.add(charSequenceArr[num.intValue()]);
                }
            }
        }
        h hVar = this.h.C;
        List<Integer> list = this.y;
        return hVar.a(this, (Integer[]) list.toArray(new Integer[list.size()]), (CharSequence[]) arrayList.toArray(new CharSequence[arrayList.size()]));
    }

    private boolean p(View view) {
        d dVar = this.h;
        i iVar = dVar.B;
        if (iVar == null) {
            return false;
        }
        CharSequence charSequence = null;
        int i2 = dVar.J;
        if (i2 >= 0) {
            CharSequence[] charSequenceArr = dVar.l;
            if (i2 < charSequenceArr.length) {
                charSequence = charSequenceArr[i2];
            }
        }
        return iVar.a(this, view, i2, charSequence);
    }

    @Override // com.afollestad.materialdialogs.a.c
    public void a(MaterialDialog materialDialog, View view, int i2, CharSequence charSequence) {
        if (view.isEnabled()) {
            j jVar = this.x;
            if (jVar == null || jVar == j.REGULAR) {
                if (this.h.M) {
                    dismiss();
                }
                d dVar = this.h;
                g gVar = dVar.A;
                if (gVar != null) {
                    gVar.a(this, view, i2, dVar.l[i2]);
                    return;
                }
                return;
            }
            boolean zP = false;
            if (jVar == j.MULTI) {
                CheckBox checkBox = (CheckBox) view.findViewById(com.afollestad.materialdialogs.j.f2993f);
                if (checkBox.isEnabled()) {
                    if (!(!this.y.contains(Integer.valueOf(i2)))) {
                        this.y.remove(Integer.valueOf(i2));
                        checkBox.setChecked(false);
                        if (this.h.D) {
                            o();
                            return;
                        }
                        return;
                    }
                    this.y.add(Integer.valueOf(i2));
                    if (!this.h.D) {
                        checkBox.setChecked(true);
                        return;
                    } else if (o()) {
                        checkBox.setChecked(true);
                        return;
                    } else {
                        this.y.remove(Integer.valueOf(i2));
                        return;
                    }
                }
                return;
            }
            if (jVar == j.SINGLE) {
                RadioButton radioButton = (RadioButton) view.findViewById(com.afollestad.materialdialogs.j.f2993f);
                if (radioButton.isEnabled()) {
                    d dVar2 = this.h;
                    int i3 = dVar2.J;
                    if (dVar2.M && dVar2.m == null) {
                        dismiss();
                        this.h.J = i2;
                        p(view);
                    } else if (dVar2.E) {
                        dVar2.J = i2;
                        zP = p(view);
                        this.h.J = i3;
                    } else {
                        zP = true;
                    }
                    if (zP) {
                        this.h.J = i2;
                        radioButton.setChecked(true);
                        this.h.S.notifyItemChanged(i3);
                    }
                }
            }
        }
    }

    protected final void d() {
        RecyclerView recyclerView = this.i;
        if (recyclerView == null) {
            return;
        }
        recyclerView.getViewTreeObserver().addOnGlobalLayoutListener(new a());
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (this.r != null) {
            com.afollestad.materialdialogs.p.a.f(this, this.h);
        }
        super.dismiss();
    }

    public final MDButton e(com.afollestad.materialdialogs.b bVar) {
        int i2 = c.f2943a[bVar.ordinal()];
        if (i2 != 1) {
            return i2 != 2 ? this.u : this.w;
        }
        return this.v;
    }

    public final d f() {
        return this.h;
    }

    Drawable g(com.afollestad.materialdialogs.b bVar, boolean z) {
        if (z) {
            d dVar = this.h;
            if (dVar.G0 != 0) {
                return androidx.core.content.d.f.a(dVar.f2945a.getResources(), this.h.G0, null);
            }
            Context context = dVar.f2945a;
            int i2 = com.afollestad.materialdialogs.f.j;
            Drawable drawableP = com.afollestad.materialdialogs.p.a.p(context, i2);
            return drawableP != null ? drawableP : com.afollestad.materialdialogs.p.a.p(getContext(), i2);
        }
        int i3 = c.f2943a[bVar.ordinal()];
        if (i3 == 1) {
            d dVar2 = this.h;
            if (dVar2.I0 != 0) {
                return androidx.core.content.d.f.a(dVar2.f2945a.getResources(), this.h.I0, null);
            }
            Context context2 = dVar2.f2945a;
            int i4 = com.afollestad.materialdialogs.f.g;
            Drawable drawableP2 = com.afollestad.materialdialogs.p.a.p(context2, i4);
            if (drawableP2 != null) {
                return drawableP2;
            }
            Drawable drawableP3 = com.afollestad.materialdialogs.p.a.p(getContext(), i4);
            if (Build.VERSION.SDK_INT >= 21) {
                com.afollestad.materialdialogs.p.b.a(drawableP3, this.h.h);
            }
            return drawableP3;
        }
        if (i3 != 2) {
            d dVar3 = this.h;
            if (dVar3.H0 != 0) {
                return androidx.core.content.d.f.a(dVar3.f2945a.getResources(), this.h.H0, null);
            }
            Context context3 = dVar3.f2945a;
            int i5 = com.afollestad.materialdialogs.f.h;
            Drawable drawableP4 = com.afollestad.materialdialogs.p.a.p(context3, i5);
            if (drawableP4 != null) {
                return drawableP4;
            }
            Drawable drawableP5 = com.afollestad.materialdialogs.p.a.p(getContext(), i5);
            if (Build.VERSION.SDK_INT >= 21) {
                com.afollestad.materialdialogs.p.b.a(drawableP5, this.h.h);
            }
            return drawableP5;
        }
        d dVar4 = this.h;
        if (dVar4.J0 != 0) {
            return androidx.core.content.d.f.a(dVar4.f2945a.getResources(), this.h.J0, null);
        }
        Context context4 = dVar4.f2945a;
        int i6 = com.afollestad.materialdialogs.f.f2967f;
        Drawable drawableP6 = com.afollestad.materialdialogs.p.a.p(context4, i6);
        if (drawableP6 != null) {
            return drawableP6;
        }
        Drawable drawableP7 = com.afollestad.materialdialogs.p.a.p(getContext(), i6);
        if (Build.VERSION.SDK_INT >= 21) {
            com.afollestad.materialdialogs.p.b.a(drawableP7, this.h.h);
        }
        return drawableP7;
    }

    public final EditText h() {
        return this.r;
    }

    protected final Drawable i() {
        d dVar = this.h;
        if (dVar.F0 != 0) {
            return androidx.core.content.d.f.a(dVar.f2945a.getResources(), this.h.F0, null);
        }
        Context context = dVar.f2945a;
        int i2 = com.afollestad.materialdialogs.f.x;
        Drawable drawableP = com.afollestad.materialdialogs.p.a.p(context, i2);
        return drawableP != null ? drawableP : com.afollestad.materialdialogs.p.a.p(getContext(), i2);
    }

    public RecyclerView j() {
        return this.i;
    }

    public int k() {
        d dVar = this.h;
        if (dVar.B != null) {
            return dVar.J;
        }
        return -1;
    }

    public final View l() {
        return this.f2959f;
    }

    protected void m(int i2, boolean z) {
        d dVar;
        int i3;
        TextView textView = this.s;
        if (textView != null) {
            if (this.h.o0 > 0) {
                textView.setText(String.format(Locale.getDefault(), "%d/%d", Integer.valueOf(i2), Integer.valueOf(this.h.o0)));
                this.s.setVisibility(0);
            } else {
                textView.setVisibility(8);
            }
            boolean z2 = (z && i2 == 0) || ((i3 = (dVar = this.h).o0) > 0 && i2 > i3) || i2 < dVar.n0;
            d dVar2 = this.h;
            int i4 = z2 ? dVar2.p0 : dVar2.j;
            d dVar3 = this.h;
            int i5 = z2 ? dVar3.p0 : dVar3.q;
            if (this.h.o0 > 0) {
                this.s.setTextColor(i4);
            }
            com.afollestad.materialdialogs.internal.b.d(this.r, i5);
            e(com.afollestad.materialdialogs.b.POSITIVE).setEnabled(!z2);
        }
    }

    protected final void n() {
        if (this.i == null) {
            return;
        }
        d dVar = this.h;
        CharSequence[] charSequenceArr = dVar.l;
        if ((charSequenceArr == null || charSequenceArr.length == 0) && dVar.S == null) {
            return;
        }
        if (dVar.T == null) {
            dVar.T = new LinearLayoutManager(getContext());
        }
        this.i.setLayoutManager(this.h.T);
        this.i.setAdapter(this.h.S);
        if (this.x != null) {
            ((com.afollestad.materialdialogs.a) this.h.S).f(this);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        EditText editText;
        com.afollestad.materialdialogs.b bVar = (com.afollestad.materialdialogs.b) view.getTag();
        int i2 = c.f2943a[bVar.ordinal()];
        if (i2 == 1) {
            e eVar = this.h.v;
            if (eVar != null) {
                eVar.a(this);
                this.h.v.c(this);
            }
            l lVar = this.h.y;
            if (lVar != null) {
                lVar.a(this, bVar);
            }
            if (this.h.M) {
                dismiss();
            }
        } else if (i2 == 2) {
            e eVar2 = this.h.v;
            if (eVar2 != null) {
                eVar2.a(this);
                this.h.v.b(this);
            }
            l lVar2 = this.h.x;
            if (lVar2 != null) {
                lVar2.a(this, bVar);
            }
            if (this.h.M) {
                cancel();
            }
        } else if (i2 == 3) {
            e eVar3 = this.h.v;
            if (eVar3 != null) {
                eVar3.a(this);
                this.h.v.d(this);
            }
            l lVar3 = this.h.w;
            if (lVar3 != null) {
                lVar3.a(this, bVar);
            }
            if (!this.h.E) {
                p(view);
            }
            if (!this.h.D) {
                o();
            }
            d dVar = this.h;
            f fVar = dVar.j0;
            if (fVar != null && (editText = this.r) != null && !dVar.m0) {
                fVar.a(this, editText.getText());
            }
            if (this.h.M) {
                dismiss();
            }
        }
        l lVar4 = this.h.z;
        if (lVar4 != null) {
            lVar4.a(this, bVar);
        }
    }

    @Override // com.afollestad.materialdialogs.c, android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        if (this.r != null) {
            com.afollestad.materialdialogs.p.a.u(this, this.h);
            if (this.r.getText().length() > 0) {
                EditText editText = this.r;
                editText.setSelection(editText.getText().length());
            }
        }
        super.onShow(dialogInterface);
    }

    protected void q() {
        EditText editText = this.r;
        if (editText == null) {
            return;
        }
        editText.addTextChangedListener(new b());
    }

    public final void r(TextView textView, Typeface typeface) {
        if (typeface == null) {
            return;
        }
        textView.setPaintFlags(textView.getPaintFlags() | 128);
        textView.setTypeface(typeface);
    }

    @Override // android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        this.k.setText(charSequence);
    }

    @Override // android.app.Dialog
    public void show() {
        try {
            super.show();
        } catch (WindowManager.BadTokenException unused) {
            throw new DialogException("Bad window token, you cannot show a dialog before an Activity is created or after it's hidden.");
        }
    }

    @Override // android.app.Dialog
    public final void setTitle(int i2) {
        setTitle(this.h.f2945a.getString(i2));
    }
}
