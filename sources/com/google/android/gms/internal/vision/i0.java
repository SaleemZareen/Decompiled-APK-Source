package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
public enum i0 implements f2 {
    UNKNOWN_FORMAT(0),
    CONTACT_INFO(1),
    EMAIL(2),
    ISBN(3),
    PHONE(4),
    PRODUCT(5),
    SMS(6),
    TEXT(7),
    URL(8),
    WIFI(9),
    GEO(10),
    CALENDAR_EVENT(11),
    DRIVER_LICENSE(12),
    BOARDING_PASS(13);


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f6574f;

    i0(int i) {
        this.f6574f = i;
    }

    public static i0 a(int i) {
        switch (i) {
            case 0:
                return UNKNOWN_FORMAT;
            case 1:
                return CONTACT_INFO;
            case 2:
                return EMAIL;
            case 3:
                return ISBN;
            case 4:
                return PHONE;
            case 5:
                return PRODUCT;
            case 6:
                return SMS;
            case 7:
                return TEXT;
            case 8:
                return URL;
            case 9:
                return WIFI;
            case 10:
                return GEO;
            case 11:
                return CALENDAR_EVENT;
            case 12:
                return DRIVER_LICENSE;
            case 13:
                return BOARDING_PASS;
            default:
                return null;
        }
    }

    public static h2 g() {
        return k0.f6581a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + i0.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.f6574f + " name=" + name() + '>';
    }

    @Override // com.google.android.gms.internal.vision.f2
    public final int zza() {
        return this.f6574f;
    }
}
