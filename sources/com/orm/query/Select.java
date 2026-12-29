package com.orm.query;

import com.orm.SugarRecord;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class Select<T> implements Iterable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Class<T> f11289f;
    private String[] g;
    private String h;
    private String i;
    private String j;
    private String k;
    private List<Object> l;

    private String[] b(List<Object> list) {
        String[] strArr = new String[list.size()];
        for (int i = 0; i < list.size(); i++) {
            strArr[i] = list.get(i).toString();
        }
        return strArr;
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        if (this.g == null) {
            this.g = b(this.l);
        }
        return SugarRecord.findAsIterator(this.f11289f, this.h, this.g, this.j, this.i, this.k);
    }
}
