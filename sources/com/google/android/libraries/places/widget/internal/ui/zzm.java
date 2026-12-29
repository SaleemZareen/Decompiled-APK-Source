package com.google.android.libraries.places.widget.internal.ui;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.a;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.libraries.places.R;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.internal.zzdk;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzm extends RecyclerView.c0 implements View.OnClickListener {
    private final zzo zza;
    private final TextView zzb;
    private final TextView zzc;
    private AutocompletePrediction zzd;
    private boolean zze;

    public zzm(zzo zzoVar, View view) {
        super(view);
        this.zza = zzoVar;
        this.zzb = (TextView) view.findViewById(R.id.places_autocomplete_prediction_primary_text);
        this.zzc = (TextView) view.findViewById(R.id.places_autocomplete_prediction_secondary_text);
        this.itemView.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        try {
            this.zza.zza(this.zzd, getAdapterPosition());
        } catch (Error | RuntimeException e2) {
            zzdk.zza(e2);
            throw e2;
        }
    }

    public final void zza(AutocompletePrediction autocompletePrediction, boolean z) {
        this.zzd = autocompletePrediction;
        this.zze = z;
        this.zzb.setText(autocompletePrediction.getPrimaryText(new ForegroundColorSpan(a.d(this.itemView.getContext(), R.color.places_autocomplete_prediction_primary_text_highlight))));
        SpannableString secondaryText = autocompletePrediction.getSecondaryText(null);
        this.zzc.setText(secondaryText);
        if (secondaryText.length() == 0) {
            this.zzc.setVisibility(8);
            this.zzb.setGravity(16);
        } else {
            this.zzc.setVisibility(0);
            this.zzb.setGravity(80);
        }
    }

    public final boolean zza() {
        return this.zze;
    }
}
