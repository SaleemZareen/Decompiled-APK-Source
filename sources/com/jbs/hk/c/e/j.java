package com.jbs.hk.c.e;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.jbs.hk.c.R;
import com.jbs.hk.c.database.Hkb_account;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: BrandAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
public class j extends RecyclerView.g<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.jbs.hk.c.c.e f10369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<Hkb_account> f10370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f10371c;

    /* JADX INFO: compiled from: BrandAdapter.java */
    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f10372f;

        a(int i) {
            this.f10372f = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            j.this.f10369a.y(((Hkb_account) j.this.f10370b.get(this.f10372f)).getTitle());
        }
    }

    /* JADX INFO: compiled from: BrandAdapter.java */
    public class b extends RecyclerView.c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CircleImageView f10373a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private TextView f10374b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private View f10375c;

        public b(j jVar, View view) {
            super(view);
            this.f10375c = view;
            this.f10374b = (TextView) view.findViewById(R.id.tv_bank_name);
            this.f10373a = (CircleImageView) view.findViewById(R.id.iv_bank_icon);
        }
    }

    public j(Context context, List<Hkb_account> list, com.jbs.hk.c.c.e eVar) {
        this.f10371c = context;
        this.f10370b = list;
        new HashMap();
        this.f10369a = eVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i) {
        bVar.f10374b.setText(this.f10370b.get(i).getTitle());
        bVar.f10373a.setImageResource(com.jbs.hk.c.k.n.E(this.f10370b.get(i).getBoxicon(), this.f10371c));
        bVar.f10375c.setOnClickListener(new a(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(this, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.list_item_abank, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int getItemCount() {
        return this.f10370b.size();
    }
}
