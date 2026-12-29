package com.google.gson;

import java.math.BigInteger;

/* JADX INFO: compiled from: JsonPrimitive.java */
/* JADX INFO: loaded from: classes.dex */
public final class o extends l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class<?>[] f9624b = {Integer.TYPE, Long.TYPE, Short.TYPE, Float.TYPE, Double.TYPE, Byte.TYPE, Boolean.TYPE, Character.TYPE, Integer.class, Long.class, Short.class, Float.class, Double.class, Byte.class, Boolean.class, Character.class};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f9625a;

    public o(Boolean bool) {
        E(bool);
    }

    private static boolean A(o oVar) {
        Object obj = oVar.f9625a;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    private static boolean C(Object obj) {
        if (obj instanceof String) {
            return true;
        }
        Class<?> cls = obj.getClass();
        for (Class<?> cls2 : f9624b) {
            if (cls2.isAssignableFrom(cls)) {
                return true;
            }
        }
        return false;
    }

    public boolean B() {
        return this.f9625a instanceof Number;
    }

    public boolean D() {
        return this.f9625a instanceof String;
    }

    void E(Object obj) {
        if (obj instanceof Character) {
            this.f9625a = String.valueOf(((Character) obj).charValue());
        } else {
            com.google.gson.v.a.a((obj instanceof Number) || C(obj));
            this.f9625a = obj;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o.class != obj.getClass()) {
            return false;
        }
        o oVar = (o) obj;
        if (this.f9625a == null) {
            return oVar.f9625a == null;
        }
        if (A(this) && A(oVar)) {
            return w().longValue() == oVar.w().longValue();
        }
        Object obj2 = this.f9625a;
        if (!(obj2 instanceof Number) || !(oVar.f9625a instanceof Number)) {
            return obj2.equals(oVar.f9625a);
        }
        double dDoubleValue = w().doubleValue();
        double dDoubleValue2 = oVar.w().doubleValue();
        if (dDoubleValue != dDoubleValue2) {
            return Double.isNaN(dDoubleValue) && Double.isNaN(dDoubleValue2);
        }
        return true;
    }

    public int hashCode() {
        long jDoubleToLongBits;
        if (this.f9625a == null) {
            return 31;
        }
        if (A(this)) {
            jDoubleToLongBits = w().longValue();
        } else {
            Object obj = this.f9625a;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(w().doubleValue());
        }
        return (int) ((jDoubleToLongBits >>> 32) ^ jDoubleToLongBits);
    }

    public boolean n() {
        return z() ? o().booleanValue() : Boolean.parseBoolean(x());
    }

    Boolean o() {
        return (Boolean) this.f9625a;
    }

    public double q() {
        return B() ? w().doubleValue() : Double.parseDouble(x());
    }

    public int r() {
        return B() ? w().intValue() : Integer.parseInt(x());
    }

    public long t() {
        return B() ? w().longValue() : Long.parseLong(x());
    }

    public Number w() {
        Object obj = this.f9625a;
        return obj instanceof String ? new com.google.gson.v.g((String) this.f9625a) : (Number) obj;
    }

    public String x() {
        if (B()) {
            return w().toString();
        }
        return z() ? o().toString() : (String) this.f9625a;
    }

    public boolean z() {
        return this.f9625a instanceof Boolean;
    }

    public o(Number number) {
        E(number);
    }

    public o(String str) {
        E(str);
    }
}
