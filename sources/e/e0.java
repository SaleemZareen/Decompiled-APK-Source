package e;

import java.io.IOException;

/* JADX INFO: compiled from: Protocol.java */
/* JADX INFO: loaded from: classes2.dex */
public enum e0 {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2"),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC("quic");


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f11405f;

    e0(String str) {
        this.f11405f = str;
    }

    public static e0 a(String str) throws IOException {
        e0 e0Var = HTTP_1_0;
        if (str.equals(e0Var.f11405f)) {
            return e0Var;
        }
        e0 e0Var2 = HTTP_1_1;
        if (str.equals(e0Var2.f11405f)) {
            return e0Var2;
        }
        e0 e0Var3 = H2_PRIOR_KNOWLEDGE;
        if (str.equals(e0Var3.f11405f)) {
            return e0Var3;
        }
        e0 e0Var4 = HTTP_2;
        if (str.equals(e0Var4.f11405f)) {
            return e0Var4;
        }
        e0 e0Var5 = SPDY_3;
        if (str.equals(e0Var5.f11405f)) {
            return e0Var5;
        }
        e0 e0Var6 = QUIC;
        if (str.equals(e0Var6.f11405f)) {
            return e0Var6;
        }
        throw new IOException("Unexpected protocol: " + str);
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f11405f;
    }
}
