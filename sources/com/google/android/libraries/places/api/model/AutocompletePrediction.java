package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import android.text.SpannableString;
import android.text.style.CharacterStyle;
import com.google.android.libraries.places.internal.zzgi;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AutocompletePrediction implements Parcelable {

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
    public static abstract class Builder {
        public AutocompletePrediction build() {
            AutocompletePrediction autocompletePredictionZza = zza();
            setPlaceTypes(zzgi.zza((Collection) autocompletePredictionZza.getPlaceTypes()));
            List<zza> listZzd = autocompletePredictionZza.zzd();
            if (listZzd != null) {
                zza(zzgi.zza((Collection) listZzd));
            }
            List<zza> listZze = autocompletePredictionZza.zze();
            if (listZze != null) {
                zzb(zzgi.zza((Collection) listZze));
            }
            List<zza> listZzf = autocompletePredictionZza.zzf();
            if (listZzf != null) {
                zzc(zzgi.zza((Collection) listZzf));
            }
            return zza();
        }

        public abstract Integer getDistanceMeters();

        public abstract String getFullText();

        public abstract List<Place.Type> getPlaceTypes();

        public abstract String getPrimaryText();

        public abstract String getSecondaryText();

        public abstract Builder setDistanceMeters(Integer num);

        public abstract Builder setFullText(String str);

        public abstract Builder setPlaceTypes(List<Place.Type> list);

        public abstract Builder setPrimaryText(String str);

        public abstract Builder setSecondaryText(String str);

        abstract Builder zza(String str);

        public abstract Builder zza(List<zza> list);

        abstract AutocompletePrediction zza();

        public abstract Builder zzb(List<zza> list);

        public abstract Builder zzc(List<zza> list);
    }

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
    public static abstract class zza implements Parcelable {
        public static zzba zzc() {
            return new zzf();
        }

        abstract int zza();

        abstract int zzb();
    }

    public static Builder builder(String str) {
        return new zzd().zza(str).setPlaceTypes(new ArrayList()).setFullText(BuildConfig.FLAVOR).setPrimaryText(BuildConfig.FLAVOR).setSecondaryText(BuildConfig.FLAVOR);
    }

    private static SpannableString zza(String str, List<zza> list, CharacterStyle characterStyle) {
        SpannableString spannableString = new SpannableString(str);
        if (str.length() != 0 && characterStyle != null && list != null) {
            for (zza zzaVar : list) {
                spannableString.setSpan(CharacterStyle.wrap(characterStyle), zzaVar.zza(), zzaVar.zza() + zzaVar.zzb(), 0);
            }
        }
        return spannableString;
    }

    public abstract Integer getDistanceMeters();

    public SpannableString getFullText(CharacterStyle characterStyle) {
        return zza(zza(), zzd(), characterStyle);
    }

    public abstract String getPlaceId();

    public abstract List<Place.Type> getPlaceTypes();

    public SpannableString getPrimaryText(CharacterStyle characterStyle) {
        return zza(zzb(), zze(), characterStyle);
    }

    public SpannableString getSecondaryText(CharacterStyle characterStyle) {
        return zza(zzc(), zzf(), characterStyle);
    }

    abstract String zza();

    abstract String zzb();

    abstract String zzc();

    abstract List<zza> zzd();

    abstract List<zza> zze();

    abstract List<zza> zzf();
}
