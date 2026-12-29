package com.google.firebase.perf.internal;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.perf.util.Timer;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class GaugeManager {
    private static final long APPROX_NUMBER_OF_DATA_POINTS_PER_GAUGE_METRIC = 20;
    private static final long INVALID_GAUGE_COLLECTION_FREQUENCY = -1;
    private static final long TIME_TO_WAIT_BEFORE_FLUSHING_GAUGES_QUEUE_MS = 20;
    private static final com.google.firebase.perf.g.a logger = com.google.firebase.perf.g.a.e();
    private static GaugeManager sharedInstance = new GaugeManager();
    private com.google.firebase.perf.i.d applicationProcessState;
    private final com.google.firebase.perf.d.a configResolver;
    private final com.google.firebase.perf.e.c cpuGaugeCollector;
    private ScheduledFuture gaugeManagerDataCollectionJob;
    private final ScheduledExecutorService gaugeManagerExecutor;
    private i gaugeMetadataManager;
    private final com.google.firebase.perf.e.f memoryGaugeCollector;
    private String sessionId;
    private final com.google.firebase.perf.h.k transportManager;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9444a;

        static {
            int[] iArr = new int[com.google.firebase.perf.i.d.values().length];
            f9444a = iArr;
            try {
                iArr[com.google.firebase.perf.i.d.BACKGROUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9444a[com.google.firebase.perf.i.d.FOREGROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private GaugeManager() {
        this(Executors.newSingleThreadScheduledExecutor(), com.google.firebase.perf.h.k.e(), com.google.firebase.perf.d.a.f(), null, com.google.firebase.perf.e.c.d(), com.google.firebase.perf.e.f.c());
    }

    private long getCpuGaugeCollectionFrequencyMs(com.google.firebase.perf.i.d dVar) {
        long jW;
        int i = a.f9444a[dVar.ordinal()];
        if (i != 1) {
            jW = i != 2 ? -1L : this.configResolver.x();
        } else {
            jW = this.configResolver.w();
        }
        return com.google.firebase.perf.e.c.e(jW) ? INVALID_GAUGE_COLLECTION_FREQUENCY : jW;
    }

    private com.google.firebase.perf.i.f getGaugeMetadata() {
        com.google.firebase.perf.i.f.b bVarX = com.google.firebase.perf.i.f.X();
        bVarX.P(this.gaugeMetadataManager.e());
        bVarX.L(this.gaugeMetadataManager.b());
        bVarX.N(this.gaugeMetadataManager.c());
        bVarX.O(this.gaugeMetadataManager.d());
        return bVarX.b();
    }

    public static synchronized GaugeManager getInstance() {
        return sharedInstance;
    }

    private long getMemoryGaugeCollectionFrequencyMs(com.google.firebase.perf.i.d dVar) {
        long jZ;
        int i = a.f9444a[dVar.ordinal()];
        if (i != 1) {
            jZ = i != 2 ? -1L : this.configResolver.A();
        } else {
            jZ = this.configResolver.z();
        }
        return com.google.firebase.perf.e.f.d(jZ) ? INVALID_GAUGE_COLLECTION_FREQUENCY : jZ;
    }

    private boolean startCollectingCpuMetrics(long j, Timer timer) {
        if (j == INVALID_GAUGE_COLLECTION_FREQUENCY) {
            logger.a("Invalid Cpu Metrics collection frequency. Did not collect Cpu Metrics.");
            return false;
        }
        this.cpuGaugeCollector.j(j, timer);
        return true;
    }

    private boolean startCollectingMemoryMetrics(long j, Timer timer) {
        if (j == INVALID_GAUGE_COLLECTION_FREQUENCY) {
            logger.a("Invalid Memory Metrics collection frequency. Did not collect Memory Metrics.");
            return false;
        }
        this.memoryGaugeCollector.i(j, timer);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void syncFlush(String str, com.google.firebase.perf.i.d dVar) {
        com.google.firebase.perf.i.g.b bVarF0 = com.google.firebase.perf.i.g.f0();
        while (!this.cpuGaugeCollector.f9380f.isEmpty()) {
            bVarF0.N(this.cpuGaugeCollector.f9380f.poll());
        }
        while (!this.memoryGaugeCollector.f9385b.isEmpty()) {
            bVarF0.L(this.memoryGaugeCollector.f9385b.poll());
        }
        bVarF0.P(str);
        this.transportManager.u(bVarF0.b(), dVar);
    }

    public void collectGaugeMetricOnce(Timer timer) {
        collectGaugeMetricOnce(this.cpuGaugeCollector, this.memoryGaugeCollector, timer);
    }

    boolean logGaugeMetadata(String str, com.google.firebase.perf.i.d dVar) {
        if (this.gaugeMetadataManager == null) {
            return false;
        }
        com.google.firebase.perf.i.g.b bVarF0 = com.google.firebase.perf.i.g.f0();
        bVarF0.P(str);
        bVarF0.O(getGaugeMetadata());
        this.transportManager.u(bVarF0.b(), dVar);
        return true;
    }

    public void setApplicationContext(Context context) {
        this.gaugeMetadataManager = new i(context);
    }

    public void startCollectingGauges(PerfSession perfSession, com.google.firebase.perf.i.d dVar) {
        if (this.sessionId != null) {
            stopCollectingGauges();
        }
        long jStartCollectingGauges = startCollectingGauges(dVar, perfSession.d());
        if (jStartCollectingGauges == INVALID_GAUGE_COLLECTION_FREQUENCY) {
            logger.i("Invalid gauge collection frequency. Unable to start collecting Gauges.");
            return;
        }
        String strH = perfSession.h();
        this.sessionId = strH;
        this.applicationProcessState = dVar;
        try {
            long j = jStartCollectingGauges * 20;
            this.gaugeManagerDataCollectionJob = this.gaugeManagerExecutor.scheduleAtFixedRate(g.a(this, strH, dVar), j, j, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e2) {
            logger.i("Unable to start collecting Gauges: " + e2.getMessage());
        }
    }

    public void stopCollectingGauges() {
        String str = this.sessionId;
        if (str == null) {
            return;
        }
        com.google.firebase.perf.i.d dVar = this.applicationProcessState;
        this.cpuGaugeCollector.k();
        this.memoryGaugeCollector.j();
        ScheduledFuture scheduledFuture = this.gaugeManagerDataCollectionJob;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.gaugeManagerExecutor.schedule(h.a(this, str, dVar), 20L, TimeUnit.MILLISECONDS);
        this.sessionId = null;
        this.applicationProcessState = com.google.firebase.perf.i.d.APPLICATION_PROCESS_STATE_UNKNOWN;
    }

    private static void collectGaugeMetricOnce(com.google.firebase.perf.e.c cVar, com.google.firebase.perf.e.f fVar, Timer timer) {
        cVar.a(timer);
        fVar.a(timer);
    }

    GaugeManager(ScheduledExecutorService scheduledExecutorService, com.google.firebase.perf.h.k kVar, com.google.firebase.perf.d.a aVar, i iVar, com.google.firebase.perf.e.c cVar, com.google.firebase.perf.e.f fVar) {
        this.applicationProcessState = com.google.firebase.perf.i.d.APPLICATION_PROCESS_STATE_UNKNOWN;
        this.sessionId = null;
        this.gaugeManagerDataCollectionJob = null;
        this.gaugeManagerExecutor = scheduledExecutorService;
        this.transportManager = kVar;
        this.configResolver = aVar;
        this.gaugeMetadataManager = iVar;
        this.cpuGaugeCollector = cVar;
        this.memoryGaugeCollector = fVar;
    }

    private long startCollectingGauges(com.google.firebase.perf.i.d dVar, Timer timer) {
        long cpuGaugeCollectionFrequencyMs = getCpuGaugeCollectionFrequencyMs(dVar);
        if (!startCollectingCpuMetrics(cpuGaugeCollectionFrequencyMs, timer)) {
            cpuGaugeCollectionFrequencyMs = -1;
        }
        long memoryGaugeCollectionFrequencyMs = getMemoryGaugeCollectionFrequencyMs(dVar);
        if (startCollectingMemoryMetrics(memoryGaugeCollectionFrequencyMs, timer)) {
            return cpuGaugeCollectionFrequencyMs == INVALID_GAUGE_COLLECTION_FREQUENCY ? memoryGaugeCollectionFrequencyMs : Math.min(cpuGaugeCollectionFrequencyMs, memoryGaugeCollectionFrequencyMs);
        }
        return cpuGaugeCollectionFrequencyMs;
    }
}
