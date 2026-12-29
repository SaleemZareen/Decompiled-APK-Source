package com.jbs.hk.c.activity;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.e;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.jbs.hk.c.R;
import com.jbs.hk.c.helper.i;

/* JADX INFO: loaded from: classes.dex */
public class WalkThroughActivity extends e implements View.OnClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ViewPager f10109f;
    private TabLayout g;
    private TextView h;
    private TextView i;
    private i j;

    class a extends androidx.viewpager.widget.a {
        a() {
        }

        @Override // androidx.viewpager.widget.a
        public void a(ViewGroup viewGroup, int i, Object obj) {
            viewGroup.removeView((LinearLayout) obj);
        }

        @Override // androidx.viewpager.widget.a
        public int d() {
            return 4;
        }

        @Override // androidx.viewpager.widget.a
        public Object h(View view, int i) {
            int i2;
            if (i == 0) {
                i2 = R.id.layout_1;
            } else if (i == 1) {
                i2 = R.id.layout_2;
            } else if (i != 2) {
                i2 = i != 3 ? 0 : R.id.layout_4;
            } else {
                i2 = R.id.layout_3;
            }
            return WalkThroughActivity.this.findViewById(i2);
        }

        @Override // androidx.viewpager.widget.a
        public boolean j(View view, Object obj) {
            return view == ((View) obj);
        }
    }

    private void i() {
        this.f10109f = (ViewPager) findViewById(R.id.viewpager);
        this.g = (TabLayout) findViewById(R.id.tabDots);
        this.h = (TextView) findViewById(R.id.btn_next);
        this.i = (TextView) findViewById(R.id.btn_skip);
    }

    private void j() {
        this.f10109f.setOffscreenPageLimit(4);
        this.f10109f.setAdapter(new a());
        this.g.setupWithViewPager(this.f10109f);
    }

    private void k() {
        this.h.setOnClickListener(this);
        this.i.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id != R.id.btn_next) {
            if (id != R.id.btn_skip) {
                return;
            }
            this.j.X0(true);
            finish();
            return;
        }
        if (this.f10109f.getCurrentItem() == 1) {
            this.f10109f.setCurrentItem(2);
            return;
        }
        if (this.f10109f.getCurrentItem() == 2) {
            this.f10109f.setCurrentItem(3);
            return;
        }
        if (this.f10109f.getCurrentItem() == 0) {
            this.f10109f.setCurrentItem(1);
        } else if (this.f10109f.getCurrentItem() == 3) {
            this.j.X0(true);
            finish();
        }
    }

    @Override // androidx.appcompat.app.e, androidx.fragment.app.c, androidx.activity.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_walkthrough);
        i();
        this.j = new i(this);
        j();
        k();
    }
}
