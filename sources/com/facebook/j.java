package com.facebook;

import android.os.Handler;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: GraphRequestBatch.java */
/* JADX INFO: loaded from: classes.dex */
public class j extends AbstractList<GraphRequest> {
    private static AtomicInteger l = new AtomicInteger();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Handler f3899f;
    private List<GraphRequest> g;
    private int h = 0;
    private final String i = Integer.valueOf(l.incrementAndGet()).toString();
    private List<a> j = new ArrayList();
    private String k;

    /* JADX INFO: compiled from: GraphRequestBatch.java */
    public interface a {
        void a(j jVar);
    }

    /* JADX INFO: compiled from: GraphRequestBatch.java */
    public interface b extends a {
        void b(j jVar, long j, long j2);
    }

    public j(Collection<GraphRequest> collection) {
        this.g = new ArrayList();
        this.g = new ArrayList(collection);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public final GraphRequest set(int i, GraphRequest graphRequest) {
        return this.g.set(i, graphRequest);
    }

    final void B(Handler handler) {
        this.f3899f = handler;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void add(int i, GraphRequest graphRequest) {
        this.g.add(i, graphRequest);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final boolean add(GraphRequest graphRequest) {
        return this.g.add(graphRequest);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.g.clear();
    }

    public void d(a aVar) {
        if (this.j.contains(aVar)) {
            return;
        }
        this.j.add(aVar);
    }

    public final List<k> e() {
        return f();
    }

    List<k> f() {
        return GraphRequest.j(this);
    }

    public final i j() {
        return l();
    }

    i l() {
        return GraphRequest.m(this);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final GraphRequest get(int i) {
        return this.g.get(i);
    }

    public final String o() {
        return this.k;
    }

    final Handler q() {
        return this.f3899f;
    }

    final List<a> r() {
        return this.j;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.g.size();
    }

    final String t() {
        return this.i;
    }

    final List<GraphRequest> w() {
        return this.g;
    }

    public int x() {
        return this.h;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public final GraphRequest remove(int i) {
        return this.g.remove(i);
    }

    public j(GraphRequest... graphRequestArr) {
        this.g = new ArrayList();
        this.g = Arrays.asList(graphRequestArr);
    }
}
