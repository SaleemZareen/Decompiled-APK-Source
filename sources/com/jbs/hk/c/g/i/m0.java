package com.jbs.hk.c.g.i;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.jbs.hk.c.R;
import java.util.HashMap;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: FragmentNitSuccess.java */
/* JADX INFO: loaded from: classes2.dex */
public class m0 extends Fragment implements View.OnClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    View f10871f;
    com.jbs.hk.c.helper.i g;
    TextView h;
    TextView i;

    public void A() {
        com.jbs.hk.c.helper.k.b(getActivity(), "scr96");
        com.jbs.hk.c.helper.k.a(getArguments().getString("nicDetails_title", BuildConfig.FLAVOR));
        HashMap<String, String> mapQ = this.g.Q();
        if (mapQ != null) {
            this.h.setText(mapQ.get("name") + "!");
        }
    }

    public void B(View view) {
        this.g = new com.jbs.hk.c.helper.i(getContext());
        this.h = (TextView) view.findViewById(R.id.tv_congrats_username);
        this.i = (TextView) view.findViewById(R.id.submitBtn);
    }

    public void C() {
        this.i.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.submitBtn) {
            com.jbs.hk.c.a.a.q();
            com.jbs.hk.c.a.a.q();
            com.jbs.hk.c.a.a.q();
            com.jbs.hk.c.a.a.q();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_nit_success, viewGroup, false);
        this.f10871f = viewInflate;
        B(viewInflate);
        A();
        C();
        return this.f10871f;
    }
}
