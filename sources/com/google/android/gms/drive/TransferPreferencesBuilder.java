package com.google.android.gms.drive;

import com.google.android.gms.common.internal.n;

/* JADX INFO: loaded from: classes.dex */
public class TransferPreferencesBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final TransferPreferences f5155a = new a(1, true, 256);

    static class a implements TransferPreferences {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f5156f;
        private final boolean g;
        private final int h;

        a(int i, boolean z, int i2) {
            this.f5156f = i;
            this.g = z;
            this.h = i2;
        }

        @Override // com.google.android.gms.drive.TransferPreferences
        public final int G1() {
            return this.h;
        }

        @Override // com.google.android.gms.drive.TransferPreferences
        public final boolean R0() {
            return this.g;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (aVar.f5156f == this.f5156f && aVar.g == this.g && aVar.h == this.h) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return n.c(Integer.valueOf(this.f5156f), Boolean.valueOf(this.g), Integer.valueOf(this.h));
        }

        @Override // com.google.android.gms.drive.TransferPreferences
        public final int k1() {
            return this.f5156f;
        }

        public final String toString() {
            return String.format("NetworkPreference: %s, IsRoamingAllowed %s, BatteryUsagePreference %s", Integer.valueOf(this.f5156f), Boolean.valueOf(this.g), Integer.valueOf(this.h));
        }
    }

    public TransferPreferencesBuilder() {
        this(f5155a);
    }

    public TransferPreferencesBuilder(TransferPreferences transferPreferences) {
        transferPreferences.k1();
        transferPreferences.R0();
        transferPreferences.G1();
    }
}
