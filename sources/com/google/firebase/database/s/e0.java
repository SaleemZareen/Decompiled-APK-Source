package com.google.firebase.database.s;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: ZombieEventManager.java */
/* JADX INFO: loaded from: classes.dex */
public class e0 implements j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static e0 f8750b = new e0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final HashMap<i, List<i>> f8751a = new HashMap<>();

    private e0() {
    }

    public static e0 b() {
        return f8750b;
    }

    private void d(i iVar) {
        i iVarA;
        List<i> list;
        synchronized (this.f8751a) {
            List<i> list2 = this.f8751a.get(iVar);
            boolean z = true;
            int i = 0;
            if (list2 != null) {
                while (true) {
                    if (i >= list2.size()) {
                        i = 0;
                        break;
                    } else {
                        if (list2.get(i) == iVar) {
                            list2.remove(i);
                            i = 1;
                            break;
                        }
                        i++;
                    }
                }
                if (list2.isEmpty()) {
                    this.f8751a.remove(iVar);
                }
            }
            if (i == 0 && iVar.g()) {
                z = false;
            }
            com.google.firebase.database.s.h0.l.f(z);
            if (!iVar.e().f() && (list = this.f8751a.get((iVarA = iVar.a(com.google.firebase.database.s.i0.i.a(iVar.e().e()))))) != null) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (list.get(i2) == iVar) {
                        list.remove(i2);
                        break;
                    }
                }
                if (list.isEmpty()) {
                    this.f8751a.remove(iVarA);
                }
            }
        }
    }

    @Override // com.google.firebase.database.s.j
    public void a(i iVar) {
        d(iVar);
    }

    public void c(i iVar) {
        synchronized (this.f8751a) {
            List<i> arrayList = this.f8751a.get(iVar);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.f8751a.put(iVar, arrayList);
            }
            arrayList.add(iVar);
            if (!iVar.e().f()) {
                i iVarA = iVar.a(com.google.firebase.database.s.i0.i.a(iVar.e().e()));
                List<i> arrayList2 = this.f8751a.get(iVarA);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                    this.f8751a.put(iVarA, arrayList2);
                }
                arrayList2.add(iVar);
            }
            iVar.j(true);
            iVar.k(this);
        }
    }
}
