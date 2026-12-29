package androidx.media;

import java.util.Arrays;

/* JADX INFO: compiled from: AudioAttributesImplBase.java */
/* JADX INFO: loaded from: classes.dex */
class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f1776a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f1777b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f1778c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f1779d = -1;

    c() {
    }

    public int a() {
        return this.f1777b;
    }

    public int b() {
        int i = this.f1778c;
        int iC = c();
        if (iC == 6) {
            i |= 4;
        } else if (iC == 7) {
            i |= 1;
        }
        return i & 273;
    }

    public int c() {
        int i = this.f1779d;
        return i != -1 ? i : AudioAttributesCompat.a(false, this.f1778c, this.f1776a);
    }

    public int d() {
        return this.f1776a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f1777b == cVar.a() && this.f1778c == cVar.b() && this.f1776a == cVar.d() && this.f1779d == cVar.f1779d;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f1777b), Integer.valueOf(this.f1778c), Integer.valueOf(this.f1776a), Integer.valueOf(this.f1779d)});
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AudioAttributesCompat:");
        if (this.f1779d != -1) {
            sb.append(" stream=");
            sb.append(this.f1779d);
            sb.append(" derived");
        }
        sb.append(" usage=");
        sb.append(AudioAttributesCompat.b(this.f1776a));
        sb.append(" content=");
        sb.append(this.f1777b);
        sb.append(" flags=0x");
        sb.append(Integer.toHexString(this.f1778c).toUpperCase());
        return sb.toString();
    }
}
