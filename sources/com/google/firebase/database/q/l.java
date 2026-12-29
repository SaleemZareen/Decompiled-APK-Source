package com.google.firebase.database.q;

import java.lang.Comparable;
import java.util.Comparator;

/* JADX INFO: compiled from: com.google.firebase:firebase-database-collection@@17.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class l<A extends Comparable<A>> implements Comparator<A> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static l f8631f = new l();

    private l() {
    }

    public static <T extends Comparable<T>> l<T> b(Class<T> cls) {
        return f8631f;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(A a2, A a3) {
        return a2.compareTo(a3);
    }
}
