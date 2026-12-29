package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f6839c = new f(null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Boolean f6840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Boolean f6841b;

    public f(Boolean bool, Boolean bool2) {
        this.f6840a = bool;
        this.f6841b = bool2;
    }

    public static String a(Bundle bundle) {
        String string = bundle.getString("ad_storage");
        if (string != null && o(string) == null) {
            return string;
        }
        String string2 = bundle.getString("analytics_storage");
        if (string2 == null || o(string2) != null) {
            return null;
        }
        return string2;
    }

    public static f b(Bundle bundle) {
        return bundle == null ? f6839c : new f(o(bundle.getString("ad_storage")), o(bundle.getString("analytics_storage")));
    }

    public static f c(String str) {
        Boolean boolP;
        Boolean bool = null;
        if (str != null) {
            Boolean boolP2 = str.length() >= 3 ? p(str.charAt(2)) : null;
            boolP = str.length() >= 4 ? p(str.charAt(3)) : null;
            bool = boolP2;
        } else {
            boolP = null;
        }
        return new f(bool, boolP);
    }

    static Boolean j(Boolean bool, Boolean bool2) {
        if (bool == null) {
            return bool2;
        }
        if (bool2 == null) {
            return bool;
        }
        boolean z = false;
        if (bool.booleanValue() && bool2.booleanValue()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static boolean m(int i, int i2) {
        return i <= i2;
    }

    static final int n(Boolean bool) {
        if (bool == null) {
            return 0;
        }
        return bool.booleanValue() ? 1 : 2;
    }

    private static Boolean o(String str) {
        if (str == null) {
            return null;
        }
        if (str.equals("granted")) {
            return Boolean.TRUE;
        }
        if (str.equals("denied")) {
            return Boolean.FALSE;
        }
        return null;
    }

    private static Boolean p(char c2) {
        if (c2 == '0') {
            return Boolean.FALSE;
        }
        if (c2 != '1') {
            return null;
        }
        return Boolean.TRUE;
    }

    private static final char q(Boolean bool) {
        if (bool == null) {
            return '-';
        }
        return bool.booleanValue() ? '1' : '0';
    }

    public final String d() {
        return "G1" + q(this.f6840a) + q(this.f6841b);
    }

    public final Boolean e() {
        return this.f6840a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return n(this.f6840a) == n(fVar.f6840a) && n(this.f6841b) == n(fVar.f6841b);
    }

    public final boolean f() {
        Boolean bool = this.f6840a;
        return bool == null || bool.booleanValue();
    }

    public final Boolean g() {
        return this.f6841b;
    }

    public final boolean h() {
        Boolean bool = this.f6841b;
        return bool == null || bool.booleanValue();
    }

    public final int hashCode() {
        return ((n(this.f6840a) + 527) * 31) + n(this.f6841b);
    }

    public final boolean i(f fVar) {
        Boolean bool = this.f6840a;
        Boolean bool2 = Boolean.FALSE;
        if (bool != bool2 || fVar.f6840a == bool2) {
            return this.f6841b == bool2 && fVar.f6841b != bool2;
        }
        return true;
    }

    public final f k(f fVar) {
        return new f(j(this.f6840a, fVar.f6840a), j(this.f6841b, fVar.f6841b));
    }

    public final f l(f fVar) {
        Boolean bool = this.f6840a;
        if (bool == null) {
            bool = fVar.f6840a;
        }
        Boolean bool2 = this.f6841b;
        if (bool2 == null) {
            bool2 = fVar.f6841b;
        }
        return new f(bool, bool2);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ConsentSettings: ");
        sb.append("adStorage=");
        Boolean bool = this.f6840a;
        if (bool == null) {
            sb.append("uninitialized");
        } else {
            sb.append(true != bool.booleanValue() ? "denied" : "granted");
        }
        sb.append(", analyticsStorage=");
        Boolean bool2 = this.f6841b;
        if (bool2 == null) {
            sb.append("uninitialized");
        } else {
            sb.append(true == bool2.booleanValue() ? "granted" : "denied");
        }
        return sb.toString();
    }
}
