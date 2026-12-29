package b.d.a.c.d.c;

import android.util.Base64;
import java.security.SecureRandom;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.6.0 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final SecureRandom f2454a = new SecureRandom();

    public static String a() {
        byte[] bArr = new byte[16];
        f2454a.nextBytes(bArr);
        return Base64.encodeToString(bArr, 11);
    }
}
