package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.internal.zzsf;
import com.google.android.libraries.places.internal.zzsf.zza;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzsf<MessageType extends zzsf<MessageType, BuilderType>, BuilderType extends zza<MessageType, BuilderType>> extends zzqw<MessageType, BuilderType> {
    private static Map<Object, zzsf<?, ?>> zzd = new ConcurrentHashMap();
    protected zzuz zzb = zzuz.zza();
    private int zzc = -1;

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
    public static abstract class zzb<MessageType extends zzb<MessageType, BuilderType>, BuilderType> extends zzsf<MessageType, BuilderType> implements zztq {
        protected zzrx<zze> zzc = zzrx.zza();
    }

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
    protected static class zzc<T extends zzsf<T, ?>> extends zzqx<T> {
        private final T zza;

        public zzc(T t) {
            this.zza = t;
        }
    }

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
    public static final enum zzd {
        public static final int zza = 1;
        public static final int zzb = 2;
        public static final int zzc = 3;
        public static final int zzd = 4;
        public static final int zze = 5;
        public static final int zzf = 6;
        public static final int zzg = 7;
        private static final /* synthetic */ int[] zzh = {1, 2, 3, 4, 5, 6, 7};

        public static int[] zza() {
            return (int[]) zzh.clone();
        }
    }

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
    static final class zze implements zzrz<zze> {
        @Override // java.lang.Comparable
        public final /* synthetic */ int compareTo(Object obj) {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.libraries.places.internal.zzrz
        public final int zza() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.libraries.places.internal.zzrz
        public final zzvk zzb() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.libraries.places.internal.zzrz
        public final zzvr zzc() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.libraries.places.internal.zzrz
        public final boolean zzd() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.libraries.places.internal.zzrz
        public final boolean zze() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.libraries.places.internal.zzrz
        public final zztr zza(zztr zztrVar, zzto zztoVar) {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.libraries.places.internal.zzrz
        public final zztu zza(zztu zztuVar, zztu zztuVar2) {
            throw new NoSuchMethodError();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.libraries.places.internal.zzsh, com.google.android.libraries.places.internal.zzsk] */
    protected static zzsk zzi() {
        return zzsh.zzd();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.libraries.places.internal.zzsm, com.google.android.libraries.places.internal.zztc] */
    protected static zzsm zzj() {
        return zztc.zzd();
    }

    protected static <E> zzsp<E> zzk() {
        return zzuc.zzd();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return zzud.zza().zza(this).zza(this, (zzsf) obj);
        }
        return false;
    }

    public int hashCode() {
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iZza = zzud.zza().zza(this).zza(this);
        this.zza = iZza;
        return iZza;
    }

    public String toString() {
        return zztt.zza(this, super.toString());
    }

    protected abstract Object zza(int i, Object obj, Object obj2);

    @Override // com.google.android.libraries.places.internal.zzqw
    final void zza(int i) {
        this.zzc = i;
    }

    @Override // com.google.android.libraries.places.internal.zztq
    public final boolean zzc() {
        return zza(this, true);
    }

    @Override // com.google.android.libraries.places.internal.zzqw
    final int zze() {
        return this.zzc;
    }

    protected final <MessageType extends zzsf<MessageType, BuilderType>, BuilderType extends zza<MessageType, BuilderType>> BuilderType zzf() {
        return (BuilderType) zza(zzd.zze, (Object) null, (Object) null);
    }

    @Override // com.google.android.libraries.places.internal.zzto
    public final int zzg() {
        if (this.zzc == -1) {
            this.zzc = zzud.zza().zza(this).zzb(this);
        }
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.internal.zztq
    public final /* synthetic */ zzto zzh() {
        return (zzsf) zza(zzd.zzf, (Object) null, (Object) null);
    }

    @Override // com.google.android.libraries.places.internal.zzto
    public final /* synthetic */ zztr zzl() {
        zza zzaVar = (zza) zza(zzd.zze, (Object) null, (Object) null);
        zzaVar.zza(this);
        return zzaVar;
    }

    @Override // com.google.android.libraries.places.internal.zzto
    public final void zza(zzrs zzrsVar) throws IOException {
        zzud.zza().zza(this).zza(this, zzru.zza(zzrsVar));
    }

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
    public static abstract class zza<MessageType extends zzsf<MessageType, BuilderType>, BuilderType extends zza<MessageType, BuilderType>> extends zzqv<MessageType, BuilderType> {
        protected MessageType zza;
        protected boolean zzb = false;
        private final MessageType zzc;

        protected zza(MessageType messagetype) {
            this.zzc = messagetype;
            this.zza = (MessageType) messagetype.zza(zzd.zzd, null, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.libraries.places.internal.zzqv
        public /* synthetic */ Object clone() throws CloneNotSupportedException {
            zza zzaVar = (zza) this.zzc.zza(zzd.zze, null, null);
            zzaVar.zza((zzsf) zzf());
            return zzaVar;
        }

        @Override // com.google.android.libraries.places.internal.zzqv
        public final BuilderType zza(MessageType messagetype) {
            if (this.zzb) {
                zzb();
                this.zzb = false;
            }
            zza(this.zza, messagetype);
            return this;
        }

        protected void zzb() {
            MessageType messagetype = (MessageType) this.zza.zza(zzd.zzd, null, null);
            zza(messagetype, this.zza);
            this.zza = messagetype;
        }

        @Override // com.google.android.libraries.places.internal.zztq
        public final boolean zzc() {
            return zzsf.zza(this.zza, false);
        }

        @Override // com.google.android.libraries.places.internal.zztr
        /* JADX INFO: renamed from: zzd, reason: merged with bridge method [inline-methods] */
        public MessageType zzf() {
            if (this.zzb) {
                return this.zza;
            }
            MessageType messagetype = this.zza;
            zzud.zza().zza(messagetype).zzc(messagetype);
            this.zzb = true;
            return this.zza;
        }

        @Override // com.google.android.libraries.places.internal.zztr
        /* JADX INFO: renamed from: zze, reason: merged with bridge method [inline-methods] */
        public final MessageType zzg() {
            MessageType messagetype = (MessageType) zzf();
            if (messagetype.zzc()) {
                return messagetype;
            }
            throw new zzux(messagetype);
        }

        @Override // com.google.android.libraries.places.internal.zztq
        public final /* synthetic */ zzto zzh() {
            return this.zzc;
        }

        private static void zza(MessageType messagetype, MessageType messagetype2) {
            zzud.zza().zza(messagetype).zzb(messagetype, messagetype2);
        }

        @Override // com.google.android.libraries.places.internal.zzqv
        /* JADX INFO: renamed from: zza */
        public final /* synthetic */ zzqv clone() {
            return (zza) clone();
        }
    }

    static <T extends zzsf<?, ?>> T zza(Class<T> cls) {
        zzsf<?, ?> zzsfVar = zzd.get(cls);
        if (zzsfVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzsfVar = zzd.get(cls);
            } catch (ClassNotFoundException e2) {
                throw new IllegalStateException("Class initialization cannot fail.", e2);
            }
        }
        if (zzsfVar == null) {
            zzsfVar = (T) ((zzsf) zzvc.zza(cls)).zza(zzd.zzf, (Object) null, (Object) null);
            if (zzsfVar != null) {
                zzd.put(cls, zzsfVar);
            } else {
                throw new IllegalStateException();
            }
        }
        return (T) zzsfVar;
    }

    protected static <T extends zzsf<?, ?>> void zza(Class<T> cls, T t) {
        zzd.put(cls, t);
    }

    protected static Object zza(zzto zztoVar, String str, Object[] objArr) {
        return new zzuf(zztoVar, str, objArr);
    }

    static Object zza(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e2);
        } catch (InvocationTargetException e3) {
            Throwable cause = e3.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (cause instanceof Error) {
                    throw ((Error) cause);
                }
                throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    protected static final <T extends zzsf<T, ?>> boolean zza(T t, boolean z) {
        byte bByteValue = ((Byte) t.zza(zzd.zza, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zZzd = zzud.zza().zza(t).zzd(t);
        if (z) {
            t.zza(zzd.zzb, zZzd ? t : null, null);
        }
        return zZzd;
    }

    protected static <E> zzsp<E> zza(zzsp<E> zzspVar) {
        int size = zzspVar.size();
        return zzspVar.zzb(size == 0 ? 10 : size << 1);
    }
}
