package com.google.android.libraries.places.widget.internal.ui;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.m;
import com.google.android.libraries.places.R;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.internal.zzdk;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzl extends m<AutocompletePrediction, zzm> {
    private final zzo zza;
    private int zzb;
    private boolean zzc;

    public zzl(zzo zzoVar) {
        super(new zzn());
        this.zzc = true;
        this.zza = zzoVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzm onCreateViewHolder(ViewGroup viewGroup, int i) {
        try {
            return new zzm(this.zza, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.places_autocomplete_prediction, viewGroup, false));
        } catch (Error | RuntimeException e2) {
            zzdk.zza(e2);
            throw e2;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final /* synthetic */ void onBindViewHolder(RecyclerView.c0 c0Var, int i) {
        try {
            ((zzm) c0Var).zza(getItem(i), this.zzc);
        } catch (Error | RuntimeException e2) {
            zzdk.zza(e2);
            throw e2;
        }
    }

    @Override // androidx.recyclerview.widget.m
    public final void submitList(List<AutocompletePrediction> list) {
        try {
            int size = 0;
            this.zzc = (this.zzb != 0 || list == null || list.isEmpty()) ? false : true;
            if (list != null) {
                size = list.size();
            }
            this.zzb = size;
            super.submitList(list);
        } catch (Error | RuntimeException e2) {
            zzdk.zza(e2);
            throw e2;
        }
    }
}
