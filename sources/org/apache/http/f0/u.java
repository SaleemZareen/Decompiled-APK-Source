package org.apache.http.f0;

/* JADX INFO: compiled from: ParserCursor.java */
/* JADX INFO: loaded from: classes2.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f12613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f12614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f12615c;

    public u(int i, int i2) {
        if (i < 0) {
            throw new IndexOutOfBoundsException("Lower bound cannot be negative");
        }
        if (i > i2) {
            throw new IndexOutOfBoundsException("Lower bound cannot be greater then upper bound");
        }
        this.f12613a = i;
        this.f12614b = i2;
        this.f12615c = i;
    }

    public boolean a() {
        return this.f12615c >= this.f12614b;
    }

    public int b() {
        return this.f12615c;
    }

    public int c() {
        return this.f12614b;
    }

    public void d(int i) {
        if (i < this.f12613a) {
            throw new IndexOutOfBoundsException("pos: " + i + " < lowerBound: " + this.f12613a);
        }
        if (i <= this.f12614b) {
            this.f12615c = i;
            return;
        }
        throw new IndexOutOfBoundsException("pos: " + i + " > upperBound: " + this.f12614b);
    }

    public String toString() {
        return '[' + Integer.toString(this.f12613a) + '>' + Integer.toString(this.f12615c) + '>' + Integer.toString(this.f12614b) + ']';
    }
}
