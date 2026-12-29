package com.google.firebase.m;

/* JADX INFO: compiled from: Event.java */
/* JADX INFO: loaded from: classes.dex */
public class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<T> f9258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T f9259b;

    public T a() {
        return this.f9259b;
    }

    public Class<T> b() {
        return this.f9258a;
    }

    public String toString() {
        return String.format("Event{type: %s, payload: %s}", this.f9258a, this.f9259b);
    }
}
