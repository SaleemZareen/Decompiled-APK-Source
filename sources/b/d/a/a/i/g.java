package b.d.a.a.i;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: EncodedPayload.java */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b.d.a.a.b f2312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f2313b;

    public g(b.d.a.a.b bVar, byte[] bArr) {
        Objects.requireNonNull(bVar, "encoding is null");
        Objects.requireNonNull(bArr, "bytes is null");
        this.f2312a = bVar;
        this.f2313b = bArr;
    }

    public byte[] a() {
        return this.f2313b;
    }

    public b.d.a.a.b b() {
        return this.f2312a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (this.f2312a.equals(gVar.f2312a)) {
            return Arrays.equals(this.f2313b, gVar.f2313b);
        }
        return false;
    }

    public int hashCode() {
        return ((this.f2312a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f2313b);
    }

    public String toString() {
        return "EncodedPayload{encoding=" + this.f2312a + ", bytes=[...]}";
    }
}
