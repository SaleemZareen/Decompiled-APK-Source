package com.jbs.hk.c.helper.filebrowser.ipaulpro.afilechooser;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.jbs.hk.c.R;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: FileListAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends BaseAdapter {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final LayoutInflater f11039f;
    private List<File> g = new ArrayList();

    public a(Context context) {
        this.f11039f = LayoutInflater.from(context);
    }

    public void a() {
        this.g.clear();
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public File getItem(int i) {
        return this.g.get(i);
    }

    public void c(List<File> list) {
        this.g = list;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.g.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f11039f.inflate(R.layout.file, viewGroup, false);
        }
        TextView textView = (TextView) view;
        File item = getItem(i);
        textView.setText(item.getName());
        textView.setCompoundDrawablesWithIntrinsicBounds(item.isDirectory() ? R.drawable.ic_sd_card_black_24dp : R.drawable.ic_file_document, 0, 0, 0);
        return view;
    }
}
