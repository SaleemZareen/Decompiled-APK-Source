package com.afollestad.materialdialogs;

import android.annotation.TargetApi;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: DefaultRvAdapter.java */
/* JADX INFO: loaded from: classes.dex */
class a extends RecyclerView.g<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MaterialDialog f2952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f2954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f2955d;

    /* JADX INFO: renamed from: com.afollestad.materialdialogs.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultRvAdapter.java */
    static /* synthetic */ class C0108a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2956a;

        static {
            int[] iArr = new int[MaterialDialog.j.values().length];
            f2956a = iArr;
            try {
                iArr[MaterialDialog.j.SINGLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2956a[MaterialDialog.j.MULTI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: DefaultRvAdapter.java */
    public static class b extends RecyclerView.c0 implements View.OnClickListener {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final CompoundButton f2957f;
        final TextView g;
        final a h;

        public b(View view, a aVar) {
            super(view);
            this.f2957f = (CompoundButton) view.findViewById(j.f2993f);
            this.g = (TextView) view.findViewById(j.m);
            this.h = aVar;
            view.setOnClickListener(this);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.h.f2955d != null) {
                CharSequence charSequence = null;
                if (this.h.f2952a.h.l != null && getAdapterPosition() < this.h.f2952a.h.l.length) {
                    charSequence = this.h.f2952a.h.l[getAdapterPosition()];
                }
                this.h.f2955d.a(this.h.f2952a, view, getAdapterPosition(), charSequence);
            }
        }
    }

    /* JADX INFO: compiled from: DefaultRvAdapter.java */
    public interface c {
        void a(MaterialDialog materialDialog, View view, int i, CharSequence charSequence);
    }

    public a(MaterialDialog materialDialog, int i) {
        this.f2952a = materialDialog;
        this.f2953b = i;
        this.f2954c = materialDialog.h.f2950f;
    }

    @TargetApi(17)
    private boolean c() {
        return Build.VERSION.SDK_INT >= 17 && this.f2952a.f().g().getResources().getConfiguration().getLayoutDirection() == 1;
    }

    @TargetApi(17)
    private void g(ViewGroup viewGroup) {
        ((LinearLayout) viewGroup).setGravity(this.f2954c.a() | 16);
        if (viewGroup.getChildCount() == 2) {
            if (this.f2954c == e.END && !c() && (viewGroup.getChildAt(0) instanceof CompoundButton)) {
                View view = (CompoundButton) viewGroup.getChildAt(0);
                viewGroup.removeView(view);
                TextView textView = (TextView) viewGroup.getChildAt(0);
                viewGroup.removeView(textView);
                textView.setPadding(textView.getPaddingRight(), textView.getPaddingTop(), textView.getPaddingLeft(), textView.getPaddingBottom());
                viewGroup.addView(textView);
                viewGroup.addView(view);
                return;
            }
            if (this.f2954c == e.START && c() && (viewGroup.getChildAt(1) instanceof CompoundButton)) {
                View view2 = (CompoundButton) viewGroup.getChildAt(1);
                viewGroup.removeView(view2);
                TextView textView2 = (TextView) viewGroup.getChildAt(0);
                viewGroup.removeView(textView2);
                textView2.setPadding(textView2.getPaddingRight(), textView2.getPaddingTop(), textView2.getPaddingRight(), textView2.getPaddingBottom());
                viewGroup.addView(view2);
                viewGroup.addView(textView2);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i) {
        View view = bVar.itemView;
        boolean zH = com.afollestad.materialdialogs.p.a.h(Integer.valueOf(i), this.f2952a.h.L);
        int i2 = C0108a.f2956a[this.f2952a.x.ordinal()];
        if (i2 == 1) {
            RadioButton radioButton = (RadioButton) bVar.f2957f;
            MaterialDialog.d dVar = this.f2952a.h;
            boolean z = dVar.J == i;
            com.afollestad.materialdialogs.internal.b.g(radioButton, dVar.q);
            radioButton.setChecked(z);
            radioButton.setEnabled(!zH);
        } else if (i2 == 2) {
            CheckBox checkBox = (CheckBox) bVar.f2957f;
            boolean zContains = this.f2952a.y.contains(Integer.valueOf(i));
            com.afollestad.materialdialogs.internal.b.c(checkBox, this.f2952a.h.q);
            checkBox.setChecked(zContains);
            checkBox.setEnabled(!zH);
        }
        bVar.g.setText(this.f2952a.h.l[i]);
        bVar.g.setTextColor(this.f2952a.h.c0);
        MaterialDialog materialDialog = this.f2952a;
        materialDialog.r(bVar.g, materialDialog.h.N);
        ViewGroup viewGroup = (ViewGroup) view;
        g(viewGroup);
        int[] iArr = this.f2952a.h.q0;
        if (iArr != null) {
            if (i < iArr.length) {
                view.setId(iArr[i]);
            } else {
                view.setId(-1);
            }
        }
        if (Build.VERSION.SDK_INT < 21 || viewGroup.getChildCount() != 2) {
            return;
        }
        if (viewGroup.getChildAt(0) instanceof CompoundButton) {
            viewGroup.getChildAt(0).setBackground(null);
        } else if (viewGroup.getChildAt(1) instanceof CompoundButton) {
            viewGroup.getChildAt(1).setBackground(null);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(this.f2953b, viewGroup, false);
        com.afollestad.materialdialogs.p.a.t(viewInflate, this.f2952a.i());
        return new b(viewInflate, this);
    }

    public void f(c cVar) {
        this.f2955d = cVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int getItemCount() {
        CharSequence[] charSequenceArr = this.f2952a.h.l;
        if (charSequenceArr != null) {
            return charSequenceArr.length;
        }
        return 0;
    }
}
