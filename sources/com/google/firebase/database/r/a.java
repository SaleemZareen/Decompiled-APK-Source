package com.google.firebase.database.r;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: CompoundHash.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<List<String>> f8632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<String> f8633b;

    public a(List<List<String>> list, List<String> list2) {
        if (list.size() != list2.size() - 1) {
            throw new IllegalArgumentException("Number of posts need to be n-1 for n hashes in CompoundHash");
        }
        this.f8632a = list;
        this.f8633b = list2;
    }

    public List<String> a() {
        return Collections.unmodifiableList(this.f8633b);
    }

    public List<List<String>> b() {
        return Collections.unmodifiableList(this.f8632a);
    }
}
