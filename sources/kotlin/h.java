package kotlin;

import java.io.Serializable;

/* JADX INFO: compiled from: Result.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class h<T> implements Serializable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f12211f = new a(null);

    /* JADX INFO: compiled from: Result.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.n.c.d dVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: Result.kt */
    public static final class b implements Serializable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Throwable f12212f;

        public b(Throwable th) {
            kotlin.n.c.f.c(th, "exception");
            this.f12212f = th;
        }

        public boolean equals(Object obj) {
            return (obj instanceof b) && kotlin.n.c.f.a(this.f12212f, ((b) obj).f12212f);
        }

        public int hashCode() {
            return this.f12212f.hashCode();
        }

        public String toString() {
            return "Failure(" + this.f12212f + ')';
        }
    }

    public static Object a(Object obj) {
        return obj;
    }
}
