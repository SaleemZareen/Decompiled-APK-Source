package c.a.a.e.h;

/* JADX INFO: compiled from: ExceptionHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: c.a.a.e.h.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ExceptionHelper.java */
    static final class C0105a extends Throwable {
        private static final long serialVersionUID = -4649703670690200604L;

        C0105a() {
            super("No further exceptions");
        }

        @Override // java.lang.Throwable
        public Throwable fillInStackTrace() {
            return this;
        }
    }

    static {
        new C0105a();
    }

    public static NullPointerException a(String str) {
        return new NullPointerException(c(str));
    }

    public static <T> T b(T t, String str) {
        if (t != null) {
            return t;
        }
        throw a(str);
    }

    public static String c(String str) {
        return str + " Null values are generally not allowed in 3.x operators and sources.";
    }

    public static RuntimeException d(Throwable th) {
        if (th instanceof Error) {
            throw ((Error) th);
        }
        return th instanceof RuntimeException ? (RuntimeException) th : new RuntimeException(th);
    }
}
