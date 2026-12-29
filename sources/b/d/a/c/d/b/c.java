package b.d.a.c.d.b;

import com.google.android.gms.common.Feature;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-api-phone@@17.5.1 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Feature f2446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Feature f2447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Feature f2448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Feature f2449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Feature[] f2450e;

    static {
        Feature feature = new Feature("sms_code_autofill", 2L);
        f2446a = feature;
        Feature feature2 = new Feature("sms_code_browser", 2L);
        f2447b = feature2;
        Feature feature3 = new Feature("sms_retrieve", 1L);
        f2448c = feature3;
        Feature feature4 = new Feature("user_consent", 3L);
        f2449d = feature4;
        f2450e = new Feature[]{feature, feature2, feature3, feature4};
    }
}
