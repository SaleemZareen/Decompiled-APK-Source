package com.jbs.hk.c.g.i;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.tabs.TabLayout;
import com.jbs.hk.c.R;
import java.util.ArrayList;
import java.util.List;
import me.zhanghai.android.materialprogressbar.BuildConfig;
import org.json.JSONObject;

/* JADX INFO: compiled from: FragmentNit.java */
/* JADX INFO: loaded from: classes2.dex */
public class j0 extends com.jbs.hk.c.a.b implements View.OnClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    View f10839f;
    TabLayout g;
    RecyclerView h;
    ProgressBar i;
    public com.jbs.hk.c.l.h j;
    List<com.jbs.hk.c.i.u.b> k = new ArrayList();
    Long l;

    /* JADX INFO: compiled from: FragmentNit.java */
    class a implements com.jbs.hk.c.c.y {
        a() {
        }

        @Override // com.jbs.hk.c.c.y
        public void a(String str) {
            j0.this.i.setVisibility(8);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.jbs.hk.c.c.y
        public <T> T[] z(T t) {
            try {
                JSONObject jSONObject = (JSONObject) t;
                if (jSONObject.getJSONArray("data") != null) {
                    for (int i = 0; i < jSONObject.getJSONArray("data").length(); i++) {
                        JSONObject jSONObject2 = new JSONObject(jSONObject.getJSONArray("data").get(i).toString());
                        com.jbs.hk.c.i.u.b bVar = new com.jbs.hk.c.i.u.b();
                        bVar.d(jSONObject2.getInt("id"));
                        JSONObject jSONObject3 = new JSONObject(jSONObject2.getJSONObject("attributes").toString());
                        JSONObject jSONObject4 = new JSONObject(new JSONObject(new JSONObject(jSONObject3.getJSONObject("logo").toString()).getJSONObject("data").toString()).getJSONObject("attributes").toString());
                        Log.d("formatOBJ", jSONObject4.get("url").toString());
                        com.jbs.hk.c.i.u.a aVar = new com.jbs.hk.c.i.u.a();
                        aVar.f(jSONObject3.getString("Title"));
                        aVar.d(jSONObject3.getString("Content"));
                        aVar.e(com.jbs.hk.c.app.a.f10117d + jSONObject4.get("url").toString());
                        bVar.c(aVar);
                        j0.this.k.add(bVar);
                    }
                }
                j0.this.D();
                return null;
            } catch (Exception e2) {
                Log.d("NIT", "ERROR :" + e2.toString());
                return null;
            }
        }
    }

    public void A() {
        this.k.clear();
        this.j.k(new a(), this.l.intValue());
    }

    public void B() {
        com.jbs.hk.c.helper.k.b(getActivity(), "scr95");
        this.g.setVisibility(8);
        this.l = Long.valueOf(getArguments().getLong("partnerResponse_id", 0L));
        com.jbs.hk.c.helper.k.a(getArguments().getString("partnerResponse_title", BuildConfig.FLAVOR));
        Log.d("NITFrag", "id : " + this.l);
        this.i.setVisibility(0);
        this.j = new com.jbs.hk.c.l.h();
    }

    public void C(View view) {
        this.h = (RecyclerView) view.findViewById(R.id.rv_nit_list);
        this.g = (TabLayout) getActivity().findViewById(R.id.tab_layout);
        this.i = (ProgressBar) view.findViewById(R.id.progress_circle);
    }

    public void D() {
        if (getActivity() != null) {
            this.i.setVisibility(8);
            com.jbs.hk.c.e.c0 c0Var = new com.jbs.hk.c.e.c0(getContext(), this.k);
            this.h.setLayoutManager(new LinearLayoutManager(getContext()));
            this.h.setAdapter(c0Var);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getId();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_nit, viewGroup, false);
        this.f10839f = viewInflate;
        C(viewInflate);
        B();
        A();
        return this.f10839f;
    }
}
