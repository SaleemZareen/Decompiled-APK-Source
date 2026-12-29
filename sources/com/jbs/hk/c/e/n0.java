package com.jbs.hk.c.e;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.jbs.hk.c.R;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.List;

/* JADX INFO: compiled from: UserTypeAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
public class n0 extends RecyclerView.g<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f10461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<com.jbs.hk.c.i.h> f10462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f10463c;

    /* JADX INFO: compiled from: UserTypeAdapter.java */
    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ com.jbs.hk.c.i.h f10464f;

        a(com.jbs.hk.c.i.h hVar) {
            this.f10464f = hVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            n0.this.f10463c = this.f10464f.b();
            n0.this.notifyDataSetChanged();
        }
    }

    /* JADX INFO: compiled from: UserTypeAdapter.java */
    public class b extends RecyclerView.c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextView f10465a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final CircleImageView f10466b;

        public b(n0 n0Var, View view) {
            super(view);
            this.f10465a = (TextView) view.findViewById(R.id.tv_user_name);
            this.f10466b = (CircleImageView) view.findViewById(R.id.iv_user_image);
        }
    }

    public n0(Context context, List<com.jbs.hk.c.i.h> list) {
        this.f10461a = context;
        this.f10462b = list;
    }

    public int b() {
        return this.f10463c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i) {
        com.jbs.hk.c.i.h hVar = this.f10462b.get(i);
        bVar.f10465a.setText(hVar.c());
        bVar.f10466b.setImageResource(com.jbs.hk.c.k.n.E(hVar.a(), this.f10461a));
        if (this.f10463c == hVar.b()) {
            bVar.f10466b.setBorderWidth(8);
            bVar.f10466b.setBorderColor(androidx.core.content.a.d(this.f10461a, R.color.colorPrimaryDark));
        } else {
            bVar.f10466b.setBorderWidth(0);
            bVar.f10466b.setBorderColor(androidx.core.content.a.d(this.f10461a, R.color.colorPrimaryDark));
        }
        bVar.itemView.setOnClickListener(new a(hVar));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(this, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.list_item_user_type, viewGroup, false));
    }

    public void e(int i) {
        this.f10463c = i;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int getItemCount() {
        return this.f10462b.size();
    }
}
