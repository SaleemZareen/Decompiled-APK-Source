package com.google.firebase.perf.metrics;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.google.firebase.perf.h.k;
import com.google.firebase.perf.internal.GaugeManager;
import com.google.firebase.perf.internal.PerfSession;
import com.google.firebase.perf.internal.SessionManager;
import com.google.firebase.perf.internal.b;
import com.google.firebase.perf.internal.j;
import com.google.firebase.perf.internal.m;
import com.google.firebase.perf.util.Timer;
import java.lang.ref.WeakReference;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class Trace extends b implements Parcelable, m {

    @Keep
    public static final Parcelable.Creator<Trace> CREATOR;
    private static final com.google.firebase.perf.g.a r = com.google.firebase.perf.g.a.e();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Trace f9468f;
    private final GaugeManager g;
    private final String h;
    private final List<PerfSession> i;
    private final List<Trace> j;
    private final Map<String, Counter> k;
    private final com.google.firebase.perf.util.a l;
    private final k m;
    private final Map<String, String> n;
    private Timer o;
    private Timer p;
    private final WeakReference<m> q;

    class a implements Parcelable.Creator<Trace> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Trace createFromParcel(Parcel parcel) {
            return new Trace(parcel, false, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Trace[] newArray(int i) {
            return new Trace[i];
        }
    }

    static {
        new ConcurrentHashMap();
        CREATOR = new a();
    }

    /* synthetic */ Trace(Parcel parcel, boolean z, a aVar) {
        this(parcel, z);
    }

    private void b(String str, String str2) {
        if (k()) {
            throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Trace '%s' has been stopped", this.h));
        }
        if (!this.n.containsKey(str) && this.n.size() >= 5) {
            throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Exceeds max limit of number of attributes - %d", 5));
        }
        String strD = j.d(new AbstractMap.SimpleEntry(str, str2));
        if (strD != null) {
            throw new IllegalArgumentException(strD);
        }
    }

    private Counter l(String str) {
        Counter counter = this.k.get(str);
        if (counter != null) {
            return counter;
        }
        Counter counter2 = new Counter(str);
        this.k.put(str, counter2);
        return counter2;
    }

    private void m(Timer timer) {
        if (this.j.isEmpty()) {
            return;
        }
        Trace trace = this.j.get(this.j.size() - 1);
        if (trace.p == null) {
            trace.p = timer;
        }
    }

    @Override // com.google.firebase.perf.internal.m
    public void a(PerfSession perfSession) {
        if (perfSession == null) {
            r.f("Unable to add new SessionId to the Trace. Continuing without it.");
        } else {
            if (!i() || k()) {
                return;
            }
            this.i.add(perfSession);
        }
    }

    Map<String, Counter> c() {
        return this.k;
    }

    Timer d() {
        return this.p;
    }

    @Override // android.os.Parcelable
    @Keep
    public int describeContents() {
        return 0;
    }

    String e() {
        return this.h;
    }

    List<PerfSession> f() {
        List<PerfSession> listUnmodifiableList;
        synchronized (this.i) {
            ArrayList arrayList = new ArrayList();
            for (PerfSession perfSession : this.i) {
                if (perfSession != null) {
                    arrayList.add(perfSession);
                }
            }
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
        }
        return listUnmodifiableList;
    }

    protected void finalize() throws Throwable {
        try {
            if (j()) {
                r.j("Trace '%s' is started but not stopped when it is destructed!", this.h);
                incrementTsnsCount(1);
            }
        } finally {
            super.finalize();
        }
    }

    Timer g() {
        return this.o;
    }

    @Keep
    public String getAttribute(String str) {
        return this.n.get(str);
    }

    @Keep
    public Map<String, String> getAttributes() {
        return new HashMap(this.n);
    }

    @Keep
    public long getLongMetric(String str) {
        Counter counter = str != null ? this.k.get(str.trim()) : null;
        if (counter == null) {
            return 0L;
        }
        return counter.a();
    }

    List<Trace> h() {
        return this.j;
    }

    boolean i() {
        return this.o != null;
    }

    @Keep
    public void incrementMetric(String str, long j) {
        String strE = j.e(str);
        if (strE != null) {
            r.d("Cannot increment metric '%s'. Metric name is invalid.(%s)", str, strE);
            return;
        }
        if (!i()) {
            r.j("Cannot increment metric '%s' for trace '%s' because it's not started", str, this.h);
        } else {
            if (k()) {
                r.j("Cannot increment metric '%s' for trace '%s' because it's been stopped", str, this.h);
                return;
            }
            Counter counterL = l(str.trim());
            counterL.c(j);
            r.b("Incrementing metric '%s' to %d on trace '%s'", str, Long.valueOf(counterL.a()), this.h);
        }
    }

    boolean j() {
        return i() && !k();
    }

    boolean k() {
        return this.p != null;
    }

    @Keep
    public void putAttribute(String str, String str2) {
        boolean z = false;
        try {
            str = str.trim();
            str2 = str2.trim();
            b(str, str2);
            r.b("Setting attribute '%s' to '%s' on trace '%s'", str, str2, this.h);
            z = true;
        } catch (Exception e2) {
            r.d("Can not set attribute '%s' with value '%s' (%s)", str, str2, e2.getMessage());
        }
        if (z) {
            this.n.put(str, str2);
        }
    }

    @Keep
    public void putMetric(String str, long j) {
        String strE = j.e(str);
        if (strE != null) {
            r.d("Cannot set value for metric '%s'. Metric name is invalid.(%s)", str, strE);
            return;
        }
        if (!i()) {
            r.j("Cannot set value for metric '%s' for trace '%s' because it's not started", str, this.h);
        } else if (k()) {
            r.j("Cannot set value for metric '%s' for trace '%s' because it's been stopped", str, this.h);
        } else {
            l(str.trim()).d(j);
            r.b("Setting metric '%s' to '%s' on trace '%s'", str, Long.valueOf(j), this.h);
        }
    }

    @Keep
    public void removeAttribute(String str) {
        if (k()) {
            r.c("Can't remove a attribute from a Trace that's stopped.");
        } else {
            this.n.remove(str);
        }
    }

    @Keep
    public void start() {
        if (!com.google.firebase.perf.d.a.f().I()) {
            r.f("Trace feature is disabled.");
            return;
        }
        String strF = j.f(this.h);
        if (strF != null) {
            r.d("Cannot start trace '%s'. Trace name is invalid.(%s)", this.h, strF);
            return;
        }
        if (this.o != null) {
            r.d("Trace '%s' has already started, should not start again!", this.h);
            return;
        }
        this.o = this.l.a();
        registerForAppState();
        PerfSession perfSession = SessionManager.getInstance().perfSession();
        SessionManager.getInstance().registerForSessionUpdates(this.q);
        a(perfSession);
        if (perfSession.f()) {
            this.g.collectGaugeMetricOnce(perfSession.d());
        }
    }

    @Keep
    public void stop() {
        if (!i()) {
            r.d("Trace '%s' has not been started so unable to stop!", this.h);
            return;
        }
        if (k()) {
            r.d("Trace '%s' has already stopped, should not stop again!", this.h);
            return;
        }
        SessionManager.getInstance().unregisterForSessionUpdates(this.q);
        unregisterForAppState();
        Timer timerA = this.l.a();
        this.p = timerA;
        if (this.f9468f == null) {
            m(timerA);
            if (this.h.isEmpty()) {
                r.c("Trace name is empty, no log is sent to server");
                return;
            }
            this.m.w(new com.google.firebase.perf.metrics.a(this).a(), getAppState());
            if (SessionManager.getInstance().perfSession().f()) {
                this.g.collectGaugeMetricOnce(SessionManager.getInstance().perfSession().d());
            }
        }
    }

    @Override // android.os.Parcelable
    @Keep
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f9468f, 0);
        parcel.writeString(this.h);
        parcel.writeList(this.j);
        parcel.writeMap(this.k);
        parcel.writeParcelable(this.o, 0);
        parcel.writeParcelable(this.p, 0);
        synchronized (this.i) {
            parcel.writeList(this.i);
        }
    }

    public Trace(String str, k kVar, com.google.firebase.perf.util.a aVar, com.google.firebase.perf.internal.a aVar2) {
        this(str, kVar, aVar, aVar2, GaugeManager.getInstance());
    }

    public Trace(String str, k kVar, com.google.firebase.perf.util.a aVar, com.google.firebase.perf.internal.a aVar2, GaugeManager gaugeManager) {
        super(aVar2);
        this.q = new WeakReference<>(this);
        this.f9468f = null;
        this.h = str.trim();
        this.j = new ArrayList();
        this.k = new ConcurrentHashMap();
        this.n = new ConcurrentHashMap();
        this.l = aVar;
        this.m = kVar;
        this.i = Collections.synchronizedList(new ArrayList());
        this.g = gaugeManager;
    }

    private Trace(Parcel parcel, boolean z) {
        super(z ? null : com.google.firebase.perf.internal.a.b());
        this.q = new WeakReference<>(this);
        this.f9468f = (Trace) parcel.readParcelable(Trace.class.getClassLoader());
        this.h = parcel.readString();
        ArrayList arrayList = new ArrayList();
        this.j = arrayList;
        parcel.readList(arrayList, Trace.class.getClassLoader());
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.k = concurrentHashMap;
        this.n = new ConcurrentHashMap();
        parcel.readMap(concurrentHashMap, Counter.class.getClassLoader());
        this.o = (Timer) parcel.readParcelable(Timer.class.getClassLoader());
        this.p = (Timer) parcel.readParcelable(Timer.class.getClassLoader());
        List<PerfSession> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        this.i = listSynchronizedList;
        parcel.readList(listSynchronizedList, PerfSession.class.getClassLoader());
        if (z) {
            this.m = null;
            this.l = null;
            this.g = null;
        } else {
            this.m = k.e();
            this.l = new com.google.firebase.perf.util.a();
            this.g = GaugeManager.getInstance();
        }
    }
}
