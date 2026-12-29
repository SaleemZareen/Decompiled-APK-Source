package com.google.android.libraries.places.internal;

import java.lang.reflect.Type;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zzc' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzsc {
    public static final zzsc zza;
    private static final zzsc zzaa;
    private static final zzsc zzab;
    private static final zzsc zzac;
    private static final zzsc zzad;
    private static final zzsc zzae;
    private static final zzsc zzaf;
    private static final zzsc zzag;
    private static final zzsc zzah;
    private static final zzsc zzai;
    private static final zzsc zzaj;
    private static final zzsc zzak;
    private static final zzsc zzal;
    private static final zzsc zzam;
    private static final zzsc zzan;
    private static final zzsc zzao;
    private static final zzsc zzap;
    private static final zzsc zzaq;
    private static final zzsc zzar;
    private static final zzsc zzas;
    private static final zzsc zzat;
    private static final zzsc zzau;
    private static final zzsc zzav;
    private static final zzsc zzaw;
    private static final zzsc zzax;
    private static final zzsc zzay;
    public static final zzsc zzb;
    private static final zzsc[] zzbe;
    private static final Type[] zzbf;
    private static final /* synthetic */ zzsc[] zzbg;
    private static final zzsc zzc;
    private static final zzsc zzd;
    private static final zzsc zze;
    private static final zzsc zzf;
    private static final zzsc zzg;
    private static final zzsc zzh;
    private static final zzsc zzi;
    private static final zzsc zzj;
    private static final zzsc zzk;
    private static final zzsc zzl;
    private static final zzsc zzm;
    private static final zzsc zzn;
    private static final zzsc zzo;
    private static final zzsc zzp;
    private static final zzsc zzq;
    private static final zzsc zzr;
    private static final zzsc zzs;
    private static final zzsc zzt;
    private static final zzsc zzu;
    private static final zzsc zzv;
    private static final zzsc zzw;
    private static final zzsc zzx;
    private static final zzsc zzy;
    private static final zzsc zzz;
    private final zzsq zzaz;
    private final int zzba;
    private final zzse zzbb;
    private final Class<?> zzbc;
    private final boolean zzbd;

    static {
        zzse zzseVar = zzse.SCALAR;
        zzsq zzsqVar = zzsq.zze;
        zzc = new zzsc("DOUBLE", 0, 0, zzseVar, zzsqVar);
        zzsq zzsqVar2 = zzsq.zzd;
        zzd = new zzsc("FLOAT", 1, 1, zzseVar, zzsqVar2);
        zzsq zzsqVar3 = zzsq.zzc;
        zze = new zzsc("INT64", 2, 2, zzseVar, zzsqVar3);
        zzf = new zzsc("UINT64", 3, 3, zzseVar, zzsqVar3);
        zzsq zzsqVar4 = zzsq.zzb;
        zzg = new zzsc("INT32", 4, 4, zzseVar, zzsqVar4);
        zzh = new zzsc("FIXED64", 5, 5, zzseVar, zzsqVar3);
        zzi = new zzsc("FIXED32", 6, 6, zzseVar, zzsqVar4);
        zzsq zzsqVar5 = zzsq.zzf;
        zzj = new zzsc("BOOL", 7, 7, zzseVar, zzsqVar5);
        zzsq zzsqVar6 = zzsq.zzg;
        zzk = new zzsc("STRING", 8, 8, zzseVar, zzsqVar6);
        zzsq zzsqVar7 = zzsq.zzj;
        zzl = new zzsc("MESSAGE", 9, 9, zzseVar, zzsqVar7);
        zzsq zzsqVar8 = zzsq.zzh;
        zzm = new zzsc("BYTES", 10, 10, zzseVar, zzsqVar8);
        zzn = new zzsc("UINT32", 11, 11, zzseVar, zzsqVar4);
        zzsq zzsqVar9 = zzsq.zzi;
        zzo = new zzsc("ENUM", 12, 12, zzseVar, zzsqVar9);
        zzp = new zzsc("SFIXED32", 13, 13, zzseVar, zzsqVar4);
        zzq = new zzsc("SFIXED64", 14, 14, zzseVar, zzsqVar3);
        zzr = new zzsc("SINT32", 15, 15, zzseVar, zzsqVar4);
        zzs = new zzsc("SINT64", 16, 16, zzseVar, zzsqVar3);
        zzt = new zzsc("GROUP", 17, 17, zzseVar, zzsqVar7);
        zzse zzseVar2 = zzse.VECTOR;
        zzu = new zzsc("DOUBLE_LIST", 18, 18, zzseVar2, zzsqVar);
        zzv = new zzsc("FLOAT_LIST", 19, 19, zzseVar2, zzsqVar2);
        zzw = new zzsc("INT64_LIST", 20, 20, zzseVar2, zzsqVar3);
        zzx = new zzsc("UINT64_LIST", 21, 21, zzseVar2, zzsqVar3);
        zzy = new zzsc("INT32_LIST", 22, 22, zzseVar2, zzsqVar4);
        zzz = new zzsc("FIXED64_LIST", 23, 23, zzseVar2, zzsqVar3);
        zzaa = new zzsc("FIXED32_LIST", 24, 24, zzseVar2, zzsqVar4);
        zzab = new zzsc("BOOL_LIST", 25, 25, zzseVar2, zzsqVar5);
        zzac = new zzsc("STRING_LIST", 26, 26, zzseVar2, zzsqVar6);
        zzad = new zzsc("MESSAGE_LIST", 27, 27, zzseVar2, zzsqVar7);
        zzae = new zzsc("BYTES_LIST", 28, 28, zzseVar2, zzsqVar8);
        zzaf = new zzsc("UINT32_LIST", 29, 29, zzseVar2, zzsqVar4);
        zzag = new zzsc("ENUM_LIST", 30, 30, zzseVar2, zzsqVar9);
        zzah = new zzsc("SFIXED32_LIST", 31, 31, zzseVar2, zzsqVar4);
        zzai = new zzsc("SFIXED64_LIST", 32, 32, zzseVar2, zzsqVar3);
        zzaj = new zzsc("SINT32_LIST", 33, 33, zzseVar2, zzsqVar4);
        zzak = new zzsc("SINT64_LIST", 34, 34, zzseVar2, zzsqVar3);
        zzse zzseVar3 = zzse.PACKED_VECTOR;
        zza = new zzsc("DOUBLE_LIST_PACKED", 35, 35, zzseVar3, zzsqVar);
        zzal = new zzsc("FLOAT_LIST_PACKED", 36, 36, zzseVar3, zzsqVar2);
        zzam = new zzsc("INT64_LIST_PACKED", 37, 37, zzseVar3, zzsqVar3);
        zzan = new zzsc("UINT64_LIST_PACKED", 38, 38, zzseVar3, zzsqVar3);
        zzao = new zzsc("INT32_LIST_PACKED", 39, 39, zzseVar3, zzsqVar4);
        zzap = new zzsc("FIXED64_LIST_PACKED", 40, 40, zzseVar3, zzsqVar3);
        zzaq = new zzsc("FIXED32_LIST_PACKED", 41, 41, zzseVar3, zzsqVar4);
        zzar = new zzsc("BOOL_LIST_PACKED", 42, 42, zzseVar3, zzsqVar5);
        zzas = new zzsc("UINT32_LIST_PACKED", 43, 43, zzseVar3, zzsqVar4);
        zzat = new zzsc("ENUM_LIST_PACKED", 44, 44, zzseVar3, zzsqVar9);
        zzau = new zzsc("SFIXED32_LIST_PACKED", 45, 45, zzseVar3, zzsqVar4);
        zzsq zzsqVar10 = zzsq.zzc;
        zzav = new zzsc("SFIXED64_LIST_PACKED", 46, 46, zzseVar3, zzsqVar10);
        zzaw = new zzsc("SINT32_LIST_PACKED", 47, 47, zzseVar3, zzsq.zzb);
        zzb = new zzsc("SINT64_LIST_PACKED", 48, 48, zzseVar3, zzsqVar10);
        zzax = new zzsc("GROUP_LIST", 49, 49, zzseVar2, zzsqVar7);
        zzay = new zzsc("MAP", 50, 50, zzse.MAP, zzsq.zza);
        zzbg = new zzsc[]{zzc, zzd, zze, zzf, zzg, zzh, zzi, zzj, zzk, zzl, zzm, zzn, zzo, zzp, zzq, zzr, zzs, zzt, zzu, zzv, zzw, zzx, zzy, zzz, zzaa, zzab, zzac, zzad, zzae, zzaf, zzag, zzah, zzai, zzaj, zzak, zza, zzal, zzam, zzan, zzao, zzap, zzaq, zzar, zzas, zzat, zzau, zzav, zzaw, zzb, zzax, zzay};
        zzbf = new Type[0];
        zzsc[] zzscVarArrValues = values();
        zzbe = new zzsc[zzscVarArrValues.length];
        for (zzsc zzscVar : zzscVarArrValues) {
            zzbe[zzscVar.zzba] = zzscVar;
        }
    }

    private zzsc(String str, int i, int i2, zzse zzseVar, zzsq zzsqVar) {
        int i3;
        super(str, i);
        this.zzba = i2;
        this.zzbb = zzseVar;
        this.zzaz = zzsqVar;
        int i4 = zzsb.zza[zzseVar.ordinal()];
        if (i4 == 1 || i4 == 2) {
            this.zzbc = zzsqVar.zza();
        } else {
            this.zzbc = null;
        }
        this.zzbd = (zzseVar != zzse.SCALAR || (i3 = zzsb.zzb[zzsqVar.ordinal()]) == 1 || i3 == 2 || i3 == 3) ? false : true;
    }

    public static zzsc[] values() {
        return (zzsc[]) zzbg.clone();
    }

    public final int zza() {
        return this.zzba;
    }
}
