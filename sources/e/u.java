package e;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;

/* JADX INFO: compiled from: Dns.java */
/* JADX INFO: loaded from: classes2.dex */
public interface u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f11558a = new u() { // from class: e.c
        @Override // e.u
        public final List a(String str) {
            return t.a(str);
        }
    };

    List<InetAddress> a(String str) throws UnknownHostException;
}
