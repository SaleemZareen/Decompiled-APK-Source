package com.jbs.hk.c.i;

import com.github.mikephil.charting.data.PieEntry;
import com.jbs.hk.c.database.Hkb_category;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: PieChartDataModel.java */
/* JADX INFO: loaded from: classes2.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    List<Hkb_category> f11109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    List<Float> f11110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    List<PieEntry> f11111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ArrayList<Integer> f11112d;

    public n(ArrayList<Hkb_category> arrayList, List<Float> list, ArrayList<PieEntry> arrayList2, ArrayList<Integer> arrayList3) {
        this.f11109a = arrayList;
        this.f11110b = list;
        this.f11111c = arrayList2;
        this.f11112d = arrayList3;
    }

    public ArrayList<Integer> a() {
        return this.f11112d;
    }

    public List<Hkb_category> b() {
        return this.f11109a;
    }

    public List<PieEntry> c() {
        return this.f11111c;
    }

    public List<Float> d() {
        return this.f11110b;
    }
}
