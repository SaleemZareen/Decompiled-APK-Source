package com.jbs.hk.c.components;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: PaginationScrollActiviityListener.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a extends RecyclerView.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    LinearLayoutManager f10181a;

    public a(LinearLayoutManager linearLayoutManager) {
        this.f10181a = linearLayoutManager;
    }

    public abstract boolean a();

    public abstract boolean b();

    protected abstract void c();

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public void onScrolled(RecyclerView recyclerView, int i, int i2) {
        super.onScrolled(recyclerView, i, i2);
        int iJ = this.f10181a.J();
        int iY = this.f10181a.Y();
        int iZ1 = this.f10181a.Z1();
        if (b() || a() || iJ + iZ1 < iY || iZ1 < 0 || iY < 50) {
            return;
        }
        c();
    }
}
