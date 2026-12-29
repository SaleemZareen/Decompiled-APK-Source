package com.jbs.hk.c.e;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.jbs.hk.c.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: ReminderIntervalAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
public class i0 extends RecyclerView.g<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f10360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.jbs.hk.c.c.p f10361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList<String> f10362c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f10363d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f10364e;

    /* JADX INFO: compiled from: ReminderIntervalAdapter.java */
    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f10365f;
        final /* synthetic */ String g;

        a(int i, String str) {
            this.f10365f = i;
            this.g = str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            i0.this.f10364e = this.f10365f;
            i0.this.f10361b.d(this.f10365f, this.g);
            i0.this.notifyDataSetChanged();
        }
    }

    /* JADX INFO: compiled from: ReminderIntervalAdapter.java */
    public class b extends RecyclerView.c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ImageView f10366a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private TextView f10367b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private RelativeLayout f10368c;

        public b(i0 i0Var, View view) {
            super(view);
            this.f10367b = (TextView) view.findViewById(R.id.tv_male);
            this.f10368c = (RelativeLayout) view.findViewById(R.id.ll_main);
            this.f10366a = (ImageView) view.findViewById(R.id.iv_image);
        }
    }

    public i0(Context context, ArrayList<String> arrayList, com.jbs.hk.c.c.p pVar, boolean z) {
        this.f10363d = context;
        this.f10362c = arrayList;
        this.f10361b = pVar;
        this.f10360a = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i) {
        String str = this.f10362c.get(i);
        bVar.f10367b.setText(str);
        if (i == this.f10364e) {
            bVar.f10367b.setTextColor(androidx.core.content.a.d(this.f10363d, R.color.colorPrimaryDark));
            bVar.f10366a.setColorFilter(androidx.core.content.a.d(this.f10363d, R.color.colorPrimaryDark), PorterDuff.Mode.SRC_IN);
            com.jbs.hk.c.k.n.r0(bVar.f10368c, androidx.core.content.a.d(this.f10363d, R.color.colorPrimaryDark));
        } else {
            bVar.f10367b.setTextColor(-16777216);
            bVar.f10366a.setColorFilter(androidx.core.content.a.d(this.f10363d, R.color.hk_black), PorterDuff.Mode.SRC_IN);
            com.jbs.hk.c.k.n.r0(bVar.f10368c, androidx.core.content.a.d(this.f10363d, R.color.white));
        }
        if (this.f10360a) {
            bVar.f10366a.setVisibility(0);
        } else {
            bVar.f10366a.setVisibility(8);
        }
        if (str.equalsIgnoreCase("male")) {
            bVar.f10366a.setImageResource(R.drawable.male);
        } else {
            bVar.f10366a.setImageResource(R.drawable.female);
        }
        bVar.itemView.setOnClickListener(new a(i, str));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(this, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.list_item_reminder_interval, viewGroup, false));
    }

    public void e(String str) {
        this.f10364e = this.f10362c.indexOf(str);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int getItemCount() {
        return this.f10362c.size();
    }
}
