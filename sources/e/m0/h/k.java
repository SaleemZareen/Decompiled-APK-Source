package e.m0.h;

import e.e0;
import java.io.IOException;
import java.net.ProtocolException;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: StatusLine.java */
/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f11497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f11499c;

    public k(e0 e0Var, int i, String str) {
        this.f11497a = e0Var;
        this.f11498b = i;
        this.f11499c = str;
    }

    public static k a(String str) throws IOException {
        e0 e0Var;
        String strSubstring;
        int i = 9;
        if (str.startsWith("HTTP/1.")) {
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: " + str);
            }
            int iCharAt = str.charAt(7) - '0';
            if (iCharAt == 0) {
                e0Var = e0.HTTP_1_0;
            } else {
                if (iCharAt != 1) {
                    throw new ProtocolException("Unexpected status line: " + str);
                }
                e0Var = e0.HTTP_1_1;
            }
        } else {
            if (!str.startsWith("ICY ")) {
                throw new ProtocolException("Unexpected status line: " + str);
            }
            e0Var = e0.HTTP_1_0;
            i = 4;
        }
        int i2 = i + 3;
        if (str.length() < i2) {
            throw new ProtocolException("Unexpected status line: " + str);
        }
        try {
            int i3 = Integer.parseInt(str.substring(i, i2));
            if (str.length() <= i2) {
                strSubstring = BuildConfig.FLAVOR;
            } else {
                if (str.charAt(i2) != ' ') {
                    throw new ProtocolException("Unexpected status line: " + str);
                }
                strSubstring = str.substring(i + 4);
            }
            return new k(e0Var, i3, strSubstring);
        } catch (NumberFormatException unused) {
            throw new ProtocolException("Unexpected status line: " + str);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f11497a == e0.HTTP_1_0 ? "HTTP/1.0" : "HTTP/1.1");
        sb.append(' ');
        sb.append(this.f11498b);
        if (this.f11499c != null) {
            sb.append(' ');
            sb.append(this.f11499c);
        }
        return sb.toString();
    }
}
