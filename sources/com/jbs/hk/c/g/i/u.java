package com.jbs.hk.c.g.i;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.jbs.hk.c.R;
import com.jbs.hk.c.database.Hkb_category;
import com.orm.SugarRecord;
import java.util.ArrayList;
import java.util.List;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: FragmentChooseCategory.java */
/* JADX INFO: loaded from: classes2.dex */
public class u extends com.jbs.hk.c.a.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RecyclerView f10924f;
    private LinearLayout g;

    /* JADX INFO: compiled from: FragmentChooseCategory.java */
    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f10925a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        List<Hkb_category> f10926b;

        public a(u uVar, String str, List<Hkb_category> list) {
            this.f10925a = str;
            this.f10926b = list;
        }

        public List<Hkb_category> a() {
            return this.f10926b;
        }

        public String b() {
            return this.f10925a;
        }
    }

    private void A() {
        com.jbs.hk.c.helper.k.b(getActivity(), "SCR3");
    }

    private void B(View view) {
        this.f10924f = (RecyclerView) view.findViewById(R.id.rv_category);
        this.g = (LinearLayout) view.findViewById(R.id.ll_main);
    }

    private void C() {
        com.jbs.hk.c.e.q qVar = new com.jbs.hk.c.e.q(getActivity(), new ArrayList(), BuildConfig.FLAVOR);
        this.f10924f.setLayoutManager(new LinearLayoutManager(getActivity()));
        ArrayList arrayList = new ArrayList();
        arrayList.add(new a(this, "Entertainment", SugarRecord.findWithQuery(Hkb_category.class, "select * from hkbcategory limit 4", new String[0])));
        arrayList.add(new a(this, "General", SugarRecord.findWithQuery(Hkb_category.class, "select * from hkbcategory limit 4", new String[0])));
        arrayList.add(new a(this, "Entertainment", SugarRecord.findWithQuery(Hkb_category.class, "select * from hkbcategory limit 4", new String[0])));
        arrayList.add(new a(this, "Eating out", SugarRecord.findWithQuery(Hkb_category.class, "select * from hkbcategory limit 4", new String[0])));
        qVar.a(arrayList);
        this.f10924f.setAdapter(qVar);
    }

    private void D() {
        com.jbs.hk.c.k.h.a(getActivity(), this.g, 0);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_choose_category, viewGroup, false);
        B(viewInflate);
        A();
        C();
        D();
        return viewInflate;
    }
}
