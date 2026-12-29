package jxl.biff;

/* JADX INFO: compiled from: ByteArray.java */
/* JADX INFO: loaded from: classes2.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f11843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f11844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11845c;

    public g() {
        this(1024);
    }

    private void c(int i) {
        while (true) {
            int i2 = this.f11845c;
            int i3 = i2 + i;
            byte[] bArr = this.f11844b;
            if (i3 < bArr.length) {
                return;
            }
            byte[] bArr2 = new byte[bArr.length + this.f11843a];
            System.arraycopy(bArr, 0, bArr2, 0, i2);
            this.f11844b = bArr2;
        }
    }

    public void a(byte b2) {
        c(1);
        byte[] bArr = this.f11844b;
        int i = this.f11845c;
        bArr[i] = b2;
        this.f11845c = i + 1;
    }

    public void b(byte[] bArr) {
        c(bArr.length);
        System.arraycopy(bArr, 0, this.f11844b, this.f11845c, bArr.length);
        this.f11845c += bArr.length;
    }

    public byte[] d() {
        int i = this.f11845c;
        byte[] bArr = new byte[i];
        System.arraycopy(this.f11844b, 0, bArr, 0, i);
        return bArr;
    }

    public g(int i) {
        this.f11843a = i;
        this.f11844b = new byte[1024];
        this.f11845c = 0;
    }
}
