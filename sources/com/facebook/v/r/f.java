package com.facebook.v.r;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;

/* JADX INFO: compiled from: ViewIndexingTrigger.java */
/* JADX INFO: loaded from: classes.dex */
class f implements SensorEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f4129a;

    /* JADX INFO: compiled from: ViewIndexingTrigger.java */
    public interface a {
        void a();
    }

    f() {
    }

    public void a(a aVar) {
        this.f4129a = aVar;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (this.f4129a != null) {
            float[] fArr = sensorEvent.values;
            double d2 = fArr[0] / 9.80665f;
            double d3 = fArr[1] / 9.80665f;
            double d4 = fArr[2] / 9.80665f;
            Double.isNaN(d2);
            Double.isNaN(d2);
            Double.isNaN(d3);
            Double.isNaN(d3);
            Double.isNaN(d4);
            Double.isNaN(d4);
            if (Math.sqrt((d2 * d2) + (d3 * d3) + (d4 * d4)) > 2.299999952316284d) {
                this.f4129a.a();
            }
        }
    }
}
