package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzcj {
    private zzb[] addressComponents;
    private String businessStatus;
    private String formattedAddress;
    private zza geometry;
    private String icon;
    private String internationalPhoneNumber;
    private String name;
    private zzc openingHours;
    private zzd[] photos;
    private String placeId;
    private zze plusCode;
    private Integer priceLevel;
    private Double rating;
    private String[] types;
    private Integer userRatingsTotal;
    private Integer utcOffset;
    private String website;

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
    static class zza {
        private zzb location;
        private C0182zza viewport;

        /* JADX INFO: renamed from: com.google.android.libraries.places.internal.zzcj$zza$zza, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
        static class C0182zza {
            private zzb northeast;
            private zzb southwest;

            C0182zza() {
            }

            final zzb zza() {
                return this.northeast;
            }

            final zzb zzb() {
                return this.southwest;
            }
        }

        /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
        static class zzb {
            private Double lat;
            private Double lng;

            zzb() {
            }

            final Double zza() {
                return this.lat;
            }

            final Double zzb() {
                return this.lng;
            }
        }

        zza() {
        }

        final zzb zza() {
            return this.location;
        }

        final C0182zza zzb() {
            return this.viewport;
        }
    }

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
    static class zzb {
        private String longName;
        private String shortName;
        private String[] types;

        zzb() {
        }

        final String zza() {
            return this.longName;
        }

        final String zzb() {
            return this.shortName;
        }

        final zzgi<String> zzc() {
            String[] strArr = this.types;
            if (strArr != null) {
                return zzgi.zza((Object[]) strArr);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
    static class zzc {
        private zza[] periods;
        private String[] weekdayText;

        /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
        static class zza {
            private zzb close;
            private zzb open;

            zza() {
            }

            final zzb zza() {
                return this.close;
            }

            final zzb zzb() {
                return this.open;
            }
        }

        /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
        static class zzb {
            private Integer day;
            private String time;

            zzb() {
            }

            final Integer zza() {
                return this.day;
            }

            final String zzb() {
                return this.time;
            }
        }

        zzc() {
        }

        final zzgi<zza> zza() {
            zza[] zzaVarArr = this.periods;
            if (zzaVarArr != null) {
                return zzgi.zza((Object[]) zzaVarArr);
            }
            return null;
        }

        final zzgi<String> zzb() {
            String[] strArr = this.weekdayText;
            if (strArr != null) {
                return zzgi.zza((Object[]) strArr);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
    static class zzd {
        private Integer height;
        private String[] htmlAttributions;
        private String photoReference;
        private Integer width;

        zzd() {
        }

        final Integer zza() {
            return this.height;
        }

        final Integer zzb() {
            return this.width;
        }

        final String zzc() {
            return this.photoReference;
        }

        final zzgi<String> zzd() {
            String[] strArr = this.htmlAttributions;
            if (strArr != null) {
                return zzgi.zza((Object[]) strArr);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
    static class zze {
        private String compoundCode;
        private String globalCode;

        zze() {
        }

        final String zza() {
            return this.compoundCode;
        }

        final String zzb() {
            return this.globalCode;
        }
    }

    zzcj() {
    }

    final zzgi<zzb> zza() {
        zzb[] zzbVarArr = this.addressComponents;
        if (zzbVarArr != null) {
            return zzgi.zza((Object[]) zzbVarArr);
        }
        return null;
    }

    final String zzb() {
        return this.businessStatus;
    }

    final String zzc() {
        return this.formattedAddress;
    }

    final zza zzd() {
        return this.geometry;
    }

    final String zze() {
        return this.internationalPhoneNumber;
    }

    final String zzf() {
        return this.name;
    }

    final zzc zzg() {
        return this.openingHours;
    }

    final zzgi<zzd> zzh() {
        zzd[] zzdVarArr = this.photos;
        if (zzdVarArr != null) {
            return zzgi.zza((Object[]) zzdVarArr);
        }
        return null;
    }

    final String zzi() {
        return this.placeId;
    }

    final zze zzj() {
        return this.plusCode;
    }

    final Integer zzk() {
        return this.priceLevel;
    }

    final Double zzl() {
        return this.rating;
    }

    final zzgi<String> zzm() {
        String[] strArr = this.types;
        if (strArr != null) {
            return zzgi.zza((Object[]) strArr);
        }
        return null;
    }

    final Integer zzn() {
        return this.userRatingsTotal;
    }

    final Integer zzo() {
        return this.utcOffset;
    }

    final String zzp() {
        return this.website;
    }
}
