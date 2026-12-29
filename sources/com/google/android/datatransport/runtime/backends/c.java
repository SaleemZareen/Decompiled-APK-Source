package com.google.android.datatransport.runtime.backends;

import android.content.Context;
import java.util.Objects;

/* JADX INFO: compiled from: AutoValue_CreationContext.java */
/* JADX INFO: loaded from: classes.dex */
final class c extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f4559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b.d.a.a.i.y.a f4560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b.d.a.a.i.y.a f4561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f4562d;

    c(Context context, b.d.a.a.i.y.a aVar, b.d.a.a.i.y.a aVar2, String str) {
        Objects.requireNonNull(context, "Null applicationContext");
        this.f4559a = context;
        Objects.requireNonNull(aVar, "Null wallClock");
        this.f4560b = aVar;
        Objects.requireNonNull(aVar2, "Null monotonicClock");
        this.f4561c = aVar2;
        Objects.requireNonNull(str, "Null backendName");
        this.f4562d = str;
    }

    @Override // com.google.android.datatransport.runtime.backends.h
    public Context b() {
        return this.f4559a;
    }

    @Override // com.google.android.datatransport.runtime.backends.h
    public String c() {
        return this.f4562d;
    }

    @Override // com.google.android.datatransport.runtime.backends.h
    public b.d.a.a.i.y.a d() {
        return this.f4561c;
    }

    @Override // com.google.android.datatransport.runtime.backends.h
    public b.d.a.a.i.y.a e() {
        return this.f4560b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f4559a.equals(hVar.b()) && this.f4560b.equals(hVar.e()) && this.f4561c.equals(hVar.d()) && this.f4562d.equals(hVar.c());
    }

    public int hashCode() {
        return ((((((this.f4559a.hashCode() ^ 1000003) * 1000003) ^ this.f4560b.hashCode()) * 1000003) ^ this.f4561c.hashCode()) * 1000003) ^ this.f4562d.hashCode();
    }

    public String toString() {
        return "CreationContext{applicationContext=" + this.f4559a + ", wallClock=" + this.f4560b + ", monotonicClock=" + this.f4561c + ", backendName=" + this.f4562d + "}";
    }
}
