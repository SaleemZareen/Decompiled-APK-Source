package com.facebook.v.t;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.util.UUID;

/* JADX INFO: compiled from: SessionInfo.java */
/* JADX INFO: loaded from: classes.dex */
class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Long f4184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Long f4185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Long f4187d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private k f4188e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private UUID f4189f;

    public i(Long l, Long l2) {
        this(l, l2, UUID.randomUUID());
    }

    public static void a() {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(com.facebook.h.e()).edit();
        editorEdit.remove("com.facebook.appevents.SessionInfo.sessionStartTime");
        editorEdit.remove("com.facebook.appevents.SessionInfo.sessionEndTime");
        editorEdit.remove("com.facebook.appevents.SessionInfo.interruptionCount");
        editorEdit.remove("com.facebook.appevents.SessionInfo.sessionId");
        editorEdit.apply();
        k.a();
    }

    public static i h() {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(com.facebook.h.e());
        long j = defaultSharedPreferences.getLong("com.facebook.appevents.SessionInfo.sessionStartTime", 0L);
        long j2 = defaultSharedPreferences.getLong("com.facebook.appevents.SessionInfo.sessionEndTime", 0L);
        String string = defaultSharedPreferences.getString("com.facebook.appevents.SessionInfo.sessionId", null);
        if (j == 0 || j2 == 0 || string == null) {
            return null;
        }
        i iVar = new i(Long.valueOf(j), Long.valueOf(j2));
        iVar.f4186c = defaultSharedPreferences.getInt("com.facebook.appevents.SessionInfo.interruptionCount", 0);
        iVar.f4188e = k.b();
        iVar.f4187d = Long.valueOf(System.currentTimeMillis());
        iVar.f4189f = UUID.fromString(string);
        return iVar;
    }

    public long b() {
        Long l = this.f4187d;
        if (l == null) {
            return 0L;
        }
        return l.longValue();
    }

    public int c() {
        return this.f4186c;
    }

    public UUID d() {
        return this.f4189f;
    }

    public Long e() {
        return this.f4185b;
    }

    public long f() {
        Long l;
        if (this.f4184a == null || (l = this.f4185b) == null) {
            return 0L;
        }
        return l.longValue() - this.f4184a.longValue();
    }

    public k g() {
        return this.f4188e;
    }

    public void i() {
        this.f4186c++;
    }

    public void j(Long l) {
        this.f4185b = l;
    }

    public void k() {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(com.facebook.h.e()).edit();
        editorEdit.putLong("com.facebook.appevents.SessionInfo.sessionStartTime", this.f4184a.longValue());
        editorEdit.putLong("com.facebook.appevents.SessionInfo.sessionEndTime", this.f4185b.longValue());
        editorEdit.putInt("com.facebook.appevents.SessionInfo.interruptionCount", this.f4186c);
        editorEdit.putString("com.facebook.appevents.SessionInfo.sessionId", this.f4189f.toString());
        editorEdit.apply();
        k kVar = this.f4188e;
        if (kVar != null) {
            kVar.c();
        }
    }

    public i(Long l, Long l2, UUID uuid) {
        this.f4184a = l;
        this.f4185b = l2;
        this.f4189f = uuid;
    }
}
