package com.jbs.hk.c.helper.filebrowser.ipaulpro.afilechooser;

import android.content.Context;
import android.os.FileObserver;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: FileLoader.java */
/* JADX INFO: loaded from: classes2.dex */
public class c extends a.o.b.a<List<File>> {
    private FileObserver o;
    private List<File> p;
    private String q;

    /* JADX INFO: compiled from: FileLoader.java */
    class a extends FileObserver {
        a(String str, int i) {
            super(str, i);
        }

        @Override // android.os.FileObserver
        public void onEvent(int i, String str) {
            c.this.o();
        }
    }

    public c(Context context, String str) {
        super(context);
        this.q = str;
    }

    @Override // a.o.b.b
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public void g(List<File> list) {
        if (k()) {
            K(list);
            return;
        }
        List<File> list2 = this.p;
        this.p = list;
        if (l()) {
            super.g(list);
        }
        if (list2 == null || list2 == list) {
            return;
        }
        K(list2);
    }

    @Override // a.o.b.a
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public List<File> E() {
        ArrayList arrayList = new ArrayList();
        File file = new File(this.q);
        File[] fileArrListFiles = file.listFiles(com.jbs.hk.c.helper.filebrowser.ipaulpro.afilechooser.d.a.f11043c);
        if (fileArrListFiles != null) {
            Arrays.sort(fileArrListFiles, com.jbs.hk.c.helper.filebrowser.ipaulpro.afilechooser.d.a.f11041a);
            for (File file2 : fileArrListFiles) {
                arrayList.add(file2);
            }
        }
        File[] fileArrListFiles2 = file.listFiles(com.jbs.hk.c.helper.filebrowser.ipaulpro.afilechooser.d.a.f11042b);
        if (fileArrListFiles2 != null) {
            Arrays.sort(fileArrListFiles2, com.jbs.hk.c.helper.filebrowser.ipaulpro.afilechooser.d.a.f11041a);
            for (File file3 : fileArrListFiles2) {
                arrayList.add(file3);
            }
        }
        return arrayList;
    }

    @Override // a.o.b.a
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public void F(List<File> list) {
        super.F(list);
        K(list);
    }

    protected void K(List<File> list) {
        FileObserver fileObserver = this.o;
        if (fileObserver != null) {
            fileObserver.stopWatching();
            this.o = null;
        }
    }

    @Override // a.o.b.b
    protected void q() {
        s();
        List<File> list = this.p;
        if (list != null) {
            K(list);
            this.p = null;
        }
    }

    @Override // a.o.b.b
    protected void r() {
        List<File> list = this.p;
        if (list != null) {
            g(list);
        }
        if (this.o == null) {
            this.o = new a(this.q, 4034);
        }
        this.o.startWatching();
        if (y() || this.p == null) {
            i();
        }
    }

    @Override // a.o.b.b
    protected void s() {
        c();
    }
}
