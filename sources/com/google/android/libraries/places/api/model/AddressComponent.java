package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.libraries.places.internal.zzft;
import com.google.android.libraries.places.internal.zzgi;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AddressComponent implements Parcelable {

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
    public static abstract class Builder {
        public AddressComponent build() {
            AddressComponent addressComponentZza = zza();
            zzft.zzb(!addressComponentZza.getName().isEmpty(), "Name must not be empty.");
            List<String> types = addressComponentZza.getTypes();
            Iterator<String> it = types.iterator();
            while (it.hasNext()) {
                zzft.zzb(!TextUtils.isEmpty(it.next()), "Types must not contain null or empty values.");
            }
            zza(zzgi.zza((Collection) types));
            return zza();
        }

        public abstract String getShortName();

        public abstract Builder setShortName(String str);

        abstract Builder zza(String str);

        abstract Builder zza(List<String> list);

        abstract AddressComponent zza();
    }

    public static Builder builder(String str, List<String> list) {
        return new zzc().zza(str).zza(list);
    }

    public abstract String getName();

    public abstract String getShortName();

    public abstract List<String> getTypes();
}
