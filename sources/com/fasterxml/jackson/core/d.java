package com.fasterxml.jackson.core;

import java.io.Serializable;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: JsonLocation.java */
/* JADX INFO: loaded from: classes.dex */
public class d implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final long f4243f;
    protected final long g;
    protected final int h;
    protected final int i;
    final transient Object j;

    public d(Object obj, long j, int i, int i2) {
        this(obj, -1L, j, i, i2);
    }

    private int a(StringBuilder sb, String str) {
        sb.append('\"');
        sb.append(str);
        sb.append('\"');
        return str.length();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0098  */
    protected StringBuilder b(StringBuilder sb) {
        int length;
        int iA;
        Object obj = this.j;
        if (obj == null) {
            sb.append("UNKNOWN");
            return sb;
        }
        Class<?> cls = obj instanceof Class ? (Class) obj : obj.getClass();
        String name = cls.getName();
        if (name.startsWith("java.")) {
            name = cls.getSimpleName();
        } else if (obj instanceof byte[]) {
            name = "byte[]";
        } else if (obj instanceof char[]) {
            name = "char[]";
        }
        sb.append('(');
        sb.append(name);
        sb.append(')');
        int length2 = 0;
        String str = " chars";
        if (!(obj instanceof CharSequence)) {
            if (obj instanceof char[]) {
                char[] cArr = (char[]) obj;
                length = cArr.length;
                iA = a(sb, new String(cArr, 0, Math.min(length, 500)));
            } else if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                int iMin = Math.min(bArr.length, 500);
                a(sb, new String(bArr, 0, iMin, Charset.forName("UTF-8")));
                length2 = bArr.length - iMin;
                str = " bytes";
            }
            if (length2 > 0) {
                sb.append("[truncated ");
                sb.append(length2);
                sb.append(str);
                sb.append(']');
            }
            return sb;
        }
        CharSequence charSequence = (CharSequence) obj;
        length = charSequence.length();
        iA = a(sb, charSequence.subSequence(0, Math.min(length, 500)).toString());
        length2 = length - iA;
        if (length2 > 0) {
            sb.append("[truncated ");
            sb.append(length2);
            sb.append(str);
            sb.append(']');
        }
        return sb;
    }

    public long c() {
        return this.f4243f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        Object obj2 = this.j;
        if (obj2 == null) {
            if (dVar.j != null) {
                return false;
            }
        } else if (!obj2.equals(dVar.j)) {
            return false;
        }
        return this.h == dVar.h && this.i == dVar.i && this.g == dVar.g && c() == dVar.c();
    }

    public int hashCode() {
        Object obj = this.j;
        return ((((obj == null ? 1 : obj.hashCode()) ^ this.h) + this.i) ^ ((int) this.g)) + ((int) this.f4243f);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(80);
        sb.append("[Source: ");
        b(sb);
        sb.append("; line: ");
        sb.append(this.h);
        sb.append(", column: ");
        sb.append(this.i);
        sb.append(']');
        return sb.toString();
    }

    public d(Object obj, long j, long j2, int i, int i2) {
        this.j = obj;
        this.f4243f = j;
        this.g = j2;
        this.h = i;
        this.i = i2;
    }
}
