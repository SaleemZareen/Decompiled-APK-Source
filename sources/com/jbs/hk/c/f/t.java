package com.jbs.hk.c.f;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.jbs.hk.c.R;
import com.jbs.hk.c.components.TagsEditText;
import com.jbs.hk.c.database.Hkb_category;
import com.jbs.hk.c.database.Hkb_voucher;
import com.orm.SugarRecord;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.List;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: TagDialog.java */
/* JADX INFO: loaded from: classes2.dex */
public class t extends androidx.fragment.app.b implements View.OnClickListener {
    private static final String o = t.class.getCanonicalName();
    public static t p;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TagsEditText.e f10625f;
    private TagsEditText g;
    private TagsEditText h;
    private TextView i;
    private TextView j;
    private long k = 0;
    private int l = 0;
    private String[] m;
    private ImageView n;

    /* JADX INFO: compiled from: TagDialog.java */
    class a implements TagsEditText.e {
        a() {
        }

        @Override // com.jbs.hk.c.components.TagsEditText.e
        public void a(Collection<String> collection) {
        }

        @Override // com.jbs.hk.c.components.TagsEditText.e
        public void b() {
        }

        @Override // com.jbs.hk.c.components.TagsEditText.e
        public void c(String str) {
            List<String> tags = t.this.g.getTags();
            tags.add(str);
            t.this.g.setTags((String[]) tags.toArray(new String[tags.size()]));
        }
    }

    /* JADX INFO: compiled from: TagDialog.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ ArrayList f10627f;
        final /* synthetic */ String[] g;
        final /* synthetic */ int h;

        b(ArrayList arrayList, String[] strArr, int i) {
            this.f10627f = arrayList;
            this.g = strArr;
            this.h = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (t.this.C(this.f10627f, this.g[this.h])) {
                this.f10627f.add(this.g[this.h]);
            }
        }
    }

    /* JADX INFO: compiled from: TagDialog.java */
    class c implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ ArrayList f10628f;
        final /* synthetic */ List g;
        final /* synthetic */ int h;

        c(ArrayList arrayList, List list, int i) {
            this.f10628f = arrayList;
            this.g = list;
            this.h = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (t.this.C(this.f10628f, ((Hkb_voucher) this.g.get(this.h)).getTag())) {
                this.f10628f.add(((Hkb_voucher) this.g.get(this.h)).getTag());
            }
        }
    }

    @SuppressLint({"ValidFragment"})
    public t(TagsEditText.e eVar) {
        this.f10625f = eVar;
        p = this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean C(ArrayList<String> arrayList, String str) {
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i).replaceAll(",", BuildConfig.FLAVOR).trim().toLowerCase().equalsIgnoreCase(str.toLowerCase()) || arrayList.contains(str)) {
                return false;
            }
        }
        return true;
    }

    private void D() {
        if (getArguments() != null) {
            this.l = getArguments().getInt("isExpense", 0);
            this.k = getArguments().getLong("category_id", 0L);
            this.m = getArguments().getStringArray("tags");
        }
    }

    private void E(ArrayList<String> arrayList) {
        com.jbs.hk.c.k.n.k(Calendar.getInstance().getTime());
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, -20);
        String strK = com.jbs.hk.c.k.n.k(calendar.getTime());
        Log.d(o, "getSuggestedTag: " + strK);
        ArrayList arrayList2 = new ArrayList();
        List listFindWithQuery = SugarRecord.findWithQuery(Hkb_voucher.class, "SELECT * FROM hkbvoucher where active =  1 and tag is not null order by vchdate desc limit 10", new String[0]);
        for (int i = 0; i < listFindWithQuery.size(); i++) {
            if (((Hkb_voucher) listFindWithQuery.get(i)).getTag().contains("`")) {
                String[] strArrSplit = ((Hkb_voucher) listFindWithQuery.get(i)).getTag().split("`");
                for (int i2 = 0; i2 < strArrSplit.length; i2++) {
                    getActivity().runOnUiThread(new b(arrayList2, strArrSplit, i2));
                }
            } else {
                getActivity().runOnUiThread(new c(arrayList2, listFindWithQuery, i));
            }
        }
        arrayList2.addAll(arrayList);
        this.h.setTags(arrayList2);
    }

    private void F(View view) {
        this.g = (TagsEditText) view.findViewById(R.id.et_tag);
        this.h = (TagsEditText) view.findViewById(R.id.et_tag_suggestion);
        this.i = (TextView) view.findViewById(R.id.btn_apply);
        this.n = (ImageView) view.findViewById(R.id.iv_close);
        this.j = (TextView) view.findViewById(R.id.txt_suggestion);
    }

    private void G() {
        String flex3;
        if (((Hkb_category) SugarRecord.findById(Hkb_category.class, Long.valueOf(this.k))) == null || (flex3 = ((Hkb_category) SugarRecord.findById(Hkb_category.class, Long.valueOf(this.k))).getFlex3()) == null) {
            E(new ArrayList<>());
        } else {
            ArrayList<String> arrayList = new ArrayList<>(Arrays.asList(flex3.split("~")));
            for (int i = 0; i < arrayList.size(); i++) {
                try {
                    for (int i2 = 0; i2 < this.m.length; i2++) {
                        if (arrayList.get(i).equalsIgnoreCase(this.m[i2])) {
                            arrayList.remove(this.m[i2]);
                        }
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            this.h.setTags(arrayList);
            E(arrayList);
        }
        if (this.l > 1) {
            this.j.setVisibility(8);
        }
        this.g.setTags(this.m);
    }

    private void H() {
        this.h.setTagsListener(new a());
    }

    private void I() {
        this.i.setOnClickListener(this);
        this.n.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id != R.id.btn_apply) {
            if (id != R.id.iv_close) {
                return;
            }
            getDialog().dismiss();
        } else {
            if (this.g.getTags().size() == 0 && this.g.getText().toString().length() > 2) {
                TagsEditText tagsEditText = this.g;
                tagsEditText.setTags(tagsEditText.getText().toString());
            }
            this.f10625f.a(this.g.getTags());
            getDialog().dismiss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_tag, viewGroup, false);
        D();
        F(viewInflate);
        G();
        H();
        I();
        getDialog().getWindow().setBackgroundDrawableResource(R.drawable.round_shape_edittext);
        getDialog().getWindow().requestFeature(1);
        return viewInflate;
    }

    public t() {
    }
}
