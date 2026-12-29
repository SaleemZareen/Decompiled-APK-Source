package e;

import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: RequestBody.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h0 {

    /* JADX INFO: compiled from: RequestBody.java */
    class a extends h0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b0 f11420a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f.f f11421b;

        a(b0 b0Var, f.f fVar) {
            this.f11420a = b0Var;
            this.f11421b = fVar;
        }

        @Override // e.h0
        public long a() throws IOException {
            return this.f11421b.O();
        }

        @Override // e.h0
        public b0 b() {
            return this.f11420a;
        }

        @Override // e.h0
        public void h(f.d dVar) throws IOException {
            dVar.O0(this.f11421b);
        }
    }

    /* JADX INFO: compiled from: RequestBody.java */
    class b extends h0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b0 f11422a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f11423b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ byte[] f11424c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f11425d;

        b(b0 b0Var, int i, byte[] bArr, int i2) {
            this.f11422a = b0Var;
            this.f11423b = i;
            this.f11424c = bArr;
            this.f11425d = i2;
        }

        @Override // e.h0
        public long a() {
            return this.f11423b;
        }

        @Override // e.h0
        public b0 b() {
            return this.f11422a;
        }

        @Override // e.h0
        public void h(f.d dVar) throws IOException {
            dVar.e(this.f11424c, this.f11425d, this.f11423b);
        }
    }

    public static h0 c(b0 b0Var, f.f fVar) {
        return new a(b0Var, fVar);
    }

    public static h0 d(b0 b0Var, byte[] bArr) {
        return e(b0Var, bArr, 0, bArr.length);
    }

    public static h0 e(b0 b0Var, byte[] bArr, int i, int i2) {
        Objects.requireNonNull(bArr, "content == null");
        e.m0.e.e(bArr.length, i, i2);
        return new b(b0Var, i2, bArr, i);
    }

    public long a() throws IOException {
        return -1L;
    }

    public abstract b0 b();

    public boolean f() {
        return false;
    }

    public boolean g() {
        return false;
    }

    public abstract void h(f.d dVar) throws IOException;
}
