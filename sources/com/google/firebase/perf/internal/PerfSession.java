package com.google.firebase.perf.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.perf.util.Timer;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public class PerfSession implements Parcelable {
    public static final Parcelable.Creator<PerfSession> CREATOR = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f9445f;
    private boolean g;
    private Timer h;

    class a implements Parcelable.Creator<PerfSession> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PerfSession createFromParcel(Parcel parcel) {
            return new PerfSession(parcel, (a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public PerfSession[] newArray(int i) {
            return new PerfSession[i];
        }
    }

    /* synthetic */ PerfSession(Parcel parcel, a aVar) {
        this(parcel);
    }

    public static com.google.firebase.perf.i.k[] b(List<PerfSession> list) {
        if (list.isEmpty()) {
            return null;
        }
        com.google.firebase.perf.i.k[] kVarArr = new com.google.firebase.perf.i.k[list.size()];
        com.google.firebase.perf.i.k kVarA = list.get(0).a();
        boolean z = false;
        for (int i = 1; i < list.size(); i++) {
            com.google.firebase.perf.i.k kVarA2 = list.get(i).a();
            if (z || !list.get(i).g()) {
                kVarArr[i] = kVarA2;
            } else {
                kVarArr[0] = kVarA2;
                kVarArr[i] = kVarA;
                z = true;
            }
        }
        if (!z) {
            kVarArr[0] = kVarA;
        }
        return kVarArr;
    }

    public static PerfSession c() {
        String strReplaceAll = UUID.randomUUID().toString().replaceAll("\\-", BuildConfig.FLAVOR);
        PerfSession perfSession = new PerfSession(strReplaceAll, new com.google.firebase.perf.util.a());
        perfSession.i(j());
        com.google.firebase.perf.g.a aVarE = com.google.firebase.perf.g.a.e();
        Object[] objArr = new Object[2];
        objArr[0] = perfSession.g() ? "Verbose" : "Non Verbose";
        objArr[1] = strReplaceAll;
        aVarE.b("Creating a new %s Session: %s", objArr);
        return perfSession;
    }

    public static boolean j() {
        com.google.firebase.perf.d.a aVarF = com.google.firebase.perf.d.a.f();
        return aVarF.I() && Math.random() < ((double) aVarF.B());
    }

    public com.google.firebase.perf.i.k a() {
        com.google.firebase.perf.i.k.c cVarX = com.google.firebase.perf.i.k.X();
        cVarX.N(this.f9445f);
        if (this.g) {
            cVarX.L(com.google.firebase.perf.i.l.GAUGES_AND_SYSTEM_EVENTS);
        }
        return cVarX.b();
    }

    public Timer d() {
        return this.h;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean e() {
        return TimeUnit.MICROSECONDS.toMinutes(this.h.b()) > com.google.firebase.perf.d.a.f().y();
    }

    public boolean f() {
        return this.g;
    }

    public boolean g() {
        return this.g;
    }

    public String h() {
        return this.f9445f;
    }

    public void i(boolean z) {
        this.g = z;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9445f);
        parcel.writeByte(this.g ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.h, 0);
    }

    public PerfSession(String str, com.google.firebase.perf.util.a aVar) {
        this.g = false;
        this.f9445f = str;
        this.h = aVar.a();
    }

    private PerfSession(Parcel parcel) {
        this.g = false;
        this.f9445f = parcel.readString();
        this.g = parcel.readByte() != 0;
        this.h = (Timer) parcel.readParcelable(Timer.class.getClassLoader());
    }
}
