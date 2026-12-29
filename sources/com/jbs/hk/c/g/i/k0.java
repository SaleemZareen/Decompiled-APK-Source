package com.jbs.hk.c.g.i;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.jbs.hk.c.R;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: FragmentNitDetails.java */
/* JADX INFO: loaded from: classes2.dex */
public class k0 extends Fragment implements View.OnClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    TextView f10842f;
    TextView g;
    View h;
    Long i;
    String j;

    public void A() {
        this.i = Long.valueOf(getArguments().getLong("nicDetails_id", 0L));
        this.j = getArguments().getString("nicDetails_title", BuildConfig.FLAVOR);
        String string = getArguments().getString("nicDetails_content", BuildConfig.FLAVOR);
        com.jbs.hk.c.helper.k.b(getActivity(), "scr95");
        com.jbs.hk.c.helper.k.a(this.j);
        this.g.setText(string);
    }

    public void B(View view) {
        this.f10842f = (TextView) view.findViewById(R.id.interested_btn);
        this.g = (TextView) view.findViewById(R.id.nit_text);
    }

    public void C() {
        this.f10842f.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.interested_btn) {
            l0 l0Var = new l0();
            Bundle bundle = new Bundle();
            bundle.putLong("nicDetails_id", this.i.longValue());
            bundle.putString("nicDetails_title", this.j);
            l0Var.setArguments(bundle);
            com.jbs.hk.c.a.a.i(l0Var);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getArguments();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_nit_details, viewGroup, false);
        this.h = viewInflate;
        B(viewInflate);
        A();
        C();
        return this.h;
    }
}
