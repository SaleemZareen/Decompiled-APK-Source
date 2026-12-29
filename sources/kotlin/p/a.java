package kotlin.p;

import java.nio.charset.Charset;
import kotlin.n.c.f;

/* JADX INFO: compiled from: Charsets.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f12232a;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        f.b(charsetForName, "Charset.forName(\"UTF-8\")");
        f12232a = charsetForName;
        f.b(Charset.forName("UTF-16"), "Charset.forName(\"UTF-16\")");
        f.b(Charset.forName("UTF-16BE"), "Charset.forName(\"UTF-16BE\")");
        f.b(Charset.forName("UTF-16LE"), "Charset.forName(\"UTF-16LE\")");
        f.b(Charset.forName("US-ASCII"), "Charset.forName(\"US-ASCII\")");
        f.b(Charset.forName("ISO-8859-1"), "Charset.forName(\"ISO-8859-1\")");
    }
}
