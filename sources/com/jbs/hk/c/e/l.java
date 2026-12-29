package com.jbs.hk.c.e;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.jbs.hk.c.R;
import com.jbs.hk.c.activity.TransactionActivity;
import com.jbs.hk.c.database.Hkb_category;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: CategoriesAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
public class l extends RecyclerView.g<RecyclerView.c0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f10405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<Hkb_category> f10406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f10407c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f10409e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f10410f;
    private com.jbs.hk.c.c.h h;
    private String i;
    private int j;
    private com.bumptech.glide.p.f k;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f10408d = -1;
    private List<d> g = new ArrayList();

    /* JADX INFO: compiled from: CategoriesAdapter.java */
    class a implements View.OnClickListener {
        a(l lVar) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.jbs.hk.c.a.a.i(new com.jbs.hk.c.g.i.u());
        }
    }

    /* JADX INFO: compiled from: CategoriesAdapter.java */
    class b implements View.OnClickListener {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f10411f;
        final /* synthetic */ Hkb_category g;

        b(int i, Hkb_category hkb_category) {
            this.f10411f = i;
            this.g = hkb_category;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            l.this.j = this.f10411f;
            l lVar = l.this;
            lVar.f10409e = ((Hkb_category) lVar.f10406b.get(this.f10411f)).getId().longValue();
            l.this.i = this.g.getTitile();
            l.this.f10410f = this.g.getParentid();
            Log.d("parent_cat_adapter)", String.valueOf(l.this.f10410f));
            l.this.h.q(this.g.getId().longValue(), this.g.getBox_icon(), this.g.getBox_color());
            l.this.notifyItemChanged(this.f10411f);
            l lVar2 = l.this;
            lVar2.notifyItemChanged(lVar2.f10408d);
            l.this.f10408d = this.f10411f;
            TransactionActivity.v.a(this.g.getTitile(), this.g.getId().longValue(), l.this.f10408d);
        }
    }

    /* JADX INFO: compiled from: CategoriesAdapter.java */
    public class c extends RecyclerView.c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private TextView f10412a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ImageView f10413b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private RelativeLayout f10414c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private RelativeLayout f10415d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private View f10416e;

        public c(l lVar, View view) {
            super(view);
            this.f10416e = view;
            this.f10413b = (ImageView) view.findViewById(R.id.iv_category);
            this.f10412a = (TextView) view.findViewById(R.id.tv_category);
            this.f10414c = (RelativeLayout) view.findViewById(R.id.rl_background_stroke);
            this.f10415d = (RelativeLayout) view.findViewById(R.id.rl_background_solid);
        }
    }

    /* JADX INFO: compiled from: CategoriesAdapter.java */
    public static class d extends RecyclerView.c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final RelativeLayout f10417a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private TextView f10418b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ImageView f10419c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private RelativeLayout f10420d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private RelativeLayout f10421e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private View f10422f;

        public d(View view) {
            super(view);
            this.f10422f = view;
            this.f10419c = (ImageView) view.findViewById(R.id.iv_category);
            this.f10418b = (TextView) view.findViewById(R.id.tv_category);
            this.f10420d = (RelativeLayout) view.findViewById(R.id.rl_background_stroke);
            this.f10421e = (RelativeLayout) view.findViewById(R.id.rl_background_solid);
            this.f10417a = (RelativeLayout) view.findViewById(R.id.rl_main);
        }
    }

    public l(Context context, List<Hkb_category> list, com.jbs.hk.c.c.h hVar, boolean z) {
        this.f10407c = context;
        this.f10406b = list;
        this.h = hVar;
        this.f10405a = z;
    }

    private void a(Hkb_category hkb_category, d dVar, int i) {
        int iD = androidx.core.content.a.d(this.f10407c, R.color.colorPrimaryDark);
        com.jbs.hk.c.k.n.r0(dVar.f10420d, iD);
        this.g.add(dVar);
        this.f10407c.getResources().getIdentifier(hkb_category.getBox_icon(), null, this.f10407c.getPackageName());
        dVar.f10418b.setText(hkb_category.getTitile());
        if (this.f10409e == this.f10406b.get(i).getId().longValue()) {
            com.jbs.hk.c.k.n.r0(dVar.f10421e, 0);
            com.jbs.hk.c.k.n.r0(dVar.f10420d, iD);
            this.i = hkb_category.getTitile();
            long parentid = hkb_category.getParentid();
            this.f10410f = parentid;
            Log.d("parent_cat_adapter)", String.valueOf(parentid));
            if (Build.VERSION.SDK_INT >= 21) {
                dVar.f10417a.setElevation(50.0f);
            }
            com.bumptech.glide.c.t(this.f10407c).s(Integer.valueOf(com.jbs.hk.c.k.n.E(hkb_category.getBox_icon(), this.f10407c))).a(this.k.f0(R.drawable.category)).H0(dVar.f10419c);
            dVar.f10418b.setTextColor(-16777216);
            if (this.f10408d == -1) {
                this.f10408d = i;
            }
        } else {
            com.jbs.hk.c.k.n.r0(dVar.f10421e, -1);
            com.jbs.hk.c.k.n.r0(dVar.f10420d, androidx.core.content.a.d(this.f10407c, R.color.white));
            com.bumptech.glide.c.t(this.f10407c).s(Integer.valueOf(com.jbs.hk.c.k.n.E(hkb_category.getBox_icon(), this.f10407c))).a(this.k.f0(R.drawable.category)).H0(dVar.f10419c);
            dVar.f10418b.setTextColor(androidx.core.content.a.d(this.f10407c, R.color.hk_black));
        }
        dVar.f10422f.setOnClickListener(new b(i, hkb_category));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int getItemCount() {
        return !this.f10405a ? this.f10406b.size() : this.f10406b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int getItemViewType(int i) {
        return i == this.f10406b.size() ? 1 : 2;
    }

    public long k() {
        return this.f10410f;
    }

    public int l() {
        for (int i = 0; i < this.f10406b.size(); i++) {
            if (this.f10406b.get(i).getId().longValue() == this.f10409e) {
                return i;
            }
        }
        return 0;
    }

    public int m() {
        Display defaultDisplay = ((WindowManager) this.f10407c.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        return point.x;
    }

    public String n() {
        return this.i;
    }

    public void o(long j) {
        this.f10409e = j;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public void onBindViewHolder(RecyclerView.c0 c0Var, int i) {
        if (!(c0Var instanceof d)) {
            if (c0Var instanceof c) {
                c cVar = (c) c0Var;
                cVar.f10412a.setText("View All");
                cVar.f10413b.setImageResource(R.drawable.ic_keyboard_arrow_right_black_24dp);
                com.jbs.hk.c.k.n.r0(cVar.f10414c, androidx.core.content.a.d(this.f10407c, R.color.colorPrimaryDark));
                com.jbs.hk.c.k.n.r0(cVar.f10415d, 0);
                cVar.f10413b.setColorFilter(androidx.core.content.a.d(this.f10407c, R.color.colorPrimaryDark), PorterDuff.Mode.SRC_ATOP);
                cVar.f10416e.setOnClickListener(new a(this));
                return;
            }
            return;
        }
        d dVar = (d) c0Var;
        Hkb_category hkb_category = this.f10406b.get(i);
        if (!hkb_category.getBox_icon().contains("@drawable")) {
            hkb_category.setBox_icon("@drawable/" + hkb_category.getBox_icon());
        }
        if (this.f10405a) {
            a(hkb_category, dVar, i);
        } else {
            a(hkb_category, dVar, i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public RecyclerView.c0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        this.k = new com.bumptech.glide.p.f().d();
        if (i != 2) {
            return new c(this, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.list_item_categories, viewGroup, false));
        }
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.list_item_categories, viewGroup, false);
        viewInflate.getLayoutParams().width = m() / 4;
        return new d(viewInflate);
    }
}
