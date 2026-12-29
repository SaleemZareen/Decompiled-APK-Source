package com.google.firebase.database.s.i0;

import com.google.firebase.database.u.n;
import com.google.firebase.database.u.o;
import com.google.firebase.database.u.q;
import com.google.firebase.database.u.r;
import com.google.firebase.database.u.t;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: QueryParams.java */
/* JADX INFO: loaded from: classes.dex */
public final class h {
    public static final h i = new h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Integer f8853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f8854b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private n f8855c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.firebase.database.u.b f8856d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private n f8857e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.google.firebase.database.u.b f8858f = null;
    private com.google.firebase.database.u.h g = q.j();
    private String h = null;

    /* JADX INFO: compiled from: QueryParams.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f8859a;

        static {
            int[] iArr = new int[b.values().length];
            f8859a = iArr;
            try {
                iArr[b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8859a[b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: QueryParams.java */
    private enum b {
        LEFT,
        RIGHT
    }

    public static h a(Map<String, Object> map) {
        h hVar = new h();
        hVar.f8853a = (Integer) map.get("l");
        if (map.containsKey("sp")) {
            hVar.f8855c = p(o.a(map.get("sp")));
            String str = (String) map.get("sn");
            if (str != null) {
                hVar.f8856d = com.google.firebase.database.u.b.i(str);
            }
        }
        if (map.containsKey("ep")) {
            hVar.f8857e = p(o.a(map.get("ep")));
            String str2 = (String) map.get("en");
            if (str2 != null) {
                hVar.f8858f = com.google.firebase.database.u.b.i(str2);
            }
        }
        String str3 = (String) map.get("vf");
        if (str3 != null) {
            hVar.f8854b = str3.equals("l") ? b.LEFT : b.RIGHT;
        }
        String str4 = (String) map.get("i");
        if (str4 != null) {
            hVar.g = com.google.firebase.database.u.h.b(str4);
        }
        return hVar;
    }

    private static n p(n nVar) {
        if ((nVar instanceof t) || (nVar instanceof com.google.firebase.database.u.a) || (nVar instanceof com.google.firebase.database.u.f) || (nVar instanceof com.google.firebase.database.u.g)) {
            return nVar;
        }
        if (nVar instanceof com.google.firebase.database.u.l) {
            return new com.google.firebase.database.u.f(Double.valueOf(((Long) nVar.getValue()).doubleValue()), r.a());
        }
        throw new IllegalStateException("Unexpected value passed to normalizeValue: " + nVar.getValue());
    }

    public com.google.firebase.database.u.h b() {
        return this.g;
    }

    public com.google.firebase.database.u.b c() {
        if (!j()) {
            throw new IllegalArgumentException("Cannot get index end name if start has not been set");
        }
        com.google.firebase.database.u.b bVar = this.f8858f;
        return bVar != null ? bVar : com.google.firebase.database.u.b.k();
    }

    public n d() {
        if (j()) {
            return this.f8857e;
        }
        throw new IllegalArgumentException("Cannot get index end value if start has not been set");
    }

    public com.google.firebase.database.u.b e() {
        if (!l()) {
            throw new IllegalArgumentException("Cannot get index start name if start has not been set");
        }
        com.google.firebase.database.u.b bVar = this.f8856d;
        return bVar != null ? bVar : com.google.firebase.database.u.b.m();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h.class != obj.getClass()) {
            return false;
        }
        h hVar = (h) obj;
        Integer num = this.f8853a;
        if (num == null ? hVar.f8853a != null : !num.equals(hVar.f8853a)) {
            return false;
        }
        com.google.firebase.database.u.h hVar2 = this.g;
        if (hVar2 == null ? hVar.g != null : !hVar2.equals(hVar.g)) {
            return false;
        }
        com.google.firebase.database.u.b bVar = this.f8858f;
        if (bVar == null ? hVar.f8858f != null : !bVar.equals(hVar.f8858f)) {
            return false;
        }
        n nVar = this.f8857e;
        if (nVar == null ? hVar.f8857e != null : !nVar.equals(hVar.f8857e)) {
            return false;
        }
        com.google.firebase.database.u.b bVar2 = this.f8856d;
        if (bVar2 == null ? hVar.f8856d != null : !bVar2.equals(hVar.f8856d)) {
            return false;
        }
        n nVar2 = this.f8855c;
        if (nVar2 == null ? hVar.f8855c == null : nVar2.equals(hVar.f8855c)) {
            return n() == hVar.n();
        }
        return false;
    }

    public n f() {
        if (l()) {
            return this.f8855c;
        }
        throw new IllegalArgumentException("Cannot get index start value if start has not been set");
    }

    public int g() {
        if (k()) {
            return this.f8853a.intValue();
        }
        throw new IllegalArgumentException("Cannot get limit if limit has not been set");
    }

    public com.google.firebase.database.s.i0.m.d h() {
        if (o()) {
            return new com.google.firebase.database.s.i0.m.b(b());
        }
        return k() ? new com.google.firebase.database.s.i0.m.c(this) : new com.google.firebase.database.s.i0.m.e(this);
    }

    public int hashCode() {
        Integer num = this.f8853a;
        int iIntValue = (((num != null ? num.intValue() : 0) * 31) + (n() ? 1231 : 1237)) * 31;
        n nVar = this.f8855c;
        int iHashCode = (iIntValue + (nVar != null ? nVar.hashCode() : 0)) * 31;
        com.google.firebase.database.u.b bVar = this.f8856d;
        int iHashCode2 = (iHashCode + (bVar != null ? bVar.hashCode() : 0)) * 31;
        n nVar2 = this.f8857e;
        int iHashCode3 = (iHashCode2 + (nVar2 != null ? nVar2.hashCode() : 0)) * 31;
        com.google.firebase.database.u.b bVar2 = this.f8858f;
        int iHashCode4 = (iHashCode3 + (bVar2 != null ? bVar2.hashCode() : 0)) * 31;
        com.google.firebase.database.u.h hVar = this.g;
        return iHashCode4 + (hVar != null ? hVar.hashCode() : 0);
    }

    public Map<String, Object> i() {
        HashMap map = new HashMap();
        if (l()) {
            map.put("sp", this.f8855c.getValue());
            com.google.firebase.database.u.b bVar = this.f8856d;
            if (bVar != null) {
                map.put("sn", bVar.g());
            }
        }
        if (j()) {
            map.put("ep", this.f8857e.getValue());
            com.google.firebase.database.u.b bVar2 = this.f8858f;
            if (bVar2 != null) {
                map.put("en", bVar2.g());
            }
        }
        Integer num = this.f8853a;
        if (num != null) {
            map.put("l", num);
            b bVar3 = this.f8854b;
            if (bVar3 == null) {
                bVar3 = l() ? b.LEFT : b.RIGHT;
            }
            int i2 = a.f8859a[bVar3.ordinal()];
            if (i2 == 1) {
                map.put("vf", "l");
            } else if (i2 == 2) {
                map.put("vf", "r");
            }
        }
        if (!this.g.equals(q.j())) {
            map.put("i", this.g.c());
        }
        return map;
    }

    public boolean j() {
        return this.f8857e != null;
    }

    public boolean k() {
        return this.f8853a != null;
    }

    public boolean l() {
        return this.f8855c != null;
    }

    public boolean m() {
        return o() && this.g.equals(q.j());
    }

    public boolean n() {
        b bVar = this.f8854b;
        if (bVar != null) {
            return bVar == b.LEFT;
        }
        return l();
    }

    public boolean o() {
        return (l() || j() || k()) ? false : true;
    }

    public String q() {
        if (this.h == null) {
            try {
                this.h = com.google.firebase.database.v.b.c(i());
            } catch (IOException e2) {
                throw new RuntimeException(e2);
            }
        }
        return this.h;
    }

    public String toString() {
        return i().toString();
    }
}
