package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzaz {
    private String description;
    private Integer distanceMeters;
    private zza[] matchedSubstrings;
    private String placeId;
    private zzb structuredFormatting;
    private String[] types;

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
    static class zza {
        Integer length;
        Integer offset;

        zza() {
        }
    }

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
    static class zzb {
        private String mainText;
        private zza[] mainTextMatchedSubstrings;
        private String secondaryText;
        private zza[] secondaryTextMatchedSubstrings;

        zzb() {
        }

        final String zza() {
            return this.mainText;
        }

        final String zzb() {
            return this.secondaryText;
        }

        final zzgi<zza> zzc() {
            zza[] zzaVarArr = this.mainTextMatchedSubstrings;
            if (zzaVarArr != null) {
                return zzgi.zza((Object[]) zzaVarArr);
            }
            return null;
        }

        final zzgi<zza> zzd() {
            zza[] zzaVarArr = this.secondaryTextMatchedSubstrings;
            if (zzaVarArr != null) {
                return zzgi.zza((Object[]) zzaVarArr);
            }
            return null;
        }
    }

    zzaz() {
    }

    final String zza() {
        return this.description;
    }

    final Integer zzb() {
        return this.distanceMeters;
    }

    final String zzc() {
        return this.placeId;
    }

    final zzb zzd() {
        return this.structuredFormatting;
    }

    final zzgi<String> zze() {
        String[] strArr = this.types;
        if (strArr != null) {
            return zzgi.zza((Object[]) strArr);
        }
        return null;
    }

    final zzgi<zza> zzf() {
        zza[] zzaVarArr = this.matchedSubstrings;
        if (zzaVarArr != null) {
            return zzgi.zza((Object[]) zzaVarArr);
        }
        return null;
    }
}
