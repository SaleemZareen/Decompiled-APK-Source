package com.goodiebag.pinview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public class Pinview extends LinearLayout implements TextWatcher, View.OnFocusChangeListener, View.OnKeyListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f4440f;
    private int g;
    private List<EditText> h;
    private int i;
    private int j;
    private int k;
    private boolean l;
    private boolean m;
    private int n;
    private boolean o;
    private String p;
    private f q;
    private boolean r;
    private h s;
    private boolean t;
    private boolean u;
    View.OnClickListener v;
    View w;
    InputFilter[] x;
    LinearLayout.LayoutParams y;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean z;
            Iterator it = Pinview.this.h.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                EditText editText = (EditText) it.next();
                if (editText.length() == 0) {
                    editText.requestFocus();
                    if (Pinview.this.u) {
                        ((InputMethodManager) Pinview.this.getContext().getSystemService("input_method")).toggleSoftInput(2, 1);
                    }
                    z = true;
                    break;
                }
            }
            if (!z && Pinview.this.h.size() > 0) {
                ((EditText) Pinview.this.h.get(Pinview.this.h.size() - 1)).requestFocus();
            }
            Pinview pinview = Pinview.this;
            View.OnClickListener onClickListener = pinview.v;
            if (onClickListener != null) {
                onClickListener.onClick(pinview);
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ((InputMethodManager) Pinview.this.getContext().getSystemService("input_method")).toggleSoftInput(2, 1);
        }
    }

    class c implements View.OnTouchListener {
        c() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            Pinview.this.m = false;
            return false;
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f4444f;

        d(int i) {
            this.f4444f = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((EditText) Pinview.this.h.get(this.f4444f + 1)).requestFocus();
        }
    }

    static /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f4445a;

        static {
            int[] iArr = new int[f.values().length];
            f4445a = iArr;
            try {
                iArr[f.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4445a[f.TEXT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public enum f {
        TEXT,
        NUMBER
    }

    public interface h {
        void a(Pinview pinview, boolean z);
    }

    public Pinview(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void d() {
        removeAllViews();
        this.h.clear();
        for (int i = 0; i < this.g; i++) {
            EditText editText = new EditText(getContext());
            this.h.add(i, editText);
            addView(editText);
            e(editText, BuildConfig.FLAVOR + i);
        }
        h();
    }

    private void e(EditText editText, String str) {
        LinearLayout.LayoutParams layoutParams = this.y;
        int i = this.k;
        layoutParams.setMargins(i / 2, i / 2, i / 2, i / 2);
        this.x[0] = new InputFilter.LengthFilter(1);
        editText.setFilters(this.x);
        editText.setLayoutParams(this.y);
        editText.setGravity(17);
        editText.setCursorVisible(this.l);
        if (!this.l) {
            editText.setClickable(false);
            editText.setHint(this.p);
            editText.setOnTouchListener(new c());
        }
        editText.setBackgroundResource(this.n);
        editText.setPadding(0, 0, 0, 0);
        editText.setTag(str);
        editText.setInputType(e.f4445a[this.q.ordinal()] != 1 ? 1 : 2);
        editText.addTextChangedListener(this);
        editText.setOnFocusChangeListener(this);
        editText.setOnKeyListener(this);
    }

    private void f(Context context, AttributeSet attributeSet, int i) {
        removeAllViews();
        float f2 = this.j;
        float f3 = this.f4440f;
        this.j = (int) (f2 * f3);
        this.i = (int) (this.i * f3);
        this.k = (int) (this.k * f3);
        setWillNotDraw(false);
        g(context, attributeSet, i);
        this.y = new LinearLayout.LayoutParams(this.i, this.j);
        setOrientation(0);
        d();
        super.setOnClickListener(new a());
        if (this.h.get(0) == null || !this.u) {
            return;
        }
        this.h.get(0).postDelayed(new b(), 200L);
    }

    private void g(Context context, AttributeSet attributeSet, int i) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.goodiebag.pinview.b.f4450a, i, 0);
            this.n = typedArrayObtainStyledAttributes.getResourceId(com.goodiebag.pinview.b.g, this.n);
            this.g = typedArrayObtainStyledAttributes.getInt(com.goodiebag.pinview.b.i, this.g);
            this.j = (int) typedArrayObtainStyledAttributes.getDimension(com.goodiebag.pinview.b.h, this.j);
            this.i = (int) typedArrayObtainStyledAttributes.getDimension(com.goodiebag.pinview.b.j, this.i);
            this.k = (int) typedArrayObtainStyledAttributes.getDimension(com.goodiebag.pinview.b.k, this.k);
            this.l = typedArrayObtainStyledAttributes.getBoolean(com.goodiebag.pinview.b.f4451b, this.l);
            this.o = typedArrayObtainStyledAttributes.getBoolean(com.goodiebag.pinview.b.f4455f, this.o);
            this.u = typedArrayObtainStyledAttributes.getBoolean(com.goodiebag.pinview.b.f4452c, this.u);
            this.p = typedArrayObtainStyledAttributes.getString(com.goodiebag.pinview.b.f4453d);
            this.q = f.values()[typedArrayObtainStyledAttributes.getInt(com.goodiebag.pinview.b.f4454e, 0)];
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private int getIndexOfCurrentFocus() {
        return this.h.indexOf(this.w);
    }

    private void h() {
        a aVar = null;
        if (this.o) {
            for (EditText editText : this.h) {
                editText.removeTextChangedListener(this);
                editText.setTransformationMethod(new g(this, aVar));
                editText.addTextChangedListener(this);
            }
            return;
        }
        for (EditText editText2 : this.h) {
            editText2.removeTextChangedListener(this);
            editText2.setTransformationMethod(null);
            editText2.addTextChangedListener(this);
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public String getHint() {
        return this.p;
    }

    public f getInputType() {
        return this.q;
    }

    public int getPinBackground() {
        return this.n;
    }

    public int getPinHeight() {
        return this.j;
    }

    public int getPinLength() {
        return this.g;
    }

    public int getPinWidth() {
        return this.i;
    }

    public int getSplitWidth() {
        return this.k;
    }

    public String getValue() {
        StringBuilder sb = new StringBuilder();
        Iterator<EditText> it = this.h.iterator();
        while (it.hasNext()) {
            sb.append(it.next().getText().toString());
        }
        return sb.toString();
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        if (!z || this.l) {
            if (z && this.l) {
                this.w = view;
                return;
            } else {
                view.clearFocus();
                return;
            }
        }
        if (this.m) {
            this.w = view;
            this.m = false;
            return;
        }
        for (EditText editText : this.h) {
            if (editText.length() == 0) {
                if (editText != view) {
                    editText.requestFocus();
                    return;
                } else {
                    this.w = view;
                    return;
                }
            }
        }
        List<EditText> list = this.h;
        if (list.get(list.size() - 1) == view) {
            this.w = view;
        } else {
            List<EditText> list2 = this.h;
            list2.get(list2.size() - 1).requestFocus();
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 67) {
            return false;
        }
        int indexOfCurrentFocus = getIndexOfCurrentFocus();
        if ((this.q == f.NUMBER && indexOfCurrentFocus == this.g - 1 && this.r) || (this.o && indexOfCurrentFocus == this.g - 1 && this.r)) {
            if (this.h.get(indexOfCurrentFocus).length() > 0) {
                this.h.get(indexOfCurrentFocus).setText(BuildConfig.FLAVOR);
            }
            this.r = false;
        } else if (indexOfCurrentFocus > 0) {
            this.m = true;
            if (this.h.get(indexOfCurrentFocus).length() == 0) {
                this.h.get(indexOfCurrentFocus - 1).requestFocus();
                this.h.get(indexOfCurrentFocus).setText(BuildConfig.FLAVOR);
            } else {
                this.h.get(indexOfCurrentFocus).setText(BuildConfig.FLAVOR);
            }
        } else if (this.h.get(indexOfCurrentFocus).getText().length() > 0) {
            this.h.get(indexOfCurrentFocus).setText(BuildConfig.FLAVOR);
        }
        return true;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        h hVar;
        if (charSequence.length() == 1 && this.w != null) {
            int indexOfCurrentFocus = getIndexOfCurrentFocus();
            if (indexOfCurrentFocus < this.g - 1) {
                postDelayed(new d(indexOfCurrentFocus), this.o ? 25L : 1L);
            }
            int i4 = this.g;
            if ((indexOfCurrentFocus == i4 - 1 && this.q == f.NUMBER) || (indexOfCurrentFocus == i4 - 1 && this.o)) {
                this.r = true;
            }
        } else if (charSequence.length() == 0) {
            int indexOfCurrentFocus2 = getIndexOfCurrentFocus();
            this.m = true;
            if (this.h.get(indexOfCurrentFocus2).getText().length() > 0) {
                this.h.get(indexOfCurrentFocus2).setText(BuildConfig.FLAVOR);
            }
        }
        for (int i5 = 0; i5 < this.g && this.h.get(i5).getText().length() >= 1; i5++) {
            if (!this.t && i5 + 1 == this.g && (hVar = this.s) != null) {
                hVar.a(this, true);
            }
        }
    }

    public void setHint(String str) {
        this.p = str;
        Iterator<EditText> it = this.h.iterator();
        while (it.hasNext()) {
            it.next().setHint(str);
        }
    }

    public void setInputType(f fVar) {
        this.q = fVar;
        for (EditText editText : this.h) {
            int i = e.f4445a[fVar.ordinal()] != 1 ? 1 : 2;
            if (this.o) {
                if (fVar == f.NUMBER) {
                    i = 18;
                } else if (fVar == f.TEXT) {
                    i = 129;
                }
            }
            editText.setInputType(i);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.v = onClickListener;
    }

    public void setPassword(boolean z) {
        this.o = z;
        h();
    }

    public void setPinBackgroundRes(int i) {
        this.n = i;
        Iterator<EditText> it = this.h.iterator();
        while (it.hasNext()) {
            it.next().setBackgroundResource(i);
        }
    }

    public void setPinHeight(int i) {
        this.j = i;
        this.y.height = i;
        Iterator<EditText> it = this.h.iterator();
        while (it.hasNext()) {
            it.next().setLayoutParams(this.y);
        }
    }

    public void setPinLength(int i) {
        this.g = i;
        d();
    }

    public void setPinViewEventListener(h hVar) {
        this.s = hVar;
    }

    public void setPinWidth(int i) {
        this.i = i;
        this.y.width = i;
        Iterator<EditText> it = this.h.iterator();
        while (it.hasNext()) {
            it.next().setLayoutParams(this.y);
        }
    }

    public void setSplitWidth(int i) {
        this.k = i;
        int i2 = i / 2;
        this.y.setMargins(i2, i2, i2, i2);
        Iterator<EditText> it = this.h.iterator();
        while (it.hasNext()) {
            it.next().setLayoutParams(this.y);
        }
    }

    public void setValue(String str) {
        this.t = true;
        if (this.q != f.NUMBER || str.matches("[0-9]+")) {
            int i = -1;
            for (int i2 = 0; i2 < this.h.size(); i2++) {
                if (str.length() > i2) {
                    this.h.get(i2).setText(Character.valueOf(str.charAt(i2)).toString());
                    i = i2;
                } else {
                    this.h.get(i2).setText(BuildConfig.FLAVOR);
                }
            }
            int i3 = this.g;
            if (i3 > 0) {
                if (i < i3 - 1) {
                    this.w = this.h.get(i + 1);
                } else {
                    this.w = this.h.get(i3 - 1);
                    if (this.q == f.NUMBER || this.o) {
                        this.r = true;
                    }
                    h hVar = this.s;
                    if (hVar != null) {
                        hVar.a(this, false);
                    }
                }
                this.w.requestFocus();
            }
            this.t = false;
        }
    }

    private class g implements TransformationMethod {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private char f4447f;

        private class a implements CharSequence {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private final CharSequence f4448f;

            public a(CharSequence charSequence) {
                this.f4448f = charSequence;
            }

            @Override // java.lang.CharSequence
            public char charAt(int i) {
                return g.this.f4447f;
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.f4448f.length();
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int i, int i2) {
                return g.this.new a(this.f4448f.subSequence(i, i2));
            }
        }

        private g(Pinview pinview) {
            this.f4447f = (char) 8226;
        }

        @Override // android.text.method.TransformationMethod
        public CharSequence getTransformation(CharSequence charSequence, View view) {
            return new a(charSequence);
        }

        @Override // android.text.method.TransformationMethod
        public void onFocusChanged(View view, CharSequence charSequence, boolean z, int i, Rect rect) {
        }

        /* synthetic */ g(Pinview pinview, a aVar) {
            this(pinview);
        }
    }

    public Pinview(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f4440f = getContext().getResources().getDisplayMetrics().density;
        this.g = 4;
        this.h = new ArrayList();
        this.i = 50;
        this.j = 50;
        this.k = 20;
        this.l = false;
        this.m = false;
        this.n = com.goodiebag.pinview.a.f4449a;
        this.o = false;
        this.p = BuildConfig.FLAVOR;
        this.q = f.TEXT;
        this.r = false;
        this.t = false;
        this.u = true;
        this.w = null;
        this.x = new InputFilter[1];
        setGravity(17);
        f(context, attributeSet, i);
    }
}
