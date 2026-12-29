package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: ListFieldSchema.java */
/* JADX INFO: loaded from: classes.dex */
abstract class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g0 f9765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final g0 f9766b;

    /* JADX INFO: compiled from: ListFieldSchema.java */
    private static final class b extends g0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Class<?> f9767c = Collections.unmodifiableList(Collections.emptyList()).getClass();

        private b() {
            super();
        }

        static <E> List<E> f(Object obj, long j) {
            return (List) p1.A(obj, j);
        }

        private static <L> List<L> g(Object obj, long j, int i) {
            Object obj2;
            List<L> listP2;
            List<L> listF = f(obj, j);
            if (listF.isEmpty()) {
                if (listF instanceof f0) {
                    listP2 = new e0(i);
                } else {
                    listP2 = ((listF instanceof z0) && (listF instanceof z.i)) ? ((z.i) listF).p2(i) : new ArrayList<>(i);
                }
                p1.O(obj, j, listP2);
                return listP2;
            }
            if (f9767c.isAssignableFrom(listF.getClass())) {
                ArrayList arrayList = new ArrayList(listF.size() + i);
                arrayList.addAll(listF);
                p1.O(obj, j, arrayList);
                obj2 = arrayList;
            } else {
                if (!(listF instanceof o1)) {
                    if (!(listF instanceof z0) || !(listF instanceof z.i)) {
                        return listF;
                    }
                    z.i iVar = (z.i) listF;
                    if (iVar.M1()) {
                        return listF;
                    }
                    z.i iVarP2 = iVar.p2(listF.size() + i);
                    p1.O(obj, j, iVarP2);
                    return iVarP2;
                }
                e0 e0Var = new e0(listF.size() + i);
                e0Var.addAll((o1) listF);
                p1.O(obj, j, e0Var);
                obj2 = e0Var;
            }
            return (List<L>) obj2;
        }

        @Override // com.google.protobuf.g0
        void c(Object obj, long j) {
            Object objUnmodifiableList;
            List list = (List) p1.A(obj, j);
            if (list instanceof f0) {
                objUnmodifiableList = ((f0) list).L0();
            } else {
                if (f9767c.isAssignableFrom(list.getClass())) {
                    return;
                }
                if ((list instanceof z0) && (list instanceof z.i)) {
                    z.i iVar = (z.i) list;
                    if (iVar.M1()) {
                        iVar.T();
                        return;
                    }
                    return;
                }
                objUnmodifiableList = Collections.unmodifiableList(list);
            }
            p1.O(obj, j, objUnmodifiableList);
        }

        @Override // com.google.protobuf.g0
        <E> void d(Object obj, Object obj2, long j) {
            List listF = f(obj2, j);
            List listG = g(obj, j, listF.size());
            int size = listG.size();
            int size2 = listF.size();
            if (size > 0 && size2 > 0) {
                listG.addAll(listF);
            }
            if (size > 0) {
                listF = listG;
            }
            p1.O(obj, j, listF);
        }

        @Override // com.google.protobuf.g0
        <L> List<L> e(Object obj, long j) {
            return g(obj, j, 10);
        }
    }

    /* JADX INFO: compiled from: ListFieldSchema.java */
    private static final class c extends g0 {
        private c() {
            super();
        }

        static <E> z.i<E> f(Object obj, long j) {
            return (z.i) p1.A(obj, j);
        }

        @Override // com.google.protobuf.g0
        void c(Object obj, long j) {
            f(obj, j).T();
        }

        @Override // com.google.protobuf.g0
        <E> void d(Object obj, Object obj2, long j) {
            z.i iVarF = f(obj, j);
            z.i iVarF2 = f(obj2, j);
            int size = iVarF.size();
            int size2 = iVarF2.size();
            if (size > 0 && size2 > 0) {
                if (!iVarF.M1()) {
                    iVarF = iVarF.p2(size2 + size);
                }
                iVarF.addAll(iVarF2);
            }
            if (size > 0) {
                iVarF2 = iVarF;
            }
            p1.O(obj, j, iVarF2);
        }

        @Override // com.google.protobuf.g0
        <L> List<L> e(Object obj, long j) {
            z.i iVarF = f(obj, j);
            if (iVarF.M1()) {
                return iVarF;
            }
            int size = iVarF.size();
            z.i iVarP2 = iVarF.p2(size == 0 ? 10 : size * 2);
            p1.O(obj, j, iVarP2);
            return iVarP2;
        }
    }

    static {
        f9765a = new b();
        f9766b = new c();
    }

    static g0 a() {
        return f9765a;
    }

    static g0 b() {
        return f9766b;
    }

    abstract void c(Object obj, long j);

    abstract <L> void d(Object obj, Object obj2, long j);

    abstract <L> List<L> e(Object obj, long j);

    private g0() {
    }
}
