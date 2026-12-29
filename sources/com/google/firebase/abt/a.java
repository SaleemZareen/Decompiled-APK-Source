package com.google.firebase.abt;

import android.text.TextUtils;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: AbtExperimentInfo.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    private static final String[] g = {"experimentId", "experimentStartTime", "timeToLiveMillis", "triggerTimeoutMillis", "variantId"};
    static final DateFormat h = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f7885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f7886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Date f7887d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f7888e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f7889f;

    public a(String str, String str2, String str3, Date date, long j, long j2) {
        this.f7884a = str;
        this.f7885b = str2;
        this.f7886c = str3;
        this.f7887d = date;
        this.f7888e = j;
        this.f7889f = j2;
    }

    static a a(Map<String, String> map) throws AbtException {
        e(map);
        try {
            return new a(map.get("experimentId"), map.get("variantId"), map.containsKey("triggerEvent") ? map.get("triggerEvent") : BuildConfig.FLAVOR, h.parse(map.get("experimentStartTime")), Long.parseLong(map.get("triggerTimeoutMillis")), Long.parseLong(map.get("timeToLiveMillis")));
        } catch (NumberFormatException e2) {
            throw new AbtException("Could not process experiment: one of the durations could not be converted into a long.", e2);
        } catch (ParseException e3) {
            throw new AbtException("Could not process experiment: parsing experiment start time failed.", e3);
        }
    }

    private static void e(Map<String, String> map) throws AbtException {
        ArrayList arrayList = new ArrayList();
        for (String str : g) {
            if (!map.containsKey(str)) {
                arrayList.add(str);
            }
        }
        if (!arrayList.isEmpty()) {
            throw new AbtException(String.format("The following keys are missing from the experiment info map: %s", arrayList));
        }
    }

    String b() {
        return this.f7884a;
    }

    long c() {
        return this.f7887d.getTime();
    }

    com.google.firebase.analytics.a.a.c d(String str) {
        com.google.firebase.analytics.a.a.c cVar = new com.google.firebase.analytics.a.a.c();
        cVar.f7899a = str;
        cVar.m = c();
        cVar.f7900b = this.f7884a;
        cVar.f7901c = this.f7885b;
        cVar.f7902d = TextUtils.isEmpty(this.f7886c) ? null : this.f7886c;
        cVar.f7903e = this.f7888e;
        cVar.j = this.f7889f;
        return cVar;
    }
}
