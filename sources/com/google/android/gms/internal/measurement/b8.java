package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class b8 implements Iterator<Map.Entry> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6292f = -1;
    private boolean g;
    private Iterator<Map.Entry> h;
    final /* synthetic */ d8 i;

    /* synthetic */ b8(d8 d8Var, w7 w7Var) {
        this.i = d8Var;
    }

    private final Iterator<Map.Entry> e() {
        if (this.h == null) {
            this.h = this.i.h.entrySet().iterator();
        }
        return this.h;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f6292f + 1 >= this.i.g.size()) {
            return !this.i.h.isEmpty() && e().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Map.Entry next() {
        this.g = true;
        int i = this.f6292f + 1;
        this.f6292f = i;
        return (Map.Entry) (i < this.i.g.size() ? this.i.g.get(this.f6292f) : e().next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.g) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.g = false;
        this.i.m();
        if (this.f6292f >= this.i.g.size()) {
            e().remove();
            return;
        }
        d8 d8Var = this.i;
        int i = this.f6292f;
        this.f6292f = i - 1;
        d8Var.k(i);
    }
}
