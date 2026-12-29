package org.apache.http.f0;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: HeaderGroup.java */
/* JADX INFO: loaded from: classes2.dex */
public class q implements Cloneable, Serializable {
    private static final long serialVersionUID = 2608834160639271617L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final org.apache.http.d[] f12612f = new org.apache.http.d[0];
    private final List<org.apache.http.d> g = new ArrayList(16);

    public void a(org.apache.http.d dVar) {
        if (dVar == null) {
            return;
        }
        this.g.add(dVar);
    }

    public void c() {
        this.g.clear();
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public boolean d(String str) {
        for (int i = 0; i < this.g.size(); i++) {
            if (this.g.get(i).getName().equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    public org.apache.http.d[] e() {
        List<org.apache.http.d> list = this.g;
        return (org.apache.http.d[]) list.toArray(new org.apache.http.d[list.size()]);
    }

    public org.apache.http.d g(String str) {
        for (int i = 0; i < this.g.size(); i++) {
            org.apache.http.d dVar = this.g.get(i);
            if (dVar.getName().equalsIgnoreCase(str)) {
                return dVar;
            }
        }
        return null;
    }

    public org.apache.http.d[] h(String str) {
        ArrayList arrayList = null;
        for (int i = 0; i < this.g.size(); i++) {
            org.apache.http.d dVar = this.g.get(i);
            if (dVar.getName().equalsIgnoreCase(str)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(dVar);
            }
        }
        return arrayList != null ? (org.apache.http.d[]) arrayList.toArray(new org.apache.http.d[arrayList.size()]) : this.f12612f;
    }

    public org.apache.http.g i() {
        return new k(this.g, null);
    }

    public org.apache.http.g k(String str) {
        return new k(this.g, str);
    }

    public void l(org.apache.http.d[] dVarArr) {
        c();
        if (dVarArr == null) {
            return;
        }
        Collections.addAll(this.g, dVarArr);
    }

    public void m(org.apache.http.d dVar) {
        if (dVar == null) {
            return;
        }
        for (int i = 0; i < this.g.size(); i++) {
            if (this.g.get(i).getName().equalsIgnoreCase(dVar.getName())) {
                this.g.set(i, dVar);
                return;
            }
        }
        this.g.add(dVar);
    }

    public String toString() {
        return this.g.toString();
    }
}
