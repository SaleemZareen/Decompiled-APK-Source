package com.fasterxml.jackson.core.o;

import java.io.Serializable;

/* JADX INFO: compiled from: Separators.java */
/* JADX INFO: loaded from: classes.dex */
public class h implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final char f4331f;
    private final char g;
    private final char h;

    public h() {
        this(':', ',', ',');
    }

    public static h a() {
        return new h();
    }

    public char b() {
        return this.h;
    }

    public char c() {
        return this.g;
    }

    public char d() {
        return this.f4331f;
    }

    public h(char c2, char c3, char c4) {
        this.f4331f = c2;
        this.g = c3;
        this.h = c4;
    }
}
