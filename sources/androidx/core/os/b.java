package androidx.core.os;

import android.content.res.Configuration;
import android.os.Build;

/* JADX INFO: compiled from: ConfigurationCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static c a(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? c.d(configuration.getLocales()) : c.a(configuration.locale);
    }
}
