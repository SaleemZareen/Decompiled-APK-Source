package com.jbs.hk.c.e;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.jbs.hk.c.R;
import com.jbs.hk.c.components.CustomImageView;
import com.jbs.hk.c.database.Hkb_category;
import java.util.List;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: NoBudgetAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
public class d0 extends RecyclerView.g<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<Hkb_category> f10290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f10291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.jbs.hk.c.c.h f10292c;

    /* JADX INFO: compiled from: NoBudgetAdapter.java */
    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f10293f;

        a(int i) {
            this.f10293f = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d0.this.f10292c.q(((Hkb_category) d0.this.f10290a.get(this.f10293f)).getId().longValue(), BuildConfig.FLAVOR, null);
        }
    }

    /* JADX INFO: compiled from: NoBudgetAdapter.java */
    public class b extends RecyclerView.c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CustomImageView f10294a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private TextView f10295b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private TextView f10296c;

        public b(d0 d0Var, View view) {
            super(view);
            this.f10295b = (TextView) view.findViewById(R.id.tv_category_name);
            this.f10296c = (TextView) view.findViewById(R.id.tv_budget_spent);
            this.f10294a = (CustomImageView) view.findViewById(R.id.iv_category_image);
        }
    }

    public d0(Context context, List<Hkb_category> list, com.jbs.hk.c.c.h hVar) {
        this.f10291b = context;
        this.f10290a = list;
        this.f10292c = hVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i) {
        bVar.itemView.setOnClickListener(new a(i));
        bVar.f10294a.setImageResource(com.jbs.hk.c.k.n.E(this.f10290a.get(i).getBox_icon(), this.f10291b));
        bVar.f10295b.setText(this.f10290a.get(i).getTitile());
        bVar.f10296c.setText(String.format("You spent %s", Double.valueOf(this.f10290a.get(i).getBalance_amount())));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(this, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.list_item_no_budget, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int getItemCount() {
        return this.f10290a.size();
    }
}
