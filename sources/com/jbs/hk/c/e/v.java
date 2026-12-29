package com.jbs.hk.c.e;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.jbs.hk.c.R;
import com.jbs.hk.c.database.Hkb_event;
import java.util.List;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: EventDialogAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
public class v extends RecyclerView.g<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<Hkb_event> f10530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f10531b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f10532c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.jbs.hk.c.c.m f10533d;

    /* JADX INFO: compiled from: EventDialogAdapter.java */
    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ CheckBox f10534f;
        final /* synthetic */ int g;

        a(CheckBox checkBox, int i) {
            this.f10534f = checkBox;
            this.g = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f10534f.isChecked()) {
                v.this.f10531b = this.g;
                v.this.f10533d.p(this.f10534f.getText().toString(), Long.parseLong(this.f10534f.getContentDescription().toString()));
            } else {
                v.this.f10531b = -1;
                v.this.f10533d.p(BuildConfig.FLAVOR, 0L);
            }
            v.this.notifyDataSetChanged();
        }
    }

    /* JADX INFO: compiled from: EventDialogAdapter.java */
    public class b extends RecyclerView.c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private CheckBox f10535a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private TextView f10536b;

        public b(v vVar, View view) {
            super(view);
            this.f10536b = (TextView) view.findViewById(R.id.event_name);
            this.f10535a = (CheckBox) view.findViewById(R.id.check);
        }
    }

    public v(Context context, List<Hkb_event> list, long j, String str, com.jbs.hk.c.c.m mVar) {
        this.f10532c = 0L;
        this.f10530a = list;
        this.f10532c = j;
        this.f10533d = mVar;
    }

    private View.OnClickListener e(CheckBox checkBox, int i) {
        return new a(checkBox, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i) {
        bVar.f10536b.setText(this.f10530a.get(i).getName());
        bVar.f10535a.setContentDescription(this.f10530a.get(i).getId().toString());
        bVar.f10535a.setText(this.f10530a.get(i).getName().toString());
        Log.d("POSITIONVALUES", String.valueOf(i) + " " + String.valueOf(this.f10531b));
        if (i == this.f10531b) {
            bVar.f10535a.setChecked(true);
        } else {
            bVar.f10535a.setChecked(false);
        }
        if (this.f10532c == this.f10530a.get(i).getId().longValue()) {
            bVar.f10535a.setChecked(true);
            this.f10532c = 0L;
        }
        bVar.f10535a.setOnClickListener(e(bVar.f10535a, i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(this, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.event_list_dialog, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int getItemCount() {
        return this.f10530a.size();
    }
}
