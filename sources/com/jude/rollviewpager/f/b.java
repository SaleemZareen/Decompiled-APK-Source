package com.jude.rollviewpager.f;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: compiled from: StaticPagerAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b extends androidx.viewpager.widget.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList<View> f11281c = new ArrayList<>();

    private View u(ViewGroup viewGroup, int i) {
        for (View view : this.f11281c) {
            if (((Integer) view.getTag()).intValue() == i && view.getParent() == null) {
                return view;
            }
        }
        View viewV = v(viewGroup, i);
        viewV.setTag(Integer.valueOf(i));
        this.f11281c.add(viewV);
        return viewV;
    }

    @Override // androidx.viewpager.widget.a
    public void a(ViewGroup viewGroup, int i, Object obj) {
        viewGroup.removeView((View) obj);
    }

    @Override // androidx.viewpager.widget.a
    public int e(Object obj) {
        return -2;
    }

    @Override // androidx.viewpager.widget.a
    public Object i(ViewGroup viewGroup, int i) {
        View viewU = u(viewGroup, i);
        viewGroup.addView(viewU);
        w(viewU, i);
        return viewU;
    }

    @Override // androidx.viewpager.widget.a
    public boolean j(View view, Object obj) {
        return view == obj;
    }

    public abstract View v(ViewGroup viewGroup, int i);

    public void w(View view, int i) {
    }
}
