package com.jbs.hk.c.helper.filebrowser.ipaulpro.afilechooser;

import android.app.Activity;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.widget.ListView;
import androidx.fragment.app.x;
import com.jbs.hk.c.R;
import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: FileListFragment.java */
/* JADX INFO: loaded from: classes2.dex */
public class b extends x implements a.o.a.a.InterfaceC0025a<List<File>> {
    private com.jbs.hk.c.helper.filebrowser.ipaulpro.afilechooser.a q;
    private String r;
    private a s;

    /* JADX INFO: compiled from: FileListFragment.java */
    public interface a {
        void f(File file);
    }

    public static b H(String str) {
        b bVar = new b();
        Bundle bundle = new Bundle();
        bundle.putString("path", str);
        bVar.setArguments(bundle);
        return bVar;
    }

    @Override // androidx.fragment.app.x
    public void B(ListView listView, View view, int i, long j) {
        com.jbs.hk.c.helper.filebrowser.ipaulpro.afilechooser.a aVar = (com.jbs.hk.c.helper.filebrowser.ipaulpro.afilechooser.a) listView.getAdapter();
        if (aVar != null) {
            File item = aVar.getItem(i);
            this.r = item.getAbsolutePath();
            this.s.f(item);
        }
    }

    @Override // a.o.a.a.InterfaceC0025a
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public void m(a.o.b.b<List<File>> bVar, List<File> list) {
        this.q.c(list);
        if (isResumed()) {
            E(true);
        } else {
            G(true);
        }
    }

    @Override // a.o.a.a.InterfaceC0025a
    public a.o.b.b<List<File>> n(int i, Bundle bundle) {
        return new c(getActivity(), this.r);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        C(getString(R.string.empty_directory));
        D(this.q);
        E(false);
        getLoaderManager().c(0, null, this);
        super.onActivityCreated(bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            this.s = (a) activity;
        } catch (ClassCastException unused) {
            throw new ClassCastException(activity.toString() + " must implement FileListFragment.Callbacks");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.q = new com.jbs.hk.c.helper.filebrowser.ipaulpro.afilechooser.a(getActivity());
        this.r = getArguments() != null ? getArguments().getString("path") : Environment.getExternalStorageDirectory().getAbsolutePath();
    }

    @Override // a.o.a.a.InterfaceC0025a
    public void x(a.o.b.b<List<File>> bVar) {
        this.q.a();
    }
}
