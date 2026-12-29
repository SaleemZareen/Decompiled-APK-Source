package com.fasterxml.jackson.core;

/* JADX INFO: compiled from: JsonStreamContext.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f4246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f4247b;

    protected f() {
    }

    public final int a() {
        int i = this.f4247b;
        if (i < 0) {
            return 0;
        }
        return i;
    }

    public abstract String b();

    public final int c() {
        return this.f4247b + 1;
    }

    public final boolean d() {
        return this.f4246a == 1;
    }

    public final boolean e() {
        return this.f4246a == 2;
    }

    public final boolean f() {
        return this.f4246a == 0;
    }

    public String g() {
        int i = this.f4246a;
        if (i == 0) {
            return "root";
        }
        if (i != 1) {
            return i != 2 ? "?" : "Object";
        }
        return "Array";
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(64);
        int i = this.f4246a;
        if (i == 0) {
            sb.append("/");
        } else if (i != 1) {
            sb.append('{');
            String strB = b();
            if (strB != null) {
                sb.append('\"');
                com.fasterxml.jackson.core.io.a.a(sb, strB);
                sb.append('\"');
            } else {
                sb.append('?');
            }
            sb.append('}');
        } else {
            sb.append('[');
            sb.append(a());
            sb.append(']');
        }
        return sb.toString();
    }
}
