package androidx.core.app;

import android.app.Activity;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseIntArray;
import android.view.FrameMetrics;
import android.view.Window;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: FrameMetricsAggregator.java */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f1453a;

    /* JADX INFO: compiled from: FrameMetricsAggregator.java */
    private static class a extends b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static HandlerThread f1454e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static Handler f1455f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1456a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        SparseIntArray[] f1457b = new SparseIntArray[9];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ArrayList<WeakReference<Activity>> f1458c = new ArrayList<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Window.OnFrameMetricsAvailableListener f1459d = new WindowOnFrameMetricsAvailableListenerC0058a();

        /* JADX INFO: renamed from: androidx.core.app.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FrameMetricsAggregator.java */
        class WindowOnFrameMetricsAvailableListenerC0058a implements Window.OnFrameMetricsAvailableListener {
            WindowOnFrameMetricsAvailableListenerC0058a() {
            }

            @Override // android.view.Window.OnFrameMetricsAvailableListener
            public void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i) {
                a aVar = a.this;
                if ((aVar.f1456a & 1) != 0) {
                    aVar.c(aVar.f1457b[0], frameMetrics.getMetric(8));
                }
                a aVar2 = a.this;
                if ((aVar2.f1456a & 2) != 0) {
                    aVar2.c(aVar2.f1457b[1], frameMetrics.getMetric(1));
                }
                a aVar3 = a.this;
                if ((aVar3.f1456a & 4) != 0) {
                    aVar3.c(aVar3.f1457b[2], frameMetrics.getMetric(3));
                }
                a aVar4 = a.this;
                if ((aVar4.f1456a & 8) != 0) {
                    aVar4.c(aVar4.f1457b[3], frameMetrics.getMetric(4));
                }
                a aVar5 = a.this;
                if ((aVar5.f1456a & 16) != 0) {
                    aVar5.c(aVar5.f1457b[4], frameMetrics.getMetric(5));
                }
                a aVar6 = a.this;
                if ((aVar6.f1456a & 64) != 0) {
                    aVar6.c(aVar6.f1457b[6], frameMetrics.getMetric(7));
                }
                a aVar7 = a.this;
                if ((aVar7.f1456a & 32) != 0) {
                    aVar7.c(aVar7.f1457b[5], frameMetrics.getMetric(6));
                }
                a aVar8 = a.this;
                if ((aVar8.f1456a & 128) != 0) {
                    aVar8.c(aVar8.f1457b[7], frameMetrics.getMetric(0));
                }
                a aVar9 = a.this;
                if ((aVar9.f1456a & 256) != 0) {
                    aVar9.c(aVar9.f1457b[8], frameMetrics.getMetric(2));
                }
            }
        }

        a(int i) {
            this.f1456a = i;
        }

        @Override // androidx.core.app.f.b
        public void a(Activity activity) {
            if (f1454e == null) {
                HandlerThread handlerThread = new HandlerThread("FrameMetricsAggregator");
                f1454e = handlerThread;
                handlerThread.start();
                f1455f = new Handler(f1454e.getLooper());
            }
            for (int i = 0; i <= 8; i++) {
                SparseIntArray[] sparseIntArrayArr = this.f1457b;
                if (sparseIntArrayArr[i] == null && (this.f1456a & (1 << i)) != 0) {
                    sparseIntArrayArr[i] = new SparseIntArray();
                }
            }
            activity.getWindow().addOnFrameMetricsAvailableListener(this.f1459d, f1455f);
            this.f1458c.add(new WeakReference<>(activity));
        }

        @Override // androidx.core.app.f.b
        public SparseIntArray[] b(Activity activity) {
            for (WeakReference<Activity> weakReference : this.f1458c) {
                if (weakReference.get() == activity) {
                    this.f1458c.remove(weakReference);
                    break;
                }
            }
            activity.getWindow().removeOnFrameMetricsAvailableListener(this.f1459d);
            return this.f1457b;
        }

        void c(SparseIntArray sparseIntArray, long j) {
            if (sparseIntArray != null) {
                int i = (int) ((500000 + j) / 1000000);
                if (j >= 0) {
                    sparseIntArray.put(i, sparseIntArray.get(i) + 1);
                }
            }
        }
    }

    /* JADX INFO: compiled from: FrameMetricsAggregator.java */
    private static class b {
        b() {
        }

        public void a(Activity activity) {
        }

        public SparseIntArray[] b(Activity activity) {
            return null;
        }
    }

    public f() {
        this(1);
    }

    public void a(Activity activity) {
        this.f1453a.a(activity);
    }

    public SparseIntArray[] b(Activity activity) {
        return this.f1453a.b(activity);
    }

    public f(int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f1453a = new a(i);
        } else {
            this.f1453a = new b();
        }
    }
}
