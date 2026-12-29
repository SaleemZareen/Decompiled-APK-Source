package com.google.android.libraries.places.internal;

import android.os.Bundle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.p;
import androidx.lifecycle.w;
import androidx.lifecycle.x;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.e;
import com.google.android.gms.tasks.j;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.net.FetchPlaceResponse;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsResponse;
import java.util.List;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzes extends w {
    private final zzek zza;
    private final zzey zzb;
    private final zzfa zzc;
    private final p<zzef> zzd;

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
    public static final class zza implements x.b {
        private final zzek zza;
        private final zzey zzb;
        private final zzfa zzc;

        public zza(zzek zzekVar, zzey zzeyVar, zzfa zzfaVar) {
            this.zza = zzekVar;
            this.zzb = zzeyVar;
            this.zzc = zzfaVar;
        }

        @Override // androidx.lifecycle.x.b
        public final <T extends w> T create(Class<T> cls) {
            zzft.zza(cls == zzes.class, "This factory can only be used to instantiate its enclosing class.");
            return new zzes(this.zza, this.zzb, this.zzc);
        }
    }

    private zzes(zzek zzekVar, zzey zzeyVar, zzfa zzfaVar) {
        this.zzd = new p<>();
        this.zza = zzekVar;
        this.zzb = zzeyVar;
        this.zzc = zzfaVar;
    }

    @Override // androidx.lifecycle.w
    protected final void onCleared() {
        try {
            this.zza.zza();
            this.zzb.zzq();
            this.zzc.zza(this.zzb);
        } catch (Error | RuntimeException e2) {
            zzdk.zza(e2);
            throw e2;
        }
    }

    public final LiveData<zzef> zza() {
        return this.zzd;
    }

    public final void zzb() {
        this.zzb.zzw();
    }

    public final void zzc() {
        this.zzb.zzv();
        zza(BuildConfig.FLAVOR);
    }

    public final void zzd() {
        this.zzb.zzx();
    }

    public final void zze() {
        this.zzb.zzy();
    }

    public final void zzf() {
        this.zzb.zzp();
        zza(zzef.zzk());
    }

    public final void zza(Bundle bundle) {
        if (bundle == null) {
            this.zzd.l(zzef.zzg());
        }
    }

    public final void zzb(String str) {
        this.zza.zza();
        zza(str);
        zza(zzef.zzj());
    }

    public final void zza(final String str) {
        this.zzb.zza(str);
        if (str.isEmpty()) {
            this.zza.zza();
            zza(zzef.zzh());
        } else {
            j<FindAutocompletePredictionsResponse> jVarZza = this.zza.zza(str);
            if (!jVarZza.r()) {
                zza(zzef.zzi());
            }
            jVarZza.b(new e(this, str) { // from class: com.google.android.libraries.places.internal.zzev
                private final zzes zza;
                private final String zzb;

                {
                    this.zza = this;
                    this.zzb = str;
                }

                @Override // com.google.android.gms.tasks.e
                public final void onComplete(j jVar) {
                    this.zza.zza(this.zzb, jVar);
                }
            });
        }
    }

    public final void zza(final AutocompletePrediction autocompletePrediction, int i) {
        this.zzb.zza(i);
        j<FetchPlaceResponse> jVarZza = this.zza.zza(autocompletePrediction);
        if (!jVarZza.r()) {
            zza(zzef.zzi());
        }
        jVarZza.b(new e(this, autocompletePrediction) { // from class: com.google.android.libraries.places.internal.zzeu
            private final zzes zza;
            private final AutocompletePrediction zzb;

            {
                this.zza = this;
                this.zzb = autocompletePrediction;
            }

            @Override // com.google.android.gms.tasks.e
            public final void onComplete(j jVar) {
                this.zza.zza(this.zzb, jVar);
            }
        });
    }

    private final void zza(zzef zzefVar) {
        if (zzefVar.equals(this.zzd.e())) {
            return;
        }
        this.zzd.l(zzefVar);
    }

    private static Status zza(Exception exc) {
        if (exc instanceof ApiException) {
            return ((ApiException) exc).a();
        }
        return new Status(13, exc.getMessage());
    }

    private static boolean zza(Status status) {
        return status.x() || status.X1() == 9012 || status.X1() == 9011;
    }

    final /* synthetic */ void zza(AutocompletePrediction autocompletePrediction, j jVar) {
        if (jVar.q()) {
            return;
        }
        Exception excN = jVar.n();
        if (excN == null) {
            this.zzb.zzt();
            zza(zzef.zza(((FetchPlaceResponse) jVar.o()).getPlace()));
            return;
        }
        this.zzb.zzu();
        Status statusZza = zza(excN);
        if (zza(statusZza)) {
            zza(zzef.zza(statusZza));
        } else {
            zza(zzef.zza(autocompletePrediction, statusZza));
        }
    }

    final /* synthetic */ void zza(String str, j jVar) {
        if (jVar.q()) {
            return;
        }
        Exception excN = jVar.n();
        if (excN == null) {
            this.zzb.zzr();
            List<AutocompletePrediction> autocompletePredictions = ((FindAutocompletePredictionsResponse) jVar.o()).getAutocompletePredictions();
            if (autocompletePredictions.isEmpty()) {
                zza(zzef.zza(str));
                return;
            } else {
                zza(zzef.zza(autocompletePredictions));
                return;
            }
        }
        this.zzb.zzs();
        Status statusZza = zza(excN);
        if (zza(statusZza)) {
            zza(zzef.zza(statusZza));
        } else {
            zza(zzef.zza(str, statusZza));
        }
    }
}
