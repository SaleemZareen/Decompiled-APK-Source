package com.google.android.libraries.places.internal;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zzc' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public class zzvk {
    public static final zzvk zza;
    public static final zzvk zzb;
    public static final zzvk zzc;
    public static final zzvk zzd;
    public static final zzvk zze;
    public static final zzvk zzf;
    public static final zzvk zzg;
    public static final zzvk zzh;
    public static final zzvk zzi;
    public static final zzvk zzj;
    public static final zzvk zzk;
    public static final zzvk zzl;
    public static final zzvk zzm;
    public static final zzvk zzn;
    public static final zzvk zzo;
    public static final zzvk zzp;
    public static final zzvk zzq;
    public static final zzvk zzr;
    private static final /* synthetic */ zzvk[] zzu;
    private final zzvr zzs;
    private final int zzt;

    static {
        zzvk zzvkVar = new zzvk("DOUBLE", 0, zzvr.DOUBLE, 1);
        zza = zzvkVar;
        zzvk zzvkVar2 = new zzvk("FLOAT", 1, zzvr.FLOAT, 5);
        zzb = zzvkVar2;
        zzvr zzvrVar = zzvr.LONG;
        final int i = 2;
        zzvk zzvkVar3 = new zzvk("INT64", 2, zzvrVar, 0);
        zzc = zzvkVar3;
        final int i2 = 3;
        zzvk zzvkVar4 = new zzvk("UINT64", 3, zzvrVar, 0);
        zzd = zzvkVar4;
        zzvr zzvrVar2 = zzvr.INT;
        zzvk zzvkVar5 = new zzvk("INT32", 4, zzvrVar2, 0);
        zze = zzvkVar5;
        zzvk zzvkVar6 = new zzvk("FIXED64", 5, zzvrVar, 1);
        zzf = zzvkVar6;
        zzvk zzvkVar7 = new zzvk("FIXED32", 6, zzvrVar2, 5);
        zzg = zzvkVar7;
        zzvk zzvkVar8 = new zzvk("BOOL", 7, zzvr.BOOLEAN, 0);
        zzh = zzvkVar8;
        final zzvr zzvrVar3 = zzvr.STRING;
        final String str = "STRING";
        final int i3 = 8;
        zzvk zzvkVar9 = new zzvk(str, i3, zzvrVar3, i) { // from class: com.google.android.libraries.places.internal.zzvn
            {
                int i4 = 8;
                int i5 = 2;
                zzvl zzvlVar = null;
            }
        };
        zzi = zzvkVar9;
        final zzvr zzvrVar4 = zzvr.MESSAGE;
        final String str2 = "GROUP";
        final int i4 = 9;
        zzvk zzvkVar10 = new zzvk(str2, i4, zzvrVar4, i2) { // from class: com.google.android.libraries.places.internal.zzvm
            {
                int i5 = 9;
                int i6 = 3;
                zzvl zzvlVar = null;
            }
        };
        zzj = zzvkVar10;
        final String str3 = "MESSAGE";
        final int i5 = 10;
        final int i6 = 2;
        zzvk zzvkVar11 = new zzvk(str3, i5, zzvrVar4, i6) { // from class: com.google.android.libraries.places.internal.zzvp
            {
                int i7 = 10;
                int i8 = 2;
                zzvl zzvlVar = null;
            }
        };
        zzk = zzvkVar11;
        final zzvr zzvrVar5 = zzvr.BYTE_STRING;
        final String str4 = "BYTES";
        final int i7 = 11;
        zzvk zzvkVar12 = new zzvk(str4, i7, zzvrVar5, i6) { // from class: com.google.android.libraries.places.internal.zzvo
            {
                int i8 = 11;
                int i9 = 2;
                zzvl zzvlVar = null;
            }
        };
        zzl = zzvkVar12;
        zzvk zzvkVar13 = new zzvk("UINT32", 12, zzvrVar2, 0);
        zzm = zzvkVar13;
        zzvk zzvkVar14 = new zzvk("ENUM", 13, zzvr.ENUM, 0);
        zzn = zzvkVar14;
        zzvk zzvkVar15 = new zzvk("SFIXED32", 14, zzvrVar2, 5);
        zzo = zzvkVar15;
        zzvk zzvkVar16 = new zzvk("SFIXED64", 15, zzvrVar, 1);
        zzp = zzvkVar16;
        zzvk zzvkVar17 = new zzvk("SINT32", 16, zzvrVar2, 0);
        zzq = zzvkVar17;
        zzvk zzvkVar18 = new zzvk("SINT64", 17, zzvrVar, 0);
        zzr = zzvkVar18;
        zzu = new zzvk[]{zzvkVar, zzvkVar2, zzvkVar3, zzvkVar4, zzvkVar5, zzvkVar6, zzvkVar7, zzvkVar8, zzvkVar9, zzvkVar10, zzvkVar11, zzvkVar12, zzvkVar13, zzvkVar14, zzvkVar15, zzvkVar16, zzvkVar17, zzvkVar18};
    }

    private zzvk(String str, int i, zzvr zzvrVar, int i2) {
        super(str, i);
        this.zzs = zzvrVar;
        this.zzt = i2;
    }

    public static zzvk[] values() {
        return (zzvk[]) zzu.clone();
    }

    public final zzvr zza() {
        return this.zzs;
    }

    public final int zzb() {
        return this.zzt;
    }

    /* synthetic */ zzvk(String str, int i, zzvr zzvrVar, int i2, zzvl zzvlVar) {
        this(str, i, zzvrVar, i2);
    }
}
