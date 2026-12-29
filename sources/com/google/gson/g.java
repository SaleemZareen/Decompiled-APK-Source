package com.google.gson;

import java.lang.reflect.Type;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: GsonBuilder.java */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    private String h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.google.gson.v.d f9615a = com.google.gson.v.d.l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private r f9616b = r.f9626f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e f9617c = d.f9605f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Type, h<?>> f9618d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<t> f9619e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<t> f9620f = new ArrayList();
    private boolean g = false;
    private int i = 2;
    private int j = 2;
    private boolean k = false;
    private boolean l = false;
    private boolean m = true;
    private boolean n = false;
    private boolean o = false;
    private boolean p = false;

    private void a(String str, int i, int i2, List<t> list) {
        a aVar;
        a aVar2;
        a aVar3;
        if (str != null && !BuildConfig.FLAVOR.equals(str.trim())) {
            aVar = new a(Date.class, str);
            aVar2 = new a(Timestamp.class, str);
            aVar3 = new a(java.sql.Date.class, str);
        } else {
            if (i == 2 || i2 == 2) {
                return;
            }
            a aVar4 = new a(Date.class, i, i2);
            a aVar5 = new a(Timestamp.class, i, i2);
            a aVar6 = new a(java.sql.Date.class, i, i2);
            aVar = aVar4;
            aVar2 = aVar5;
            aVar3 = aVar6;
        }
        list.add(com.google.gson.v.n.n.a(Date.class, aVar));
        list.add(com.google.gson.v.n.n.a(Timestamp.class, aVar2));
        list.add(com.google.gson.v.n.n.a(java.sql.Date.class, aVar3));
    }

    public f b() {
        List<t> arrayList = new ArrayList<>(this.f9619e.size() + this.f9620f.size() + 3);
        arrayList.addAll(this.f9619e);
        Collections.reverse(arrayList);
        ArrayList arrayList2 = new ArrayList(this.f9620f);
        Collections.reverse(arrayList2);
        arrayList.addAll(arrayList2);
        a(this.h, this.i, this.j, arrayList);
        return new f(this.f9615a, this.f9617c, this.f9618d, this.g, this.k, this.o, this.m, this.n, this.p, this.l, this.f9616b, this.h, this.i, this.j, this.f9619e, this.f9620f, arrayList);
    }

    public g c(d dVar) {
        this.f9617c = dVar;
        return this;
    }
}
